package com.zalphion.controwl.sections

import com.zalphion.controwl.lib.cssStyle
import com.zalphion.controwl.model.Availability
import com.zalphion.controwl.serverIssueUri
import com.zalphion.controwl.templates.statusTile
import kotlinx.html.*

fun FlowContent.sdkSection() {
    div {
        style = cssStyle(
            "display" to "grid",
            "grid-template-columns" to "repeat(auto-fit, minmax(250px, 1fr))",
            "gap" to "1rem"
        )

        a(href = "https://github.com/Zalphion/Controwl-sdk-jvm") {
            target = "_blank"
            statusTile(
                title = "Kotlin / Java (JVM)",
                iconUrl = "/static/img/icon-kotlin.svg",
                badge = null
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-python") {
            target = "_blank"
            statusTile(
                title = "Python",
                iconUrl = "/static/img/icon-python.svg",
                badge = Availability.InDevelopment.asBadge()
            )
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-go") {
            target = "_blank"
            statusTile(
                title = "Go",
                iconUrl = "/static/img/icon-go.svg",
                badge = Availability.Planned.asBadge()
            )
        }
        statusTile(
            title = "TypeScript / JavaScript (Node)",
            iconUrl = "/static/img/icon-ts.svg",
            badge = Availability.Planned.asBadge()
        )
        a(href = serverIssueUri(12)) {
            target = "_blank"
            statusTile(
                title = "Rust",
                iconUrl = "/static/img/icon-rust.svg",
                badge = Availability.Vote.asBadge()
            )
        }
        a(href = serverIssueUri(14)) {
            target = "_blank"
            statusTile(
                title = "F# (.NET)",
                iconUrl = "/static/img/icon-dotnet.svg",
                badge = Availability.Vote.asBadge()
            )
        }
        a(href = serverIssueUri(13)) {
            target = "_blank"
            statusTile(
                title = "Dart",
                iconUrl = "/static/img/icon-dart.svg",
                badge = Availability.Vote.asBadge()
            )
        }
    }
}