package com.zalphion.controwl.paddle

import org.http4k.format.Moshi

data class PricePreviewData(
    val currency_code: CurrencyCode? = null,
    val items: List<ItemDto>
) {
    companion object {
        val lens = Moshi.autoBody<PricePreviewData>().toLens()
    }

    data class ItemDto(
        val price_id: PriceId,
        val quantity: Int,
    )
}

/*
{
  "items": [
    {
      "quantity": 20,
      "price_id": "pri_01gsz8z1q1n00f12qt82y31smh"
    },
    {
      "quantity": 1,
      "price_id": "pri_01h1vjfevh5etwq3rb416a23h2"
    }
  ],
  "currency_code": "USD",
  "discount_id": "dsc_01gtgztp8fpchantd5g1wrksa3",
  "customer_ip_address": "34.232.58.13"
}
 */