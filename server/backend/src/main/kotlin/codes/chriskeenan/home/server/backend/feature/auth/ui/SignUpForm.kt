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

internal fun FlowContent.signUpForm(
    emailValue: String,
    usernameValue: String,
    displayNameValue: String,
    onSignUpAction: String,
    // UI state
    isLoading: Boolean = false,
    isSignUpEnabled: Boolean = true,
    // Text
    title: String = "Create your account",
    subtitle: String? = null,
    toggleLinkLabel: String? = null,
    toggleHref: String? = null,
    // Field names (ids)
    emailName: String = "email",
    usernameName: String = "username",
    displayNameName: String = "displayName",
    // Supporting text and errors
    emailSupporting: String? = null,
    usernameSupporting: String? = null,
    displayNameSupporting: String? = null,
    emailError: Boolean = false,
    usernameError: Boolean = false,
    displayNameError: Boolean = false,
) {
    // Use Bulma layout primitives; keep minimal custom classes for background/positioning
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
                        if (!subtitle.isNullOrBlank()) {
                            p(classes = "subtitle is-6 signin-subtitle") { +subtitle }
                        }
                    }

                    form {
                        // Email
                        div("field") {
                            label(classes = "label") {
                                htmlFor = emailName
                                +"Email"
                            }
                            div("control has-icons-left") {
                                input(classes = "input" + if (emailError) " is-danger" else "") {
                                    type = InputType.email
                                    id = emailName
                                    name = emailName
                                    value = emailValue
                                    placeholder = "you@example.com"
                                    attributes["inputmode"] = "email"
                                    attributes["autocomplete"] = "email"
                                    attributes["aria-invalid"] = if (emailError) "true" else "false"
                                    if (isLoading) disabled = true
                                }
                                span("icon is-left") {
                                    attributes["aria-hidden"] = "true"
                                    +"✉️"
                                }
                            }
                            if (!emailSupporting.isNullOrBlank()) {
                                p("help" + if (emailError) " is-danger" else "") { +emailSupporting }
                            }
                        }

                        // Username
                        div("field") {
                            label(classes = "label") {
                                htmlFor = usernameName
                                +"Username"
                            }
                            div("control has-icons-left") {
                                input(classes = "input" + if (usernameError) " is-danger" else "") {
                                    type = InputType.text
                                    id = usernameName
                                    name = usernameName
                                    value = usernameValue
                                    placeholder = "your_handle"
                                    attributes["inputmode"] = "text"
                                    attributes["autocomplete"] = "username"
                                    attributes["aria-invalid"] = if (usernameError) "true" else "false"
                                    if (isLoading) disabled = true
                                }
                                span("icon is-left") {
                                    attributes["aria-hidden"] = "true"
                                    +"@"
                                }
                            }
                            if (!usernameSupporting.isNullOrBlank()) {
                                p("help" + if (usernameError) " is-danger" else "") { +usernameSupporting }
                            }
                        }

                        // Display name (optional)
                        div("field") {
                            label(classes = "label") {
                                htmlFor = displayNameName
                                +"Display name (optional)"
                            }
                            div("control has-icons-left") {
                                input(classes = "input" + if (displayNameError) " is-danger" else "") {
                                    type = InputType.text
                                    id = displayNameName
                                    name = displayNameName
                                    value = displayNameValue
                                    placeholder = "Jane Doe"
                                    attributes["inputmode"] = "text"
                                    attributes["autocomplete"] = "name"
                                    attributes["aria-invalid"] = if (displayNameError) "true" else "false"
                                    if (isLoading) disabled = true
                                }
                                span("icon is-left") {
                                    attributes["aria-hidden"] = "true"
                                    +"🪪"
                                }
                            }
                            if (!displayNameSupporting.isNullOrBlank()) {
                                p("help" + if (displayNameError) " is-danger" else "") { +displayNameSupporting }
                            }
                        }

                        // Sign up action
                        div("field") {
                            div("control") {
                                button(classes = "button is-primary is-fullwidth" + if (isLoading) " is-loading" else "") {
                                    type = ButtonType.submit
                                    attributes["formaction"] = onSignUpAction
                                    if (!isSignUpEnabled || isLoading) disabled = true
                                    attributes["aria-busy"] = isLoading.toString()
                                    +if (isLoading) "Signing up…" else "Sign up"
                                }
                            }
                        }

                        // Optional helper space to keep layout stable
                        p("help") { +"" }
                    }
                }
            }
        }
    }
}