package com.zalphion.controwl.lib

import com.twelvemonkeys.image.ImageUtil
import org.http4k.core.ContentType
import org.http4k.core.Uri
import org.http4k.core.extend
import java.awt.AlphaComposite
import java.awt.Color
import java.awt.Dimension
import java.awt.image.BufferedImage
import java.io.File
import javax.imageio.IIOImage
import javax.imageio.ImageIO
import javax.imageio.ImageReader
import javax.imageio.ImageWriteParam
import kotlin.math.roundToInt
import io.github.tobsef.svgo.optimize as optimizeSvg

fun <T: Any> readSvg(file: File, block: (ImageReader) -> T): T {
    ImageIO.createImageInputStream(file).use { input ->
        val reader = ImageIO.getImageReaders(input).asSequence().first()
        try {
            reader.input = input
            return block(reader)
        } finally {
            reader.dispose()
        }
    }
}

fun rasterizeSvg(file: File, height: Int? = null, backgroundColor: Color? = null): BufferedImage {
    val image = readSvg(file) { reader ->
        val param = reader.defaultReadParam.apply {
            if (height != null) {
                val width = (height / reader.getAspectRatio(0)).roundToInt()
                setSourceRenderSize(Dimension(width, height))
            }
        }
        reader.read(0, param)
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

fun File.rasterizeSvg(
    label: String,
    format: RasterFormat,
    targetDir: File,
    baseUri: Uri,
    height: Int,
    backgroundColor: Color? = null
): RasterImageMeta {
    require(extension == "svg")
    require(targetDir.isDirectory)

    val image = rasterizeSvg(this, height, backgroundColor)
    val fileName = "$label.${format.extension}"
    val meta = RasterImageMeta(
        baseUri.extend(Uri.of(fileName)),
        format.contentType,
        Dimension(image.width, image.height)
    )

    when(format) {
        RasterFormat.Ico -> saveIco(image, targetDir.resolve(fileName))
        else -> require(ImageIO.write(image, format.extension, targetDir.resolve(fileName)))
    }

    return meta
}

fun File.optimizeSvg(targetDir: File, baseUri: Uri): VectorImageMeta {
    require(extension == "svg")
    require(targetDir.isDirectory)

    readText()
        .let(::optimizeSvg).data
        .also(targetDir.resolve(name)::writeText)

    return readSvg(this) { reader ->
        VectorImageMeta(
            baseUri.extend(Uri.of(name)),
            ContentType("image/svg+xml"),
            reader.getAspectRatio(0)
        )
    }
}