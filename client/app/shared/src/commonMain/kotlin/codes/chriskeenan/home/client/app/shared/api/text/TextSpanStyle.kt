package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextSpanStyle public constructor(
    @SerialName(value = "color") public val color: TextColor? = null,
    @SerialName(value = "font_size") public val fontSize: TextUnit? = null,
    @SerialName(value = "font_weight") public val fontWeight: Int? = null,
    @SerialName(value = "font_style") public val fontStyle: String? = null,
    @SerialName(value = "font_synthesis") public val fontSynthesis: String? = null,
    @SerialName(value = "font_family") public val fontFamily: FontFamily? = null,
    @SerialName(value = "font_feature_settings") val fontFeatureSettings: String? = null,
    @SerialName(value = "letter_spacing") public val letterSpacing: TextUnit? = null,
    @SerialName(value = "baseline_shift") public val baselineShift: String? = null,
    @SerialName(value = "text_geometric_transform") public val textGeometricTransform: TextGeometricTransform? = null,
    @SerialName(value = "background") public val background: TextColor? = null,
    @SerialName(value = "text_decoration") public val textDecoration: String? = null,
    @SerialName(value = "shadow") public val shadow: TextShadow? = null,
    @SerialName(value = "draw_style") public val drawStyle: TextDrawStyle? = null
)