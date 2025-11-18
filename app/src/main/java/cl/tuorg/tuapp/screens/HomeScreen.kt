package cl.tuorg.tuapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import cl.tuorg.tuapp.ui.theme.AppIotComposeTheme

@Composable
fun HomeScreen(nav: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "¡Hola, usuario!",
            fontSize = 26.sp
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { nav.popBackStack() }) {
            Text("Volver")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    AppIotComposeTheme {
        HomeScreen(nav = rememberNavController())
    }
}
