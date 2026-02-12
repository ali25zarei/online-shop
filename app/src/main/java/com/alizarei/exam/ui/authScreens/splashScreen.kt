package com.alizarei.exam.ui.authScreens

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.alizarei.exam.R
import com.alizarei.exam.navigation.Screens
import com.alizarei.exam.ui.theme.Orange
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(
    navController: NavHostController) {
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
                painter = painterResource(R.drawable.online_shop),
                contentDescription = "logo online shop",
                modifier = Modifier
                    .width(198.dp)
                    .height(38.dp)
            )
            Spacer(Modifier.height(10.dp))
            CircularProgressIndicator(
                color = Orange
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
            navController.navigate(Screens.LoginScreen.rout)
        }
    }


}