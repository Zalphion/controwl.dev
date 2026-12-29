package com.zalphion.control.sections

import com.zalphion.control.APP_NAME
import com.zalphion.control.APP_URI
import com.zalphion.control.SELF_HOSTED_DOCS_URI
import kotlinx.html.*

fun SECTION.aboutSection() {
    classes += "hero"

    div("hero-wrapper") {
        div("hero-text-center") {
            h1 {
                +"Wise Releases Be"
                span {
                    // TODO accentuate
                    +"hoo" }
                +"ve You"
            }
            p {
                +"$APP_NAME is a Feature Flag Management System for developer-oriented teams,"
                +" with algebraic targeting rules and typed properties that punch above its weight."
                +" Made by hand by Canadians and hosted in Canada."
            }
            div("hero-buttons") {
                a(classes = "btn-get-started") {
                    href = APP_URI
                    target = "_blank"
                    +"Cloud Login"
                }
                a(classes = "btn-get-started") {
                    href = SELF_HOSTED_DOCS_URI
                    target = "_blank"
                    +"Self-Hosted"
                }
                a(classes = "btn-watch") {
                    href = "#" // TODO demo video
                    span("play-icon") {
                        i("bi bi-play-fill")
                    }
                    span {
                        +"Watch Demo"
                    }
                }
            }
        }
    }
}