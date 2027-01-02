package com.zalphion.controwl.lib

import org.http4k.core.ContentType
import org.http4k.core.Uri
import java.awt.Dimension
import kotlin.math.roundToInt

sealed interface ImageMeta {
    val uri: Uri
    val contentType: ContentType
    val aspectRatio: Float

    fun forWidth(width: Int) = Dimension(width, (width / aspectRatio).roundToInt())
    fun forHeight(height: Int) = Dimension((height * aspectRatio).roundToInt(), height)
}

data class RasterImageMeta(
    override val uri: Uri,
    override val contentType: ContentType,
    val dimensions: Dimension
): ImageMeta {
    override val aspectRatio get() = dimensions.width.toFloat() / dimensions.height
}

data class VectorImageMeta(
    override val uri: Uri,
    override val contentType: ContentType,
    override val aspectRatio: Float
): ImageMeta

enum class RasterFormat(val contentType: ContentType, val extension: String) {
    Png(ContentType.IMAGE_PNG, "png"),
    Ico(ContentType("image/x-icon"), "ico"),
    Webp(ContentType("image/webp"), "webp");
}