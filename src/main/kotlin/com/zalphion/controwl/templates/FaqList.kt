package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.HtmlAriaRole
import com.zalphion.controwl.lib.alpineClasses
import com.zalphion.controwl.lib.alpineOnClick
import com.zalphion.controwl.lib.ariaControls
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.ariaLabelledBy
import com.zalphion.controwl.lib.ariaRole
import com.zalphion.controwl.lib.xData
import kotlinx.html.ButtonType
import kotlinx.html.DIV
import kotlinx.html.FlowContent
import kotlinx.html.button
import kotlinx.html.div
import kotlinx.html.h3
import kotlinx.html.i
import kotlinx.html.id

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
        val panelId = "faq-panel-$index"
        val headerId = "faq-header-$index"
        div("faq-item") {
            xData = "{ expanded: false }"
            alpineClasses("faq-active" to "expanded")

            button(type = ButtonType.button, classes = "faq-header text-start w-100 border-0 bg-transparent") {
                id = headerId
                attributes[":aria-expanded"] = "expanded.toString()"
                ariaControls = panelId
                alpineOnClick("expanded = !expanded")
                h3 { +label }
                i("faq-toggle bi bi-plus") {
                    ariaHidden = true
                }
            }
            div("faq-content") {
                id = panelId
                ariaRole = HtmlAriaRole.Region
                ariaLabelledBy= headerId
                div("inner", block = content)
            }
        }
    }
}