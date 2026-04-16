package com.example.snapset.ui

import android.net.Uri
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.snapset.CameraScreen
import com.example.snapset.FolderSelectionBottomSheet
import com.example.snapset.SettingsScreen
import com.example.snapset.StorageManager

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SnapSetApp() {
    val context = LocalContext.current
    val storageManager = remember { StorageManager(context) }
    
    var capturedUri by remember { mutableStateOf<Uri?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    
    val sheetState = rememberModalBottomSheetState()

    Box(modifier = Modifier.fillMaxSize()) {
        if (showSettings) {
            SettingsScreen(
                storageManager = storageManager,
                onBack = { showSettings = false }
            )
        } else {
            CameraScreen(
                onFileCaptured = { uri ->
                    capturedUri = uri
                    showBottomSheet = true
                },
                onOpenSettings = { showSettings = true }
            )
        }

        if (showBottomSheet && capturedUri != null) {
            ModalBottomSheet(
                onDismissRequest = { 
                    showBottomSheet = false
                    capturedUri = null
                },
                sheetState = sheetState
            ) {
                FolderSelectionBottomSheet(
                    storageManager = storageManager,
                    onFolderSelected = { folderUri ->
                        storageManager.moveFileToFolder(capturedUri!!, folderUri)
                        showBottomSheet = false
                        capturedUri = null
                    },
                    onSelectNewFolder = {
                        // This will trigger SAF picker in StorageManager
                        storageManager.pickNewFolder { folderUri ->
                            storageManager.moveFileToFolder(capturedUri!!, folderUri)
                            showBottomSheet = false
                            capturedUri = null
                        }
                    }
                )
            }
        }
    }
}
