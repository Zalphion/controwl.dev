package com.zalphion.controwl.pages

import org.http4k.core.Uri

fun robotsPage(siteUri: Uri, siteMap: Page) = PlainPage("robots.txt", renderPage = {
    """User-agent: *
Allow: /

Sitemap: ${siteUri.path(siteMap.path)}
"""
})

fun siteMapPage(siteUri: Uri, pages: Collection<HtmlPage>) = PlainPage("sitemap.xml", renderPage = {
    val urls = pages.map { "<url><loc>${siteUri.path(it.path)}</loc></url>" }

    """<?xml version="1.0" encoding="UTF-8"?>
<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9">
${urls.joinToString("\n")}
</urlset>
"""
})