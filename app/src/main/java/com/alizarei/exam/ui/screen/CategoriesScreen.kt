package com.alizarei.exam.ui.screen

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
import androidx.navigation.NavHostController
import com.alizarei.exam.R
import com.alizarei.exam.model.BottomBarItem
import com.alizarei.exam.model.Categories
import com.alizarei.exam.navigation.Screens
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun CategoriesScreen(navController: NavHostController){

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
            CategoriesScreenTopAppbar(scope, drawerState, navController)
        },
        bottomBar = {
            CategoriesScreenBottomBar(navController)

        }
    ) { innerPadding ->
        Box (Modifier.padding(innerPadding)){
            Column(
                modifier = Modifier
                    .fillMaxSize()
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
                                    navController.navigate(Screens.ChosenClothes.rout)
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


