package com.douyin.downloader.ui.home

import android.content.ClipboardManager
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.douyin.downloader.R
import com.douyin.downloader.data.model.ContentInfo

@Composable
fun HomeScreen(viewModel: HomeViewModel, onNavigateToDownloads: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val info = state.contentInfo

    fun parse() {
        if (state.inputUrl.isNotBlank() && !state.isLoading) {
            focusManager.clearFocus()
            viewModel.onParse()
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Row(
                    Modifier.fillMaxWidth().heightIn(min = 72.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Image(painterResource(R.drawable.shizhen_mark), null, Modifier.size(32.dp))
                    Text("拾帧", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.weight(1f))
                    Text("SHIZHEN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                HorizontalDivider()
            }
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(Modifier.padding(top = if (info == null) 32.dp else 10.dp, bottom = 10.dp)) {
                if (info == null) {
                    Text("解析抖音链接", style = MaterialTheme.typography.displaySmall)
                    Text("保存视频、图文和动图到相册。", modifier = Modifier.padding(top = 6.dp, bottom = 28.dp),
                        style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("分享链接", modifier = Modifier.weight(1f), style = MaterialTheme.typography.labelLarge)
                    TextButton(
                        enabled = !state.isLoading,
                        onClick = {
                            val clipboard = context.getSystemService(ClipboardManager::class.java)
                            val clip = clipboard.primaryClip
                            if (clip != null && clip.itemCount > 0) {
                                val text = clip.getItemAt(0).coerceToText(context)?.toString().orEmpty()
                                if (text.isNotBlank()) viewModel.onUrlChanged(text)
                            }
                        },
                    ) { Text("粘贴") }
                }
                OutlinedTextField(
                    value = state.inputUrl,
                    onValueChange = viewModel::onUrlChanged,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("输入链接或粘贴分享文案") },
                    trailingIcon = if (state.inputUrl.isEmpty()) null else {
                        { IconButton(onClick = { viewModel.onUrlChanged("") }) {
                            Icon(Icons.Outlined.Close, contentDescription = "清除链接")
                        } }
                    },
                    enabled = !state.isLoading,
                    isError = state.error != null,
                    minLines = 2,
                    maxLines = 3,
                    shape = MaterialTheme.shapes.medium,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { parse() }),
                )
                Button(
                    onClick = { parse() },
                    enabled = state.inputUrl.isNotBlank() && !state.isLoading,
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp).heightIn(min = 48.dp),
                    shape = MaterialTheme.shapes.medium,
                ) { Text(if (state.isLoading) "正在解析" else "解析链接") }
                AnimatedVisibility(state.isLoading, enter = fadeIn(), exit = fadeOut()) {
                    LinearProgressIndicator(Modifier.fillMaxWidth().padding(top = 12.dp))
                }
                state.error?.let {
                    Text(it, modifier = Modifier.padding(top = 12.dp),
                        color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        when (info) {
            is ContentInfo.Video -> item(span = { GridItemSpan(maxLineSpan) }) {
                VideoResult(info, "视频", "下载视频") {
                    viewModel.onDownloadVideo()
                    onNavigateToDownloads()
                }
            }
            is ContentInfo.Animated -> if (info.videoUrl.isNotEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) {
                    VideoResult(info, "动图", "下载视频（含音乐）") {
                        viewModel.onMergeAnimatedVideo()
                        onNavigateToDownloads()
                    }
                }
            }
            else -> Unit
        }

        val images = when (info) {
            is ContentInfo.ImageGallery -> info.images
            is ContentInfo.Animated -> info.images
            else -> emptyList()
        }
        if (info != null && images.isNotEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column {
                    if (info is ContentInfo.Animated && info.videoUrl.isNotEmpty()) {
                        Text("关联图片 · ${images.size} 张", style = MaterialTheme.typography.titleMedium)
                    } else {
                        ResultDetails(info, "图文 · ${images.size} 张")
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                viewModel.onDownloadSelectedImages()
                                onNavigateToDownloads()
                            },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = MaterialTheme.shapes.medium,
                            enabled = state.selectedImages.isNotEmpty(),
                        ) { Text("下载所选 (${state.selectedImages.size})") }
                        TextButton(onClick = viewModel::onSelectAll) {
                            Text(if (state.selectedImages.size == images.size) "取消全选" else "全选")
                        }
                    }
                }
            }
            itemsIndexed(images) { index, url ->
                ImageTile(url, index, index in state.selectedImages) { viewModel.onImageToggled(index) }
            }
        }
    }
}

@Composable
private fun ResultDetails(info: ContentInfo, type: String) {
    HorizontalDivider(Modifier.padding(bottom = 16.dp))
    Text("解析结果 · $type", style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant)
    Text(info.title.ifBlank { "无标题" }, modifier = Modifier.padding(top = 5.dp),
        style = MaterialTheme.typography.titleMedium, maxLines = 3, overflow = TextOverflow.Ellipsis)
    if (info.author.isNotBlank()) {
        Text("@${info.author}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Spacer(Modifier.height(12.dp))
}

@Composable
private fun VideoResult(info: ContentInfo, type: String, button: String, onDownload: () -> Unit) {
    Column {
        ResultDetails(info, type)
        Button(
            onClick = onDownload,
            modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
            shape = MaterialTheme.shapes.medium,
        ) { Text(button) }
        Box(
            Modifier.padding(top = 12.dp).fillMaxWidth().height(225.dp)
                .clip(MaterialTheme.shapes.medium).background(MaterialTheme.colorScheme.surfaceContainer),
            contentAlignment = Alignment.Center,
        ) {
            if (info.cover.isBlank()) {
                Icon(Icons.Outlined.PlayArrow, contentDescription = null, modifier = Modifier.size(32.dp))
            } else {
                AsyncImage(info.cover, "视频封面", Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
            }
        }
    }
}

@Composable
private fun ImageTile(url: String, index: Int, selected: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().aspectRatio(1f).clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.surfaceContainer)
            .toggleable(value = selected, role = Role.Checkbox, onValueChange = { onClick() }),
    ) {
        AsyncImage(url, "第 ${index + 1} 张图片", Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        Box(
            Modifier.align(Alignment.TopEnd).padding(7.dp).size(26.dp).clip(MaterialTheme.shapes.extraSmall)
                .background(if (selected) Color.White else Color(0xDD161616)),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Icon(Icons.Outlined.Check, contentDescription = null, modifier = Modifier.size(17.dp), tint = Color.Black)
            } else {
                Text("${index + 1}", color = Color.White, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
