package com.zalphion.controwl.sections

import com.zalphion.controwl.APP_NAME
import com.zalphion.controwl.serverIssueUri
import com.zalphion.controwl.URI_SERVER_FEATURE_REQUESTS
import com.zalphion.controwl.lib.uri
import com.zalphion.controwl.templates.faq
import kotlinx.html.FlowContent
import kotlinx.html.a
import kotlinx.html.div
import kotlinx.html.li
import kotlinx.html.p
import kotlinx.html.strong
import kotlinx.html.ul

private const val THUMBS_UP = "\uD83D\uDC4D"

fun FlowContent.faqSection() {
    div("row justify-content-center") {
        div("col-lg-8") {
            faq {
                item("Can I Book a Demo?") {
                    p {
                        strong { +"No." }
                        +"  Feature Flags are best evaluated by the real developers who maintain the system."
                        +" Let them try out the free tier and make their own decision on whether we're a good fit for them."
                        +" The free tier has no time limit and no missing capabilities."
                    }
                }
                item("Why does $APP_NAME exist?") {
                    p {
                        +"I could never find a a Feature Flag provider that gave me everything I wanted:"
                        +" good variant support, easy to navigate, self-hostable, and cost-effective."
                        +" So I built $APP_NAME to be the system I always wished I could have."
                    }
                }
                item("$APP_NAME doesn't satisfy an important requirement of mine!") {
                    p {
                        +"Check out the "
                        a {
                            uri = URI_SERVER_FEATURE_REQUESTS
                            target = "_blank"
                            +"Feature Requests"
                        }
                        +". If it's already there, add a $THUMBS_UP. If not, feel free to submit a new one."
                    }
                }
                item("Why don't you support client-side SDKs?") {
                    p {
                        +"Client side flags act very differently from server-side flags, even if they share the same targeting rules."
                        +" If you'd like to vote on this feature, please add a $THUMBS_UP to the "
                        a(href = serverIssueUri(11)) {
                            target = "_blank"
                            +"Feature Request"
                        }
                    }
                }
                item("Where are flags evaluated?") {
                    p {
                        strong { +"On your own server" }
                        +". Every SDK downloads a pre-processed set of targeting rules and evaluates them locally, per subject."
                        +" No Subject attributes leave your server, and there is no response to wait for."
                    }
                }
                item("What if there's an error?") {
                    p {
                        strong { +"You get the default you specify." }
                        +" Even if the targeting rules are never retrieved, or an internal error occurs, you'll always get a value controlled by your application."
                    }
                }
                item("Can I have more than on and off?") {
                    p {
                        strong { +"Yes." }
                        +" Flags return variants, and you can define any number of them."
                    }
                }
                item("Will my users get the same variant every time?") {
                    p {
                        strong { +"Yes." }
                        +" $APP_NAME uses the ubiquitous CRC32 algorithm to assign each subject to a consistent bucket from 0 to 100."
                        +" If you order your variants carefully, you can even ensure that targeting updates won't disable a subject that was previously enabled."
                    }
                }
                item("What's the difference between a flag and property?") {
                    ul {
                        li { +"Properties always have the same value, regardless of the subject, until you change them." }
                        li { +"Properties can have types, while flag variants are always names." }
                    }
                }
                item("Why can't flags have boolean or numeric values?") {
                    p {
                        +"Feature flags aren't meant to encode business logic.  It's for your application to assign meaning to a variant."
                    }
                }
                item("What happens if the Cloud Service is discontinued?") {
                    p {
                        +"Existing accounts will receive a free, perpetual unlock for the self-hosted edition (see our "
                        a(href = "/terms.html") {
                            +"Terms of Service"
                        }
                        +" for details)."
                    }
                }
                item("You're missing an SDK for my language!") {
                    p {
                        +"Feel free to make your own, and tell us about it.  We'd be happy to include it as a community SDK."
                        +" The Kotlin SDK is currently the reference implementation."
                    }
                }
            }
        }
    }
}