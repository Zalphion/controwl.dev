package com.zalphion.controwl.lib

import com.twelvemonkeys.image.ImageUtil
import org.http4k.core.ContentType
import java.awt.AlphaComposite
import java.awt.Color
import java.awt.Dimension
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.IIOImage
import javax.imageio.ImageIO
import javax.imageio.ImageWriteParam

data class RasterFavicon(val fileName: String, val contentType: ContentType, val size: Int?)

val ContentType.Companion.IMAGE_SVG get() = ContentType("image/svg+xml")
val ContentType.Companion.IMAGE_ICO get() = ContentType("image/x-icon")

fun rasterizeSvg(file: File, dimensions: Dimension? = null, backgroundColor: Color? = null): BufferedImage {
    val image = ImageIO.createImageInputStream(file).use { input ->
        val reader = ImageIO.getImageReaders(input).asSequence().first()
        try {
            reader.input = input
            val param = reader.defaultReadParam.apply {
                if (dimensions != null) {
                    setSourceRenderSize(dimensions)
                }
            }
            reader.read(0, param)
        } finally {
            reader.dispose()
        }
    }

    if (backgroundColor != null) {
        val g = image.createGraphics()
        try {
            g.composite = AlphaComposite.DstOver
            g.color = backgroundColor
            g.fillRect(0, 0, image.width, image.height)
        } finally {
            g.dispose()
        }
    }

    return image
}

fun saveIco(image: BufferedImage, target: File) {
    // twelvemonkeys only supports 4 byte ABGR
    val iIOImage = IIOImage(image, null, null).apply {
        renderedImage = ImageUtil.toBuffered(renderedImage, BufferedImage.TYPE_4BYTE_ABGR)
    }

    val writer = ImageIO.getImageWritersByFormatName("ico").asSequence().first()

    // workaround for inverted colours: https://github.com/haraldk/TwelveMonkeys/issues/1114
    val params = writer.defaultWriteParam.apply {
        compressionMode = ImageWriteParam.MODE_EXPLICIT
        compressionType = "BI_PNG"
    }

    try {
        ImageIO.createImageOutputStream(target).use { output ->
            writer.output = output
            writer.write(null, iIOImage, params)
        }
    } finally {
        writer.dispose()
    }
}