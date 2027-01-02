package com.zalphion.controwl.sections

import com.zalphion.controwl.lib.ImageMeta
import com.zalphion.controwl.lib.cssStyle
import com.zalphion.controwl.lib.size
import com.zalphion.controwl.lib.uri
import kotlinx.html.*
import org.http4k.core.Uri
import org.http4k.core.query

fun FlowContent.youtubeVideo(
    videoTitle: String,
    preview: ImageMeta,
    videoId: String,
    listId: String? = null
) = a(classes = "d-block position-relative") {
    style = cssStyle(
        "border-radius" to "4px",
        "border" to "1px solid var(--default-color)",
        "overflow" to "hidden"
    )
    target = "_blank"
    uri = Uri.of("https://www.youtube.com").path("watch").query("v", videoId).query("list", listId)

    img(videoTitle) {
        uri = preview.uri
        size = preview.forHeight(200)
        loading = ImgLoading.lazy
    }

    div("position-absolute top-50 start-50 translate-middle") {
        i("bi bi-play-circle-fill text-white") {
            style = cssStyle(
                "font-size" to "3.5rem",
                "filter" to "drop-shadow(0 2px 6px rgba(0,0,0,0.6))"
            )
        }
    }
}