package com.zalphion.control.pages

import com.zalphion.control.APP_NAME
import com.zalphion.control.CORPORATION_NAME
import com.zalphion.control.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun privacyPage() = HtmlPage(
    path = "/privacy.html",
    subTitle = "Privacy Policy",
    links = emptyList(),
    description = "Privacy Policy explaining how $CORPORATION_NAME collects, uses, and protects your information when using ${APP_NAME}.",
    structuredData = false
) {
    section("section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/privacy.md")
        }
    }
}