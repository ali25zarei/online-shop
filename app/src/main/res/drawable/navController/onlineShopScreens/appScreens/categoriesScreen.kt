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
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.onlineshop.R
import com.example.onlineshop.navController.modalScreens.ModalCategoriesScreen
import com.example.onlineshop.navController.modalScreens.ModalChosenClothes
import com.example.onlineshop.navController.modalScreens.ModalHomeScreen
import com.example.onlineshop.navController.modalScreens.ModalProfileScreen
import com.example.onlineshop.navController.modalScreens.ModalShoppingCartScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun CategoriesScreen(navController: NavController) {

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val categoriesItems = listOf(
        Categories(
            title = "زنانه",
            icon = R.drawable.dress
        ),
        Categories(
            title = "مردانه",
            icon = R.drawable.shirt
        ),
        Categories(
            title = "پسرانه",
            icon = R.drawable.tshirt
        ),
        Categories(
            title = "دخترانه",
            icon = R.drawable.wemonshirt
        ),
        Categories(
            title = "کفش",
            icon = R.drawable.shoes
        ),
        Categories(
            title = "بچگانه",
            icon = R.drawable.kido
        )
    )
    Scaffold(
        topBar = {
            CategoriesScreenTopAppbar(scope, drawerState)
        },
        bottomBar = {
            CategoriesScreenBottomBar(navController)
        }
    ) { innerPadding ->
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(color = Color(0xffFCF3EC))
            ) {
                Image(
                    painter = painterResource(R.drawable.slidere),
                    contentScale = ContentScale.Crop,
                    contentDescription = "slider",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 30.dp, start = 16.dp, end = 16.dp, bottom = 30.dp)
                )
                Text(
                    "دسته بندی",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 23.dp),
                    fontSize = 24.sp,
                    fontWeight = FontWeight(800),
                    color = Color.Black,
                    textAlign = TextAlign.Right
                )
                LazyHorizontalGrid(
                    rows = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp)
                        .padding(start = 22.dp, end = 22.dp, bottom = 22.dp),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    items(categoriesItems) { item ->
                        Card(
                            modifier = Modifier
                                .width(110.dp)
                                .height(30.dp)
                                .padding(start = 10.dp, top = 20.dp)
                                .clickable {
                                    navController.navigate(ModalChosenClothes(item.icon))
                                },
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            )
                        ) {
                            Column(
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier
                                        .size(50.dp)
                                        .padding(4.dp),
                                )
                                Text(
                                    text = item.title,
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            AnimatedNavDrawer(drawerState,navController)

        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreenTopAppbar(scope: CoroutineScope, drawerState: DrawerState) {
    var navIcon by remember {
        mutableStateOf(Icons.Outlined.Menu)
    }
    navIcon = if (drawerState.isClosed) {
        Icons.Default.Menu
    } else {
        Icons.Default.Close
    }
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "logo",
                    modifier = Modifier
                        .width(56.dp)
                        .height(37.dp)
                )
                Image(
                    painter = painterResource(R.drawable.online),
                    contentDescription = "logo",
                    modifier = Modifier
                        .width(75.dp)
                        .height(30.dp)
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {

                }
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBackIosNew,
                    contentDescription = "back",
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        actions = {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.shayanazimi),
                    contentDescription = "prof image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(50))
                )
                Spacer(Modifier.width(5.dp))
                IconButton(
                    onClick = {},
                    modifier = Modifier.size(24.dp)
                ) {
                    BadgedBox(
                        badge = {
                            Badge(containerColor = Color.Red, contentColor = Color.White)
                        },
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = "notification",
                        )
                    }
                }
                Spacer(Modifier.width(5.dp))
                IconButton(
                    onClick = {
                        if (drawerState.isClosed) {
                            scope.launch {
                                drawerState.open()
                            }
                            navIcon = Icons.Default.Close
                        } else {
                            scope.launch {
                                drawerState.close()
                            }
                            navIcon = Icons.Default.Menu
                        }
                    }
                ) {
                    Icon(
                        imageVector = navIcon,
                        contentDescription = "Menu",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    )

}

@Composable
fun CategoriesScreenBottomBar(navController: NavController) {
    val bottomBarItems = listOf(
        BottomBarItem(
            title = "پروفایل",
            icon = R.drawable.octagon
        ),
        BottomBarItem(
            title = "سبد خرید",
            icon = R.drawable.shopping
        ),
        BottomBarItem(
            title = "دسته بندی",
            icon = R.drawable.category
        ),
        BottomBarItem(
            title = "خانه",
            icon = R.drawable.home
        ),
    )
    var selectedItem by remember {
        mutableIntStateOf(3)
    }
    BottomAppBar(
        containerColor = Color.White
    ) {
        bottomBarItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedItem == index,
                label = {
                    Text(item.title)
                },
                icon = {
                    Image(
                        painter = painterResource(item.icon),
                        contentDescription = item.title,
                        modifier = Modifier.size(20.dp)
                    )
                },
                onClick = {
                    when(index){
                        0 -> {
                            navController.navigate(ModalProfileScreen)
                            selectedItem = index
                        }
                        2 -> {
                            navController.navigate(ModalCategoriesScreen)
                            selectedItem = index
                        }
                        3 -> {
                            navController.navigate(ModalHomeScreen)
                            selectedItem = index
                        }
                        1->{
                            navController.navigate(ModalShoppingCartScreen)
                            selectedItem = index
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xffFE593E).copy(.2f)
                )
            )
        }
    }
}