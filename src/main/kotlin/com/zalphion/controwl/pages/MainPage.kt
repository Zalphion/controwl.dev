package com.zalphion.controwl.pages

import com.zalphion.controwl.DESCRIPTION
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.SEO_DESCRIPTION
import com.zalphion.controwl.components.NavMenuGetStartedButton
import com.zalphion.controwl.lib.RasterFavicon
import com.zalphion.controwl.model.LinkData
import com.zalphion.controwl.paddle.PaddleConfig
import com.zalphion.controwl.model.SectionId
import com.zalphion.controwl.paddle.LineItemDto
import com.zalphion.controwl.sections.heroSection
import com.zalphion.controwl.sections.compareSection
import com.zalphion.controwl.sections.capabilitiesSection
import com.zalphion.controwl.sections.faqSection
import com.zalphion.controwl.sections.pricingSection
import com.zalphion.controwl.sections.regulatorySection
import com.zalphion.controwl.sections.sdkSection
import com.zalphion.controwl.templates.pageSection
import kotlinx.html.*

private val SECTION_HERO = SectionId("hero")
private val SECTION_CAPABILITIES = SectionId("capabilities")
private val SECTION_PRICING = SectionId("pricing")
private val SECTION_COMPARE = SectionId("compare")
private val SECTION_SDKS = SectionId("sdks")
private val SECTION_FAQ = SectionId("faq")
private val SECTION_REGULATORY = SectionId("regulatory")

fun mainPage(
    appleTouchIcon: RasterFavicon,
    rasterFavicons: Collection<RasterFavicon>,
    paddleConfig: PaddleConfig,
    prices: Collection<LineItemDto>
) = HtmlPage(
    subTitle = DESCRIPTION,
    path = INDEX_PATH,
    description = SEO_DESCRIPTION,
    appleTouchIcon = appleTouchIcon,
    rasterFavicons = rasterFavicons,
    structuredData = { page, siteUri -> mainStructuredData(siteUri, page, paddleConfig, prices) },
    navMenuGetStartedButton = NavMenuGetStartedButton.CloudLogin::render,
    links = listOf(
        LinkData("Home", SECTION_HERO.toSelector()),
        LinkData("Capabilities", SECTION_CAPABILITIES.toSelector()),
        LinkData("Server SDKs", SECTION_SDKS.toSelector()),
        LinkData("Pricing", SECTION_PRICING.toSelector()),
        LinkData("Comparison", SECTION_COMPARE.toSelector()),
        LinkData("FAQ", SECTION_FAQ.toSelector()),
        LinkData("Regulatory", SECTION_REGULATORY.toSelector()),
    )
) {
    section {
        id = SECTION_HERO.value
        heroSection()
    }

    pageSection(SECTION_CAPABILITIES, "Capabilities") {
        capabilitiesSection()
    }

    pageSection(SECTION_SDKS, "Server SDKs") {
        sdkSection()
    }

    pageSection(SECTION_COMPARE, "Comparison") {
        compareSection()
    }

    pageSection(SECTION_PRICING, "Pricing") {
        pricingSection(paddleConfig, prices)
    }

    pageSection(SECTION_FAQ, "FAQ") {
        faqSection()
    }

    pageSection(SECTION_REGULATORY, "Regulatory") {
        regulatorySection()
    }
}