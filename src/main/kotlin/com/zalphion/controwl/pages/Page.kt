package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.FAVICON_URI
import com.zalphion.controwl.MASCOT_URI
import com.zalphion.controwl.ICON_ZALPHION_URI
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.SEO_DESCRIPTION
import com.zalphion.controwl.lib.ariaControls
import com.zalphion.controwl.lib.ariaExpanded
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.property
import com.zalphion.controwl.model.LinkData
import com.zalphion.controwl.paddle.LineItemDto
import com.zalphion.controwl.paddle.PaddleConfig
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import org.http4k.core.Uri
import org.http4k.core.extend
import org.http4k.format.Moshi
import org.http4k.format.MoshiArray
import org.http4k.format.MoshiInteger
import org.http4k.format.MoshiNode
import org.http4k.format.MoshiObject
import org.http4k.format.MoshiString

private const val DOCTYPE = "<!DOCTYPE html>"
private const val ID_NAV_MENU = "nav-menu"
private const val ID_PRIMARY_MENU = "primary-menu"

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
    val noIndex: Boolean = false,
    val customStructuredData: (HtmlPage.(Uri) -> MoshiNode)? = null,
    val renderBody: FlowContent.() -> Unit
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
                            width = "36"
                            height = "36"
                            alt = "" // irrelevant to screen reader
                        }
                        span("sitename") {
                            +APP_NAME
                        }
                    }

                    if (links.isNotEmpty()) {
                        nav("navmenu") {
                            id = ID_NAV_MENU
                            ariaLabel = "Primary"
                            button(type = ButtonType.button, classes = "mobile-nav-toggle d-xl-none bi bi-list") {
                                ariaLabel = "Toggle navigation"
                                ariaExpanded = false
                                ariaControls = ID_PRIMARY_MENU
                            }
                            ul {
                                id = ID_PRIMARY_MENU
                                for ((label, uri) in links) {
                                    li {
                                        a(href = uri) {
                                            +label
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // TODO make configurable.  Other pages will want to go back home instead
                    a(classes = "btn-getstarted") {
                        href = APP_URI
                        +"Cloud Login"
                    }
                }
            }

            main(block = renderBody)

            footer {
                div("row gy-3") { // wrapper required to vertically centre
                    div("col-md-6 order-2 order-md-1") {
                        div("copyright") {
                            img(src = MASCOT_URI.toString(), classes = "me-2") {
                                width = "24"
                                height = "24"
                                alt = "" // irrelevant to screen readers
                                ariaHidden = true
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
    if (page.noIndex) {
        meta(name = "robots") {
            content = "noindex, follow"
        }
    }
    link(rel = "icon") {
        href = FAVICON_URI.toString()
    }
    if (!page.noIndex) {
        link(rel = "canonical") {
            href = siteUri.path(page.path).toString()
        }
    }

    // SEO meta
    meta(name = "description") {
        content = page.description
    }
    meta {
        property = "og:title"
        content = page.titleText
    }
    meta {
        property = "og:description"
        content = page.description
    }
    if (!page.noIndex) {
        meta {
            property = "og:url"
            content = siteUri.path(page.path).toString()
        }
    }
    meta {
        property = "og:image"
        content = siteUri.extend(FAVICON_URI).toString()
    }
    meta {
        property = "og:type"
        content = "website"
    }
    meta {
        property = "og:site_name"
        content = APP_NAME
    }
    meta(name = "twitter:card") {
        content = "summary"
    }
    meta(name = "twitter:title") {
        content = page.titleText
    }
    meta(name = "twitter:description") {
        content = page.description
    }
    meta(name = "twitter:image") {
        content = siteUri.extend(FAVICON_URI).toString()
    }

    if (page.structuredData) {
        val jsonLd = page.customStructuredData?.invoke(page, siteUri) ?: pageStructuredData(page, siteUri)
        script(type = "application/ld+json") {
            unsafe {
                with(Moshi) {
                    +jsonLd.asCompactJsonString()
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
    "developer tool",
    "branch by abstraction",
    "free feature flag",
    "free tier"
)

private val FEATURE_LIST = listOf(
    "Variant-based feature flags",
    "Algebraic targeting rules",
    "Subject attributes and reusable audiences",
    "Typed remote configuration properties with version history and rollbacks",
    "Cloud and self-hosted Docker deployment",
    "Server-side local evaluation SDKs"
)

private fun organizationNode(siteUri: Uri) = MoshiObject(
    "@type" to MoshiString("Organization"),
    "@id" to MoshiString(siteUri.path("/").fragment("organization").toString()),
    "name" to MoshiString("Zalphion"),
    "legalName" to MoshiString(CORPORATION_NAME),
    "url" to MoshiString(siteUri.path(INDEX_PATH).toString()),
    "sameAs" to MoshiArray(MoshiString("https://github.com/Zalphion")),
    "logo" to MoshiString(siteUri.extend(ICON_ZALPHION_URI).toString()),
    "description" to MoshiString("Zalphion builds software focused on precision and long-term stability. We prioritize architectural integrity and maintainability over short-term trends.")
)

private fun webSiteNode(siteUri: Uri) = MoshiObject(
    "@type" to MoshiString("WebSite"),
    "@id" to MoshiString(siteUri.path("/").fragment("website").toString()),
    "name" to MoshiString(APP_NAME),
    "url" to MoshiString(siteUri.path(INDEX_PATH).toString()),
    "publisher" to MoshiObject(
        "@id" to MoshiString(siteUri.path("/").fragment("organization").toString())
    )
)

fun mainStructuredData(
    siteUri: Uri,
    page: HtmlPage,
    paddleConfig: PaddleConfig,
    prices: Collection<LineItemDto>
): MoshiNode {
    fun eurPrice(productId: String): String {
        val raw = prices.firstOrNull {
            it.price.product_id == productId && it.price.unit_price.currency_code == "EUR"
        }?.formatted_unit_totals?.subtotal.orEmpty()
        return Regex("""\d+(?:\.\d+)?""").find(raw)?.value ?: "0"
    }

    val offers = MoshiArray(
        listOf(
            MoshiObject(
                "@type" to MoshiString("Offer"),
                "name" to MoshiString("Free (Cloud or Self-Hosted)"),
                "price" to MoshiString("0"),
                "priceCurrency" to MoshiString("EUR"),
                "url" to MoshiString(APP_URI)
            ),
            MoshiObject(
                "@type" to MoshiString("Offer"),
                "name" to MoshiString("Cloud Standard"),
                "price" to MoshiString(eurPrice(paddleConfig.cloudStandard.id)),
                "priceCurrency" to MoshiString("EUR"),
                "url" to MoshiString(APP_URI)
            ),
            MoshiObject(
                "@type" to MoshiString("Offer"),
                "name" to MoshiString("Cloud Ultimate"),
                "price" to MoshiString(eurPrice(paddleConfig.cloudUltimate.id)),
                "priceCurrency" to MoshiString("EUR"),
                "url" to MoshiString(APP_URI)
            ),
            MoshiObject(
                "@type" to MoshiString("Offer"),
                "name" to MoshiString("Self-Hosted Standard"),
                "price" to MoshiString(eurPrice(paddleConfig.hostedStandard.id)),
                "priceCurrency" to MoshiString("EUR"),
                "url" to MoshiString(APP_URI)
            ),
            MoshiObject(
                "@type" to MoshiString("Offer"),
                "name" to MoshiString("Self-Hosted Ultimate"),
                "price" to MoshiString(eurPrice(paddleConfig.hostedUltimate.id)),
                "priceCurrency" to MoshiString("EUR"),
                "url" to MoshiString(APP_URI)
            )
        )
    )

    val pageUrl = siteUri.path(page.path).toString()

    return MoshiObject(
        "@context" to MoshiString("https://schema.org"),
        "@graph" to MoshiArray(
            organizationNode(siteUri),
            webSiteNode(siteUri),
            MoshiObject(
                "@type" to MoshiString("WebPage"),
                "@id" to MoshiString(siteUri.path(page.path).fragment("webpage").toString()),
                "url" to MoshiString(pageUrl),
                "name" to MoshiString(page.titleText),
                "description" to MoshiString(page.description),
                "isPartOf" to MoshiObject(
                    "@id" to MoshiString(siteUri.path("/").fragment("website").toString())
                ),
                "about" to MoshiObject(
                    "@id" to MoshiString(siteUri.path("/").fragment("webapp").toString())
                )
            ),
            MoshiObject(
                "@type" to MoshiString("WebApplication"),
                "@id" to MoshiString(siteUri.path("/").fragment("webapp").toString()),
                "name" to MoshiString(APP_NAME),
                "url" to MoshiString(pageUrl),
                "description" to MoshiString(SEO_DESCRIPTION),
                "applicationCategory" to MoshiString("DeveloperApplication"),
                "operatingSystem" to MoshiString("All"),
                "browserRequirements" to MoshiString("Requires JavaScript"),
                "featureList" to MoshiArray(FEATURE_LIST.map(::MoshiString)),
                "provider" to MoshiObject(
                    "@id" to MoshiString(siteUri.path("/").fragment("organization").toString())
                ),
                "offers" to offers,
                "keywords" to MoshiString(SEO_KEYWORDS.joinToString(","))
            )
        )
    )
}

private fun pageStructuredData(page: HtmlPage, siteUri: Uri): MoshiNode {
    val pageUrl = siteUri.path(page.path).toString()
    val homeUrl = siteUri.path(INDEX_PATH).toString()

    return MoshiObject(
        "@context" to MoshiString("https://schema.org"),
        "@graph" to MoshiArray(
            organizationNode(siteUri),
            webSiteNode(siteUri),
            MoshiObject(
                "@type" to MoshiString("WebPage"),
                "@id" to MoshiString(siteUri.path(page.path).fragment("webpage").toString()),
                "url" to MoshiString(pageUrl),
                "name" to MoshiString(page.titleText),
                "description" to MoshiString(page.description),
                "isPartOf" to MoshiObject(
                    "@id" to MoshiString(siteUri.path("/").fragment("website").toString())
                ),
                "breadcrumb" to MoshiObject(
                    "@id" to MoshiString(siteUri.path(page.path).fragment("breadcrumb").toString())
                )
            ),
            MoshiObject(
                "@type" to MoshiString("BreadcrumbList"),
                "@id" to MoshiString(siteUri.path(page.path).fragment("breadcrumb").toString()),
                "itemListElement" to MoshiArray(
                    MoshiObject(
                        "@type" to MoshiString("ListItem"),
                        "position" to MoshiInteger(1),
                        "name" to MoshiString("Home"),
                        "item" to MoshiString(homeUrl)
                    ),
                    MoshiObject(
                        "@type" to MoshiString("ListItem"),
                        "position" to MoshiInteger(2),
                        "name" to MoshiString(page.subTitle ?: page.titleText),
                        "item" to MoshiString(pageUrl)
                    )
                )
            )
        )
    )
}