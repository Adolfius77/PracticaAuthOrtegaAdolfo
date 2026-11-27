package ortega.adolfo.practicaautentificacionortegaadolfo

import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.initial.InitialScreen
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.login.LoginScreen
import ortega.adolfo.practicaautentificacionortegaadolfo.presentation.signup.SignupScreen

@Composable
fun NavigationWrapper(navHostController: NavHostController, auth: FirebaseAuth) {
    NavHost(navController = navHostController, startDestination = "initial"){
        composable("initial"){
            InitialScreen(
                navigateToLogin = {navHostController.navigate("logIn")},
                navigateToSignUp = {navHostController.navigate("SigUp")}
            )
        }
        composable("login") {
            LoginScreen(
                auth
            )
        }
        composable("signup") {
            SignupScreen(auth)
        }
    }
}
