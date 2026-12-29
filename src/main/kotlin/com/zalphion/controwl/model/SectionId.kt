package com.zalphion.controwl.model

@JvmInline
value class SectionId(val value: String) {
    fun toSelector() = "#$value"
    override fun toString() = value
}