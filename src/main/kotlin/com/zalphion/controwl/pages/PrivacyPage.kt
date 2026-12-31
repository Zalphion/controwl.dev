package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.PRIVACY_PATH
import com.zalphion.controwl.templates.NavMenuGetStartedButton
import com.zalphion.controwl.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun privacyPage() = HtmlPage(
    path = PRIVACY_PATH,
    subTitle = "Privacy Policy",
    links = emptyList(),
    description = "Privacy Policy explaining how $CORPORATION_NAME collects, uses, and protects your information when using ${APP_NAME}.",
    navMenuGetStartedButton = NavMenuGetStartedButton.BackToHome::render,
    structuredData = ::minimalStructuredData
) {
    section("section legal-section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/privacy.md")
        }
    }
}