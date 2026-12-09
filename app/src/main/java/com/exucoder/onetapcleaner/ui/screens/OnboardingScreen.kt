package com.exucoder.onetapcleaner.ui.screens

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    val context = LocalContext.current
    val notificationLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    val folderLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocumentTree()
    ) { uri: Uri? ->
        uri?.let {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 22.dp, vertical = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("1TAP CLEANER", style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("Your phone. Your files. Your privacy.",
            style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(
            "A free, offline cleaner. You stay in control: nothing is scanned or deleted until you choose to start.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        PermissionCard(
            title = "Usage access",
            detail = "Lets the app read per-app storage and cache size from Android. It does not let us read private app content.",
            action = "Open usage access settings",
            onClick = {
                runCatching {
                    context.startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
                }
            }
        )

        PermissionCard(
            title = "Accessibility service",
            detail = "In a later phase, an optional accessibility service will automate supported system Settings screens for cache clearing. It is not enabled or declared in this Phase 1 build.",
            action = null,
            onClick = {}
        )

        PermissionCard(
            title = "Notifications",
            detail = "Optional alerts for storage thresholds and scheduled cleaning results. You can keep notifications disabled.",
            action = if (Build.VERSION.SDK_INT >= 33) "Allow notifications" else "Not required on this Android version",
            onClick = {
                if (Build.VERSION.SDK_INT >= 33) {
                    notificationLauncher.launch(android.Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        )

        PermissionCard(
            title = "Choose folders (SAF)",
            detail = "Grant access only to folders you select, such as Downloads or an SD card. You can revoke access in Android settings.",
            action = "Choose a folder",
            onClick = { folderLauncher.launch(null) }
        )

        PermissionCard(
            title = "Installed apps list",
            detail = "The app declares QUERY_ALL_PACKAGES so it can show your installed apps. The list remains on this device and is never uploaded.",
            action = null,
            onClick = {}
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Privacy promise", fontWeight = FontWeight.Bold)
                Text("No INTERNET permission. No ads. No analytics SDK. No account. No data collection. Logs and settings stay local.")
            }
        }

        Spacer(Modifier.height(4.dp))
        Button(onClick = onContinue, modifier = Modifier.fillMaxWidth().height(52.dp)) {
            Text("Continue")
        }
        OutlinedButton(onClick = onContinue, modifier = Modifier.fillMaxWidth().height(48.dp)) {
            Text("Review permissions later")
        }
        Text(
            "You can change permissions at any time in Android Settings. File deletion will always require review and confirmation.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PermissionCard(
    title: String,
    detail: String,
    action: String?,
    onClick: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(detail, style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (action != null) {
                OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth().height(48.dp)) {
                    Text(action)
                }
            }
        }
    }
}
