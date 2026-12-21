package dev.adamstott.showreel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dev.adamstott.showreel.ui.HomeScreen
import dev.adamstott.showreel.ui.ShowreelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShowreelTheme {
                HomeScreen()
            }
        }
    }
}
