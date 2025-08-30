package codes.chriskeenan.home.server.backend.core.ui.component

import kotlinx.html.HEAD

public fun HEAD.openGraphTags(
    title: String,
    siteName: String?,
    description: String? = null,
    type: String? = "site",
    url: String? = null,
    image: String? = null
) {
    if (!siteName.isNullOrBlank()) {
        meta(property = "og:site_name", content = siteName)
    }

    if (title.isNotBlank()) {
        meta(property = "og:title", content = title)
    }

    if (!description.isNullOrBlank()) {
        meta(property = "og:description", content = description)
    }

    if (!type.isNullOrBlank()) {
        meta(property = "og:type", content = type)
    }

    if (!url.isNullOrBlank()) {
        meta(property = "og:url", content = url)
    }

    if (!image.isNullOrBlank()) {
        meta(property = "og:image", content = image)
    }
}