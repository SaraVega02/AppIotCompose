package cl.tuorg.tuapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import cl.tuorg.tuapp.data.remote.dto.UserDto
import cl.tuorg.tuapp.screens.login.AuthState
import cl.tuorg.tuapp.screens.login.AuthViewModel
import cl.tuorg.tuapp.ui.theme.AppIotComposeTheme

@Composable
fun LoginContent(authState: AuthState, onLogout: () -> Unit ) {
    Column( modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mostrar datos del usuario si están disponibles
        if (authState is AuthState.Authenticated) {
            val user = (authState as AuthState.Authenticated).user
            Text("Bienvenido ${user.name}", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(20.dp))
        }
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar sesión")
        }
    }
}
@Composable
fun HomeScreen(
    vm: AuthViewModel = viewModel(),
    onLogoutDone: () -> Unit
) {
    val authState by vm.authState.collectAsState()
    // Si después de logout el estado cambia a Unauthenticated, navegar
    LaunchedEffect(authState) {
        if (authState is AuthState.Unauthenticated) {
            onLogoutDone()
        }
    }
    LoginContent(
        authState = authState,
        onLogout = { vm.logout() }
    )
}
@Composable
fun HomeContentPreviewUI(
    authState: AuthState,
    onLogout: () -> Unit = {}
) {
    LoginContent(
        authState = authState,
        onLogout = onLogout
    )
}
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    AppIotComposeTheme {
        HomeContentPreviewUI(
            authState = AuthState.Authenticated(
                user = UserDto(
                    id = 1,
                    name = "Javier Ahumada",
                    email = "javier@example.com"
                )
            )
        )
    }
}

