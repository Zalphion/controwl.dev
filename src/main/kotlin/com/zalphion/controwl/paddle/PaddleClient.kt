package com.zalphion.controwl.paddle

import org.http4k.client.URLConnectionHttpClient
import org.http4k.core.HttpHandler
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Uri
import org.http4k.core.then
import org.http4k.core.with
import org.http4k.filter.ClientFilters
import org.http4k.filter.RequestFilters

class PaddleClient(
    baseUri: Uri,
    clientToken: String,
    internet: HttpHandler = URLConnectionHttpClient()
) {
    private val authorized = ClientFilters.SetHostFrom(baseUri)
        .then(RequestFilters.SetHeader("paddle-clienttoken", clientToken))
        .then(internet)

    fun previewPrices(currencyCode: CurrencyCode?, items: Collection<PricePreviewData.ItemDto>): List<LineItemDto> {
        val response = Request(Method.POST, "/pricing-preview")
            .with(PricePreviewData.lens of PricePreviewData(currencyCode, items.toList()))
            .let(authorized)

        if (!response.status.successful) error(response)

        return PricePreviewResponseWrapperDto.lens(response).data.details.line_items
    }
}
