package com.zalphion.controwl.paddle

typealias ProductId = String
typealias CurrencyCode = String
typealias PriceId = String

data class PaddleConfig(
    val cloudStandard: PaddleProduct,
    val cloudUltimate: PaddleProduct,
    val hostedStandard: PaddleProduct,
    val hostedUltimate: PaddleProduct
) {
    fun prices(fn: (PaddleProduct) -> PriceId) = listOf(
        cloudStandard, cloudUltimate,
        hostedStandard, hostedUltimate
    ).map(fn)
}

data class PaddleProduct(
    val id: ProductId,
    val eur: PriceId,
    val usd: PriceId,
    val cad: PriceId,
    val aud: PriceId,
    val gbp: PriceId
)