package com.zalphion.control.sections

import com.zalphion.control.APP_NAME
import com.zalphion.control.serverIssueUri
import com.zalphion.control.serverViewUri
import com.zalphion.control.templates.faq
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
                item("What makes $APP_NAME unique?") {
                    ul {
                        li { +"Inexpensive and flat pricing" }
                        li { +"Self-hostable at any tier" }
                        li { +"All capabilities available in the free tier" }
                    }
                }
                item("Do you Support Enterprise Feature X?") {
                    p {
                        strong { +"Probably not" }
                        +".  We focus on smaller teams, driven by engineering over management"
                    }
                }
                item("The app doesn't check off an important requirement!") {
                    p {
                        +"Check out the "
                        a(href = serverViewUri("MDQ6VmlldzM5MjYw")) {
                            target = "_blank"
                            +"Feature Requests"
                        }
                        +". If your requirement is already there, add a $THUMBS_UP. If not, feel free to submit a new one."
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
                        +" Flags return variants, and you can define any number of them when you create a flag."
                    }
                }
                item("Will my users get the same variant every time?") {
                    p {
                        strong { +"Yes." }
                        +" $APP_NAME uses the ubiquitous CRC32 algorithm to assign each subject to a consistent bucket from 0 to 100."
                        +" If you order your variants carefully, you can even ensure that targeting changes won't disable a subject that was previously enabled."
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
                        +"Sufficient warning will be given, and a perpetual self-hosted licence will be given to you to keep forever."
                    }
                }
                item("You're missing an SDK for my language!") {
                    p {
                        +"Feel free to make your own, and tell us about it.  We'd be happy to include it as a community SDK."
                        +" While we don't yet have a specification for you to follow, the Kotlin SDK is currently the reference implementation."
                        +" We highly discourage you from following the SDKs of weakly-typed or unexpressive languages, like Python, TypeScript, or Go."
                    }
                }
            }
        }
    }
}