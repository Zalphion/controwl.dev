package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.FAVICON_URI
import com.zalphion.controwl.MASCOT_URI
import com.zalphion.controwl.ICON_ZALPHION_URI
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.SEO_DESCRIPTION
import com.zalphion.controwl.lib.HtmlAriaRole
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.ariaRole
import com.zalphion.controwl.lib.property
import com.zalphion.controwl.model.LinkData
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import org.http4k.core.Uri
import org.http4k.core.extend
import org.http4k.format.Moshi
import org.http4k.format.MoshiArray
import org.http4k.format.MoshiObject
import org.http4k.format.MoshiString

private const val DOCTYPE = "<!DOCTYPE html>"

sealed interface Page {
    val path: String

    fun render(siteUri: Uri): String
}

class PlainPage(
    override val path: String,
    private val renderPage: () -> String
): Page {
    override fun render(siteUri: Uri) = renderPage()
}

class HtmlPage(
    override val path: String,
    val links: List<LinkData>,
    val description: String,
    val structuredData: Boolean,
    val subTitle: String? = null,
    val renderBody: BODY.() -> Unit
): Page {
    val titleText get() = if (subTitle != null) "$APP_NAME - $subTitle" else APP_NAME

    override fun render(siteUri: Uri) = createHTML().html {
        lang = "en"
        head {
            boilerPlate(this@HtmlPage, siteUri)
            title { +titleText }
        }

        body {
            header("header d-flex align-items-center fixed-top") {
                div("header-container container-fluid container-xl position-relative d-flex align-items-center justify-content-between") {
                    a(classes = "logo d-flex align-items-center me-auto me-xl-0") {
                        href = INDEX_PATH
                        img(src = FAVICON_URI.toString()) {
                            alt = "Favicon"
                        }
                        span("sitename") {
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
                            i("mobile-nav-toggle d-xl-none bi bi-list") {
                                ariaRole = HtmlAriaRole.Button
                                ariaLabel = "Toggle navigation"
                                attributes["tabindex"] = "0"
                            }
                        }
                    }

                    a(classes = "btn-getstarted") {
                        href = APP_URI
                        +"Cloud Login"
                    }
                }
            }

            renderBody()

            footer {
                div("row gy-3") { // wrapper required to vertically centre
                    div("col-md-6 order-2 order-md-1") {
                        div("copyright") {
                            img(src = MASCOT_URI.toString(), classes = "me-2") {
                                height = "24px"
                                alt = APP_NAME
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
    }.let { "$DOCTYPE\n$it" }
}

private fun HEAD.boilerPlate(page: HtmlPage, siteUri: Uri) {
    meta { charset = "utf-8" }
    meta(name = "viewport") {
        content = "width=device-width, initial-scale=1.0"
    }
    link(rel = "icon") {
        href = FAVICON_URI.toString()
    }
    link(rel = "canonical") {
        href = siteUri.path(page.path).toString()
    }

    // SEO meta
    meta(name = "description") {
        content = page.description
    }
    meta(name = "keywords") {
        content = SEO_KEYWORDS.joinToString(",")
    }
    meta {
        property = "og:title"
        content = page.titleText
    }
    meta {
        property = "og:description"
        content = page.description
    }
    meta {
        property = "og:url"
        content = siteUri.path(page.path).toString()
    }
    meta {
        property = "og:image"
        content = siteUri.extend(ICON_ZALPHION_URI).toString()
    }
    meta {
        property = "og:type"
        content = "website"
    }

    if (page.structuredData) {
        script(type = "application/ld+json") {
            unsafe {
                with(Moshi) {
                    structuredData(siteUri).asCompactJsonString()
                }
            }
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

private val SEO_KEYWORDS = listOf(
    "feature flags",
    "feature toggles",
    "feature flag service",
    "remote configuration",
    "self-hosted feature flags",
    "launch darkly alternative",
    "config cat alternative",
    "unleash alternative",
    "developer tool",
    "branch by abstraction",
    "free feature flag",
    "free tier"
)

private fun structuredData(siteUri: Uri) = MoshiObject(
    "@context" to MoshiString("https://schema.org"),
    "@graph" to MoshiArray(
        MoshiObject(
            "@type" to MoshiString("Organization"),
            "@id" to MoshiString(siteUri.path("/").fragment("organization").toString()),
            "name" to MoshiString("Zalphion"),
            "legalName" to MoshiString(CORPORATION_NAME),
            "url" to MoshiString(siteUri.toString()),
            "sameAs" to MoshiArray(MoshiString("https://github.com/Zalphion")),
            "logo" to MoshiString(siteUri.path("/static/img/icon-zalphion.png").toString()),
            "description" to MoshiString("Zalphion builds software focused on precision and long-term stability. We prioritize architectural integrity and maintainability over short-term trends.")
        ),
        MoshiObject(
            "@type" to MoshiString("WebApplication"),
            "@id" to MoshiString(siteUri.path("/").fragment("webapp").toString()),
            "name" to MoshiString(APP_NAME),
            "url" to MoshiString(siteUri.toString()),
            "installUrl" to MoshiString(APP_URI),
            "description" to MoshiString(SEO_DESCRIPTION),
            "applicationCategory" to MoshiString("DeveloperApplication"),
            "operatingSystem" to MoshiString("All"),
            "browserRequirements" to MoshiString("Requires JavaScript"),
            "provider" to MoshiObject(
                "@id" to MoshiString(siteUri.path("/").fragment("organization").toString())
            ),
            "offers" to MoshiObject(
                "@type" to MoshiString("Offer"),
                "price" to MoshiString("0"),
                "priceCurrency" to MoshiString("EUR")
            ),
            "keywords" to MoshiString(SEO_KEYWORDS.joinToString(","))
        )
    )
)