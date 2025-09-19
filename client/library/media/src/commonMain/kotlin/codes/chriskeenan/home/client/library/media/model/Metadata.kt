package codes.chriskeenan.home.client.library.media.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.AnnotatedString
import kotlin.time.Duration

/**
 * Represents metadata about a [Content] item or a playlist.
 *
 * @property [title] Optional title.
 *
 * @property [artist] Optional artist.
 *
 * @property [albumTitle] Optional album title.
 *
 * @property [albumArtist] Optional album artist.
 *
 * @property [displayTitle] Optional display title.
 *
 * @property [subtitle] Optional subtitle. This is the secondary title of the media, unrelated to
 * closed captions.
 *
 * @property [description] Optional description.
 *
 * @property [duration] Optional duration, non-negative. This field is populated by the app when
 * building the metadata object and is for informational purpose only. For retrieving the duration
 * of the media item currently being played, use [Content.duration] or
 * [ContentPositionController.duration] instead.
 *
 * @property [userRating] Optional user [Rating].
 *
 * @property [overallRating] Optional overall [Rating].
 *
 * @property [artworkUri] Optional artwork URI.
 *
 * @property [artworkDataType] Optional [PictureType] of the artwork data.
 *
 * @property [trackNumber] Optional track number.
 *
 * @property [totalTrackCount] Optional total number of tracks.
 *
 * @property [isBrowsable] Optional boolean to indicate that the media is a browsable folder.
 *
 * @property [isPlayable] Optional boolean to indicate that the media is playable.
 *
 * @property [recordingYear] Optional year of the recording date.
 *
 * @property [recordingMonth] Optional month of the recording date. Note that there is no guarantee
 * that the month and day are a valid combination.
 *
 * @property [recordingDay] Optional day of the recording date. Note that there is no guarantee
 * that the month and day are a valid combination.
 *
 * @property [releaseYear] Optional year of the release date.
 *
 * @property [releaseMonth] Optional month of the release date. Note that there is no guarantee
 * that the month and day are a valid combination.
 *
 * @property [releaseDay] Optional day of the release date. Note that there is no guarantee that
 * the month and day are a valid combination.
 *
 * @property [writer] Optional writer.
 *
 * @property [composer] Optional composer.
 *
 * @property [conductor] Optional conductor.
 *
 * @property [discNumber] Optional disc number.
 *
 * @property [totalDiscCount] Optional total number of discs.
 *
 * @property [genre] Optional genre.
 *
 * @property [compilation] Optional compilation.
 *
 * @property [station] Optional name of the station streaming the media.
 *
 * @property [mediaType] Optional [MediaType].
 *
 * @property [extras] Any extra data associated with this [Metadata] instance.
 */
@Immutable
public data class Metadata public constructor(
    public val title: AnnotatedString? = null,
    public val artist: AnnotatedString? = null,
    public val albumTitle: AnnotatedString? = null,
    public val albumArtist: AnnotatedString? = null,
    public val displayTitle: AnnotatedString? = null,
    public val subtitle: AnnotatedString? = null,
    public val description: AnnotatedString? = null,
    public val duration: Duration? = null,
    public val userRating: Rating? = null,
    public val overallRating: Rating? = null,
    public val artworkDataType: PictureType? = null,
    public val artworkUri: String? = null,
    public val trackNumber: Int? = null,
    public val totalTrackCount: Int? = null,
    public val isBrowsable: Boolean? = null,
    public val isPlayable: Boolean? = null,
    public val recordingYear: Int? = null,
    public val recordingMonth: Int? = null,
    public val recordingDay: Int? = null,
    public val releaseYear: Int? = null,
    public val releaseMonth: Int? = null,
    public val releaseDay: Int? = null,
    public val writer: AnnotatedString? = null,
    public val composer: AnnotatedString? = null,
    public val conductor: AnnotatedString? = null,
    public val discNumber: Int? = null,
    public val totalDiscCount: Int? = null,
    public val genre: AnnotatedString? = null,
    public val compilation: AnnotatedString? = null,
    public val station: AnnotatedString? = null,
    public val mediaType: MediaType? = null,
    public val extras: Map<String, Any?>? = null
)