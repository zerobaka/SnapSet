package com.example.snapset

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.documentfile.provider.DocumentFile
import java.io.InputStream
import java.io.OutputStream

class StorageManager(private val context: Context) {
    
    private val prefs = context.getSharedPreferences("SnapSetPrefs", Context.MODE_PRIVATE)
    
    private var onFolderPicked: ((Uri) -> Unit)? = null
    private lateinit var folderPickerLauncher: ActivityResultLauncher<Uri?>

    fun init(activity: ComponentActivity) {
        folderPickerLauncher = activity.registerForActivityResult(
            ActivityResultContracts.OpenDocumentTree()
        ) { uri ->
            uri?.let {
                // Persist permissions
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
                saveRecentFolder(it)
                onFolderPicked?.invoke(it)
            }
        }
    }

    fun pickNewFolder(callback: (Uri) -> Unit) {
        onFolderPicked = callback
        folderPickerLauncher.launch(null)
    }

    fun getRecentFolders(): List<Uri> {
        val set = prefs.getStringSet("recent_folders", emptySet()) ?: emptySet()
        return set.map { Uri.parse(it) }
    }

    fun getPinnedFolders(): List<Uri> {
        val set = prefs.getStringSet("pinned_folders", emptySet()) ?: emptySet()
        return set.map { Uri.parse(it) }
    }

    fun pinFolder(uri: Uri) {
        val pinned = getPinnedFolders().toMutableSet()
        pinned.add(uri)
        prefs.edit().putStringSet("pinned_folders", pinned.map { it.toString() }.toSet()).apply()
    }

    fun unpinFolder(uri: Uri) {
        val pinned = getPinnedFolders().toMutableSet()
        pinned.remove(uri)
        prefs.edit().putStringSet("pinned_folders", pinned.map { it.toString() }.toSet()).apply()
    }

    private fun saveRecentFolder(uri: Uri) {
        val recent = getRecentFolders().toMutableSet()
        recent.add(uri)
        // Keep only last 5
        val list = recent.toList().takeLast(5)
        prefs.edit().putStringSet("recent_folders", list.map { it.toString() }.toSet()).apply()
    }

    fun moveFileToFolder(sourceUri: Uri, targetFolderUri: Uri) {
        val targetFolder = DocumentFile.fromTreeUri(context, targetFolderUri) ?: return
        val sourceFile = DocumentFile.fromFile(java.io.File(sourceUri.path!!))
        
        val newFile = targetFolder.createFile(
            if (sourceUri.toString().endsWith(".jpg")) "image/jpeg" else "video/mp4",
            sourceFile.name ?: "captured_file"
        ) ?: return

        try {
            val inputStream: InputStream? = context.contentResolver.openInputStream(sourceUri)
            val outputStream: OutputStream? = context.contentResolver.openOutputStream(newFile.uri)
            
            inputStream?.use { input ->
                outputStream?.use { output ->
                    input.copyTo(output)
                }
            }
            // Delete source from cache
            java.io.File(sourceUri.path!!).delete()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getFolderName(uri: Uri): String {
        val doc = DocumentFile.fromTreeUri(context, uri)
        return doc?.name ?: uri.lastPathSegment ?: "Unknown Folder"
    }
}
