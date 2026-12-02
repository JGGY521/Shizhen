package com.douyin.downloader.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.union
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.douyin.downloader.R
import com.douyin.downloader.ui.downloads.DownloadsScreen
import com.douyin.downloader.ui.history.HistoryScreen
import com.douyin.downloader.ui.home.HomeScreen
import com.douyin.downloader.ui.home.HomeViewModel
import com.douyin.downloader.ui.settings.SettingsScreen

private enum class Screen(val route: String, val label: String, val icon: ImageVector? = null) {
    Home("home", "解析", Icons.Outlined.Search),
    Downloads("downloads", "下载"),
    History("history", "历史", Icons.Outlined.DateRange),
    Settings("settings", "设置", Icons.Outlined.Settings),
}

@Composable
fun AppNavigation(sharedUrl: String?, onShareConsumed: () -> Unit) {
    val navController = rememberNavController()
    val viewModel: HomeViewModel = hiltViewModel()
    val entry by navController.currentBackStackEntryAsState()
    val keyboardVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0

    fun navigate(screen: Screen) {
        navController.navigate(screen.route) {
            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    LaunchedEffect(sharedUrl, entry != null) {
        if (entry != null && !sharedUrl.isNullOrBlank()) {
            navigate(Screen.Home)
            viewModel.onPaste(sharedUrl)
            onShareConsumed()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal)
            .union(WindowInsets.ime),
        bottomBar = {
            if (!keyboardVisible) {
                Column {
                    HorizontalDivider()
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom),
                    ) {
                        Screen.entries.forEach { screen ->
                            NavigationBarItem(
                                icon = {
                                    val icon = screen.icon
                                    if (icon == null) {
                                        Icon(painterResource(R.drawable.ic_shizhen_download), contentDescription = null)
                                    } else {
                                        Icon(icon, contentDescription = null)
                                    }
                                },
                                label = { Text(screen.label) },
                                selected = entry?.destination?.route == screen.route,
                                onClick = { navigate(screen) },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                ),
                            )
                        }
                    }
                }
            }
        },
    ) { padding ->
        Box(Modifier.fillMaxWidth().padding(padding), contentAlignment = Alignment.TopCenter) {
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = Modifier.widthIn(max = 620.dp).fillMaxWidth(),
            ) {
                composable(Screen.Home.route) {
                    HomeScreen(viewModel, onNavigateToDownloads = { navigate(Screen.Downloads) })
                }
                composable(Screen.Downloads.route) { DownloadsScreen(viewModel) }
                composable(Screen.History.route) {
                    HistoryScreen(viewModel, onNavigateToHome = { navigate(Screen.Home) })
                }
                composable(Screen.Settings.route) { SettingsScreen() }
            }
        }
    }
}
