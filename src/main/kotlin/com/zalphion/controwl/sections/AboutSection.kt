package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.lib.cssStyle
import com.zalphion.controwl.lib.size
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.pages.PageContext
import com.zalphion.controwl.templates.listBuilder
import com.zalphion.controwl.templates.panelCard
import com.zalphion.controwl.templates.tabPane
import kotlinx.html.*

fun FlowContent.aboutSection(context: PageContext) {
    div("row gy-4") {
        panelCard {
            body {
                div("row gy-4") {
                    div("col-md-auto") {
                        img("Andrew O'Hara", classes = "img-fluid") {
                            uri = context.portraitAndrew.uri
                            size = context.portraitAndrew.forWidth(300)
                            style = cssStyle("border-radius" to "8px", "overflow" to "hidden", "object-fit" to "cover")
                            loading = ImgLoading.lazy
                        }
                    }
                    div("col-md") {
                        h3 { +"Andrew O'Hara - Developer in Chief" }

                        div("d-flex flex-wrap gap-2 mb-2") {
                            span("badge text-bg-secondary") { i("bi bi-mic me-1"); +"Conference Speaker" }
                            span("badge text-bg-secondary") { i("bi bi-youtube me-1"); +"Content Creator" }
                            span("badge text-bg-secondary") { i("bi bi-terminal me-1"); +"Linux & Homelab Enthusiast" }
                            span("badge text-bg-secondary") { i("bi bi-code-slash me-1"); +"Open-Source Developer" }
                        }
                        p {
                            +"$APP_NAME is built by $CORPORATION_NAME, a one-person self-funded organization owned by Andrew O'Hara."
                            +" He's a decade-long industry veteran in Kotlin/JVM backends, AWS infrastructure, and a major contributor to the http4k ecosystem."
                        }

                        div("row gy-4") {
                            div("col-md-6 d-flex justify-content-center") {
                                youtubeVideo("KotlinConf Talk", context.bannerServerlessFunctions, videoId = "L1DvD83sjAw")
                            }
                            div("col-md-6 d-flex justify-content-center") {
                                youtubeVideo("Http4k Tutorial", context.bannerIntroToHttp4k, videoId = "nHVeMEbZYKI", listId = "PLjea9qMgiQ2O1PpPYXK9EfxJeBM2zgBoT")
                            }
                        }
                    }
                }
            }
        }
    }

    tabPane("mt-4") {
        tab("Backend", subtitle = "http4k & SqlDelight", iconClass = "bi bi-hdd-rack", badge = {
            a(href = "https://http4k.org") {
                target = "_blank"
                img("http4k") {
                    uri = context.logoHttp4k.uri
                    size = context.logoHttp4k.forHeight(32)
                    loading = ImgLoading.lazy
                }
            }
        }) {
            p {
                +"Don't let the utilitarian frontend distract you, $CORPORATION_NAME is a backend-first organization."
                +" We spend our talent and effort where it actually matters."
                +" Pretty graphics and pixel-perfect widgets don't evaluate targeting rules."
            }

            p {
                +"Andrew is a major contributor to the http4k project; Kotlin's functional-oriented library for HTTP applications."
                +" Unlike the incumbent JVM frameworks, http4k has no additional runtime or reflective access to slow it down,"
                + " hide errors, or bloat the package."
                +" This makes it an incredible choice for self-hosted and dockerized applications, where efficiency and simplicity matter."
            }

            p {
                +"For persistence, SqlDelight compiles raw SQL directly into executable Kotlin functions."
                +" Unlike conventional ORMs that obscure the true cost of database access, SqlDelight executes only the exact queries we write."
                +" Combined with http4k, the entire control plane runs in a fraction of the memory of a typical JVM service, making it effortless to self-host."
            }
        }
        tab("Frontend", subtitle = "kotlinx.html & Alpine.js", iconClass = "bi bi-filetype-html", badge = {
            a(href = "https://alpinejs.dev") {
                target = "_blank"
                img("Alpine.js") {
                    uri = context.logoAlpine.uri
                    size = context.logoAlpine.forHeight(32)
                    loading = ImgLoading.lazy
                }
            }
        }) {
            p {
                +"$APP_NAME's frontend was built with kotlinx.html, a declarative and typesafe Kotlin DSL for Server-Side Rendering (SSR)."
                +" All interactive elements are powered by the declarative Alpine.js engine, minimizing the amount of weakly typed,"
                +" imperative code that can silently break the workflow."
            }
            p {
                +"SSR gives us a strongly typed interface to the backend, which is an incredible productivity boon,"
                +" but it still requires small amounts of Javascript, whose weak typing is always a liability."
                +" That's why, once we begin developing the mobile interface, we'd like to consider migrating all UI to Dioxus,"
                +" a Rust-based cross-platform application framework."
                +" This allows us to compile directly to WASM, completely bypassing any unsafe representations."
            }
        }
        tab("AI Policy", subtitle = "BrainMade", iconClass = "bi bi-person-heart", badge = {
            a(href = "https://brainmade.org") {
                target = "_blank"
                img("BrainMade") {
                    uri = context.logoBrainMade.uri
                    size = context.logoBrainMade.forHeight(32)
                    loading = ImgLoading.lazy
                }
            }
        }) {
            p {
                +"""Zalphion was founded partly in response to the decline of the Software Engineering Profession.
We feel like an over-reliance on AI is unsustainable.  Instead, we make limited use of it to amplify our understanding rather than attempt to supplant it."""
            }

            strong { +"We'll ask:" }
            listBuilder("bi bi-check2 text-success") {
                item("Do you see any race conditions in this caching filter?")
                item("I'm having trouble getting these elements to vertically align.  What am I doing wrong?")
                item("KSUIDs are starting to cause issues with case-insensitivity.  Is there an alternative format that retains time ordering?")
            }

            div("mt-4") {
                strong { +"But Not:" }
                listBuilder("bi bi-x text-danger") {
                    item("You are a Staff Engineer at a Fortune 500 Company.  Add a new SDK endpoint to download all the feature flags.")
                    item("Build a page to configure the targeting rules for a flag.  Make no mistakes.")
                    item("Write the unit tests and fix any bugs that appear.  Catch all corner-cases.")
                }
            }
        }
    }
}