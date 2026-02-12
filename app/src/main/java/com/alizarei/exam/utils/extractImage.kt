package com.alizarei.exam.utils

fun extractFirstImageUrlFromHtml(html: String?): String? {
    if (html.isNullOrBlank()) return null
    val regex = Regex("<img[^>]+src=[\"']([^\"'>]+)[\"']", RegexOption.IGNORE_CASE)
    val match = regex.find(html)
    return match?.groups?.get(1)?.value
}