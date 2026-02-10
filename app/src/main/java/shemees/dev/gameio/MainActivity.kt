package shemees.dev.gameio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import shemees.dev.gameio.design_system.GameIOTheme
import shemees.dev.gameio.presentation.navigation.AppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GameIOTheme {
                AppNavigation()
            }
        }
    }
}
