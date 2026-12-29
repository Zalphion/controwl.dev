package com.zalphion.control

import com.zalphion.control.model.LinkData
import com.zalphion.control.paddle.PaddleConfig
import com.zalphion.control.model.SectionId
import com.zalphion.control.paddle.LineItemDto
import com.zalphion.control.sections.heroSection
import com.zalphion.control.sections.compareSection
import com.zalphion.control.sections.capabilitiesSection
import com.zalphion.control.sections.faqSection
import com.zalphion.control.sections.pricingSection
import com.zalphion.control.sections.regulatorySection
import com.zalphion.control.sections.sdkSection
import com.zalphion.control.templates.pageSection
import com.zalphion.control.templates.page
import kotlinx.html.*
import kotlinx.html.stream.createHTML

private val SECTION_HERO = SectionId("about")
private val SECTION_CAPABILITIES = SectionId("capabilities")
private val SECTION_PRICING = SectionId("pricing")
private val SECTION_COMPARE = SectionId("compare")
private val SECTION_SDKS = SectionId("sdks")
private val SECTION_FAQ = SectionId("faq")
private val SECTION_REGULATORY = SectionId("regulatory")

fun mainPage(paddleConfig: PaddleConfig, prices: Collection<LineItemDto>) = createHTML().html {
    page(
        subtitle = "Feature Flags for Developers",
        links = listOf(
            LinkData("Home", SECTION_HERO.toSelector()),
            LinkData("Capabilities", SECTION_CAPABILITIES.toSelector()),
            LinkData("SDKs", SECTION_SDKS.toSelector()),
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

        pageSection(SECTION_SDKS, "SDKs", subtitle = "Run them on your server application; evaluate locally.") {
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
}