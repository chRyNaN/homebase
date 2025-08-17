package codes.chriskeenan.home.client.app.shared.feature.scanning

import android.Manifest
import android.net.Uri
import android.os.Build
import android.util.Size
import android.view.ViewGroup
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.annotation.RequiresApi
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FlashlightOff
import androidx.compose.material.icons.rounded.FlashlightOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.barcode.common.Barcode.FORMAT_QR_CODE
import com.google.mlkit.vision.common.InputImage
import java.util.concurrent.Executors

@RequiresApi(Build.VERSION_CODES.P)
@Composable
public fun QrScannerScreen(
    modifier: Modifier = Modifier,
    onHostFound: (String) -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    var hasCameraPermission by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission = granted
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    Surface(modifier = modifier.fillMaxSize()) {
        if (hasCameraPermission) {
            QrScannerContent(
                onHostFound = onHostFound,
                onClose = onClose
            )
        } else {
            PermissionRationale(
                onRequest = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                onClose = onClose
            )
        }
    }
}

@Composable
private fun PermissionRationale(
    onRequest: () -> Unit,
    onClose: () -> Unit
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Camera permission required",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Allow camera access to scan the QR code with your server info.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Button(onClick = onRequest) {
                Text("Grant permission")
            }
            TextButton(onClick = onClose) {
                Text("Cancel")
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.P)
@Composable
private fun QrScannerContent(
    onHostFound: (String) -> Unit,
    onClose: () -> Unit
) {
    var torchEnabled by remember { mutableStateOf(false) }
    var scanning by remember { mutableStateOf(true) }
    var lastError by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Camera preview with analyzer
        CameraPreview(
            torchOn = torchEnabled,
            active = scanning,
            onTorchChanged = { torchEnabled = it },
            onQr = { host ->
                scanning = false
                onHostFound(host)
            },
            onError = { error ->
                lastError = error
            }
        )

        // Overlay
        ScannerOverlay(
            modifier = Modifier.fillMaxSize(),
            active = scanning
        )

        // Top bar actions
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            FilledTonalIconButton(
                onClick = onClose,
                shape = CircleShape
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Close")
            }

            FilledTonalIconButton(
                onClick = { torchEnabled = !torchEnabled },
                shape = CircleShape
            ) {
                Icon(
                    if (torchEnabled) Icons.Rounded.FlashlightOn else Icons.Rounded.FlashlightOff,
                    contentDescription = "Toggle flashlight"
                )
            }
        }

        // Status/Hint
        AnimatedVisibility(
            visible = scanning,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 28.dp)
                .padding(horizontal = 24.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                tonalElevation = 3.dp,
                shape = CircleShape
            ) {
                Text(
                    text = lastError ?: "Align the QR code inside the frame",
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@OptIn(ExperimentalGetImage::class)
@RequiresApi(Build.VERSION_CODES.P)
@Composable
private fun CameraPreview(
    torchOn: Boolean,
    active: Boolean,
    onTorchChanged: (Boolean) -> Unit,
    onQr: (String) -> Unit,
    onError: (String) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val cameraProviderFuture = remember {
        ProcessCameraProvider.getInstance(context)
    }

    // Keep references across recompositions
    val cameraExecutor = remember { Executors.newSingleThreadExecutor() }
    var camera by remember { mutableStateOf<Camera?>(null) }
    var imageAnalysis by remember { mutableStateOf<ImageAnalysis?>(null) }
    var bound by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose {
            imageAnalysis?.clearAnalyzer()
            cameraExecutor.shutdown()
            if (cameraProviderFuture.isDone) {
                val provider = cameraProviderFuture.get()
                provider.unbindAll()
            }
        }
    }

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { ctx ->
            val previewView = PreviewView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                scaleType = PreviewView.ScaleType.FILL_CENTER
            }

            cameraProviderFuture.addListener({
                val provider = cameraProviderFuture.get()
                val preview = Preview.Builder()
                    .setTargetAspectRatio(AspectRatio.RATIO_16_9)
                    .build()
                    .also { it.setSurfaceProvider(previewView.surfaceProvider) }

                val analyzer = ImageAnalysis.Builder()
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .setTargetResolution(Size(1280, 720))
                    .build()

                val scanner = BarcodeScanning.getClient(
                    BarcodeScannerOptions.Builder()
                        .setBarcodeFormats(FORMAT_QR_CODE)
                        .build()
                )

                val alreadyReported = java.util.concurrent.atomic.AtomicBoolean(false)

                analyzer.setAnalyzer(cameraExecutor) { proxy ->
                    if (!active || alreadyReported.get()) {
                        proxy.close()
                        return@setAnalyzer
                    }

                    val mediaImage = proxy.image
                    if (mediaImage == null) {
                        proxy.close()
                        return@setAnalyzer
                    }
                    val image = InputImage.fromMediaImage(
                        mediaImage,
                        proxy.imageInfo.rotationDegrees
                    )

                    scanner.process(image)
                        .addOnSuccessListener { barcodes ->
                            for (barcode in barcodes) {
                                val host = extractHost(barcode)
                                if (host != null && alreadyReported.compareAndSet(false, true)) {
                                    try {
                                        // Stop future analysis quickly
                                        imageAnalysis?.clearAnalyzer()
                                    } catch (_: Throwable) {
                                    }
                                    onQr(host)
                                    break
                                }
                            }
                        }
                        .addOnFailureListener { e ->
                            onError(e.localizedMessage ?: "Failed to scan")
                        }
                        .addOnCompleteListener {
                            proxy.close()
                        }
                }

                imageAnalysis = analyzer

                val selector = CameraSelector.Builder()
                    .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                    .build()

                try {
                    provider.unbindAll()
                    camera = provider.bindToLifecycle(
                        lifecycleOwner,
                        selector,
                        preview,
                        analyzer
                    )
                    bound = true
                } catch (e: Exception) {
                    onError("Failed to bind camera: ${e.localizedMessage}")
                }

            }, context.mainExecutor)

            previewView
        },
        update = { _ ->
            // Torch updates
            camera?.let { cam ->
                cam.cameraInfo.hasFlashUnit().takeIf { it }?.let {
                    cam.cameraControl.enableTorch(torchOn)
                } ?: run {
                    if (torchOn) onTorchChanged(false)
                }
            }

            // Pause/resume analysis if active changes
            imageAnalysis?.let { analysis ->
                if (active && !bound) {
                    // binding handled in factory listener
                } else if (!active) {
                    analysis.clearAnalyzer()
                }
            }
        }
    )
}

