package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.FAVICON_URI
import com.zalphion.controwl.MASCOT_URI
import com.zalphion.controwl.templates.capabilityCard
import kotlinx.html.*

fun FlowContent.compareSection() {
    div("row gy-4") {
        div("col-lg-6") {
            competitorCard(
                header = {
                    img(src = "/static/img/logo-configcat.svg") {
                        height = "32px"
                        alt = "ConfigCat"
                    }
                    h3("visually-hidden") {
                        +"ConfigCat"
                    }
                },
                freePlan = "Generous, but subject to a 2 environment limit",
                pricing = "Mostly flat and very affordable.  Watch out for usage and application limits",
                selfHosted = "Available for the enterprise plan only",
                sdks = "Rich, but many framework-specific duplicates",
            ) {
                +"Highly affordable, with ergonomic targeting rules, and thoughtfully curated capabilities.  Flag and property organization seems uncomfortable and unintuitive."
            }
        }
        div("col-lg-6") {
            competitorCard(
                header = {
                    img(src = "/static/img/logo-launch-darkly.svg") {
                        height = "32px"
                        alt = "LaunchDarkly"
                    }
                    h3("visually-hidden") {
                        +"LaunchDarkly"
                    }
                },
                freePlan = "Hamstrung by the client limit; maximum 5 across all environments and developers",
                pricing = "Cheap to get started, but scales heavily with instances and end-users",
                selfHosted = "Not available.  Proxy Only.",
                sdks = "Extensive Catalog",
            ) {
                +"Supports instantaneous updates, with a feature set unparalleled in scope.  Watch out for the steep price curve."
            }
        }
    }
    div("row gy-4 mt-2") {
        div("col-lg-6") {
            competitorCard(
                header = {
                    img(src = "/static/img/logo-unleash.svg") {
                        height = "32px"
                        alt = "Unleash"
                    }
                    h3("visually-hidden") {
                        +"Unleash"
                    }
                },
                freePlan = "Great, unless you need more than a single application and 2 environments",
                pricing = "Pay per seat.  Can get expensive for wide teams and encourages account sharing",
                selfHosted = "Available at any tier, potentially barring seat minimums",
                sdks = "Most platforms",
            ) {
                +"Great for self-hosting, and the cloud version supports a local proxy to mitigate availability concerns.  Variants feel very tacked on and difficult to use."
            }
        }
        div("col-lg-6 compare-featured") {
            img(src = MASCOT_URI.toString(), classes = "compare-mascot d-none d-md-block") {
                attributes["aria-hidden"] = "true"
                alt = "mascot"
            }
            competitorCard(
                header = {
                    div("d-flex align-items-center gap-2") { // hack to work against the original icon-badge alignment of the theme
                        img(src = FAVICON_URI.toString()) {
                            height = "32px"
                            alt = "Favicon"
                        }
                        h3("mb-0") {
                            +APP_NAME
                        }
                    }
                },
                freePlan = "Limited flags, but no classification limits that might block testing",
                pricing = "Completely flat and affordable pricing",
                selfHosted = "Available at any tier, plus unlimited audit log retention",
                sdks = "Major Server-side platforms",
                action = {
                    a(classes = "btn btn-primary") {
                        target = "_blank"
                        href = APP_URI
                        +"Get Started"
                    }
                }
            ) {
                +"Completely flat pricing and simple to self-host.  Its SDK and enterprise support is limited."
            }
        }
    }
}

private fun FlowContent.competitorCard(
    header: DIV.() -> Unit,
    freePlan: String,
    pricing: String,
    selfHosted: String,
    sdks: String,
    action: (DIV.() -> Unit)? = null,
    critique: P.() -> Unit
) = capabilityCard(
    header = header,
    content = {
        p(block = critique)

        ul("list-group list-group-flush") {
            li("list-group-item") {
                div("fw-bold") {
                    +"Free Plan"
                }
                +freePlan
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"Pricing"
                }
                +pricing
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"Self-Hosted"
                }
                +selfHosted
            }
            li("list-group-item") {
                div("fw-bold") {
                    +"SDKs"
                }
                +sdks
            }
        }
    },
    action = action
)