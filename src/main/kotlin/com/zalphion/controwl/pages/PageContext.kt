package com.zalphion.controwl.pages

import com.zalphion.controwl.lib.RasterImageMeta
import com.zalphion.controwl.lib.VectorImageMeta
import org.http4k.core.Uri

data class PageContext(
    val siteUri: Uri,
    val web3FormsKey: String, // publicly available

    val portraitAndrew: RasterImageMeta,
    val iconControwl: VectorImageMeta,
    val iconZalphion: RasterImageMeta,
    val logoControwl: VectorImageMeta,
    val eyes: VectorImageMeta,

    val rasterFavicons: Collection<RasterImageMeta>,
    val appleTouchIcon: RasterImageMeta,

    val iconKotlin: VectorImageMeta,
    val iconPython: VectorImageMeta,
    val iconGo: VectorImageMeta,

    val logoConfigCat: VectorImageMeta,
    val logoLaunchDarkly: VectorImageMeta,
    val logoUnleash: VectorImageMeta,
    val logoBrainMade: VectorImageMeta,
    val logoHttp4k: VectorImageMeta,
    val logoAlpine: VectorImageMeta,

    val bannerServerlessFunctions: RasterImageMeta,
    val bannerIntroToHttp4k: RasterImageMeta,
)