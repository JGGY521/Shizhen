package com.douyin.downloader.ui.settings

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.douyin.downloader.BuildConfig
import com.douyin.downloader.R
import com.douyin.downloader.ui.components.PageHeading

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 24.dp),
    ) {
        PageHeading("设置")
        Spacer(Modifier.height(22.dp))
        SectionLabel("外观")
        SettingsRow("显示模式", "跟随系统") {
            context.startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS))
        }
        HorizontalDivider()
        Spacer(Modifier.height(30.dp))
        SectionLabel("关于")
        Row(
            modifier = Modifier.padding(vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Image(painterResource(R.drawable.shizhen_mark), null, Modifier.size(44.dp))
            Column {
                Text("拾帧 Shizhen", style = MaterialTheme.typography.titleMedium)
                Text("v${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text("基于 QingZai v1.2.0 二次开发", style = MaterialTheme.typography.bodyMedium)
        Text("Copyright (c) 2026 Yuki · MIT License",
            modifier = Modifier.padding(top = 4.dp, bottom = 20.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        HorizontalDivider()
        SettingsRow("原项目与许可证", "QingZai · GitHub") {
            uriHandler.openUri("https://github.com/Yukioooooo0/QingZai/tree/v1.2.0")
        }
        HorizontalDivider()
    }
}

@Composable
private fun SectionLabel(label: String) {
    Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun SettingsRow(title: String, detail: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(detail, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, null)
    }
}
