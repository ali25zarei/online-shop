package com.alizarei.exam.ui.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.alizarei.exam.ui.screen.MyFinalAddress

@Composable
fun FinalPaymentScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    Scaffold(
        topBar = { CategoriesScreenTopAppbar(scope, drawerState,navController) },
        bottomBar = { CategoriesScreenBottomBar(navController) }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Color(0xffFCF3EC))
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "سفارشات من",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 20.dp),
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        textAlign = TextAlign.Right,
                        fontSize = 22.sp
                    )
                    MyFinalAddress(
                        name = "شایان عظیمی طبس",
                        address = "بیرجند-غفاری 16-پلاک 25",
                        postCode = "9874365374",
                        phoneNumber = "091111111111111"
                    )
                    Spacer(Modifier.height(10.dp))
                    val context = LocalContext.current
                    Button(
                        onClick = {
                            Toast.makeText(context,
                                "این یک برنامه تستی است",
                                Toast.LENGTH_SHORT)
                                .show()

                        },
                        modifier = Modifier
                            .padding(vertical = 20.dp)
                            .width(320.dp)
                            .background(Color.Transparent)
                            .border(
                                width = 1.dp,
                                shape = RoundedCornerShape(14.dp),
                                color = Color.Red
                            ),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                    ) {
                        Text(
                            "به ادرس دیگری برود",
                            color = Color.Red
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text = "تقریبا تا 5 روز آینده این محصول بدست شما میرسد",
                        fontSize = 18.sp,
                        fontWeight = FontWeight(500),
                        color = Color.DarkGray
                    )
                }
                Card(
                    shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
                    elevation = CardDefaults.elevatedCardElevation(15.dp),
                    modifier = Modifier
                        .width(350.dp)
                        .height(210.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(10.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "تومان 11،100،000",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "جمع قیمت :",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "1،550،000 تومان",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.Red,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "تخفیف:",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.Red,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        Row(
                            Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "9،850،000 تومان",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                            Text(
                                "مبلغ نهایی:",
                                fontSize = 16.sp,
                                fontWeight = FontWeight(500),
                                color = Color.DarkGray,
                                style = TextStyle(textDirection = TextDirection.Rtl)
                            )
                        }
                        val context = LocalContext.current
                        Button(
                            onClick = {
                                Toast.makeText(
                                    context,
                                    "این یک برنامه تستی است",
                                    Toast.LENGTH_SHORT
                                ).show()},
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.horizontalGradient(
                                        listOf(
                                            Color(0xffE02508),
                                            Color(0xffFE593E)
                                        )
                                    ),
                                    shape = RoundedCornerShape(18.dp)
                                ),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                        ) {
                            Text(
                                text = "ادامه  خرید",
                                fontWeight = FontWeight(600),
                                fontSize = 18.sp
                            )
                        }
                    }
                }
            }
            AnimatedNavDrawer(drawerState, navController)
        }
    }
}

@Composable
fun MyFinalAddress(name: String, address: String, postCode: String, phoneNumber: String) {
    val infoList = listOf("گیرنده :", "آدرس :", "کد پستی :", "شماره همراه :")
    Box(
        Modifier
            .width(320.dp)
            .height(200.dp)
            .padding(vertical = 5.dp)
            .background(Color.White, shape = RoundedCornerShape(18.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            infoList.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 5.dp, vertical = 5.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (item == "گیرنده :") {
                            name
                        } else if (item == "آدرس :") {
                            address
                        } else if (item == "کد پستی :") {
                            postCode
                        } else {
                            phoneNumber
                        },
                        fontSize = 14.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color(0xff6F6D6D)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = item,
                        fontSize = 14.sp,
                        fontWeight = FontWeight(500),
                        textAlign = TextAlign.End,
                        style = TextStyle(textDirection = TextDirection.Rtl),
                        color = Color.Black
                    )
                }
            }
        }
    }
}
