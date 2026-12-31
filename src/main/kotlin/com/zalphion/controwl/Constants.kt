package com.zalphion.controwl

import org.http4k.core.Uri
import org.http4k.core.extend

const val APP_NAME = "Controwl"
const val CORPORATION_NAME = "Zalphion Systems Inc."
const val TAGLINE = "Wise Releases Behoove You"
const val DESCRIPTION = "Feature Flags for Developers"

const val SEO_DESCRIPTION = "$APP_NAME is a Feature Flags developer tool, helping developers and product managers control " +
    "feature rollout, for safer and more targeted releases. Available with a generous free tier in the cloud, or self-hosted."

const val APP_URI = "https://app.controwl.dev"
const val INDEX_PATH = "/index.html"

fun imageUri(path: String) = Uri.of("/static/img/$path")
val LOGO_URI = imageUri("logo-controwl.svg")
val ICON_URI = imageUri("icon-controwl.svg")
val ICON_ZALPHION_URI = imageUri("icon-zalphion.png")

private val URI_REPO_SERVER = Uri.of("https://github.com/Zalphion/Controwl-Server")
fun serverIssueUri(number: Int) = URI_REPO_SERVER.extend(Uri.of("issues/$number")).toString()
fun serverViewUri(viewId: String) = URI_REPO_SERVER.extend(Uri.of("issues/views/$viewId")).toString()

val SELF_HOSTED_DOCS_URI = URI_REPO_SERVER.extend(Uri.of("blob/main/HOSTED.md")).toString()

