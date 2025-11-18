package cl.tuorg.tuapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import cl.tuorg.tuapp.nav.AppNavGraph
import cl.tuorg.tuapp.ui.theme.AppIotComposeTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private var keepSplash = true // condición para mantener el splash visible

    override fun onCreate(savedInstanceState: Bundle?) {
        // 1) Instala el Splash antes de super.onCreate
        val splash = installSplashScreen()
        splash.setKeepOnScreenCondition { keepSplash }
        super.onCreate(savedInstanceState)

        // 2) Simula inicialización breve (ejemplo: esperar 1.2 segundos)
        lifecycleScope.launch {
            // Aquí puedes leer token, preferencias, etc.
            delay(1200L)
            keepSplash = false
        }

        // 3) Tu contenido Compose normal
        setContent {
            AppIotComposeTheme {
                AppNavGraph()
            }
        }
    }
}
