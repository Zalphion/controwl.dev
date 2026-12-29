package com.zalphion.controwl.templates

import com.zalphion.controwl.model.BadgeData
import kotlinx.html.*

fun FlowContent.statusTile(
    title: String,
    iconUrl: String,
    badge: BadgeData? = null
) = div("status-tile") {
    img(classes = "tile-icon", src = iconUrl) {
        height = "32px"
        alt = title
    }
    div("tile-content") {
        h4 { +title }
        badge?.render(this)
    }
}