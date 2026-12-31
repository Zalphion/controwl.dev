package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.components.NavMenuGetStartedButton
import com.zalphion.controwl.lib.RasterFavicon
import com.zalphion.controwl.templates.markdownDocument
import kotlinx.html.div
import kotlinx.html.section

fun termsPage(
    appleTouchIcon: RasterFavicon,
    rasterFavicons: Collection<RasterFavicon>
) = HtmlPage(
    subTitle = "Terms of Service",
    appleTouchIcon = appleTouchIcon,
    rasterFavicons = rasterFavicons,
    links = emptyList(),
    path = "/terms.html",
    description = "Terms of Service governing your use of $APP_NAME feature flag management, operated by $CORPORATION_NAME",
    navMenuGetStartedButton = NavMenuGetStartedButton.BackToHome::render,
    structuredData = ::minimalStructuredData
) {
    section("section legal-section") {
        div("container") {
            markdownDocument("com/zalphion/controwl/terms.md")
        }
    }
}