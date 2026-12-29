package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.alpineClasses
import com.zalphion.controwl.lib.alpineOnClick
import com.zalphion.controwl.lib.xData
import kotlinx.html.DIV
import kotlinx.html.FlowContent
import kotlinx.html.div
import kotlinx.html.h3
import kotlinx.html.i

class FaqBuilder {
    val items = mutableListOf<Pair<String, DIV.() -> Unit>>()

    fun item(label: String, content: DIV.() -> Unit) {
        items += label to content
    }
}

fun FlowContent.faq(builder: FaqBuilder.() -> Unit) = div("faq-list") {
    val builder = FaqBuilder().apply(builder)

    for ((index, value) in builder.items.withIndex()) {
        val [label, content] = value
        div("faq-item") {
            xData = "{ expanded: false }"
            alpineClasses("faq-active" to "expanded")

            div("faq-header") {
                alpineOnClick("expanded = !expanded")
                h3 { +label }
                i("faq-toggle bi bi-plus")
            }
            div("faq-content") {
                div("inner", block = content)
            }
        }
    }
}