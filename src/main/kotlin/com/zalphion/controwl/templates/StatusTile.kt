package com.zalphion.controwl.templates

import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.model.BadgeData
import kotlinx.html.*
import org.http4k.core.Uri

fun FlowContent.statusTile(
    title: String,
    iconUrl: Uri,
    badge: BadgeData? = null
) = div("status-tile") {
    img(classes = "tile-icon", src = iconUrl.toString()) {
        width = "32"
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