package ortega.adolfo.practicaautentificacionortegaadolfo

import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.home.HomeScreen
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.initial.InitialScreen
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.login.LoginScreen
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.signup.SignupScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {
    val startDestination = if (auth.currentUser != null) "home" else "initial"

    NavHost(navController = navHostController, startDestination = startDestination){
        composable("initial"){
            InitialScreen(
                navigateToLogin = {navHostController.navigate("login")},
                navigateToSignUp = {navHostController.navigate("signup")}
            )
        }
        composable("login") {
            LoginScreen(auth) {
                navHostController.navigate("home") {
                    popUpTo("initial") { inclusive = true }
                }
            }
        }
        composable("signup") {
            SignupScreen(auth)
        }
        composable("home") {
            HomeScreen()
        }
    }
}
