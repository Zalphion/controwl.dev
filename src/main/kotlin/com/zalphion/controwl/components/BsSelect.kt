package com.zalphion.controwl.components

import com.zalphion.controwl.lib.xModel
import kotlinx.html.FlowContent
import kotlinx.html.option
import kotlinx.html.select

fun FlowContent.bsSelect(
    options: List<Pair<String, String>>,
    selectedExpression: String
) {
    select(classes = "form-select") {
        xModel = selectedExpression
        for ([value, label] in options) {
            option {
                this.value = value
                +label
            }
        }
    }
}