package com.zalphion.controwl

import com.zalphion.controwl.lib.RasterFormat
import com.zalphion.controwl.lib.RasterImageMeta
import com.zalphion.controwl.lib.optimizeSvg
import com.zalphion.controwl.lib.rasterizeSvg
import com.zalphion.controwl.paddle.*
import com.zalphion.controwl.pages.*
import org.http4k.core.ContentType
import org.http4k.core.Uri
import org.http4k.core.extend
import java.awt.Dimension
import java.io.File
import javax.imageio.ImageIO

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

    val context = buildPageContext(siteDir, siteUri)
    generatePages(siteDir, siteUri, paddleClient, paddleConfig, context)
}

private fun generatePages(
    siteDir: File,
    siteUri: Uri,
    paddleClient: PaddleClient,
    paddleConfig: PaddleConfig,
    context: PageContext
) {
    val prices = buildList {
        fun get(fn: (PaddleProduct) -> PriceId) = paddleConfig.prices(fn).map { PricePreviewData.ItemDto(it, 1) }

        addAll(paddleClient.previewPrices("AUD", get { it.aud}))
        addAll(paddleClient.previewPrices("CAD", get { it.cad}))
        addAll(paddleClient.previewPrices("EUR", get { it.eur}))
        addAll(paddleClient.previewPrices("GBP", get { it.gbp}))
        addAll(paddleClient.previewPrices("USD", get {it.usd}))
    }

    fun Page.write() = siteDir.resolve(path.trimStart('/')).writeText(render(context))

    val indexablePages = listOf(mainPage(paddleConfig, prices), termsPage(), privacyPage())

    indexablePages.forEach { it.write() }
    notFoundPage().write()
    val siteMapPage = siteMapPage(siteUri, indexablePages).apply { write() }
    robotsPage(siteUri, siteMapPage).write()
}


private fun buildPageContext(siteDir: File, siteUri: Uri): PageContext {
    val svgSourceDir = File("src/main/svg").also { require(it.isDirectory) }
    val imageSourceDir = File("src/main/img").also { require(it.isDirectory) }

    val imageBaseUri = Uri.of("static/img")
    val imageTargetDir = siteDir.resolve("static/img").also {
        if (it.exists()) {
            it.deleteRecursively()
        }
        it.mkdirs()
    }

    fun File.importRaster(contentType: ContentType): RasterImageMeta {
        val image = ImageIO.read(this)
        // Don't write; site task handles the copy itself
        return RasterImageMeta(
            uri = imageBaseUri.extend(Uri.of(name)),
            contentType = contentType,
            dimensions = Dimension(image.width, image.height)
        )
    }

    val iconControwl = svgSourceDir.resolve("icon-controwl.svg")

    return PageContext(
        siteUri = siteUri,
        web3FormsKey = "a1d66b5d-f8a4-45f3-b1eb-b8ecced084b6",

        portraitAndrew = imageSourceDir.resolve("portrait-andrew.webp").importRaster(RasterFormat.Webp.contentType),
        iconControwl = iconControwl.optimizeSvg(imageTargetDir, imageBaseUri),
        iconZalphion = imageSourceDir.resolve("icon-zalphion.png").importRaster(ContentType.IMAGE_PNG),
        logoControwl = svgSourceDir.resolve("logo-controwl.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        eyes = svgSourceDir.resolve("eyes.svg").optimizeSvg(imageTargetDir, imageBaseUri),

        rasterFavicons = listOf(
            iconControwl.rasterizeSvg("favicon", RasterFormat.Ico, imageTargetDir, imageBaseUri, 16),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Ico, imageTargetDir, imageBaseUri, 32),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Ico, imageTargetDir, imageBaseUri, 48),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Png, imageTargetDir, imageBaseUri, 16),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Png, imageTargetDir, imageBaseUri, 32),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Png, imageTargetDir, imageBaseUri, 48),
            iconControwl.rasterizeSvg("favicon", RasterFormat.Png, imageTargetDir, imageBaseUri, 256),
        ),
        appleTouchIcon = iconControwl.rasterizeSvg("apple-touch-icon", RasterFormat.Png, imageTargetDir, imageBaseUri, 180),

        iconKotlin = svgSourceDir.resolve("icon-kotlin.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        iconPython = svgSourceDir.resolve("icon-python.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        iconGo = svgSourceDir.resolve("icon-go.svg").optimizeSvg(imageTargetDir, imageBaseUri),

        logoConfigCat = svgSourceDir.resolve("logo-configcat.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        logoLaunchDarkly = svgSourceDir.resolve("logo-launch-darkly.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        logoUnleash = svgSourceDir.resolve("logo-unleash.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        logoHttp4k = svgSourceDir.resolve("logo-http4k.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        logoBrainMade = svgSourceDir.resolve("logo-brainmade.svg").optimizeSvg(imageTargetDir, imageBaseUri),
        logoAlpine = svgSourceDir.resolve("logo-alpine.svg").optimizeSvg(imageTargetDir, imageBaseUri),

        bannerServerlessFunctions = imageSourceDir.resolve("banner-serverless-functions.webp").importRaster(RasterFormat.Webp.contentType),
        bannerIntroToHttp4k = imageSourceDir.resolve("banner-intro-to-http4k.webp").importRaster(RasterFormat.Webp.contentType),
    )
}