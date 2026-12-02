package com.douyin.downloader.ui.downloads

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.douyin.downloader.ui.components.EmptyMessage
import com.douyin.downloader.ui.components.PageHeading
import com.douyin.downloader.ui.home.HomeViewModel
import com.douyin.downloader.ui.home.HomeViewModel.TaskStatus
import java.text.DateFormat
import java.util.Date

@Composable
fun DownloadsScreen(viewModel: HomeViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val activeTasks = state.downloadTasks.filter { it.status == TaskStatus.PENDING || it.status == TaskStatus.DOWNLOADING }
    val history = state.downloadHistory

    Column(Modifier.fillMaxSize().padding(horizontal = 24.dp)) {
        PageHeading("下载管理") {
            if (history.isNotEmpty()) {
                IconButton(onClick = viewModel::onClearDownloadHistory) {
                    Icon(Icons.Outlined.Delete, contentDescription = "清空下载记录")
                }
            }
        }
        if (activeTasks.isEmpty() && history.isEmpty()) {
            EmptyMessage("暂无下载任务", "保存的媒体可在系统相册中查看。")
        } else {
            LazyColumn(contentPadding = PaddingValues(bottom = 16.dp)) {
                if (activeTasks.isNotEmpty()) {
                    item {
                        Text("进行中", Modifier.padding(top = 20.dp, bottom = 6.dp),
                            style = MaterialTheme.typography.labelLarge)
                    }
                    items(activeTasks, key = { "active_${it.id}" }) { task ->
                        val progress = task.progress
                        val detail = when {
                            task.status == TaskStatus.PENDING -> "等待中"
                            progress == null -> "下载中"
                            else -> "${(progress * 100).toInt()}%"
                        }
                        DownloadRow(task.name, detail, Icons.Outlined.KeyboardArrowDown) {
                            if (task.status == TaskStatus.DOWNLOADING) {
                                if (progress == null) {
                                    LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 8.dp))
                                } else {
                                    LinearProgressIndicator({ progress }, Modifier.fillMaxWidth().padding(top = 8.dp))
                                }
                            }
                        }
                    }
                }
                if (history.isNotEmpty()) {
                    item {
                        Text("下载记录", Modifier.padding(top = 20.dp, bottom = 6.dp),
                            style = MaterialTheme.typography.labelLarge)
                    }
                    items(history, key = { "history_${it.id}" }) { entity ->
                        val failed = entity.status == "ERROR"
                        val time = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT).format(Date(entity.timestamp))
                        val detail = if (failed) entity.error.orEmpty().ifBlank { "下载失败" } else "已保存 · $time"
                        DownloadRow(entity.name, detail, if (failed) Icons.Outlined.Info else Icons.Outlined.Check, failed)
                    }
                }
            }
        }
    }
}

@Composable
private fun DownloadRow(
    name: String,
    detail: String,
    icon: ImageVector,
    failed: Boolean = false,
    progress: @Composable () -> Unit = {},
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 15.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.padding(top = 2.dp).size(21.dp),
            tint = if (failed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface)
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(name, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(detail, style = MaterialTheme.typography.bodySmall,
                color = if (failed) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant)
            progress()
        }
    }
    HorizontalDivider()
}
