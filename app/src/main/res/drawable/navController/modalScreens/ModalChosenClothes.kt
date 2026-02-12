package com.example.onlineshop.navController.modalScreens

import com.example.onlineshop.R
import kotlinx.serialization.Serializable

@Serializable
data class ModalChosenClothes(
    val imgId : Int? = R.drawable.shirt
)
