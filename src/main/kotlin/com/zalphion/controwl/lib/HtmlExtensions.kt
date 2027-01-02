package com.zalphion.controwl.lib

import kotlinx.html.A
import kotlinx.html.HTMLTag
import kotlinx.html.IMG
import kotlinx.html.LINK
import kotlinx.html.META
import org.http4k.core.Uri
import org.http4k.core.parse
import java.awt.Dimension
import kotlin.collections.first
import kotlin.collections.joinToString
import kotlin.collections.set
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty
import kotlin.text.equals
import kotlin.text.lowercase
import kotlin.text.orEmpty

fun cssStyle(vararg styles: Pair<String, String>) =
    styles.joinToString(";") { [key, value] -> "$key: $value" }

var HTMLTag.ariaLabel by stringAttribute("aria-label")
var HTMLTag.ariaControls by stringAttribute("aria-controls")
var HTMLTag.ariaHidden by booleanAttribute("aria-hidden")
var HTMLTag.ariaExpanded by booleanAttribute("aria-expanded")
var HTMLTag.ariaLabelledBy by stringAttribute("aria-labelledby")

var HTMLTag.ariaRole: HtmlAriaRole?
    get() = HtmlAriaRole.entries.first { it.toString().equals(attributes["role"].orEmpty(), ignoreCase = true) }
    set(value) { if (value != null) { attributes["role"] = value.toString().lowercase() } else attributes.remove("role") }

enum class HtmlAriaRole {
    Button, TextBox, Article, Time, Group, TabList, Tab, TabPanel, Navigation, Heading, Status, Region, Alert,
    Table, Row, List, ListItem, Link, Paragraph, ComboBox, Presentation
}

var IMG.size: Dimension?
    get() = Dimension(width.toInt(), height.toInt())
    set(value) {
        height = value?.height?.toString() ?: ""
        width = value?.width?.toString() ?: ""
    }

var IMG.uri by uriAttribute("src")
var A.uri by uriAttribute("href")
var LINK.uri by uriAttribute("href")

var META.property by stringAttribute("property")

fun stringAttribute(attributeName: String) = object : ReadWriteProperty<HTMLTag, String?> {
    override fun getValue(thisRef: HTMLTag, property: KProperty<*>): String? {
        return thisRef.attributes[attributeName]
    }

    override fun setValue(thisRef: HTMLTag, property: KProperty<*>, value: String?) {
        if (value != null) {
            thisRef.attributes[attributeName] = value
        } else {
            thisRef.attributes.remove(attributeName)
        }
    }
}

fun booleanAttribute(attributeName: String) = object : ReadWriteProperty<HTMLTag, Boolean?> {
    override fun getValue(thisRef: HTMLTag, property: KProperty<*>): Boolean? {
        return thisRef.attributes[attributeName]?.toBooleanStrict()
    }

    override fun setValue(thisRef: HTMLTag, property: KProperty<*>, value: Boolean?) {
        if (value != null) {
            thisRef.attributes[attributeName] = value.toString()
        } else {
            thisRef.attributes.remove(attributeName)
        }
    }
}

fun uriAttribute(attributeName: String) = object : ReadWriteProperty<HTMLTag, Uri?> {
    override fun getValue(thisRef: HTMLTag, property: KProperty<*>): Uri? {
        return thisRef.attributes[attributeName]?.let(Uri::of)
    }

    override fun setValue(thisRef: HTMLTag, property: KProperty<*>, value: Uri?) {
        if (value != null) {
            thisRef.attributes[attributeName] = value.toString()
        } else {
            thisRef.attributes.remove(attributeName)
        }
    }
}