package dev.adamstott.showreel.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import androidx.tv.material3.Text
import dev.adamstott.showreel.BuildConfig

/**
 * Placeholder home screen. Milestone 1 replaces this with the channel list,
 * "add to home screen" buttons, "refresh now" and the last refresh status.
 */
@Composable
fun HomeScreen() {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(48.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Showreel", style = MaterialTheme.typography.displayMedium)
            Text(
                "Custom channels for your TV home screen. Version ${BuildConfig.VERSION_NAME}",
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}
