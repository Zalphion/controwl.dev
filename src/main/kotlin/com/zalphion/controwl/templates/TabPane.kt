package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.HtmlAriaRole
import com.zalphion.controwl.lib.alpineClasses
import com.zalphion.controwl.lib.alpineOnClick
import com.zalphion.controwl.lib.ariaControls
import com.zalphion.controwl.lib.ariaLabelledBy
import com.zalphion.controwl.lib.ariaRole
import com.zalphion.controwl.lib.xCloak
import com.zalphion.controwl.lib.xData
import kotlinx.html.DIV
import kotlinx.html.FlowContent
import kotlinx.html.HtmlTagMarker
import kotlinx.html.SPAN
import kotlinx.html.classes
import kotlinx.html.div
import kotlinx.html.id
import kotlinx.html.li
import kotlinx.html.ul
import kotlin.math.absoluteValue
import kotlin.random.Random

@HtmlTagMarker
class TabPaneBuilder {
    val tabs = mutableListOf<TabData>()

    fun tab(
        title: String,
        iconClass: String,
        subtitle: String? = null,
        badge: (SPAN.() -> Unit)? = null,
        content: DIV.() -> Unit
    ) {
        tabs += TabData(
            title = title,
            subtitle = subtitle,
            iconClass = iconClass,
            badge = badge,
            content = content
        )
    }
}

class TabData(
    val title: String,
    val subtitle: String?,
    val iconClass: String,
    val badge: (SPAN.() -> Unit)?,
    val content: DIV.() -> Unit
)

fun FlowContent.tabPane(vararg classes: String, block: TabPaneBuilder.() -> Unit) = div("row g-4") {
    val builder = TabPaneBuilder().apply(block)
    val tabs = builder.tabs.withIndex()
    val tabIdPrefix = "tab-${Random.nextInt().absoluteValue}"

    val defaultTabId = "$tabIdPrefix-${tabs.first().index}"

    xData = "{ selected: '$defaultTabId' }"

    this.classes += classes
    div("col-lg-3") {
        div("sidebar-nav") {
            ul("nav nav-pills flex-column") {
                ariaRole = HtmlAriaRole.TabList

                for ((index, value) in tabs) {
                    val tabId = "$tabIdPrefix-$index"
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        alpineClasses("active" to "selected === '$tabId'")
                        navLink(
                            title = value.title,
                            subtitle = value.subtitle,
                            iconClass = value.iconClass,
                            selectedExpression = "selected === '$tabId'"
                        ) {
                            id = tabId
                            ariaRole = HtmlAriaRole.Tab
                            attributes[":aria-selected"] = "(selected === '$tabId').toString()"
                            ariaControls = "panel-$tabId"
                            alpineOnClick("selected = '$tabId'")
                        }
                    }
                }
            }
        }
    }

    div("col-lg-9") {
        div("tab-content") {
            for ((index, value) in tabs) {
                val tabId = "$tabIdPrefix-$index"
                panelCard(value.title) {
                    card {
                        id = "panel-$tabId"
                        ariaRole = HtmlAriaRole.TabPanel
                        ariaLabelledBy = "tab-$tabId"
                    }
                    showExpression("selected === '$tabId'")
                    if (tabId != defaultTabId) {
                        card { xCloak() } // prevent visual jump on page load for non-default panel
                    }
                    if (value.badge != null) {
                        badge(value.badge)
                    }
                    body {
                        value.content(this)
                    }
                }
            }
        }
    }
}