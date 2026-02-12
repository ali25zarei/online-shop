package com.alizarei.exam.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.alizarei.exam.R
import com.alizarei.exam.model.BottomBarItem
import com.alizarei.exam.model.Categories
import com.alizarei.exam.navigation.Screens
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreenTopAppbar(
    scope: CoroutineScope,
    drawerState: DrawerState,
    navController: NavController
) {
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
                        .clickable { navController.navigate(Screens.HomeScreen.rout) }
                )
                Image(
                    painter = painterResource(R.drawable.online),
                    contentDescription = "logo",
                    modifier = Modifier
                        .width(75.dp)
                        .height(30.dp)
                        .clickable { navController.navigate(Screens.HomeScreen.rout) }
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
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
                    painter = painterResource(R.drawable.profile1),
                    contentDescription = "prof image",
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable{
                            navController.navigate(Screens.ProfileScreen.rout)
                        }
                )
                Spacer(Modifier.width(5.dp))
                IconButton(
                    onClick = {
                        navController.navigate(Screens.MYNotificationsScreen.rout)
                    },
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
                    when (index) {
                        0 -> {
                            navController.navigate(Screens.ProfileScreen.rout)
                            selectedItem = index
                        }

                        2 -> {
                            navController.navigate(Screens.CategoriesScreen.rout)
                            selectedItem = index
                        }

                        3 -> {
                            navController.navigate(Screens.HomeScreen.rout)
                            selectedItem = index
                        }

                        1 -> {
                            navController.navigate(Screens.ShoppingCartScreen.rout)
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
@Composable
fun AnimatedNavDrawer(drawerState: DrawerState,navController: NavController) {
    val navDrawerItems = listOf(
        Categories(
            title = "پروفایل",
            icon = R.drawable.userprofile
        ),
        Categories(
            title = "سفارشات من",
            icon = R.drawable.bougth
        ),
        Categories(
            title = "پشتیبانی",
            icon = R.drawable.supporting
        ),
        Categories(
            title = "قوانین و مقررات",
            icon = R.drawable.rules
        ),
        Categories(
            title = "درباره ما",
            icon = R.drawable.people
        ),
        Categories(
            title = "ارتباط با ما",
            icon = R.drawable.contactus
        ),
    )
    var selectedNavItem by remember {
        mutableIntStateOf(-1)
    }
    AnimatedVisibility(
        visible = drawerState.isOpen,
        enter = slideInVertically(animationSpec = tween(1000)) + fadeIn(
            animationSpec = tween(
                1000
            )
        ),
        exit = slideOutVertically(animationSpec = tween(1000)) + fadeOut(
            animationSpec = tween(
                1000
            )
        ),
    ) {
        Box(
            modifier = Modifier
                .padding(start = 7.dp, end = 7.dp, top = 10.dp)
                .fillMaxWidth()
                .fillMaxHeight(0.7f)
                .background(Color.White, RoundedCornerShape(8.dp))
                .border(
                    width = 1.dp,
                    color = Color(0xFFFC5234),
                    shape = RoundedCornerShape(8.dp)
                )
                .clip(RoundedCornerShape(8.dp))
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
            ) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xffFCEDDF)
                        ),
                        onClick = {
                            navController.navigate(Screens.InformationScreen.rout)
                        }
                    ) {
                        Row(
                            Modifier
                                .fillMaxSize()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "09384740235",
                                modifier = Modifier.weight(.5f),
                                color = Color(0xff6F6D6D)
                            )
                            Text(
                                text = "شایان عظیمی",
                                textAlign = TextAlign.Right,
                                modifier = Modifier
                                    .weight(.3f)
                                    .padding(end = 8.dp)
                            )
                            Image(
                                painter = painterResource(R.drawable.shayanazimi),
                                contentDescription = "",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(37.dp)
                                    .clip(CircleShape)
                            )
                        }
                    }
                }
                item {
                    navDrawerItems.forEachIndexed { index, item ->
                        NavigationDrawerItem(
                            modifier = Modifier.padding(top = 5.dp),
                            selected = selectedNavItem == index,
                            onClick = {
                                selectedNavItem = index
                                if(item.title=="پروفایل"){
                                    navController.navigate(Screens.ProfileScreen.rout)
                                }
                            },
                            label = {
                                Image(
                                    painter = painterResource(item.icon),
                                    contentDescription = item.title,
                                    modifier = Modifier.size(22.dp)
                                )
                            },
                            icon = {
                                Text(
                                    text = item.title,
                                    modifier = Modifier.fillMaxWidth(.9f),
                                    textAlign = TextAlign.Right
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = Color(0xffFCEDDF),
                                unselectedContainerColor = Color.White
                            )
                        )
                    }
                }
            }
        }
    }
}

