package codes.chriskeenan.home.server.backend.feature.auth.ui

import kotlinx.html.ButtonType
import kotlinx.html.FlowContent
import kotlinx.html.InputType
import kotlinx.html.a
import kotlinx.html.button
import kotlinx.html.div
import kotlinx.html.form
import kotlinx.html.id
import kotlinx.html.input
import kotlinx.html.label
import kotlinx.html.main
import kotlinx.html.p
import kotlinx.html.span

// ... existing code ...
internal fun FlowContent.signInForm(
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
    // Use Bulma layout primitives; keep only minimal extra classes for custom positioning/background
    main(classes = "section signin-container") {
        if (!toggleLinkLabel.isNullOrBlank() && !toggleHref.isNullOrBlank()) {
            div("signin-toggle") { a(href = toggleHref) { +toggleLinkLabel } }
        }

        div("container") {
            div(classes = "card signin-card") {
                attributes["role"] = "region"
                attributes["aria-label"] = title

                div("card-content") {
                    div("has-text-centered signin-head") {
                        p(classes = "title is-5 signin-title") { +title }
                        if (!subtitle.isNullOrBlank()) p(classes = "subtitle is-6 signin-subtitle") { +subtitle }
                    }

                    form {
                        // Identifier field
                        div("field") {
                            label(classes = "label") {
                                htmlFor = identifierName
                                +"Email or username"
                            }
                            div("control has-icons-left") {
                                input(classes = "input" + if (isError) " is-danger" else "") {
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
                                // Simple left icon
                                span("icon is-left") {
                                    attributes["aria-hidden"] = "true"
                                    +"✉️"
                                }
                            }
                            if (!supportingText.isNullOrBlank()) {
                                p("help" + if (isError) " is-danger" else "") { +supportingText }
                            }
                        }

                        // Primary: Use passkey
                        div("field") {
                            div("control") {
                                button(classes = "button is-primary is-fullwidth" + if (isLoadingPasskey) " is-loading" else "") {
                                    type = ButtonType.submit
                                    attributes["formaction"] = onUsePasskeyAction
                                    if (!isPasskeyAvailable || isLoadingPasskey || isLoadingSendCode) disabled = true
                                    attributes["aria-busy"] = isLoadingPasskey.toString()
                                    +if (isLoadingPasskey) "Using passkey…" else "Use passkey"
                                }
                            }
                        }

                        // Secondary: Send one-time code
                        div("field") {
                            div("control") {
                                button(classes = "button is-light is-fullwidth" + if (isLoadingSendCode) " is-loading" else "") {
                                    type = ButtonType.submit
                                    attributes["formaction"] = onSendCodeAction
                                    if (!isSendCodeEnabled || isLoadingSendCode || isLoadingPasskey) disabled = true
                                    attributes["aria-busy"] = isLoadingSendCode.toString()
                                    +if (isLoadingSendCode) "Sending code…" else "Send code"
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
