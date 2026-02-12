package com.example.onlineshop.navController

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.onlineshop.navController.modalScreens.ModalBookMarkScreen
import com.example.onlineshop.navController.modalScreens.ModalCategoriesScreen
import com.example.onlineshop.navController.modalScreens.ModalChangingPassScreen
import com.example.onlineshop.navController.modalScreens.ModalChosenClothes
import com.example.onlineshop.navController.modalScreens.ModalConfirmScreen
import com.example.onlineshop.navController.modalScreens.ModalFinalPayment
import com.example.onlineshop.navController.modalScreens.ModalHomeScreen
import com.example.onlineshop.navController.modalScreens.ModalInformationScreen
import com.example.onlineshop.navController.modalScreens.ModalLoginScreen
import com.example.onlineshop.navController.modalScreens.ModalMensShirtScreen
import com.example.onlineshop.navController.modalScreens.ModalMyAddressScreen
import com.example.onlineshop.navController.modalScreens.ModalMyOrdersScreen
import com.example.onlineshop.navController.modalScreens.ModalNotificationScreen
import com.example.onlineshop.navController.modalScreens.ModalProductScreen
import com.example.onlineshop.navController.modalScreens.ModalProfileScreen
import com.example.onlineshop.navController.modalScreens.ModalShoppingCartScreen
import com.example.onlineshop.navController.modalScreens.ModalSplashScreen
import com.example.onlineshop.navController.modalScreens.ModalUserInfoScreen
import com.example.onlineshop.navController.modalScreens.MyExperienceShoppingModal
import com.example.onlineshop.navController.onlineShopScreens.appScreens.CategoriesScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.ChangingPassScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.ChosenClothes
import com.example.onlineshop.navController.onlineShopScreens.appScreens.FinalPaymentScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.HomeScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.InformationScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MYNotificationsScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MensShirtScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MyAddressScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MyBookMarksScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MyExperienceShoppingScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.MyOrdersScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.ProductScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.ProfileScreen
import com.example.onlineshop.navController.onlineShopScreens.appScreens.ShoppingCartScreen
import com.example.onlineshop.navController.onlineShopScreens.authScreens.ConfirmCodeScreen
import com.example.onlineshop.navController.onlineShopScreens.authScreens.LoginScreen
import com.example.onlineshop.navController.onlineShopScreens.authScreens.SplashScreen
import com.example.onlineshop.navController.onlineShopScreens.authScreens.UserInfoScreen

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ModalSplashScreen
    ) {

        composable<ModalLoginScreen> {
            val args = it.toRoute<ModalLoginScreen>()
            LoginScreen(navController, email = args.email)
        }
        composable<ModalConfirmScreen> {
            val args = it.toRoute<ModalConfirmScreen>()
            ConfirmCodeScreen(navController, email = args.email)
        }
        composable<ModalHomeScreen> {
            HomeScreen(
                navController = navController
            )
        }
        composable<ModalUserInfoScreen> {
            UserInfoScreen(navController)
        }
        composable<ModalCategoriesScreen> {
            CategoriesScreen(navController)
        }
        composable<ModalChosenClothes> {
            val args = it.toRoute<ModalChosenClothes>()
            ChosenClothes(imgId = args.imgId, navController = navController)
        }
        composable<ModalMensShirtScreen> {
            val args = it.toRoute<ModalMensShirtScreen>()
            MensShirtScreen(imgId = args.imgId, navController = navController)
        }
        composable<ModalProfileScreen> {
            val args = it.toRoute<ModalProfileScreen>()
            ProfileScreen(navController = navController)
        }
        composable<ModalMyOrdersScreen> {
            val args = it.toRoute<ModalMyOrdersScreen>()
            MyOrdersScreen(navController = navController)
        }
        composable<ModalProductScreen> {
            val args = it.toRoute<ModalProductScreen>()
            ProductScreen(navController = navController)
        }
        composable<ModalBookMarkScreen> {
            val args = it.toRoute<ModalBookMarkScreen>()
            MyBookMarksScreen(navController)
        }
        composable<ModalSplashScreen> {
            SplashScreen(navController)
        }
        composable<ModalNotificationScreen> {
            MYNotificationsScreen(navController)
        }
        composable<ModalMyAddressScreen> {
            MyAddressScreen(navController)
        }
        composable<MyExperienceShoppingModal> {
            MyExperienceShoppingScreen(navController)
        }
        composable<ModalChangingPassScreen> {
            ChangingPassScreen(navController)
        }
        composable<ModalInformationScreen> {
            InformationScreen(navController)
        }
        composable<ModalShoppingCartScreen> {
            ShoppingCartScreen(navController)
        }
        composable<ModalFinalPayment> {
            FinalPaymentScreen(navController)
        }
    }
}