package codes.chriskeenan.home.client.library.media.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ClosedCaption
import androidx.compose.material.icons.filled.FastForward
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PictureInPictureAlt
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.VolumeMute
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.library.media.player.LocalMediaPlayer
import codes.chriskeenan.home.client.library.media.ui.timebar.TimeBar
import codes.chriskeenan.home.client.library.media.ui.timebar.TimeBarStateHolder
import kotlin.time.Duration

@Composable
public fun DefaultVideoControls(
    modifier: Modifier,
    enabled: Boolean,
    player: LocalMediaPlayer,
    tbState: TimeBarStateHolder?,
    captionText: String?,
    rewindIncrement: Duration,
    forwardIncrement: Duration,
    showSpeedMenu: Boolean,
    showCaptionsToggle: Boolean,
    showPip: Boolean,
    showFullscreenToggle: Boolean,
    onPlayPause: () -> Unit,
    onRewind: () -> Unit,
    onForward: () -> Unit,
    onToggleMute: () -> Unit,
    onToggleCaptions: () -> Unit,
    onSpeedSelected: (Float) -> Unit,
    onFullscreenToggle: () -> Unit,
    onPipToggle: () -> Unit,
    onSeek: (Duration) -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit
) {
    val playback by player.playback.collectAsState()
    val captions by player.captions.collectAsState()
    val playbackParams by player.playbackParameters.collectAsState()
    val volume by player.volume.collectAsState()
    val canPrevNext by remember(player.playlist) {
        mutableStateOf(true) // if you have flags, wire them here
    }

    VideoControlScaffold(
        modifier = modifier,
        settings = {
            // Top-right aligned settings (rendered in Scaffold's top area)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (canPrevNext) {
                    IconButton(onClick = onPrev, enabled = enabled, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.Filled.SkipPrevious, contentDescription = "Previous")
                    }
                }

                if (showPip) {
                    IconButton(onClick = onPipToggle, enabled = enabled, modifier = Modifier.size(40.dp)) {
                        Icon(Icons.Filled.PictureInPictureAlt, contentDescription = "Picture-in-Picture")
                    }
                }

                if (showFullscreenToggle) {
                    val fullscreenMode by player.fullscreenMode.collectAsState()
                    IconButton(onClick = onFullscreenToggle, enabled = enabled, modifier = Modifier.size(40.dp)) {
                        Icon(
                            if (fullscreenMode.isActive) Icons.Filled.FullscreenExit else Icons.Filled.Fullscreen,
                            contentDescription = if (fullscreenMode.isActive) "Exit fullscreen" else "Enter fullscreen"
                        )
                    }
                }
            }
        },
        actions = {
            // Center action row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconTextButton(
                    icon = Icons.Filled.FastRewind,
                    label = "-${rewindIncrement.inWholeSeconds}s",
                    enabled = enabled,
                    onClick = onRewind
                )
                Spacer(Modifier.width(12.dp))

                FilledTonalIconButton(
                    onClick = onPlayPause,
                    enabled = enabled,
                    modifier = Modifier.size(56.dp)
                ) {
                    Icon(
                        if (playback.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (playback.isPlaying) "Pause" else "Play"
                    )
                }

                Spacer(Modifier.width(12.dp))
                IconTextButton(
                    icon = Icons.Filled.FastForward,
                    label = "+${forwardIncrement.inWholeSeconds}s",
                    enabled = enabled,
                    onClick = onForward
                )
            }
        },
        caption = {
            if (!captionText.isNullOrBlank()) {
                Text(
                    text = captionText,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                )
            }
        },
        timeBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                if (tbState != null) {
                    TimeBar(
                        state = tbState,
                        onSeek = onSeek,
                        modifier = Modifier.fillMaxWidth(),
                        // You can theme colors here if desired
                        showGoLiveButton = true
                    )
                }
                // Bottom “utility” row: volume, captions, speed, next
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onToggleMute, enabled = enabled) {
                            Icon(
                                if (volume.isMuted || volume.value <= 0f) Icons.Filled.VolumeMute else Icons.Filled.VolumeUp,
                                contentDescription = if (volume.isMuted) "Unmute" else "Mute"
                            )
                        }

                        if (showCaptionsToggle) {
                            IconButton(onClick = onToggleCaptions, enabled = enabled) {
                                Icon(
                                    if (captions.enabled) Icons.Filled.ClosedCaption else Icons.Filled.ClosedCaption,
                                    contentDescription = if (captions.enabled) "Disable captions" else "Enable captions"
                                )
                            }
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (showSpeedMenu) {
                            SpeedMenuButton(
                                currentSpeed = playbackParams.speed,
                                onSelected = onSpeedSelected,
                                enabled = enabled
                            )
                        }
                        if (canPrevNext) {
                            Spacer(Modifier.width(4.dp))
                            IconButton(onClick = onNext, enabled = enabled) {
                                Icon(Icons.Filled.SkipNext, contentDescription = "Next")
                            }
                        }
                    }
                }
            }
        },
        frame = {
            // Optional: while scrubbing, render a preview frame here if you have thumbnails
            // Example:
            // if (isScrubbing) { AsyncImage(model = previewUrl, contentDescription = null, modifier = Modifier.size(160.dp)) }
        }
    )
}

@Composable
private fun IconTextButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
    ) {
        Icon(icon, contentDescription = null)
        Spacer(Modifier.width(6.dp))
        Text(label)
    }
}

@Composable
private fun SpeedMenuButton(
    currentSpeed: Float,
    enabled: Boolean,
    onSelected: (Float) -> Unit,
    speeds: List<Float> = listOf(0.5f, 0.75f, 1f, 1.25f, 1.5f, 1.75f, 2f)
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        FilledTonalButton(onClick = { expanded = true }, enabled = enabled) {
            Text(if (currentSpeed == 1f) "1x" else "${currentSpeed}x")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            speeds.forEach { s ->
                DropdownMenuItem(
                    text = { Text(if (s == 1f) "Normal (1x)" else "${s}x") },
                    onClick = {
                        expanded = false
                        onSelected(s)
                    }
                )
            }
        }
    }
}