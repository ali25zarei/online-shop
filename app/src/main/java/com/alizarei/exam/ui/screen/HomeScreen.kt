package com.alizarei.exam.ui.screen


import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.alizarei.exam.R
import com.alizarei.exam.model.Categories
import com.alizarei.exam.model.ProductPopular
import com.alizarei.exam.navigation.Screens


@Composable
fun HomeScreen(
    navController: NavController,

) {

    var searchTextField by remember {
        mutableStateOf("")
    }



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
    val productsPopular = listOf(
        ProductPopular(
            imgId = R.drawable.manshirt,
            title = "مانتو بافت زنانه اچ اند ام",
            discount = "10%",
            oldPrice = "2،000،000 ",
            newPrice = "1،550،000 تومان",
            hasDiscount = true
        ),
        ProductPopular(
            imgId = R.drawable.women,
            title = "مانتو زنانه پروت",
            discount = "",
            oldPrice = "6,300,000",
            newPrice = "5,760,000",
            hasDiscount = false
        ),
        ProductPopular(
            imgId = R.drawable.setswishirtshalvar,
            title = "ست سویشرت شلوار مردانه",
            discount = "10$",
            oldPrice = "2,000,000",
            newPrice = "1,550,000",
            hasDiscount = true
        ),
        ProductPopular(
            imgId = R.drawable.one,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.two,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.three,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),
        ProductPopular(
            imgId = R.drawable.four,
            title = "ست سویشرت شلوار مردانه",
            discount = "",
            oldPrice = "2,000,000",
            newPrice = "1,550,000"
        ),

    )


    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    Scaffold(
        topBar = {
            CategoriesScreenTopAppbar(scope, drawerState,navController)
        },
        bottomBar = {
            CategoriesScreenBottomBar(navController)
        }
    ) { innerPadding ->

        AnimatedVisibility(
            visible = true,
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
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(color = Color(0xffFCF3EC))
                        .verticalScroll(rememberScrollState())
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
                        "تنها با یک کلیک خرید کن",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 23.dp),
                        fontSize = 18.sp,
                        fontWeight = FontWeight(800),
                        color = Color.Black,
                        textAlign = TextAlign.Right
                    )
                    TextField(
                        value = searchTextField,
                        onValueChange = {
                            searchTextField = it


                        },
                        trailingIcon = {
                            Icon(
                                painter = painterResource(R.drawable.searchnormal),
                                contentDescription = "search",
                                tint = Color(0XffFE593E),
                                modifier = Modifier.size(20.dp)
                            )
                        },
                        placeholder = {
                            Text(
                                text = "هرچی میخوای جستوجو کن...",
                                modifier = Modifier
                                    .fillMaxWidth(),
                                textAlign = TextAlign.Right,
                                style = TextStyle(textDirection = TextDirection.Rtl),
                                color = Color(0xffA1A0A0),
                                fontSize = 15.sp
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(60.dp)
                            .padding(start = 25.dp, end = 20.dp, top = 8.dp),
                        textStyle = TextStyle(
                            textAlign = TextAlign.Right,
                            textDirection = TextDirection.Rtl
                        ),
                        shape = RoundedCornerShape(18.dp)
                    )

                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 20.dp),
                        reverseLayout = true
                    ) {
                        items(categoriesItems) { item ->
                            CategoriesUiItems(item.icon, item.title ,navController)
                        }
                    }

                    Row (Modifier.fillMaxWidth()
                        .padding(start = 25.dp , end =20.dp , top = 15.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .background(Color.White)
                        .clickable{ navController.navigate(Screens.TestScreen.rout)}
                        ,
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically

                    ){
                        Text("برای استاد احمدی",
                            textAlign = TextAlign.Center,
                            fontSize = 20.sp,
                            color = Color.DarkGray
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 24.dp, end = 24.dp, top = 20.dp)
                    ) {
                        IconButton(
                            onClick = {
                                navController.navigate(Screens.MyBookMarksScreen.rout)
                            },
                            modifier = Modifier
                                .weight(0.1f)
                                .size(27.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.arrow),
                                contentDescription = "arrow back",
                                modifier = Modifier.size(20.dp),
                                tint = Color(0xffE02508)
                            )
                        }
                        Text(
                            text = "مشاهده همه",
                            fontWeight = FontWeight(500),
                            modifier = Modifier.weight(0.6f)
                        )
                        Text(
                            text = "پرفروش ترین ها",
                            fontWeight = FontWeight(800),
                            modifier = Modifier.weight(0.3f),
                            textAlign = TextAlign.Right,
                            fontSize = 16.sp
                        )
                    }
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = 10.dp),
                        reverseLayout = true
                    ) {
                        items(productsPopular) { item ->
                            MostPopular(
                                imgId = item.imgId,
                                title = item.title,
                                oldPrice = item.oldPrice,
                                newPrice = item.newPrice,
                                discount = item.discount,
                                hasDiscount = item.hasDiscount,
                                titleFontSize = 16,
                                newPriceFontSize = 12,
                                oldPriceFontSize = 10,
                                navController = navController,
                                isBookMarked = item.isBookMarked
                            )
                        }
                    }

                }
                AnimatedNavDrawer(drawerState, navController)

            }
        }
    }
}




