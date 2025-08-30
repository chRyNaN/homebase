package codes.chriskeenan.home.server.backend.core.ui.component

import kotlinx.html.FlowOrMetaDataOrPhrasingContent
import kotlinx.html.HtmlTagMarker
import kotlinx.html.META
import kotlinx.html.attributesMapOf
import kotlinx.html.visit

@HtmlTagMarker
public inline fun FlowOrMetaDataOrPhrasingContent.meta(
    property: String?,
    content: String? = null,
    charset: String? = null,
    crossinline block: META.() -> Unit = {}
): Unit = META(
    attributesMapOf("property", property, "content", content, "charset", charset), consumer
).visit(block)