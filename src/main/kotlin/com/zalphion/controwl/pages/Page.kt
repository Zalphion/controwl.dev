package com.zalphion.controwl.pages

import com.zalphion.controwl.ABOUT_PATH
import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.CORPORATION_NAME
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.PRIVACY_PATH
import com.zalphion.controwl.TERMS_PATH
import com.zalphion.controwl.lib.ImageMeta
import com.zalphion.controwl.lib.RasterImageMeta
import com.zalphion.controwl.lib.ariaControls
import com.zalphion.controwl.lib.ariaExpanded
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.property
import com.zalphion.controwl.model.LinkData
import kotlinx.html.*
import kotlinx.html.stream.createHTML
import org.http4k.core.Uri
import org.http4k.core.extend
import org.http4k.format.Moshi
import org.http4k.format.MoshiNode

private const val DOCTYPE = "<!DOCTYPE html>"
private const val ID_NAV_MENU = "nav-menu"
private const val ID_PRIMARY_MENU = "primary-menu"

sealed interface Page {
    val path: String

    fun render(context: PageContext): String
}

class PlainPage(
    override val path: String,
    private val renderPage: () -> String
): Page {
    override fun render(context: PageContext) = renderPage()
}

class HtmlPage(
    override val path: String,
    val links: List<LinkData>,
    val description: String,
    val structuredData: (HtmlPage, PageContext) -> MoshiNode?,
    val subTitle: String? = null,
    val noIndex: Boolean = false,
    val navMenuGetStartedButton: A.() -> Unit,
    val renderBody: FlowContent.(PageContext) -> Unit
): Page {
    val titleText get() = if (subTitle != null) "$APP_NAME - $subTitle" else APP_NAME

    override fun render(context: PageContext) = createHTML().html {
        lang = "en"
        head {
            boilerPlate(this@HtmlPage, context)
            title { +titleText }
        }

        body {
            classes += "d-flex flex-column min-vh-100" // ensure footer is never above the bottom of the viewport

            header("header d-flex align-items-center fixed-top") {
                div("header-container container-fluid container-xl position-relative d-flex align-items-center justify-content-between") {
                    a(classes = "logo d-flex align-items-center me-auto me-xl-0") {
                        href = INDEX_PATH
                        img(src = context.iconControwl.uri.toString()) {
                            width = context.iconControwl.forWidth(36).toString()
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

                    a(block = navMenuGetStartedButton)
                }
            }

            main("flex-grow-1") { // flex-grow is to help keep the footer at the bottom of the viewport
                renderBody(context)
            }

            footer {
                div("row gy-3") { // wrapper required to vertically centre
                    div("col-md-6 order-2 order-md-1") {
                        div("copyright") {
                            img(src = context.iconControwl.uri.toString(), classes = "me-2") {
                                width = "24"
                                height = "24"
                                alt = "" // irrelevant to screen readers
                                ariaHidden = true
                                loading = ImgLoading.lazy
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
                            a(href = ABOUT_PATH) {
                                +"About Us"
                            }
                            a(href = TERMS_PATH) {
                                +"Terms of Service"
                            }
                            a(href = PRIVACY_PATH) {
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

private fun HEAD.boilerPlate(page: HtmlPage, context: PageContext) {
    meta { charset = "utf-8" }
    meta(name = "viewport") {
        content = "width=device-width, initial-scale=1.0"
    }
    if (page.noIndex) {
        meta(name = "robots") {
            content = "noindex, follow"
        }
    }

    imageLink(context.iconControwl, "icon")
    for (favicon in context.rasterFavicons) {
        imageLink(favicon, "icon")
    }
    imageLink(context.appleTouchIcon, "apple-touch-icon")

    if (!page.noIndex) {
        link(rel = "canonical") {
            href = context.siteUri.path(page.path).toString()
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
            content = context.siteUri.path(page.path).toString()
        }
    }
    meta {
        property = "og:image"
        content = context.siteUri.extend(context.logoControwl.uri).toString()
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
        content = context.siteUri.extend(context.logoControwl.uri).toString()
    }

    page.structuredData(page, context)?.also { jsonLd ->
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


private fun HEAD.imageLink(image: ImageMeta, rel: String) {
    link(rel = rel) {
        type = image.contentType.value
        if (image is RasterImageMeta) {
            sizes = "${image.dimensions.width}x${image.dimensions.height}"
        }
        href = image.uri.toString()
    }
}