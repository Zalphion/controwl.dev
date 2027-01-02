package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME_FULL
import com.zalphion.controwl.TERMS_PATH
import com.zalphion.controwl.templates.NavMenuGetStartedButton
import com.zalphion.controwl.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun termsPage() = HtmlPage(
    subTitle = "Terms of Service",
    links = emptyList(),
    path = TERMS_PATH,
    description = "Terms of Service governing your use of $APP_NAME feature flag management, operated by $CORPORATION_NAME_FULL",
    navMenuGetStartedButton = NavMenuGetStartedButton.BackToHome::render,
    structuredData = ::minimalStructuredData
) {
    section("section legal-section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/terms.md")
        }
    }
}