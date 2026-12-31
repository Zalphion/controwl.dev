package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.LOGO_URI
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.ICON_URI
import com.zalphion.controwl.imageUri
import com.zalphion.controwl.lib.RasterFavicon
import com.zalphion.controwl.lib.IMAGE_SVG
import com.zalphion.controwl.lib.ariaControls
import com.zalphion.controwl.lib.ariaExpanded
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.property
import com.zalphion.controwl.model.LinkData
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import org.http4k.core.ContentType
import org.http4k.core.Uri
import org.http4k.core.extend
import org.http4k.format.Moshi
import org.http4k.format.MoshiNode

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
    val structuredData: (HtmlPage, Uri) -> MoshiNode?,
    val rasterFavicons: Collection<RasterFavicon>,
    val appleTouchIcon: RasterFavicon,
    val subTitle: String? = null,
    val noIndex: Boolean = false,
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
            classes += "d-flex flex-column min-vh-100" // ensure footer is never above the bottom of the viewport

            header("header d-flex align-items-center fixed-top") {
                div("header-container container-fluid container-xl position-relative d-flex align-items-center justify-content-between") {
                    a(classes = "logo d-flex align-items-center me-auto me-xl-0") {
                        href = INDEX_PATH
                        img(src = LOGO_URI.toString()) {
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

            main("flex-grow-1", block = renderBody) // flex-grow is to help keep the footer at the bottom of the viewport

            footer {
                div("row gy-3") { // wrapper required to vertically centre
                    div("col-md-6 order-2 order-md-1") {
                        div("copyright") {
                            img(src = ICON_URI.toString(), classes = "me-2") {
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
    faviconLink(ICON_URI, ContentType.IMAGE_SVG, null)
    for (favicon in page.rasterFavicons) {
        faviconLink(favicon)
    }
    faviconLink(page.appleTouchIcon, rel = "apple-touch-icon")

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
        content = siteUri.extend(ICON_URI).toString()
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
        content = siteUri.extend(ICON_URI).toString()
    }

    page.structuredData(page, siteUri)?.also { jsonLd ->
        script(type = "application/ld+json") {
            unsafe {
                with(Moshi) {
                    +jsonLd.asCompactJsonString()
                }
            }
        }
    }

    link(rel = "stylesheet") {
        href = "/static/fonts/roboto/index.css"
    }
    link(rel = "stylesheet") {
        href = "/static/fonts/rubik/index.css"
    }
    link(rel = "stylesheet") {
        href = "/static/fonts/montseratt/index.css"
    }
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


private fun HEAD.faviconLink(uri: Uri, contentType: ContentType, size: Int?, rel: String? = null) {
    link(rel = rel ?: "icon") {
        type = contentType.value
        if (size != null) {
            sizes = "${size}x${size}"
        }
        href = uri.toString()
    }
}

private fun HEAD.faviconLink(favicon: RasterFavicon, rel: String? = null) {
    faviconLink(imageUri(favicon.fileName), favicon.contentType, favicon.size, rel)
}