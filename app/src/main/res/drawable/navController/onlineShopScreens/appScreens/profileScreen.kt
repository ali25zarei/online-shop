package com.example.onlineshop.navController.onlineShopScreens.appScreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.onlineshop.R
import com.example.onlineshop.navController.modalScreens.ModalBookMarkScreen
import com.example.onlineshop.navController.modalScreens.ModalChangingPassScreen
import com.example.onlineshop.navController.modalScreens.ModalMyAddressScreen
import com.example.onlineshop.navController.modalScreens.ModalMyOrdersScreen
import com.example.onlineshop.navController.modalScreens.ModalNotificationScreen
import com.example.onlineshop.navController.modalScreens.MyExperienceShoppingModal

@Composable
fun ProfileScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val items = listOf(
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "تجربه خرید های من",
            imgId = R.drawable.dislike1
        ),
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "سفارشات من",
            imgId = R.drawable.shopping1
        ),
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "اعلانات من",
            imgId = R.drawable.notification
        ),
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "تغییر رمز عبور",
            imgId = R.drawable.password
        ),
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "آدرس های من",
            imgId = R.drawable.location
        ),
        com.alizarei.exam.ui.screen.ProfileItemsModal(
            title = "علاقه مندی های من",
            imgId = R.drawable.bookmark
        )
    )
    Scaffold(
        topBar = { CategoriesScreenTopAppbar(scope, drawerState) },
        bottomBar = { CategoriesScreenBottomBar(navController) }
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = Color(0xffFCF3EC))
            ) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .shadow(
                            20.dp,
                            shape = RoundedCornerShape(bottomEnd = 24.dp, bottomStart = 20.dp),
                        )
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffE32A0D),
                                    Color(0xffFD937F)
                                )
                            ),
                            shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                        )
                ) {
                    Column {
                        Text(
                            text = "پروفایل کاربری",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                        Row(
                            Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(R.drawable.edit),
                                contentDescription = "",
                                modifier = Modifier.size(35.dp)
                            )
                            Spacer(Modifier.width(20.dp))
                            Image(
                                painter = painterResource(R.drawable.profile1),
                                contentDescription = "",
                                modifier = Modifier.size(115.dp)
                            )
                            Spacer(Modifier.width(20.dp))
                            Image(
                                painter = painterResource(R.drawable.camera),
                                contentDescription = "",
                                modifier = Modifier.size(35.dp)
                            )
                        }
                        Text(
                            text = "شایان عظیمی طبس",
                            modifier = Modifier
                                .fillMaxWidth(),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "09384742335",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .padding(horizontal =20.dp)
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(items) { item ->
                        ProfileItems(
                            imgId = item.imgId,
                            title = item.title,
                            navController = navController
                        )
                    }
                }
            }
            AnimatedNavDrawer(drawerState,navController)
        }
    }

}

data class ProfileItemsModal(
    val title: String,
    val imgId: Int
)

@Composable
fun ProfileItems(imgId: Int, title: String,navController: NavController) {
    Box(
        modifier = Modifier
            .width(105.dp)
            .height(120.dp)
            .background(Color.White, RoundedCornerShape(10.dp))
            .clickable {
                when(title){
                    "سفارشات من" ->{navController.navigate(ModalMyOrdersScreen)}
                    "علاقه مندی های من" ->{ navController.navigate(ModalBookMarkScreen)}
                    "اعلانات من" -> {navController.navigate(ModalNotificationScreen)}
                    "آدرس های من" ->{navController.navigate(ModalMyAddressScreen)}
                    "تجربه خرید های من" ->{navController.navigate(MyExperienceShoppingModal)}
                    "تغییر رمز عبور" ->{navController.navigate(ModalChangingPassScreen)}
                }
            }
    ) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .padding(bottom = 10.dp)
                    .size(79.dp)
                    .background(
                        brush = Brush.verticalGradient(
                            listOf(
                                Color(0xffFEEFED),
                                Color.White
                            )
                        ),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(imgId),
                    contentDescription = "",
                    modifier = Modifier.size(48.dp)
                )
            }
            Text(
                text = title,
                fontSize = 16.sp,
                color = Color.Black
            )
        }
    }
}