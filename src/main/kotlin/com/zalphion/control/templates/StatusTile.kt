package com.zalphion.control.templates

import com.zalphion.control.model.BadgeData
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