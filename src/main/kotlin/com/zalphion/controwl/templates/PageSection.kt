package com.zalphion.controwl.templates

import com.zalphion.controwl.model.SectionId
import kotlinx.html.*

fun FlowContent.pageSection(
    sectionId: SectionId,
    title: String,
    block: DIV.() -> Unit
) = section("section") {
    id = sectionId.value

    div("container section-title") {
        h2 { +title }
    }

    div("container", block = block)
}