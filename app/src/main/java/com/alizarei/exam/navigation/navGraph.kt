package com.alizarei.exam.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alizarei.exam.ui.authScreens.ConfirmCodeScreen
import com.alizarei.exam.ui.authScreens.LoginScreen
import com.alizarei.exam.ui.authScreens.SplashScreen
import com.alizarei.exam.ui.authScreens.UserInfoScreen
import com.alizarei.exam.ui.screen.CategoriesScreen
import com.alizarei.exam.ui.screen.ChangingPassScreen
import com.alizarei.exam.ui.screen.ChosenClothes
import com.alizarei.exam.ui.screen.FinalPaymentScreen
import com.alizarei.exam.ui.screen.HomeScreen
import com.alizarei.exam.ui.screen.InformationScreen
import com.alizarei.exam.ui.screen.MYNotificationsScreen
import com.alizarei.exam.ui.screen.MensShirtScreen
import com.alizarei.exam.ui.screen.MyAddressScreen
import com.alizarei.exam.ui.screen.MyBookMarksScreen
import com.alizarei.exam.ui.screen.MyExperienceShoppingScreen
import com.alizarei.exam.ui.screen.MyOrdersScreen
import com.alizarei.exam.ui.screen.ProductScreen
import com.alizarei.exam.ui.screen.ProfileScreen
import com.alizarei.exam.ui.screen.ShoppingCartScreen
import com.alizarei.exam.ui.screen.TestScreen


@Composable
fun NavGraph(){

    val navController = rememberNavController()


    NavHost(navController = navController,
        startDestination = Screens.SplashScreen.rout) {

        composable(Screens.SplashScreen.rout) { SplashScreen(navController) }
        composable(Screens.CategoriesScreen.rout) { CategoriesScreen(navController) }
        composable(Screens.LoginScreen.rout) { LoginScreen(navController) }
        composable(Screens.ConfirmCodeScreen.rout) { ConfirmCodeScreen(navController) }
        composable(Screens.HomeScreen.rout) { HomeScreen(navController = navController) }
        composable(Screens.ProductScreen.rout) { ProductScreen(navController = navController) }
        composable(Screens.UserInfoScreen.rout) { UserInfoScreen(navController) }
        composable(Screens.ChosenClothes.rout) { ChosenClothes(navController = navController) }
        composable(Screens.MensShirtScreen.rout) { MensShirtScreen( navController = navController) }
        composable(Screens.ProfileScreen.rout) { ProfileScreen(navController = navController) }
        composable(Screens.MyOrdersScreen.rout) { MyOrdersScreen(navController = navController) }
        composable(Screens.MyBookMarksScreen.rout) { MyBookMarksScreen(navController) }
        composable(Screens.MYNotificationsScreen.rout) { MYNotificationsScreen(navController) }
        composable(Screens.MyAddressScreen.rout) { MyAddressScreen(navController) }
        composable(Screens.MyExperienceShoppingScreen.rout) { MyExperienceShoppingScreen(navController) }
        composable(Screens.ChangingPassScreen.rout) { ChangingPassScreen(navController) }
        composable(Screens.InformationScreen.rout) { InformationScreen(navController) }
        composable(Screens.ShoppingCartScreen.rout) { ShoppingCartScreen(navController) }
        composable(Screens.FinalPaymentScreen.rout) { FinalPaymentScreen(navController) }
        composable ( Screens.TestScreen.rout ){ TestScreen(navController) }





    }
}