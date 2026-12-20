package com.zalphion.control.sections

import com.zalphion.control.lib.HtmlAriaRole
import com.zalphion.control.lib.alpineOnClick
import com.zalphion.control.lib.ariaRole
import com.zalphion.control.lib.xData
import com.zalphion.control.templates.buildButton
import com.zalphion.control.templates.panelCard
import com.zalphion.control.templates.listBuilder
import com.zalphion.control.templates.navLink
import kotlinx.html.*

fun FlowContent.regulatorySection() = div("row g-4") {
    xData = "{ selected: 'noslop' }"

    div("col-lg-3") {
        div("sidebar-nav") {
            ul("nav nav-pills flex-column") {
                ariaRole = HtmlAriaRole.TabList

                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "AI Policy",
                        iconClass = "bi bi-emoji-dizzy"
                    ) {
                        alpineOnClick("selected = 'noslop'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Terms of Service",
                        iconClass = "bi bi-file-earmark-text"
                    ) {
                        alpineOnClick("selected = 'terms'")
                    }
                }
                li("nav-item") {
                    ariaRole = HtmlAriaRole.Presentation
                    navLink(
                        title = "Privacy Policy",
                        iconClass = "bi bi-file-lock"
                    ) {
                        alpineOnClick("selected = 'privacy'")
                    }
                }
            }
        }
    }

    div("col-lg-9") {
        div("tab-content") {
            style = "display: grid;"
            panelCard("AI Policy") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'noslop' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    a(href = "https://brainmade.org", classes = "btn-secondary") {
                        target = "_blank"
                        img {
                            src = "/static/img/logo-brainmade.svg"
                            height = "32"
                        }
                    }
                }
                body {
                    p {
                        +"""Zalphion was founded partly in response to the industry-wide collapse of the Software Engineering Profession.
We believe the rush to replace skilled professionals will eventually doom products to collapse under their own technical debt; with
no senior engineers left to fix them, and no junior engineers ready to replace those who were discarded.
At Zalphion, we don't tolerate any vibe coding nor Agenetic Systems.
Instead, we make limited use of LLM chats to amplify our understanding rather than replace it."""
                    }

                    strong { +"For Example:" }
                    listBuilder("bi bi-check2 text-success") {
                        item("Do you see any race conditions in this caching filter?")
                        item("I'm having trouble getting these elements to vertically align.  What am I doing wrong?")
                        item("KSUIDs are starting to lead to case-sensitivity issues.  Is there an alterative format that retains time ordering")
                    }

                    strong("mt-4") { +"But Not:" }
                    listBuilder("bi bi-x text-danger") {
                        item("You are a Staff Engineer at a Fortune 500 Company.  Build an SDK endpoint to return pre-processed flag specifications")
                        item("Build a page to configure the targeting rules for a flag.  Make no mistakes.")
                        item("Write the unit tests and fix any bugs that appear.  Catch all corner-cases.")
                    }
                }
            }
            panelCard("Terms of Service") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'terms' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    buildButton(
                        text = "Read Full Document",
                        secondary = true,
                        uri = "/terms.html"
                    )
                }
                body {
                    listBuilder {
                        with {
                            li { // wrap by element if necessary, not within the element
                                i("bi bi-check2")
                                div("d-flex flex-wrap") {
                                    span("me-1") { // text needs a span or else it's an anonymous flex item
                                        +"Currently provided \"as-is\".  Vote for and comment on the "
                                    }
                                    a(
                                        href = "https://github.com/Zalphion/Controwl-Server/issues/16",
                                        classes = "text-nowrap"
                                    ) {
                                        target = "_blank"
                                        i("bi bi-github me-1")
                                        +"SLA Feature Request"
                                    }
                                }
                            }
                        }
                        item("Each SDK takes great care to insolate your application from faults")
                        item("You retain full ownership of the data you submit")
                        item("Cancel at any time for a pro-rated refund")
                        item("Paid Entitlements on the Self-Hosted Edition require activation with a cloud team.")
                    }
                }
            }
            panelCard("Privacy Policy") {
                card {
                    style = "grid-area: 1 / 1;"
                    attributes["x-bind:class"] = "selected === 'privacy' ? 'visible z-1' : 'invisible pe-none z-0'"
                }
                badge {
                    buildButton(
                        text = "Read Full Document",
                        secondary = true,
                        uri = "/privacy.html"
                    )
                }
                body {
                    listBuilder {
                        item("We do not sell your data")
                        item("We use only essential cookies")
                        item("Our servers and data are located in Canada, but we operate a worldwide CDN")
                        item("Data is encrypted at rest and in transit over the public internet")
                        item("We use Paddle as our Billing Service, and share only the data necessary to operate it")
                        item("Deleted resources have their data removed from active systems immediately")
                        item("Self-Hosted Deployments share only the data necessary for licencing")
                    }
                }
            }
        }
    }
}