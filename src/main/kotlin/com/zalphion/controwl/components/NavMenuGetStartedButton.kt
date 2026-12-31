package com.zalphion.controwl.components

import com.zalphion.controwl.APP_URI
import kotlinx.html.A
import kotlinx.html.classes

sealed interface NavMenuGetStartedButton {
    fun render(link: A)

    data object CloudLogin: NavMenuGetStartedButton {
        override fun render(link: A) = with(link) {
            classes +=  "btn-getstarted"
            href = APP_URI
            +"Cloud Login"
        }
    }

    data object BackToHome: NavMenuGetStartedButton {
        override fun render(link: A) = with(link) {
            classes +=  "btn-getstarted"
            href = "/"
            +"Back to Home"
        }
    }
}