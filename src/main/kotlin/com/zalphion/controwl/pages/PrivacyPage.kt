package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.components.NavMenuGetStartedButton
import com.zalphion.controwl.lib.RasterFavicon
import com.zalphion.controwl.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun privacyPage(
    appleTouchIcon: RasterFavicon,
    rasterFavicons: Collection<RasterFavicon>
) = HtmlPage(
    path = "/privacy.html",
    subTitle = "Privacy Policy",
    appleTouchIcon = appleTouchIcon,
    rasterFavicons = rasterFavicons,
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