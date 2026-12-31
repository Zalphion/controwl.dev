package com.zalphion.controwl.sections

import com.zalphion.controwl.pages.PageContext
import com.zalphion.controwl.serverIssueUri
import com.zalphion.controwl.templates.buildButton
import com.zalphion.controwl.templates.listBuilder
import com.zalphion.controwl.templates.tabPane
import kotlinx.html.*

fun FlowContent.regulatorySection(context: PageContext) = div("row g-4") {
    tabPane {
        tab(
            id = "noslop",
            title = "AI Policy",
            iconClass = "bi bi-cpu",
            badge = {
                a(href = "https://brainmade.org") {
                    target = "_blank"
                    img(src = context.logoBrainMade.uri.toString()) {
                        width = context.logoBrainMade.forHeight(32).toString()
                        height = "32"
                        alt = "BrainMade"
                    }
                }
            }
        ) {
            p {
                +"""Zalphion was founded partly in response to the decline of the Software Engineering Profession.
We don't tolerate any vibe coding or Agentic Systems.  Instead, we make limited use of AI to amplify our understanding rather than attempt to supplant it."""
            }

            strong { +"We'll ask:" }
            listBuilder("bi bi-check2 text-success") {
                item("Do you see any race conditions in this caching filter?")
                item("I'm having trouble getting these elements to vertically align.  What am I doing wrong?")
                item("KSUIDs are starting to lead to case-sensitivity issues.  Is there an alternative format that retains time ordering?")
            }

            strong("mt-4") { +"But Not:" }
            listBuilder("bi bi-x text-danger") {
                item("You are a Staff Engineer at a Fortune 500 Company.  Add an SDK endpoint to return pre-processed flag specifications")
                item("Build a page to configure the targeting rules for a flag.  Make no mistakes.")
                item("Write the unit tests and fix any bugs that appear.  Catch all corner-cases.")
            }
        }
        tab(
            id = "terms",
            title = "Terms of Service",
            iconClass = "bi bi-file-earmark-text",
            badge = {
                buildButton(
                    text = "Read Full Document",
                    secondary = true,
                    uri = "/terms.html"
                )
            }
        ) {
            listBuilder {
                with {
                    li { // wrap by element if necessary, not within the element
                        i("bi bi-check2")
                        div("d-flex flex-wrap") {
                            span("me-1") { // text needs a span or else it's an anonymous flex item
                                +"Currently provided \"as-is\".  Vote for and comment on the "
                            }
                            a(href = serverIssueUri(16), classes = "text-nowrap") {
                                target = "_blank"
                                span("bi bi-github me-1")
                                +"SLA Feature Request"
                            }
                        }
                    }
                }
                item("You retain full ownership of the data you submit")
                item("Paid Self-Hosted entitlements require online activation and renewal")
                item("Each SDK takes great care to insulate your application from faults")
                item("Cancel at any time")
            }
        }
        tab(
            id = "privacy",
            title = "Privacy Policy",
            iconClass = "bi bi-file-lock",
            badge = {
                buildButton(
                    text = "Read Full Document",
                    secondary = true,
                    uri = "/privacy.html"
                )
            }
        ) {
            listBuilder {
                item("We do not sell your data")
                item("We use only essential cookies")
                item("Our servers and data are located in Canada, but we operate a worldwide CDN")
                item("Data is encrypted at rest and in transit over the public internet")
                item("We use Paddle as our Billing Service, and share only the data necessary to operate it")
                item("Deleted resources have their data removed from active systems immediately")
                item("Self-Hosted Deployments share only the data necessary for entitlement sync")
            }
        }
    }
}