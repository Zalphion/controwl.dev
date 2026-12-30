package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.alpineClasses
import com.zalphion.controwl.model.BadgeData
import kotlinx.html.*

fun FlowContent.navLink(
    title: String,
    subtitle: String? = null,
    iconClass: String? = null,
    badge: BadgeData? = null,
    selectedExpression: String? = null,
    attrs: BUTTON.() -> Unit = {}
) = button(type = ButtonType.button, classes = "nav-link text-start") {
    if (selectedExpression != null) {
        alpineClasses("current" to selectedExpression)
    }
    attrs()

    if (iconClass != null) {
        i(classes = iconClass)
    }

    div("link-text") {
        span("link-title") {
            +title
            badge?.render(this)
        }

        if (subtitle != null) {
            span("link-desc") {
                +subtitle
            }
        }
    }
}