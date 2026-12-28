package com.zalphion.controwl

import org.w3c.dom.Attr
import org.w3c.dom.Document
import org.w3c.dom.Element
import java.io.File
import javax.xml.XMLConstants
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.OutputKeys
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult

// these namespaces can be safely stripped
private val editorNamespaces = setOf(
    "http://www.inkscape.org/namespaces/inkscape",
    "http://sodipodi.sourceforge.net/DTD/sodipodi-0.dtd"
)

fun File.loadSvg(): Document = factory.newDocumentBuilder().parse(this)

fun Element.stripMetadata() {
    for (index in attributes.length - 1 downTo 0) {
        val attribute = attributes.item(index)
        if (attribute.namespaceURI in editorNamespaces ||
            (attribute.namespaceURI == XMLConstants.XMLNS_ATTRIBUTE_NS_URI && attribute.nodeValue in editorNamespaces)
        ) {
            removeAttributeNode(attribute as Attr)
        }
    }

    for (index in childNodes.length - 1 downTo 0) {
        when (val child = childNodes.item(index)) {
            is Element if child.namespaceURI in editorNamespaces -> removeChild(child)
            is Element -> child.stripMetadata()
            else -> removeChild(child)
        }
    }
}

fun Document.saveSvg(destination: File): File {
    destination.parentFile.mkdirs()
    destination.outputStream().use { output ->
        transformer.transform(DOMSource(this), StreamResult(output))
    }
    return destination
}

private val factory by lazy {
    DocumentBuilderFactory.newInstance().apply {
        isNamespaceAware = true
        isXIncludeAware = false
        isExpandEntityReferences = false
        setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
        setFeature("http://xml.org/sax/features/external-general-entities", false)
        setFeature("http://xml.org/sax/features/external-parameter-entities", false)
        setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false)
        setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "")
        setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "")
    }
}

private val transformer by lazy {
    TransformerFactory.newInstance().apply {
        setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true)
        setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "")
        setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "")
    }.newTransformer().apply {
        setOutputProperty(OutputKeys.ENCODING, "UTF-8")
        setOutputProperty(OutputKeys.INDENT, "no")
    }
}