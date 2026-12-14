package com.auditive.com.ui.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LegalPage(title: String, onBack: () -> Unit, body: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
        ) {
            body()
        }
    }
}

@Composable
private fun Heading(text: String) {
    Spacer(Modifier.height(16.dp))
    Text(text, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(4.dp))
}

@Composable
private fun Body(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

@Composable
fun PrivacyPolicyScreen(onBack: () -> Unit) {
    LegalPage("Privacy Policy", onBack) {
        Body("Last updated: 14 December 2026. Auditive is made by Reejan.")
        Heading("What is stored on your device")
        Body(
            "Your account email and a salted PBKDF2 hash of your password (never the password itself) " +
                "are kept in the app-private account database. Playlists, likes, listening history, " +
                "downloads, settings and cached artwork stay in the app's local storage.",
        )
        Heading("What leaves your device")
        Body(
            "Only when you use an online feature: YouTube Music, Spotify, Last.fm, lyrics providers, " +
                "Discord Rich Presence, or when you open one of my links. Auditive does not run a " +
                "cloud account server, so songs and playlists are not synced to a server by default.",
        )
        Heading("Backups")
        Body(
            "Backups are files you create and choose where to store. They can contain account and " +
                "session data, so keep them private. Use Settings > Backup & Restore to export or load one.",
        )
        Heading("Permissions")
        Body(
            "Internet, notifications, media playback, and 'Display over other apps' for the Dynamic Island. " +
                "Each permission is requested only when the matching feature needs it.",
        )
        Heading("Your choices")
        Body(
            "You can sign out, revoke permissions in Android settings, or use 'Clear all data' to remove the " +
                "local database (including the account row) and delete any backup files you exported.",
        )
        Heading("Children")
        Body("Auditive is not directed at children under 13.")
        Heading("Contact")
        Body(
            "GitHub: github.com/ReejanOpYT · Discord: reejan.exe · Instagram: ik.reejan.exe. " +
                "I do not sell personal data.",
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun LegalNoticeScreen(onBack: () -> Unit) {
    LegalPage("Legal Notice", onBack) {
        Body("Auditive © 2026 Reejan. All branding and changes by Reejan.")
        Heading("Open-source base")
        Body(
            "Auditive is built from LastWave Native, licensed under the GNU General Public License " +
                "v3.0 (GPL-3.0). The corresponding source is available at github.com/ReejanOpYT/Auditive " +
                "(branch auditive-source). Bundled libraries keep their own licenses; see the LICENSE " +
                "file in the repository.",
        )
        Heading("No affiliation")
        Body(
            "Auditive is not affiliated with YouTube, Google, Spotify, Apple, Last.fm, Discord, " +
                "Instagram or any other service mentioned in the app. All trademarks belong to their owners.",
        )
        Heading("No warranty")
        Body(
            "The app is provided 'as is', without warranty of any kind. Streaming and downloading " +
                "content may be subject to third-party terms of service; you are responsible for how you use it.",
        )
        Heading("Contact")
        Body(
            "GitHub: github.com/ReejanOpYT · Discord: reejan.exe · Instagram: ik.reejan.exe",
        )
        Spacer(Modifier.height(24.dp))
    }
}
