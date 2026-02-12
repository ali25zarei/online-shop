package com.alizarei.exam.navigation

sealed class Screens (val rout : String){

    object SplashScreen : Screens("splash_screen")
    object HomeScreen : Screens("Home_Screen")
    object LoginScreen : Screens("Login_Screen")
    object ProductScreen : Screens("Product_Screen")
    object ConfirmCodeScreen : Screens("Confirm_Code_Screen")
    object CategoriesScreen : Screens("Categories_Screen")
    object UserInfoScreen : Screens("User_InfoScreen")
    object ProfileScreen : Screens("Profile_Screen")
    object ChosenClothes : Screens("Chosen_Clothes")
    object MensShirtScreen : Screens("Mens_Shirt_Screen")
    object MyOrdersScreen : Screens("My_Orders_Screen")
    object MyBookMarksScreen : Screens("My_BookMarks_Screen")
    object MYNotificationsScreen : Screens("My_Notifications_Screen")
    object MyAddressScreen : Screens("My_Address_Screen")
    object MyExperienceShoppingScreen : Screens("My_Experience_Shopping_Screen")
    object ChangingPassScreen : Screens("Changing_Pass_Screen")
    object InformationScreen : Screens("Information_Screen")
    object ShoppingCartScreen : Screens("Shopping_Cart_Screen")
    object FinalPaymentScreen : Screens("Final_Payment_Screen")
    object TestScreen : Screens("test")





}