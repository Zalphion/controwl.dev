package com.zalphion.controwl.model

enum class Availability(val label: String) {
    Vote("Vote to Prioritize"), Planned("Planned"), InDevelopment("In Development"), Available("Available Now");

    fun asBadge() = BadgeData(
        text = label,
        background = when(this) {
            Vote -> Background.Light
            Planned -> Background.Secondary
            InDevelopment -> Background.Dark
            Available -> Background.Primary
        }
    )
}