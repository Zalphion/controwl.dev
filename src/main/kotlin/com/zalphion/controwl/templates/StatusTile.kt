package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.VectorImageMeta
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.size
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.model.BadgeData
import kotlinx.html.*

fun FlowContent.statusTile(
    title: String,
    icon: VectorImageMeta,
    badge: BadgeData? = null
) = div("status-tile") {
    img("", classes = "tile-icon") {
        uri = icon.uri
        size = icon.forHeight(32)
        ariaHidden = true
        loading = ImgLoading.lazy
    }
    div("tile-content") {
        h3 { +title }
        badge?.render(this)
    }
}