private fun extractHost(barcode: Barcode): String? {
    val raw = barcode.rawValue?.trim() ?: return null
    // If it's a URL, extract host
    runCatching {
        val uri = Uri.parse(raw)
        if (!uri.host.isNullOrBlank()) return uri.host
    }

    // Might be a bare domain like "home.example.com"
    val domainRegex =
        Regex("""^([a-zA-Z0-9-]+\.)+[a-zA-Z]{2,}$""") // simple host pattern
    if (domainRegex.matches(raw)) return raw

    return null
}

@Composable
private fun ScannerOverlay(
    modifier: Modifier = Modifier,
    frameSize: Dp = 260.dp,
    cornerRadius: Dp = 20.dp,
    strokeWidth: Dp = 3.dp,
    active: Boolean
) {
    val colors = MaterialTheme.colorScheme
    val gradient = remember(colors) {
        Brush.linearGradient(
            listOf(colors.primary, colors.tertiary)
        )
    }

    val lineAlpha = if (active) 0.9f else 0.4f
    val infinite = rememberInfiniteTransition(label = "scan-line")
    val lineAnim by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            animation = androidx.compose.animation.core.tween(durationMillis = 1400),
            repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
        ),
        label = "scan-line-prog"
    )

    Box(modifier) {
        // Dim the background
        Box(
            Modifier
                .matchParentSize()
                .background(Color.Black.copy(alpha = 0.45f))
        )

        // Clear the center by drawing over it with blend mode approach via Canvas
        Canvas(Modifier.matchParentSize()) {
            val framePx = frameSize.toPx()
            val corner = cornerRadius.toPx()
            val stroke = strokeWidth.toPx()
            val center = size / 2f
            val left = center.width - framePx / 2
            val top = center.height - framePx / 2
            val right = center.width + framePx / 2
            val bottom = center.height + framePx / 2
            val frameRect = Rect(left, top, right, bottom)

            // "Punch out" effect: just hint visually (actual preview is beneath)
            // Draw frame border
            drawRoundRect(
                brush = gradient,
                topLeft = frameRect.topLeft,
                size = frameRect.size,
                cornerRadius = CornerRadius(corner, corner),
                style = Stroke(width = stroke)
            )

            // Corner accents (dashed)
            val dash = PathEffect.dashPathEffect(floatArrayOf(20f, 16f), 0f)
            drawRoundRect(
                color = Color.White.copy(alpha = 0.3f),
                topLeft = frameRect.topLeft,
                size = frameRect.size,
                cornerRadius = CornerRadius(corner, corner),
                style = Stroke(width = 1.5f, pathEffect = dash)
            )

            // Animated scanning line
            if (active) {
                val y = top + (bottom - top) * lineAnim
                drawLine(
                    brush = gradient,
                    start = Offset(left + 12f, y),
                    end = Offset(right - 12f, y),
                    strokeWidth = 4f,
                    alpha = lineAlpha
                )
            }
        }

        // Instruction text at center
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = (frameSize / 2) + 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Place the QR code inside the frame",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}