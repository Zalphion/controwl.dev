package com.zalphion.controwl.sections

import com.zalphion.controwl.URI_SERVER_BUGS
import com.zalphion.controwl.URI_SERVER_DISCUSSIONS
import com.zalphion.controwl.URI_SERVER_FEATURE_REQUESTS
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.lib.xData
import com.zalphion.controwl.pages.PageContext
import kotlinx.html.*
import org.http4k.core.Uri

fun FlowContent.contactSection(context: PageContext) = div("row g-4") {
    div("col-lg-4 d-flex flex-column gap-3") {
        h3 { +"Community Links" }
        contactBlock(
            label = "Discussions",
            iconClass = "bi bi-chat",
            uri = URI_SERVER_DISCUSSIONS
        )
        contactBlock(
            label = "Bug Reports",
            iconClass = "bi bi-bug",
            uri = URI_SERVER_BUGS
        )
        contactBlock(
            label = "Feature Requests",
            iconClass = "bi bi-lightbulb",
            uri = URI_SERVER_FEATURE_REQUESTS
        )
    }
    div("col-lg-8") {
        contactForm(context.web3FormsKey)
    }
}

private fun FlowContent.contactBlock(label: String, iconClass: String, uri: Uri) = a(classes = "contact-block") {
    this.uri = uri
    target = "_blank"

    div("contact-block-icon") {
        i(iconClass)
    }
    div("contact-block-body") {
        span(classes = "contact-block-label") {
            +label
        }
    }
}

private fun FlowContent.contactForm(web3FormsKey: String) = div("contact-block") {
    form(method = FormMethod.post, action = "https://api.web3forms.com/submit") {
        xData = """{
            sendDisabled: true,
            init() {
                window.onCaptchaSuccess = () => { this.sendDisabled = false; };
                window.onCaptchaExpired = () => { this.sendDisabled = true; };
            }
        }"""

        input(type = InputType.hidden, name = "access_key") {
            value = web3FormsKey
        }

        div("row gy-3") {
            h3 { +"Send a Message" }

            div("col-sm-6") {
                label("form-label") {
                    htmlFor = "contact-name"
                    +"Name"
                }
                input(type = InputType.text, classes = "form-control") {
                    name = "name"
                    id = "contact-name"
                    placeholder = "Jane Doe"
                    required = true
                    autoComplete = "name"
                }
            }

            div("col-sm-6") {
                label("form-label") {
                    htmlFor = "contact-email"
                    +"Email Address"
                }
                input(type = InputType.email, classes = "form-control") {
                    name = "email"
                    id = "contact-email"
                    placeholder = "jane.doe@example.com"
                    required = true
                    autoComplete = "email"
                }
            }

            div("col-12") {
                label("form-label") {
                    htmlFor = "contact-body"
                    +"Message"
                }
                textArea(classes = "form-control") {
                    name = "message"
                    id = "contact-body"
                    placeholder = "Tell us how we can help..."
                    required = true
                }
            }

            div(classes="h-captcha") {
                attributes["data-captcha"] = "true"
                attributes["data-callback"] = "onCaptchaSuccess"
                attributes["data-expired-callback"] = "onCaptchaExpired"
                attributes["data-error-callback"] = "onCaptchaExpired"
            }

            div("col-12") {
                button(type = ButtonType.submit, classes = "btn btn-send") {
                    attributes[":disabled"] = "sendDisabled"

                    i("bi bi-send me-2")
                    +"Send"
                }
            }
        }
    }
}