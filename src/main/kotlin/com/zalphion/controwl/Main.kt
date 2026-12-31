package com.zalphion.controwl

import com.zalphion.controwl.lib.RasterFavicon
import com.zalphion.controwl.lib.IMAGE_ICO
import com.zalphion.controwl.lib.rasterizeSvg
import com.zalphion.controwl.lib.saveIco
import com.zalphion.controwl.paddle.*
import com.zalphion.controwl.pages.*
import org.http4k.core.ContentType
import org.http4k.core.Uri
import java.awt.Color
import java.awt.Dimension
import java.io.File
import javax.imageio.ImageIO
import io.github.tobsef.svgo.optimize as optimizeSvg


fun main(args: Array<String>) {
    val siteDir = File(args.first())
    val siteUri = Uri.of(args.drop(1).first())

    val paddleConfig = PaddleConfig(
        cloudStandard = PaddleProduct(
            id = "pro_01kbnx0kg55nnx7bgss864q5bn",
            eur = "pri_01kbnx1sgnbf56vd73p9ee57cn",
            gbp = "pri_01mawfknrfvgzspmj5csjmqmka",
            aud = "pri_01mawfk4046rexnmcteq067qt6",
            cad = "pri_01kyz83sw42g94c0ejzj5j3qtq",
            usd = "pri_01mawfjd5gqmf4ca8egxegmkx7"
        ),
        cloudUltimate = PaddleProduct(
            id = "pro_01kyz80jtj3n534qrxcfzw1q5r",
            eur = "pri_01kyz81nkwf765n80gbdz7tjpf",
            cad = "pri_01mawfqreg489sr0nhjbx49gxh",
            aud = "pri_01mawfq55qvsacfafqsrygfs5e",
            usd = "pri_01mawfp4pdf6h4vmyfvr3tz5e9",
            gbp = "pri_01kyz84m1dwagsbf17cz7v0mcv"
        ),
        hostedStandard = PaddleProduct(
            id = "pro_01kyz86p15f55jfajnt555yn66",
            eur = "pri_01kzew7q6bz24ykza6m1txdqjm",
            gbp = "pri_01maza6y9wfhn0w6s3px6spzhc",
            aud = "pri_01maza6jjm1aw987zqaek51g0p",
            usd = "pri_01kyz8aexye7gpzcp359zazwy3",
            cad = "pri_01kyz88w55w49a1885gs2cw7re"
        ),
        hostedUltimate = PaddleProduct(
            id = "pro_01kz1tqjyf4ctxm3erexc0dr0s",
            eur = "pri_01kz1tsdd49ezbz8vwdewz2axp",
            gbp = "pri_01mawfe316bea23ynamm4704sn",
            usd = "pri_01mawfadnp5jahehz0bwdm2fek",
            cad = "pri_01kzes79545ysz5p658ns66et3",
            aud = "pri_01kz1trw5dnerx8qc49fs49cr3"
        )
    )

    val paddleClient = PaddleClient(
        baseUri = Uri.of("https://sandbox-api.paddle.com"),
        clientToken = "test_8f0eb4bb9dab52d9e0b8852a4f8" // client token is public
    )

    val svgSourceDir = File("src/main/svg")
    require(svgSourceDir.isDirectory)

    val imageTargetDir = siteDir.resolve("static/img").also {
        if (it.exists()) {
            it.deleteRecursively()
        }
        it.mkdirs()
    }


    val faviconSvg = svgSourceDir.resolve("icon-controwl.svg")
    require(faviconSvg.isFile)

    val appleTouchIcon = rasterizeAppleTouchIcon(faviconSvg, imageTargetDir)
    val rasterFavicons = rasterizeFavicons(faviconSvg, imageTargetDir)
    generatePages(siteDir, siteUri, appleTouchIcon, rasterFavicons, paddleClient, paddleConfig)
    optimizeSvgs(svgSourceDir, imageTargetDir)
}

private fun generatePages(
    siteDir: File,
    siteUri: Uri,
    appleTouchIcon: RasterFavicon,
    rasterFavicons: Collection<RasterFavicon>,
    paddleClient: PaddleClient,
    paddleConfig: PaddleConfig
) {
    val prices = buildList {
        fun get(fn: (PaddleProduct) -> PriceId) = paddleConfig.prices(fn).map { PricePreviewData.ItemDto(it, 1) }

        addAll(paddleClient.previewPrices("AUD", get { it.aud}))
        addAll(paddleClient.previewPrices("CAD", get { it.cad}))
        addAll(paddleClient.previewPrices("EUR", get { it.eur}))
        addAll(paddleClient.previewPrices("GBP", get { it.gbp}))
        addAll(paddleClient.previewPrices("USD", get {it.usd}))
    }

    val indexablePages = listOf(
        mainPage(appleTouchIcon, rasterFavicons, paddleConfig, prices),
        termsPage(appleTouchIcon, rasterFavicons),
        privacyPage(appleTouchIcon, rasterFavicons)
    )
    val htmlPages = indexablePages + notFoundPage(appleTouchIcon, rasterFavicons)
    val siteMapPage = siteMapPage(siteUri, indexablePages)
    val robotsPage = robotsPage(siteUri, siteMapPage)

    fun Page.write() = siteDir.resolve(path.trimStart('/')).writeText(render(siteUri))
    htmlPages.forEach { it.write() }
    robotsPage.write()
    siteMapPage.write()
}

private fun optimizeSvgs(sourceDir: File, targetDir: File) {
    for (svgFile in sourceDir.walk().filter { it.isFile && it.extension.equals("svg", ignoreCase = true) }) {
        val targetFile = targetDir.resolve(svgFile.name)

        svgFile.readText()
            .let(::optimizeSvg).data
            .also(targetFile::writeText)
    }
}

private fun rasterizeFavicons(source: File, targetDir: File) = buildList {
    for (size in listOf(16, 32, 48, 256)) {
        val fileName = "favicon-${size}.png"
        val icon = rasterizeSvg(source, Dimension(size, size))
        require(ImageIO.write(icon, "png", targetDir.resolve(fileName)))
        add(RasterFavicon(fileName, ContentType.IMAGE_PNG, size))
    }
    for (size in listOf(16, 32, 48)) {
        val fileName = "favicon-${size}.ico"
        val icon = rasterizeSvg(source, Dimension(size, size))
        saveIco(icon, targetDir.resolve(fileName))
        add(RasterFavicon(fileName, ContentType.IMAGE_ICO, size))
    }
}

private fun rasterizeAppleTouchIcon(source: File, targetDir: File, size: Int = 180): RasterFavicon {
    val fileName = "apple-touch-icon.png"
    val icon = rasterizeSvg(source, Dimension(size, size), Color.WHITE)
    require(ImageIO.write(icon, "png", targetDir.resolve(fileName)))
    return RasterFavicon(fileName, ContentType.IMAGE_PNG, size)
}