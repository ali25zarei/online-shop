package com.example.onlineshop.navController.onlineShopScreens.authScreens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.onlineshop.R
import com.example.onlineshop.navController.modalScreens.ModalLoginScreen
import com.example.onlineshop.navController.modalScreens.ModalSplashScreen
import kotlinx.coroutines.delay

@Preview(showSystemUi = true)
@Composable
fun SplashScreen(navController: NavController) {
    Box(Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color(0xffFCF3EC)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = "logo online shop",
                modifier = Modifier
                    .width(159.dp)
                    .height(132.dp)
            )
            Spacer(Modifier.height(20.dp))
            Image(
                painter = painterResource(R.drawable.online),
                contentDescription = "logo online shop",
                modifier = Modifier
                    .width(198.dp)
                    .height(38.dp)
            )
        }
        Canvas(
            Modifier.fillMaxSize()
        ) {
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 980f, y = 50f),
                radius = 392f
            )
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 5f, y = 900f),
                radius = 130f
            )
            drawCircle(
                color = Color(0xffFCEDDF),
                center = Offset(x = 70f, y = 2150f),
                radius = 392f
            )
        }

        LaunchedEffect(Unit) {
            delay(4000)
            navController.navigate(ModalLoginScreen()){
                popUpTo<ModalSplashScreen>{
                    inclusive = true
                }
            }
        }
    }
}