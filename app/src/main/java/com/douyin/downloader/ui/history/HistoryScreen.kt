package com.douyin.downloader.ui.history

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.douyin.downloader.ui.components.EmptyMessage
import com.douyin.downloader.ui.components.PageHeading
import com.douyin.downloader.ui.home.HomeViewModel

@Composable
fun HistoryScreen(viewModel: HomeViewModel, onNavigateToHome: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp)) {
        PageHeading("解析历史") {
            if (state.history.isNotEmpty()) {
                IconButton(onClick = viewModel::onClearHistory) {
                    Icon(Icons.Outlined.Delete, contentDescription = "清空解析历史")
                }
            }
        }
        if (state.history.isEmpty()) {
            EmptyMessage("暂无解析记录", "解析成功的内容会显示在这里。")
        } else {
            LazyColumn(contentPadding = PaddingValues(bottom = 16.dp)) {
                items(state.history, key = { "${it.id}_${it.type}" }) { entry ->
                    val type = when (entry.type) {
                        "video" -> "视频"
                        "image" -> "图文"
                        "animated" -> "动图"
                        else -> entry.type
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().clickable {
                            viewModel.onHistoryItemClicked(entry)
                            onNavigateToHome()
                        }.padding(vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        AsyncImage(entry.cover, null, Modifier.size(50.dp).clip(MaterialTheme.shapes.small)
                            .background(MaterialTheme.colorScheme.surfaceContainer), contentScale = ContentScale.Crop)
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(entry.title.ifBlank { "无标题" }, style = MaterialTheme.typography.titleMedium,
                                maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Text(if (entry.author.isBlank()) type else "$type · @${entry.author}",
                                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        Icon(Icons.AutoMirrored.Outlined.KeyboardArrowRight, contentDescription = null)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}
