package com.alizarei.exam.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.alizarei.exam.R
import com.alizarei.exam.model.ProductUiModel
import com.alizarei.exam.viewmodel.ProductViewModel
import com.alizarei.exam.viewmodel.UiState


@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun TestScreen(
    navController: NavController,
    viewModel: ProductViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    Scaffold(

        topBar = {
            CategoriesScreenTopAppbar(scope, drawerState, navController)
        },
        bottomBar = {
            CategoriesScreenBottomBar(navController)
        }
    ) { innerPadding ->

        when (state) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xffFCF3EC)), contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xffFE593E)
                    )
                }
            }

            is UiState.Error -> {
                val msg = (state as UiState.Error).message
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xffFCF3EC)),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("خطا: $msg")
                    Spacer(modifier = Modifier.height(8.dp))
                    Button(onClick = { viewModel.fetchProducts() },
                        colors = ButtonDefaults.buttonColors(
                            Color(0xffFE593E)
                        )) {
                        Text("تلاش دوباره")
                    }
                }
            }

            is UiState.Success -> {

                val items = (state as UiState.Success).items
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(color = Color(0xffFCF3EC))

                )
                {
                    items(items.size) {
                        ProductItem(items[it])
                    }
                }
            }
        }
    }
}

@Composable
fun ProductItem(product: ProductUiModel) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFCB7431))
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .size(350.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            if (!product.imageUrl.isNullOrEmpty()) {
                AsyncImage(
                    model = product.imageUrl ,
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)

                )

                Spacer(modifier = Modifier.height(8.dp))
            }
            Text(text = product.title,
                fontSize = 22.sp,
                style = TextStyle(textDirection = TextDirection.Rtl),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Unspecified
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Slug: ${product.slug ?: "-"}",
                modifier = Modifier.fillMaxWidth(),


            )
            Text(
                text = "Date: ${product.date ?: "-"}",
                modifier = Modifier.fillMaxWidth(),



            )

        }
    }
}
