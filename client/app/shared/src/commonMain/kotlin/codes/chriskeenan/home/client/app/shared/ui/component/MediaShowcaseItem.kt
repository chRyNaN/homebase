package codes.chriskeenan.home.client.app.shared.ui.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.api.media.MediaItem
import coil3.compose.AsyncImage

/**
 * A responsive, self-contained media showcase item inspired by TV/streaming apps.
 * Works across mobile/TV/desktop by adapting its layout based on available width.
 *
 * Features:
 * - Poster image with rounded corners
 * - Title, brief description, and rating
 * - Optional autoplay video preview (platform-dependent)
 * - Focus/hover scale for TV/desktop pointer
 */
@Composable
public fun MediaShowcaseItem(
    title: String,
    description: String?,
    rating: Double?,
    posterUrl: String?,
    backdropUrl: String? = null, // reserved for future use
    autoPlayVideoUrl: String? = null,
    autoPlay: Boolean = false,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    onClick: () -> Unit = {},
) {
    val shape = RoundedCornerShape(cornerRadius)

    // Focus scale (good for TV remote focus)
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (isFocused) 1.04f else 1f)

    BoxWithConstraints(
        modifier = modifier
            .onFocusChanged { isFocused = it.isFocused }
            .focusable(true)
            .scale(scale)
    ) {
        val maxW = with(LocalDensity.current) { maxWidth }
        val isCompact = maxWidth < 600.dp

        val posterWidth = if (isCompact) maxWidth else maxWidth * 0.30f
        val posterHeight = posterWidth * 1.5f

        val content: @Composable RowScope.() -> Unit = {
            // Media visual (video preview if available & enabled, else poster)
            Box(
                modifier = Modifier
                    .width(posterWidth)
                    .height(posterHeight)
                    .clip(shape)
                    .background(Color(0x11000000)),
                contentAlignment = Alignment.Center
            ) {
                if (autoPlay && !autoPlayVideoUrl.isNullOrBlank()) {
                    AutoPlayVideo(
                        url = autoPlayVideoUrl,
                        modifier = Modifier.fillMaxSize(),
                        poster = {
                            if (!posterUrl.isNullOrBlank()) {
                                AsyncImage(
                                    model = posterUrl,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                    )
                } else if (!posterUrl.isNullOrBlank()) {
                    AsyncImage(
                        model = posterUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    // Placeholder if nothing supplied
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.fillMaxSize(),
                        shape = shape
                    ) {}
                }
            }

            Spacer(Modifier.size(if (isCompact) 0.dp else 20.dp))

            // Textual info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(top = if (isCompact) 12.dp else 0.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                if (!description.isNullOrBlank()) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                        maxLines = if (isCompact) 3 else 4,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                if (rating != null) {
                    Spacer(Modifier.height(12.dp))
                    RatingRow(rating = rating)
                }

                Spacer(Modifier.height(12.dp))

                val interactionSource = remember { MutableInteractionSource() }
                FilledTonalButton(
                    onClick = onClick,
                    interactionSource = interactionSource,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Play")
                }
            }
        }

        if (isCompact) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(content = content)
            }
        } else {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                content()
            }
        }
    }
}

/** Convenience overload that maps from MediaItem. */
@Composable
public fun MediaShowcaseItem(
    item: MediaItem,
    modifier: Modifier = Modifier,
    autoPlay: Boolean = false,
    preferredMediaSourceIndex: Int = 0,
    onClick: () -> Unit = {},
) {
    val videoUrl = item.mediaSources?.getOrNull(preferredMediaSourceIndex)?.streamUrl
    MediaShowcaseItem(
        title = item.name,
        description = item.overview,
        rating = item.communityRating,
        posterUrl = item.images?.primary,
        backdropUrl = item.images?.backdrop,
        autoPlayVideoUrl = videoUrl,
        autoPlay = autoPlay,
        modifier = modifier,
        onClick = onClick,
    )
}

@Composable
private fun RatingRow(rating: Double, modifier: Modifier = Modifier) {
    val starsFilled = (rating / 2.0).coerceIn(0.0, 5.0) // map 0..10 -> 0..5
    Row(verticalAlignment = Alignment.CenterVertically, modifier = modifier) {
        repeat(5) { index ->
            val color = if (index < starsFilled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text = "%.1f/10".format(rating.coerceIn(0.0, 10.0)),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

// Platform-specific autoplay video preview. Android has an implementation.
@Composable
internal expect fun AutoPlayVideo(
    url: String,
    modifier: Modifier = Modifier,
    poster: (@Composable () -> Unit)? = null,
)
