package com.zalphion.control.sections

import com.zalphion.control.APP_URI
import com.zalphion.control.MASCOT_URI
import com.zalphion.control.components.bsSelect
import com.zalphion.control.lib.alpineClasses
import com.zalphion.control.lib.ariaLabel
import com.zalphion.control.lib.xData
import com.zalphion.control.paddle.PaddleConfig
import com.zalphion.control.lib.xIf
import com.zalphion.control.lib.xModel
import com.zalphion.control.lib.xText
import com.zalphion.control.paddle.CurrencyCode
import com.zalphion.control.paddle.LineItemDto
import com.zalphion.control.paddle.ProductId
import kotlinx.html.*
import org.http4k.format.Moshi

private const val FLAG_HOSTED = "hosted"

fun FlowContent.pricingSection(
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
        hosted: false,
        currencyCode: '$defaultCurrencyCode',
        data: ${Moshi.asFormatString(data)}
    }"""

    div("row gy-4 justify-content-center") {
        div("col-auto price-toggle d-inline-flex align-items-center gap-3") {
            span {
                alpineClasses("active" to "!$FLAG_HOSTED")
                +"Cloud"
            }
            label("switch m-0") {
                input(InputType.checkBox) {
                    ariaLabel = "Edition"
                    xModel = FLAG_HOSTED
                }
                span("slider")
            }
            span {
                alpineClasses("active" to FLAG_HOSTED)
                +"Hosted"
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
                ), selectedExpression = "currencyCode"
            )
        }
    }

    div("row text-center mt-3 mb-3") {
        xIf(FLAG_HOSTED) {
            p { +"Host on your own network. Take full control of access and availability." }
        }.orElse {
            p { +"Let us do the heavy lifting for you. Simple and efficient." }
        }
    }

    xIf(FLAG_HOSTED) {
        div("row g-3 justify-content-center") {
            price(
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
    }.orElse {
        div("row g-3 justify-content-center") {
            price(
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
    }

    div("row mt-3") {
        p {
            +"* Seats, environments, evaluations, and subjects are always unlimited"
        }
    }
}

private fun FlowContent.price(
    name: String,
    description: String,
    productId: ProductId?,
    defaultAmount: String,
    featuresHeading: String,
    features: List<String>,
    recommended: Boolean = false
) = div("col-lg-4 col-md-6 position-relative") {
    if (recommended) {
        img(src = MASCOT_URI, classes = "price-mascot d-none d-md-block") {
            attributes["aria-hidden"] = "true"
            alt = "mascot"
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
                        +"per month"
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