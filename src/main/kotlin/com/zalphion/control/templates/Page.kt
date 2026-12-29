package com.zalphion.control.templates

import argo.JsonGenerator
import com.zalphion.control.APP_NAME
import com.zalphion.control.APP_URI
import com.zalphion.control.CORPORATION_NAME
import com.zalphion.control.DESCRIPTION
import com.zalphion.control.FAVICON_URI
import com.zalphion.control.KEYWORDS
import com.zalphion.control.MASCOT_URI
import com.zalphion.control.STRUCTURED_DATA
import com.zalphion.control.lib.property
import com.zalphion.control.model.LinkData
import kotlinx.html.*

fun HTML.page(subtitle: String?, links: List<LinkData>, bodyContent: BODY.() -> Unit) {
    val titleText = if (subtitle != null) "$APP_NAME - $subtitle" else APP_NAME
    head {
        boilerPlate(titleText)
        title {
            +titleText
        }
    }

    body {
        header("header d-flex align-items-center fixed-top") {
            div("header-container container-fluid container-xl position-relative d-flex align-items-center justify-content-between") {
                a(classes = "logo d-flex align-items-center me-auto me-xl-0") {
                    href = "index.html"
                    img(src = FAVICON_URI) {
                        alt = "Favicon"
                    }
                    h1("sitename") {
                        +APP_NAME
                    }
                }

                if (links.isNotEmpty()) {
                    nav("navmenu") {
                        ul {
                            for ((label, uri) in links) {
                                li {
                                    a(href = uri) {
                                        +label
                                    }
                                }
                            }
                        }
                        i("mobile-nav-toggle d-xl-none bi bi-list")
                    }
                }

                a(classes = "btn-getstarted") {
                    href = APP_URI
                    +"Cloud Login"
                }
            }
        }

        bodyContent()

        footer {
            div("row gy-3") { // wrapper required to vertically centre
                div("col-md-6 order-2 order-md-1") {
                    div("copyright") {
                        img(src = MASCOT_URI, classes = "me-2") {
                            height = "24px"
                        }
                        strong {
                            +"© ${CORPORATION_NAME.trimEnd('.')}"
                        }
                    }
                }

                div("col-md-6 order-1 order-md-2") {
                    div("links") {
                        a(href = "https://github.com/Zalphion/controwl.dev") {
                            target = "_blank"
                            span("bi bi-github me-2")
                            +"Site Repository"
                        }
                        a(href = "/terms.html") {
                            +"Terms of Service"
                        }
                        a(href = "/privacy.html") {
                            +"Privacy Policy"
                        }
                    }
                }
            }
        }

        boilerPlate()
    }
}

private fun HEAD.boilerPlate(title: String) {
    meta { charset = "utf-8" }
    meta(name = "viewport") {
        content = "width=device-width, initial-scale=1.0"
    }
    link(rel = "icon") {
        href = FAVICON_URI
    }

    // SEO meta
    meta(name = "description") {
        content = DESCRIPTION
    }
    meta(name = "keywords") {
        content = KEYWORDS.joinToString(",")
    }
    meta {
        property = "og:title"
        content = title
    }
    meta {
        property = "og:description"
        content = DESCRIPTION
    }
    meta {
        property = "og:type"
        content = "website"
    }
    script(type = "application/ld+json") {
        unsafe {
            +JsonGenerator().generate(STRUCTURED_DATA)
        }
    }

    // Fonts
    link(rel = "preconnect") {
        href = "https://fonts.googleapis.com"
    }
    link(rel = "preconnect") {
        href = "https://fonts.gstatic.com"
        attributes["crossorigin"] = "anonymous"
    }
    link(rel = "stylesheet") {
        href = "https://fonts.googleapis.com/css2?family=Roboto:ital,wght@0,100;0,300;0,400;0,500;0,700;0,900;1,100;1,300;1,400;1,500;1,700;1,900&family=Montserrat:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&family=Rubik:ital,wght@0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap"
    }

    // CSS
    link(rel = "stylesheet") {
        href = "/static/bootstrap/css/bootstrap.min.css"
    }
    link(rel = "stylesheet") {
        href = "/static/bootstrap-icons/font/bootstrap-icons.css"
    }
    link(rel = "stylesheet") {
        href = "/static/css/main.css"
    }
}

private fun BODY.boilerPlate() {
    script(src="/static/alpinejs/cdn.min.js") {
        defer = true
    }

    script(src="/static/js/main.js") {}
}