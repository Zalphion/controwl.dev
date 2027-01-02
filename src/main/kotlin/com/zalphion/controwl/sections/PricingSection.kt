package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.templates.bsSelect
import com.zalphion.controwl.lib.alpineClasses
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.lib.size
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.lib.xCloak
import com.zalphion.controwl.lib.xData
import com.zalphion.controwl.paddle.PaddleConfig
import com.zalphion.controwl.lib.xModel
import com.zalphion.controwl.lib.xShow
import com.zalphion.controwl.lib.xText
import com.zalphion.controwl.paddle.CurrencyCode
import com.zalphion.controwl.paddle.LineItemDto
import com.zalphion.controwl.paddle.ProductId
import com.zalphion.controwl.pages.PageContext
import kotlinx.html.*
import org.http4k.format.Moshi

private const val FLAG_SELF_HOSTED = "selfHosted"

fun FlowContent.pricingSection(
    context: PageContext,
    config: PaddleConfig,
    items: Collection<LineItemDto>,
    defaultCurrencyCode: CurrencyCode = "EUR"
) = div {
    val data: Map<ProductId, Map<CurrencyCode, String>> = items.groupBy { it.price.product_id }.map { [productId, items] ->
        productId to items.groupBy { it.price.unit_price.currency_code }.map { [currencyCode, items] ->
            currencyCode to items.first().formatted_unit_totals.subtotal
        }.toMap()
    }.toMap()

    xData = """{
        $FLAG_SELF_HOSTED: false,
        currencyCode: '$defaultCurrencyCode',
        data: ${Moshi.asFormatString(data)}
    }"""

    div("row gy-4 justify-content-center") {
        div("col-auto price-toggle d-inline-flex align-items-center gap-3") {
            span {
                alpineClasses("active" to "!$FLAG_SELF_HOSTED")
                +"Cloud"
            }
            label("switch m-0") {
                input(InputType.checkBox) {
                    ariaLabel = "Edition"
                    xModel = FLAG_SELF_HOSTED
                }
                span("slider")
            }
            span {
                alpineClasses("active" to FLAG_SELF_HOSTED)
                +"Self-Hosted"
            }
        }

        div("col-auto") {
            bsSelect(
                listOf(
                    "AUD" to "AUD",
                    "CAD" to "CAD",
                    "EUR" to "EUR",
                    "GBP" to "GBP",
                    "USD" to "USD"
                ),
                selectedExpression = "currencyCode",
                ariaLabel = "Currency"
            )
        }
    }

    div("row text-center mt-3 mb-3") {
        p {
            xShow = FLAG_SELF_HOSTED
            xCloak()
            +"Host on your own network. Take full control of access and availability."
        }
        p {
            xShow = "!$FLAG_SELF_HOSTED"
            +"Let us do the heavy lifting for you. Simple and efficient."
        }
    }

    div("row g-3 justify-content-center") {
        xShow = FLAG_SELF_HOSTED
        xCloak()
        h3("visually-hidden") {
            +"Self-Hosted Pricing"
        }
        price(
            context = context,
            name = "Free",
            description = "Yours to Keep Forever",
            productId = null,
            defaultAmount = "Free",
            featuresHeading = "Includes:",
            features = listOf(
                "4 Feature Flags",
                "2 Properties",
                "Unlimited Environments",
                "Unlimited Audit Log Retention",
                "Unlimited Seats",
                "Community Support"
            )
        )
        price(
            context = context,
            name = "Standard",
            description = "Unlock Unlimited Access",
            productId = config.hostedStandard.id,
            defaultAmount = data.getValue(config.hostedStandard.id).getValue(defaultCurrencyCode),
            recommended = true,
            featuresHeading = "Everything in Free, plus:",
            features = listOf(
                "Unlimited Feature Flags",
                "Unlimited Properties",
                "Standard Support"
            )
        )
        price(
            context = context,
            name = "Ultimate",
            description = "For Larger Teams with More Requirements",
            productId = config.hostedUltimate.id,
            defaultAmount = data.getValue(config.hostedUltimate.id).getValue(defaultCurrencyCode),
            featuresHeading = "Everything in Standard, plus:",
            features = listOf(
                "Priority Support"
            )
        )
    }

    div("row g-3 justify-content-center") {
        xShow = "!$FLAG_SELF_HOSTED"
        h3("visually-hidden") {
            +"Cloud Pricing"
        }
        price(
            context = context,
            name = "Free",
            description = "No Credit Card Required",
            productId = null,
            defaultAmount = "Free",
            featuresHeading = "Includes:",
            features = listOf(
                "4 Feature Flags",
                "2 Properties",
                "Unlimited Environments",
                "7 Day Audit Log Retention",
                "Unlimited Seats",
                "Community Support"
            )
        )
        price(
            context = context,
            name = "Standard",
            description = "Unlock Unlimited Access",
            productId = config.cloudStandard.id,
            defaultAmount = data.getValue(config.cloudStandard.id).getValue(defaultCurrencyCode),
            recommended = true,
            featuresHeading = "Everything in Free, plus:",
            features = listOf(
                "Unlimited Feature Flags",
                "Unlimited Properties",
                "30 Day Audit Log Retention",
                "Standard Support"
            )
        )
        price(
            context = context,
            name = "Ultimate",
            description = "For Larger Teams with More Requirements",
            productId = config.cloudUltimate.id,
            defaultAmount = data.getValue(config.cloudUltimate.id).getValue(defaultCurrencyCode),
            featuresHeading = "Everything in Standard, plus:",
            features = listOf(
                "365 Day Audit Log Retention",
                "Priority Support"
            )
        )
    }

    div("row mt-3") {
        p {
            +"* Seats, environments, evaluations, and subjects are always unlimited"
        }
    }
}

private fun FlowContent.price(
    context: PageContext,
    name: String,
    description: String,
    productId: ProductId?,
    defaultAmount: String,
    featuresHeading: String,
    features: List<String>,
    recommended: Boolean = false
) = div("col-lg-4 col-md-6 position-relative") {
    if (recommended) {
        img("", classes = "price-mascot d-none d-md-block") {
            uri = context.iconControwl.uri
            size = context.iconControwl.forHeight(200)
            ariaHidden = true
            loading = ImgLoading.lazy
        }
    }

    article("price-card h-100") {
        if (recommended) {
            classes += "recommended"
            div("recommended-tag") {
                +"Recommended"
            }
        }

        div("price-header") {
            span("price-label") {
                +name
            }
            div("price") {
                span("amount") {
                    if (productId != null) {
                        xText = "data['$productId']?.[currencyCode] ?? 'Error'"
                    }
                    +defaultAmount
                }
                if (productId != null) {
                    span("billing") {
                        +"per team, per month"
                    }
                }
            }
            p("price-desc") { +description }
        }
        div("price-body") {
            p("features-heading") {
                +featuresHeading
            }
            ul("checklist list-unstyled") {
                for (feature in features) {
                    li {
                        i("bi bi-check2")
                        +feature
                    }
                }
            }
        }
        div("price-footer") {
            a(classes = "btn") {
                classes += if (recommended) "btn-primary" else "btn-secondary"
                href = APP_URI
                +"Get Started"
            }
        }
    }
}