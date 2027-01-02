package com.zalphion.controwl.pages

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.INDEX_PATH
import com.zalphion.controwl.templates.NavMenuGetStartedButton
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.size
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.templates.buildButton
import kotlinx.html.*

fun notFoundPage() = HtmlPage(
    path = "/404.html",
    subTitle = "Page Not Found",
    links = emptyList(),
    description = "The requested page could not be found on $APP_NAME.",
    structuredData = { _, _ -> null },
    navMenuGetStartedButton = NavMenuGetStartedButton.BackToHome::render,
    noIndex = true
) { context ->
    section("section legal-section") {
        div("container text-center py-5") {
            img("", classes = "mb-4") {
                uri = context.iconControwl.uri
                size = context.iconControwl.forWidth(160)
                ariaHidden = true
            }
            h1("display-4 fw-bold mb-3") {
                +"404 — Page Not Found"
            }
            p("lead mb-4") {
                +"Whoo goes there? We couldn't find the page you were looking for."
            }
            div("d-flex justify-content-center gap-3 flex-wrap") {
                buildButton(
                    text = "Back to Home",
                    uri = INDEX_PATH,
                    iconClass = "bi bi-house-door"
                )
            }
        }
    }
}
