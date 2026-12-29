package com.zalphion.control.pages

import com.zalphion.control.APP_NAME
import com.zalphion.control.CORPORATION_NAME
import com.zalphion.control.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun termsPage() = HtmlPage(
    subTitle = "Terms of Service",
    links = emptyList(),
    path = "/terms.html",
    description = "Terms of Service governing your use of $APP_NAME feature flag management, operated by $CORPORATION_NAME",
    structuredData = false
) {
    section("section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/terms.md")
        }
    }
}