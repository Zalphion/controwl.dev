package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.VectorImageMeta
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.model.BadgeData
import kotlinx.html.*

fun FlowContent.statusTile(
    title: String,
    icon: VectorImageMeta,
    badge: BadgeData? = null
) = div("status-tile") {
    img(classes = "tile-icon", src = icon.uri.toString()) {
        width = icon.forHeight(32).width.toString()
        height = "32"
        alt = ""
        ariaHidden = true
        loading = ImgLoading.lazy
    }
    div("tile-content") {
        h3 { +title }
        badge?.render(this)
    }
}