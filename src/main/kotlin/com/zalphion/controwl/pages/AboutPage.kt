package com.zalphion.controwl.pages

import com.zalphion.controwl.ABOUT_PATH
import com.zalphion.controwl.model.LinkData
import com.zalphion.controwl.model.SectionId
import com.zalphion.controwl.templates.NavMenuGetStartedButton
import com.zalphion.controwl.templates.pageSection

private val SECTION_TEAM = SectionId("team")
private val SECTION_ACKNOWLEDGEMENTS = SectionId("acknowledgements")
private val SECTION_CONTACT = SectionId("contact")

fun aboutPage() = HtmlPage(
    subTitle = "About Us",
    path = ABOUT_PATH,
    description = "About Zalphion",
    structuredData = ::minimalStructuredData,
    navMenuGetStartedButton = NavMenuGetStartedButton.BackToHome::render,
    links = listOf(
        LinkData("Team", SECTION_TEAM.toSelector()),
        LinkData("Acknowledgements", SECTION_ACKNOWLEDGEMENTS.toSelector()),
        LinkData("Contact", SECTION_CONTACT.toSelector())
    )
) {
    pageSection(SECTION_TEAM, "Team") {

    }

    pageSection(SECTION_ACKNOWLEDGEMENTS, "Acknowledgements") {

    }

    pageSection(SECTION_CONTACT, "Contact") {

    }
}