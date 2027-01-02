package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.CORPORATION_NAME_FULL
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.SEO_DESCRIPTION
import com.zalphion.controwl.paddle.LineItemDto
import com.zalphion.controwl.paddle.PaddleConfig
import org.http4k.core.extend
import org.http4k.format.MoshiArray
import org.http4k.format.MoshiInteger
import org.http4k.format.MoshiNode
import org.http4k.format.MoshiObject
import org.http4k.format.MoshiString

fun mainStructuredData(
    context: PageContext,
    page: HtmlPage,
    paddleConfig: PaddleConfig,
    prices: Collection<LineItemDto>
): MoshiNode {
    val siteUri = context.siteUri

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
            organizationNode(context),
            webSiteNode(context),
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

fun minimalStructuredData(page: HtmlPage, context: PageContext): MoshiNode {
    val siteUri = context.siteUri
    val pageUrl = siteUri.path(page.path).toString()
    val homeUrl = siteUri.path(INDEX_PATH).toString()

    return MoshiObject(
        "@context" to MoshiString("https://schema.org"),
        "@graph" to MoshiArray(
            organizationNode(context),
            webSiteNode(context),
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

private fun organizationNode(context: PageContext) = MoshiObject(
    "@type" to MoshiString("Organization"),
    "@id" to MoshiString(context.siteUri.path("/").fragment("organization").toString()),
    "name" to MoshiString("Zalphion"),
    "legalName" to MoshiString(CORPORATION_NAME_FULL),
    "url" to MoshiString(context.siteUri.path(INDEX_PATH).toString()),
    "sameAs" to MoshiArray(MoshiString("https://github.com/Zalphion")),
    "logo" to MoshiString(context.siteUri.extend(context.iconZalphion.uri).toString()),
    "description" to MoshiString("Zalphion builds software focused on precision and long-term stability. We prioritize architectural integrity and maintainability over short-term trends.")
)

private fun webSiteNode(context: PageContext) = MoshiObject(
    "@type" to MoshiString("WebSite"),
    "@id" to MoshiString(context.siteUri.path("/").fragment("website").toString()),
    "name" to MoshiString(APP_NAME),
    "url" to MoshiString(context.siteUri.path(INDEX_PATH).toString()),
    "publisher" to MoshiObject(
        "@id" to MoshiString(context.siteUri.path("/").fragment("organization").toString())
    )
)