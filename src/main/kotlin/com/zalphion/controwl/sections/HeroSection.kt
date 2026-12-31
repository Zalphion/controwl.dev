package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.APP_URI
import com.zalphion.controwl.DESCRIPTION
import com.zalphion.controwl.SELF_HOSTED_DOCS_URI
import com.zalphion.controwl.TAGLINE
import com.zalphion.controwl.lib.ariaHidden
import com.zalphion.controwl.lib.ariaLabel
import com.zalphion.controwl.pages.PageContext
import kotlinx.html.*

fun SECTION.heroSection(context: PageContext) {
    classes += "hero"

    div("hero-wrapper") {
        div("hero-text-center") {
            h1 {
                ariaLabel = "$TAGLINE - $DESCRIPTION"
                +"Wise Releases "
                span("text-nowrap") { // never break up the "behoove"
                    +"Beh"
                    span("visually-hidden") { +"oo" } // image alt apparently isn't good enough here
                    img(src = context.eyes.uri.toString()) {
                        alt = ""
                        width = context.eyes.forHeight(32).width.toString()
                        height = "32"
                        ariaHidden = true
                    }
                    +"ve"
                }
                + " You"
                span("visually-hidden") {
                    +" — $DESCRIPTION"
                }
            }
            p {
                +"$APP_NAME is a Feature Flag Management System for developer-oriented teams,"
                +" with algebraic targeting rules and typed properties that punch above their weight."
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

    img(src = context.iconControwl.uri.toString(), alt = "", classes = "hero-mascot d-none d-xl-block") {
        width = context.iconControwl.forHeight(300).width.toString()
        height = "300"
        ariaHidden = true
    }
}