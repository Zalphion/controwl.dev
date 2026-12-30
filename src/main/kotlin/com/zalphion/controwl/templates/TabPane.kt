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
import kotlinx.html.div
import kotlinx.html.id
import kotlinx.html.li
import kotlinx.html.ul

@HtmlTagMarker
class TabPaneBuilder {
    val tabs = mutableListOf<TabData>()

    fun tab(
        id: String,
        title: String,
        iconClass: String,
        subtitle: String? = null,
        badge: (SPAN.() -> Unit)? = null,
        content: DIV.() -> Unit
    ) {
        tabs += TabData(
            id = id,
            title = title,
            subtitle = subtitle,
            iconClass = iconClass,
            badge = badge,
            content = content
        )
    }
}

class TabData(
    val id: String,
    val title: String,
    val subtitle: String?,
    val iconClass: String,
    val badge: (SPAN.() -> Unit)?,
    val content: DIV.() -> Unit
)

fun FlowContent.tabPane(block: TabPaneBuilder.() -> Unit) = div("row g-4") {
    val builder = TabPaneBuilder().apply(block)
    val defaultTabId = builder.tabs.first().id

    xData = "{ selected: '$defaultTabId' }"

    div("col-lg-3") {
        div("sidebar-nav") {
            ul("nav nav-pills flex-column") {
                ariaRole = HtmlAriaRole.TabList

                for (tab in builder.tabs) {
                    li("nav-item") {
                        ariaRole = HtmlAriaRole.Presentation
                        alpineClasses("active" to "selected === '${tab.id}'")
                        navLink(
                            title = tab.title,
                            subtitle = tab.subtitle,
                            iconClass = tab.iconClass,
                            selectedExpression = "selected === '${tab.id}'"
                        ) {
                            id = "tab-${tab.id}"
                            ariaRole = HtmlAriaRole.Tab
                            attributes[":aria-selected"] = "(selected === '${tab.id}').toString()"
                            ariaControls = "panel-${tab.id}"
                            alpineOnClick("selected = '${tab.id}'")
                        }
                    }
                }
            }
        }
    }

    div("col-lg-9") {
        div("tab-content") {
            for (tab in builder.tabs) {
                panelCard(tab.title) {
                    card {
                        id = "panel-${tab.id}"
                        ariaRole = HtmlAriaRole.TabPanel
                        ariaLabelledBy = "tab-${tab.id}"
                    }
                    showExpression("selected === '${tab.id}'")
                    if (tab.id != defaultTabId) {
                        card { xCloak() } // prevent visual jump on page load for non-default panel
                    }
                    if (tab.badge != null) {
                        badge(tab.badge)
                    }
                    body {
                        tab.content(this)
                    }
                }
            }
        }
    }
}