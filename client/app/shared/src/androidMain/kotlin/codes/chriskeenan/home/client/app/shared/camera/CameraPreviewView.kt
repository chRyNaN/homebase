package codes.chriskeenan.home.client.app.shared.camera

import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.core.UseCase
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
public fun CameraPreviewView(
    modifier: Modifier = Modifier,
    cameraSelector: CameraSelector = CameraSelector.DEFAULT_BACK_CAMERA,
    scaleType: PreviewView.ScaleType = PreviewView.ScaleType.FILL_CENTER,
    implementationMode: PreviewView.ImplementationMode = PreviewView.ImplementationMode.COMPATIBLE,
    enableTorch: Boolean? = null,
    // Return a Camera when bound so callers can control zoom, etc.
    onCameraReady: (Camera) -> Unit = {},
    // Provide additional use cases to bind alongside Preview (e.g., ImageCapture, ImageAnalysis)
    configureUseCases: (() -> Array<UseCase>)? = null,
    onError: (Throwable) -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val mainExecutor = remember(context) { ContextCompat.getMainExecutor(context) }

    val onCameraReadyUpdated by rememberUpdatedState(onCameraReady)
    val onErrorUpdated by rememberUpdatedState(onError)

    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }

    var cameraProvider by remember { mutableStateOf<ProcessCameraProvider?>(null) }
    var cameraRef by remember { mutableStateOf<Camera?>(null) }
    var previewUseCase by remember { mutableStateOf<Preview?>(null) }

    DisposableEffect(lifecycleOwner) {
        onDispose {
            cameraRef = null
            cameraProvider?.unbindAll()
        }
    }

    fun bindUseCases() {
        val provider = cameraProvider ?: return
        val preview = previewUseCase ?: return
        try {
            provider.unbindAll()
            val extra = configureUseCases?.invoke() ?: emptyArray()
            // Bind Preview + any extra use cases
            val all = arrayOf(preview, *extra)
            val camera = provider.bindToLifecycle(lifecycleOwner, cameraSelector, *all)
            cameraRef = camera
            onCameraReadyUpdated(camera)
            enableTorch?.let { camera.cameraControl.enableTorch(it) }
        } catch (t: Throwable) {
            onErrorUpdated(t)
        }
    }

    // Rebind when the camera selector changes
    LaunchedEffect(cameraSelector) {
        bindUseCases()
    }

    // Update torch when it changes
    LaunchedEffect(enableTorch) {
        enableTorch?.let { on ->
            cameraRef?.cameraControl?.enableTorch(on)
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            val previewView = PreviewView(ctx).apply {
                this.scaleType = scaleType
                this.implementationMode = implementationMode
            }

            cameraProviderFuture.addListener({
                val provider = cameraProviderFuture.get()
                cameraProvider = provider

                // Create and attach Preview to the PreviewView surface
                val preview = Preview.Builder().build().also {
                    it.surfaceProvider = previewView.surfaceProvider
                }
                previewUseCase = preview

                bindUseCases()
            }, mainExecutor)

            previewView
        },
        update = { previewView ->
            // Keep view properties in sync
            previewView.scaleType = scaleType
            previewView.implementationMode = implementationMode
        }
    )
}