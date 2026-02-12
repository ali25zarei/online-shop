package com.alizarei.exam.model

data class MyOrdersModal(
    val date: String,
    val orderCode: Int,
    val title: String,
    val status: String,
    val price: String,
    val imgId: Int
)
