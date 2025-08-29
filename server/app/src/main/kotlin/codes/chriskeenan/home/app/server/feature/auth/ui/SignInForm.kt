package codes.chriskeenan.home.app.server.feature.auth.ui

// Kotlin
import kotlinx.css.Align
import kotlinx.css.BorderStyle
import kotlinx.css.Color
import kotlinx.css.Cursor
import kotlinx.css.Display
import kotlinx.css.FlexDirection
import kotlinx.css.FontWeight
import kotlinx.css.JustifyContent
import kotlinx.css.LinearDimension
import kotlinx.css.Position
import kotlinx.css.TextAlign
import kotlinx.css.boxShadow
import kotlinx.css.pct
import kotlinx.css.px
import kotlinx.css.rem
import kotlinx.css.vh
import kotlinx.css.CssBuilder
import kotlinx.css.alignItems
import kotlinx.css.background
import kotlinx.css.backgroundColor
import kotlinx.css.borderColor
import kotlinx.css.borderRadius
import kotlinx.css.borderStyle
import kotlinx.css.borderWidth
import kotlinx.css.color
import kotlinx.css.cursor
import kotlinx.css.display
import kotlinx.css.flexDirection
import kotlinx.css.flexGrow
import kotlinx.css.fontFamily
import kotlinx.css.fontSize
import kotlinx.css.fontWeight
import kotlinx.css.gap
import kotlinx.css.height
import kotlinx.css.justifyContent
import kotlinx.css.lineHeight
import kotlinx.css.marginBottom
import kotlinx.css.marginLeft
import kotlinx.css.marginRight
import kotlinx.css.marginTop
import kotlinx.css.minHeight
import kotlinx.css.opacity
import kotlinx.css.outline
import kotlinx.css.paddingBottom
import kotlinx.css.paddingLeft
import kotlinx.css.paddingRight
import kotlinx.css.paddingTop
import kotlinx.css.position
import kotlinx.css.properties.BoxShadows
import kotlinx.css.properties.LineHeight
import kotlinx.css.right
import kotlinx.css.textAlign
import kotlinx.css.top
import kotlinx.css.width
import kotlinx.html.ButtonType
import kotlinx.html.FlowContent
import kotlinx.html.InputType
import kotlinx.html.STYLE
import kotlinx.html.a
import kotlinx.html.button
import kotlinx.html.div
import kotlinx.html.form
import kotlinx.html.id
import kotlinx.html.input
import kotlinx.html.label
import kotlinx.html.main
import kotlinx.html.p
import kotlinx.html.unsafe

// ---------- CSS (kotlinx.css) ----------
internal fun STYLE.signInFormStyles() {
    val css = CssBuilder().apply {
        val surface = Color.white
        val onSurface = Color("#111111")
        val onSurfaceVariant = Color("#6b7280")
        val border = Color("#d1d5db")
        val error = Color("#ef4444")

        rule(".signin-container") {
            display = Display.flex
            alignItems = Align.center
            justifyContent = JustifyContent.center
            minHeight = 100.vh
            paddingLeft = 24.px
            paddingRight = 24.px
            paddingTop = 16.px
            paddingBottom = 16.px
            backgroundColor = Color("#0b0b0b08")
            position = Position.relative
        }

        rule(".signin-toggle") {
            position = Position.fixed
            top = 16.px
            right = 16.px
        }

        rule(".signin-card") {
            width = LinearDimension("min(100%, 560px)")
            backgroundColor = surface
            color = onSurface
            borderRadius = 24.px
            // FIXME: boxShadow(Color.black, 0.px, 4.px, 20.px, 0.px, 0.12)
            paddingLeft = 22.px
            paddingRight = 22.px
            paddingTop = 20.px
            paddingBottom = 20.px
        }

        rule(".signin-head") { textAlign = TextAlign.center }

        rule(".signin-title") {
            fontWeight = FontWeight.w600
            fontSize = 1.25.rem
            lineHeight = LineHeight("1.3")
            fontFamily = "system-ui, -apple-system, 'Segoe UI', Roboto, sans-serif"
        }

        rule(".signin-subtitle") {
            marginLeft = 6.px
            color = onSurfaceVariant
            fontWeight = FontWeight.normal
            fontSize = 0.95.rem
            lineHeight = LineHeight("1.45")
            fontFamily = "system-ui, -apple-system, 'Segoe UI', Roboto, sans-serif"
        }

        // Spacers
        rule(".h-20") { height = 20.px }
        rule(".h-12") { height = 12.px }
        rule(".h-4") { height = 4.px }

        // Field
        rule(".field") {
            display = Display.flex
            flexDirection = FlexDirection.column
            gap = 6.px
        }
        rule(".input-wrap") {
            display = Display.flex
            alignItems = Align.center
            gap = 8.px
            borderWidth = 1.px
            borderStyle = BorderStyle.solid
            borderColor = border
            borderRadius = 10.px
            paddingLeft = 10.px
            paddingRight = 10.px
            paddingTop = 12.px
            paddingBottom = 12.px
            backgroundColor = Color.white
        }
        rule(".input-wrap.error") {
            borderWidth = 1.px
            borderStyle = BorderStyle.solid
            borderColor = error
        }
        rule(".input-icon") { opacity = 0.7 }
        rule(".text-input") {
            flexGrow = 1.0
            borderStyle = BorderStyle.none
            outline = kotlinx.css.Outline.none
            backgroundColor = Color.transparent
            fontSize = 1.rem
        }
        rule(".supporting") {
            marginLeft = 4.px
            marginTop = 0.px
            marginRight = 0.px
            marginBottom = 0.px
            fontSize = 0.85.rem
            color = onSurfaceVariant
        }
        rule(".supporting.error") { color = error }

        // Buttons
        rule(".btn") {
            width = 100.pct
            paddingLeft = 12.px
            paddingRight = 12.px
            paddingTop = 14.px
            paddingBottom = 14.px
            borderRadius = 12.px
            fontWeight = FontWeight.w600
            cursor = Cursor.pointer
            borderStyle = BorderStyle.none
        }
        rule(".btn[disabled]") {
            opacity = 0.6
            cursor = Cursor.notAllowed
        }
        rule(".btn-primary") {
            color = Color.white
            background = "linear-gradient(135deg, #6d28d9, #2563eb)"
            boxShadow = BoxShadows().apply {
                // FIXME: boxShadow(Color.black, 0.px, 4.px, 10.px, 0.px, 0.12)
            }
            marginTop = 4.px
        }
        rule(".btn-secondary") {
            backgroundColor = Color.transparent
            borderStyle = BorderStyle.solid
            borderColor = border
            borderWidth = 1.px
            color = onSurface
        }

        rule(".helper") {
            marginLeft = 6.px
            fontSize = 0.85.rem
            color = onSurfaceVariant
        }
    }
    unsafe { +css.toString() }
}

