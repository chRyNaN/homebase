package codes.chriskeenan.home.server.backend.core.ui.component

import codes.chriskeenan.home.server.backend.core.domain.FooterData
import codes.chriskeenan.home.server.backend.core.route.canonicalUrl
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.ApplicationCall
import io.ktor.server.html.respondHtml
import kotlinx.html.BODY
import kotlinx.html.HEAD
import kotlinx.html.base
import kotlinx.html.body
import kotlinx.html.classes
import kotlinx.html.div
import kotlinx.html.head
import kotlinx.html.id
import kotlinx.html.lang
import kotlinx.html.link
import kotlinx.html.main
import kotlinx.html.meta
import kotlinx.html.progress
import kotlinx.html.script
import kotlinx.html.section
import kotlinx.html.styleLink
import kotlinx.html.title

internal suspend fun ApplicationCall.respondHtml(
    title: String,
    status: HttpStatusCode = HttpStatusCode.OK,
    copyright: String? = null,
    footer: FooterData? = null,
    siteName: String = title,
    description: String? = null,
    keywords: List<String> = emptyList(),
    cardImage: String? = null,
    headerVisible: Boolean = false,
    footerVisible: Boolean = false,
    leadingHead: (HEAD.() -> Unit)? = null,
    trailingHead: (HEAD.() -> Unit)? = null,
    leadingBody: (BODY.() -> Unit)? = null,
    trailingBody: (BODY.() -> Unit)? = null,
    mainBodyContent: BODY.() -> Unit
) {
    val canonicalUrl = this.canonicalUrl()

    this.respondHtml(
        status = status
    ) {
        lang = "en"

        head {
            leadingHead?.invoke(this)

            base {
                href = "/"
            }

            meta(charset = "utf-8")
            meta(name = "viewport", content = "width=device-width, initial-scale=1.0")

            link(rel = "canonical", href = canonicalUrl)

            title {
                +title
            }

            meta(name = "description", content = description)

            if (keywords.isNotEmpty()) {
                meta(name = "keywords", content = keywords.joinToString(separator = ", "))
            }

            openGraphTags(
                title = title,
                siteName = siteName,
                description = description,
                url = canonicalUrl,
                image = cardImage
            )

            twitterCard(
                title = title,
                description = description,
                image = cardImage,
                url = canonicalUrl
            )

            // Favicons and PWA manifest (served from /assets)
            link(rel = "icon", href = "/assets/image/favicon.ico") { sizes = "any" }
            link(rel = "apple-touch-icon", href = "/assets/image/apple-touch-icon.png")
            link(rel = "manifest", href = "/assets/manifest.webmanifest")

            styleLink(href = "/assets/styles.css", rel = "stylesheet")
            styleLink(href = "/assets/bulma.min.css", rel = "stylesheet")

            trailingHead?.invoke(this)
        }

        body {
            leadingBody?.invoke(this)

            if (headerVisible) {
                // TODO: App Header
            }

            mainBodyContent.invoke(this)

            if (footerVisible) {
                // TODO: App Footer
            }

            trailingBody?.invoke(this)
        }
    }
}

internal suspend fun ApplicationCall.respondFrontendAppHtmlPage(
    title: String = "Home Base",
    status: HttpStatusCode = HttpStatusCode.OK,
    copyright: String? = null,
    footer: FooterData? = null,
    siteName: String = title,
    description: String? = null,
    keywords: List<String> = emptyList(),
    cardImage: String? = null,
    headerVisible: Boolean = false,
    footerVisible: Boolean = false,
    leadingHead: (HEAD.() -> Unit)? = null,
    trailingHead: (HEAD.() -> Unit)? = null,
    leadingBody: (BODY.() -> Unit)? = null,
    trailingBody: (BODY.() -> Unit)? = null,
) {
    this.respondHtml(
        title = title,
        status = status,
        copyright = copyright,
        footer = footer,
        siteName = siteName,
        description = description,
        keywords = keywords,
        cardImage = cardImage,
        headerVisible = headerVisible,
        footerVisible = footerVisible,
        leadingHead = leadingHead,
        trailingHead = {
            trailingHead?.invoke(this)

            script {
                type = "text/javascript"
                async = true
                src = "frontend.js"
            }
        },
        leadingBody = leadingBody,
        trailingBody = trailingBody,
        mainBodyContent = {
            main {
                section {
                    id = "loading-container"
                    classes = setOf(
                        "section",
                        "is-flex",
                        "is-align-items-center",
                        "is-justify-content-center",
                        "is-fullheight"
                    )

                    div {
                        classes = setOf("has-text-centered")

                        progress {
                            id = "loading-indicator"
                            classes = setOf(
                                "progress",
                                "is-small",
                                "is-primary"
                            )
                            max = "100"
                        }
                    }
                }

                div {
                    id = "application-root"
                }
            }
        }
    )
}