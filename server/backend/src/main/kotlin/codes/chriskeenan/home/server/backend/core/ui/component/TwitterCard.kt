package codes.chriskeenan.home.server.backend.core.ui.component

import kotlinx.html.HEAD
import kotlinx.html.meta

public fun HEAD.twitterCard(
    title: String,
    description: String? = null,
    url: String? = null,
    image: String? = null,
    card: String = "summary_large_image"
) {
    meta(name = "twitter:card", content = card)

    if (!url.isNullOrBlank()) {
        meta(name = "twitter:site", content = url)
    }

    meta(name = "twitter:title", content = title)

    if (!description.isNullOrBlank()) {
        meta(name = "twitter:description", content = description)
    }

    if (!image.isNullOrBlank()) {
        meta(name = "twitter:image", content = image)
    }
}