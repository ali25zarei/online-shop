package com.alizarei.exam.model

data class Product(
    val id: Int,
    val slug: String?,
    val link: String?,
    val date: String?,
    val title: Title?,
    val content: Content?
)

data class Title(
    val rendered: String?
)

data class Content(
    val rendered: String?
)