@Composable
fun MostPopular(
    imgId: Int,
    title: String,
    oldPrice: String,
    newPrice: String,
    discount: String,
    hasDiscount: Boolean,
    titleFontSize: Int,
    newPriceFontSize: Int,
    oldPriceFontSize: Int,
    navController: NavController,
    isBookMarked: Boolean
) {
    Box(
        modifier = Modifier
            .padding(start = 10.dp, bottom = 10.dp)
            .width(200.dp)
            .height(250.dp)
            .clip(RoundedCornerShape(23.dp))
            .clickable {
                navController.navigate(Screens.ProductScreen.rout)
            }
            .background(color = Color(0xffEBEBEB))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(imgId),
                contentDescription = "shirt",
                modifier = Modifier
                    .size(140.dp)
                    .padding(top = 10.dp)
            )
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterStart
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 15.dp, vertical = 10.dp),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.elevatedCardElevation(5.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Text(
                        text = title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .padding(end = 10.dp, top = 8.dp)
                            .basicMarquee(),
                        textAlign = TextAlign.Right,
                        fontSize = titleFontSize.sp,
                        fontWeight = FontWeight(500),
                        maxLines = 1
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = newPrice,
                            color = Color(0xff333333),
                            modifier = Modifier.padding(start = 15.dp),
                            fontSize = newPriceFontSize.sp
                        )
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .width(85.dp)
                                .height(24.dp)
                        ) {
                            Text(
                                text = oldPrice,
                                textDecoration = TextDecoration.LineThrough,
                                modifier = Modifier.padding(start = 8.dp),
                                fontSize = oldPriceFontSize.sp,
                                style = TextStyle(),
                                color = Color(0xff6F6D6D)
                            )
                        }
                    }
                }
                IconButton(
                    onClick = {},
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .padding(start = 3.dp)
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffFD583D),
                                    Color(0xffE32A0D),
                                ),
                            ),
                            shape = CircleShape
                        )
                        .size(27.dp),
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        tint = Color.White,
                        contentDescription = "",
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row(
                modifier = Modifier
                    .weight(2f)
                    .padding(15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (isBookMarked) {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = "",
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
            if (hasDiscount) {
                Box(
                    modifier = Modifier
                        .weight(.5f)
                        .padding(top = 20.dp)
                        .width(40.dp)
                        .height(21.dp)
                        .background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Color(0xffFD583D),
                                    Color(0xffE32A0D),
                                )
                            ),
                            shape = RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = discount,
                        color = Color.White,
                        fontSize = 11.sp,
                        fontWeight = FontWeight(800),
                    )
                }
            }
        }
    }
}



@Composable
fun CategoriesUiItems(imgId: Int, title: String, navController: NavController) {
    Card(
        modifier = Modifier
            .width(80.dp)
            .height(96.dp)
            .padding(start = 10.dp, top = 20.dp)
            .clickable {
                navController.navigate(Screens.ChosenClothes.rout)
            },
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(imgId),
                contentDescription = title,
                modifier = Modifier
                    .size(43.dp)
                    .padding(4.dp)
            )
            Text(
                text = title,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}


