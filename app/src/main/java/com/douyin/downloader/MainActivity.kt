package com.douyin.downloader

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.douyin.downloader.ui.navigation.AppNavigation
import com.douyin.downloader.ui.theme.ShizhenTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private var pendingSharedUrl by mutableStateOf<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        pendingSharedUrl = if (savedInstanceState == null) sharedUrl(intent)
            else savedInstanceState.getString("pendingSharedUrl")
        setContent {
            ShizhenTheme {
                AppNavigation(pendingSharedUrl, onShareConsumed = { pendingSharedUrl = null })
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        pendingSharedUrl = sharedUrl(intent)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putString("pendingSharedUrl", pendingSharedUrl)
        super.onSaveInstanceState(outState)
    }

    private fun sharedUrl(intent: Intent): String? =
        if (intent.action == Intent.ACTION_SEND && intent.type == "text/plain") {
            intent.getStringExtra(Intent.EXTRA_TEXT)
        } else {
            null
        }
}
