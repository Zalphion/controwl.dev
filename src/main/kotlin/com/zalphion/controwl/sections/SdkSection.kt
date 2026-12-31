package com.zalphion.controwl.sections

import com.zalphion.controwl.lib.cssStyle
import com.zalphion.controwl.pages.PageContext
import com.zalphion.controwl.templates.statusTile
import kotlinx.html.*

fun FlowContent.sdkSection(context: PageContext) {
    div {
        style = cssStyle(
            "display" to "grid",
            "grid-template-columns" to "repeat(auto-fit, minmax(250px, 1fr))",
            "gap" to "1rem"
        )

        a(href = "https://github.com/Zalphion/Controwl-sdk-jvm") {
            target = "_blank"
            statusTile("Kotlin / Java (JVM)", context.iconKotlin)
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-python") {
            target = "_blank"
            statusTile("Python", context.iconPython)
        }
        a(href = "https://github.com/Zalphion/Controwl-sdk-go") {
            target = "_blank"
            statusTile("Go", context.iconGo)
        }
//        statusTile(
//            title = "TypeScript / JavaScript (Node)",
//            iconUrl = "/static/img/icon-ts.svg"
//        )
//        a(href = serverIssueUri(12)) {
//            target = "_blank"
//            statusTile(
//                title = "Rust",
//                iconUrl = "/static/img/icon-rust.svg"
//            )
//        }
//        a(href = serverIssueUri(14)) {
//            target = "_blank"
//            statusTile(
//                title = "F# (.NET)",
//                iconUrl = "/static/img/icon-dotnet.svg"
//            )
//        }
//        a(href = serverIssueUri(13)) {
//            target = "_blank"
//            statusTile(
//                title = "Dart",
//                iconUrl = "/static/img/icon-dart.svg"
//            )
//        }
    }
}