package com.zalphion.controwl.sections

import com.zalphion.controwl.templates.listBuilder
import com.zalphion.controwl.templates.tabPane
import kotlinx.html.*

fun FlowContent.capabilitiesSection() = tabPane {
    tab(
        id = "flags",
        title = "Feature Flags",
        subtitle = "with Advanced Targeting Rules",
        iconClass = "bi bi-flag",
    ) {
        p {
            +"Make releases safer and faster.  Control who gets new features, and when."
        }
        listBuilder {
            item("Variant-Based: Multi-value flags are much more flexible than on/off toggles")
            item("Algebraic Targeting Rules: As advanced or as simple as you need them to be")
            item("Subject Attributes: Incorporate structured data into targeting rules")
            item("Audiences: Reusable rules for common segments")
        }
    }

    tab(
        id = "properties",
        title = "Properties",
        subtitle = "Remote Config for your Apps",
        iconClass = "bi bi-wrench"
    ) {
        p {
            +"Subscribe your application to the latest config."
        }
        listBuilder {
            item("Typed properties ensure values are correct")
            item("Always up-to-date;  no restart or deployment required")
            item("Version history and rollbacks")
        }
    }
    tab(
        id = "self-hosting",
        title = "Self-Hosting",
        subtitle = "Take Full Control of your Server",
        iconClass = "bi bi-server"
    ) {
        p {
            +"Take full control of access and availability for your server.  Available to all tiers."
        }
        listBuilder {
            item("Supports multiple Teams per server; just like on cloud")
            item("Log in with SSO")
            item("Single, lightweight, distroless Docker image")
        }
    }
    tab(
        id = "free",
        title = "Free Tier",
        subtitle = "Evaluate all features with no time limit",
        iconClass = "bi bi-gift"
    ) {
        p {
            +"Evaluate all features with no time limit."
        }
        listBuilder {
            item("Limited to 4 flags and 2 properties")
            item("No environment nor application limit")
            item("No SDK limit")
        }
    }
}