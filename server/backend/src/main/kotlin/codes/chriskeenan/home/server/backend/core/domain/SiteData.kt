package codes.chriskeenan.home.server.backend.core.domain

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class SiteData public constructor(
    @SerialName(value = "copyright") public val copyright: String? = null,
    @SerialName(value = "footer") public val footer: FooterData? = null
) {

    public companion object
}

@Serializable
public data class FooterData public constructor(
    @SerialName(value = "groups") public val groups: List<LinkGroup> = emptyList(),
    @SerialName(value = "icons_links") public val icons: List<Link> = emptyList()
)

@Serializable
public data class LinkGroup public constructor(
    @SerialName(value = "title") public val title: String,
    @SerialName(value = "sections") public val sections: List<LinkSection> = emptyList()
)

@Serializable
public data class LinkSection public constructor(
    @SerialName(value = "title") public val title: String? = null,
    @SerialName(value = "links") public val links: List<Link> = emptyList()
)

@Serializable
public data class Link public constructor(
    @SerialName(value = "content") public val content: String,
    @SerialName(value = "uri") public val uri: String,
    @SerialName(value = "title") public val title: String? = null,
    @SerialName(value = "icon") public val icon: String? = null
)

public operator fun SiteData.Companion.invoke(
    copyright: String? = null,
    builder: SiteDataBuilder.() -> Unit
): SiteData {
    val siteDataBuilder = SiteDataBuilder(
        copyright = copyright
    )

    builder.invoke(siteDataBuilder)

    return siteDataBuilder.build()
}

public class SiteDataBuilder internal constructor(
    private val copyright: String?
) {

    private var footer: FooterData? = null

    public fun footer(
        builder: FooterBuilder.() -> Unit
    ) {
        val footerBuilder = FooterBuilder()

        builder.invoke(footerBuilder)

        footer = footerBuilder.build()
    }

    internal fun build(): SiteData =
        SiteData(
            copyright = copyright,
            footer = footer
        )
}

public class FooterBuilder internal constructor() {

    private val groups = mutableListOf<LinkGroup>()
    private val links = mutableListOf<Link>()

    public fun iconLink(
        content: String,
        uri: String,
        title: String? = null,
        icon: String? = null
    ) {
        links.add(
            Link(
                content = content,
                uri = uri,
                title = title,
                icon = icon
            )
        )
    }

    public fun linkGroup(
        title: String,
        builder: LinkGroupBuilder.() -> Unit
    ) {
        val groupBuilder = LinkGroupBuilder(title = title)

        builder.invoke(groupBuilder)

        groups.add(groupBuilder.build())
    }

    internal fun build(): FooterData =
        FooterData(
            groups = groups.toList(),
            icons = links
        )
}

public class LinkGroupBuilder internal constructor(
    private val title: String
) {

    private val sections = mutableListOf<LinkSection>()

    public fun section(
        title: String? = null,
        builder: LinkSectionBuilder.() -> Unit
    ) {
        val sectionBuilder = LinkSectionBuilder(title = title)

        builder.invoke(sectionBuilder)

        sections.add(sectionBuilder.build())
    }

    internal fun build(): LinkGroup =
        LinkGroup(
            title = title,
            sections = sections.toList()
        )
}

public class LinkSectionBuilder internal constructor(
    private val title: String?
) {

    private val links = mutableListOf<Link>()

    public fun link(
        content: String,
        uri: String,
        title: String? = null,
        icon: String? = null
    ) {
        links.add(
            Link(
                content = content,
                uri = uri,
                title = title,
                icon = icon
            )
        )
    }

    internal fun build(): LinkSection =
        LinkSection(
            title = title,
            links = links.toList()
        )
}