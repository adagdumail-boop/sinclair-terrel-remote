package pl.sinclair.terrelremote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.view.WindowCompat
import pl.sinclair.terrelremote.ui.RemoteScreen
import pl.sinclair.terrelremote.ui.RemoteViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: RemoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val uiState by viewModel.uiState.collectAsState()
            val isDark = uiState.isDarkMode

            SideEffect {
                @Suppress("DEPRECATION")
                window.statusBarColor = (if (isDark) Color(0xFF0B1017) else Color(0xFFEEF2F6)).toArgb()
                WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = !isDark
            }

            val scheme = if (isDark) {
                darkColorScheme(
                    primary = Color(0xFF58A6FF),
                    background = Color(0xFF0B1017),
                    surface = Color(0xFF151C26),
                    onSurface = Color(0xFFF1F5F9)
                )
            } else {
                lightColorScheme(
                    primary = Color(0xFF1F6FEB),
                    background = Color(0xFFEEF2F6),
                    surface = Color(0xFFFFFFFF),
                    onSurface = Color(0xFF1E293B)
                )
            }

            MaterialTheme(colorScheme = scheme) {
                RemoteScreen(viewModel = viewModel)
            }
        }
    }
}