// ---------- HTML (kotlinx.html) ----------
internal fun FlowContent.signInFormHtml(
    identifierValue: String,
    onUsePasskeyAction: String,
    onSendCodeAction: String,
    isPasskeyAvailable: Boolean = true,
    isLoadingPasskey: Boolean = false,
    isLoadingSendCode: Boolean = false,
    isSendCodeEnabled: Boolean = true,
    title: String,
    subtitle: String? = null,
    toggleLinkLabel: String? = null,
    toggleHref: String? = null,
    supportingText: String? = null,
    isError: Boolean = false,
    identifierName: String = "identifier",
) {
    main(classes = "signin-container") {
        if (!toggleLinkLabel.isNullOrBlank() && !toggleHref.isNullOrBlank()) {
            div("signin-toggle") { a(href = toggleHref) { +toggleLinkLabel } }
        }

        div("signin-card") {
            attributes["role"] = "region"
            attributes["aria-label"] = title

            div("signin-head") {
                p("signin-title") { +title }
                if (!subtitle.isNullOrBlank()) p("signin-subtitle") { +subtitle }
            }

            div("h-20") {}

            form {
                // Identifier field
                div("field") {
                    label {
                        htmlFor = identifierName
                        +"Email or username"
                    }
                    div("input-wrap" + if (isError) " error" else "") {
                        // Simple icon
                        p("input-icon") {
                            attributes["aria-hidden"] = "true"
                            +"✉️"
                        }
                        input(classes = "text-input") {
                            type = InputType.text
                            id = identifierName
                            name = identifierName
                            value = identifierValue
                            placeholder = "Enter email or username"
                            attributes["inputmode"] = "email"
                            attributes["autocomplete"] = "username email"
                            attributes["aria-invalid"] = if (isError) "true" else "false"
                            if (isLoadingPasskey || isLoadingSendCode) disabled = true
                        }
                    }
                    if (!supportingText.isNullOrBlank()) {
                        p("supporting" + if (isError) " error" else "") { +supportingText }
                    }
                }

                div("h-20") {}

                // Primary: Use passkey
                button(classes = "btn btn-primary") {
                    type = ButtonType.submit
                    attributes["formaction"] = onUsePasskeyAction
                    if (!isPasskeyAvailable || isLoadingPasskey || isLoadingSendCode) disabled = true
                    attributes["aria-busy"] = isLoadingPasskey.toString()
                    +if (isLoadingPasskey) "Using passkey…" else "Use passkey"
                }

                div("h-12") {}

                // Secondary: Send one-time code
                button(classes = "btn btn-secondary") {
                    type = ButtonType.submit
                    attributes["formaction"] = onSendCodeAction
                    if (!isSendCodeEnabled || isLoadingSendCode || isLoadingPasskey) disabled = true
                    attributes["aria-busy"] = isLoadingSendCode.toString()
                    +if (isLoadingSendCode) "Sending code…" else "Send code"
                }

                div("h-4") {}
                p("helper") { +"" }
            }
        }
    }
}