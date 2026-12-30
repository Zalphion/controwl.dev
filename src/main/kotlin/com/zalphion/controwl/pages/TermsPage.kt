package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun termsPage() = HtmlPage(
    subTitle = "Terms of Service",
    links = emptyList(),
    path = "/terms.html",
    description = "Terms of Service governing your use of $APP_NAME feature flag management, operated by $CORPORATION_NAME",
    structuredData = true
) {
    section("section legal-section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/terms.md")
        }
    }
}