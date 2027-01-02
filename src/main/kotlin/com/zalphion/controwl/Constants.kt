package com.zalphion.controwl

import org.http4k.core.Uri
import org.http4k.core.extend

const val APP_NAME = "Controwl"
const val CORPORATION_NAME = "Zalphion"
const val CORPORATION_NAME_FULL = "Zalphion Systems Inc."
const val TAGLINE = "Wise Releases Behoove You"
const val DESCRIPTION = "Feature Flags for Developers"

const val SEO_DESCRIPTION = "$APP_NAME is a Feature Flags developer tool, helping developers and product managers control " +
    "feature rollout, for safer and more targeted releases. Available with a generous free tier in the cloud, or self-hosted."

const val APP_URI = "https://app.controwl.dev"
const val INDEX_PATH = "/index.html"
const val ABOUT_PATH = "/about.html"
const val TERMS_PATH = "/terms.html"
const val PRIVACY_PATH = "/privacy.html"

private val URI_REPO_SERVER = Uri.of("https://github.com/Zalphion/Controwl-Server")
val URI_SERVER_ISSUES = URI_REPO_SERVER.extend(Uri.of("issues"))
fun serverIssueUri(number: Int) = URI_SERVER_ISSUES.extend(Uri.of(number.toString())).toString()

private fun serverViewUri(viewId: String) = URI_REPO_SERVER.extend(Uri.of("issues/views/$viewId")).toString()
val URI_SERVER_FEATURE_REQUESTS = serverViewUri("MDQ6VmlldzM5MjYw")

val URI_SERVER_DISCUSSIONS = URI_REPO_SERVER.extend(Uri.of("discussions"))

val SELF_HOSTED_DOCS_URI = URI_REPO_SERVER.extend(Uri.of("blob/main/HOSTED.md")).toString()

