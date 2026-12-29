package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.MASCOT_URI
import com.zalphion.controwl.SELF_HOSTED_DOCS_URI
import kotlinx.html.*

fun SECTION.heroSection() {
    classes += "hero"

    div("hero-wrapper") {
        div("hero-text-center") {
            h1 {
                +"Wise Releases "
                span("text-nowrap") { // never break up the "behoove"
                    +"Beh"
                    img(src = "/static/img/eyes.svg") {
                        alt = "oo"
                        height = "32px"
                    }
                    +"ve"
                }
                + " You"
            }
            p {
                +"$APP_NAME is a Feature Flag Management System for developer-oriented teams,"
                +" with algebraic targeting rules and typed properties that punch above its weight."
                +" Handmade and hosted in Canada."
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

    img(src = MASCOT_URI.toString(), alt = "mascot", classes = "hero-mascot d-none d-md-block") {
        attributes["aria-hidden"] = "true"
    }
}