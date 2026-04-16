/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

export default function App() {
  return (
    <div className="min-h-screen bg-zinc-950 text-zinc-100 flex flex-col items-center justify-center p-8 font-sans">
      <div className="max-w-2xl w-full space-y-8 text-center">
        <h1 className="text-6xl font-bold tracking-tighter text-white">SnapSet</h1>
        <p className="text-xl text-zinc-400 leading-relaxed">
          This is a native Android project built with Kotlin and Jetpack Compose. 
          The full source code for the Android application has been generated in the file system.
        </p>
        
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4 text-left mt-12">
          <div className="p-6 bg-zinc-900 rounded-2xl border border-zinc-800">
            <h3 className="text-lg font-semibold mb-2 text-white">CameraX Integration</h3>
            <p className="text-sm text-zinc-500">Full-screen camera implementation with photo capture and caching.</p>
          </div>
          <div className="p-6 bg-zinc-900 rounded-2xl border border-zinc-800">
            <h3 className="text-lg font-semibold mb-2 text-white">Storage Access Framework</h3>
            <p className="text-sm text-zinc-500">Secure file movement and persistent folder permissions using SAF.</p>
          </div>
          <div className="p-6 bg-zinc-900 rounded-2xl border border-zinc-800">
            <h3 className="text-lg font-semibold mb-2 text-white">Jetpack Compose UI</h3>
            <p className="text-sm text-zinc-500">Modern, reactive UI with Bottom Sheets and Material 3 components.</p>
          </div>
          <div className="p-6 bg-zinc-900 rounded-2xl border border-zinc-800">
            <h3 className="text-lg font-semibold mb-2 text-white">Folder Pinning</h3>
            <p className="text-sm text-zinc-500">Quick access to your favorite 3 folders for efficient organization.</p>
          </div>
        </div>

        <div className="mt-12 p-4 bg-blue-500/10 border border-blue-500/20 rounded-xl">
          <p className="text-blue-400 text-sm">
            Note: To compile the APK, you will need to download the project and use Android Studio or a cloud-based Gradle build environment.
          </p>
        </div>
      </div>
    </div>
  );
}

