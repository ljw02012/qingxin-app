package com.qingxin.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.qingxin.app.R
import com.qingxin.app.ui.home.HomeScreen
import com.qingxin.app.ui.panic.PanicScreen
import com.qingxin.app.ui.settings.SettingsScreen
import com.qingxin.app.ui.stats.StatsScreen

private data class BottomItem(
    val route: String,
    val label: String,
    val iconRes: Int,
)

private val bottomItems = listOf(
    BottomItem("home", "首页", R.drawable.ic_home),
    BottomItem("stats", "统计", R.drawable.ic_stats),
    BottomItem("panic", "急救", R.drawable.ic_panic),
    BottomItem("settings", "设置", R.drawable.ic_settings),
)

@Composable
fun QingXinApp(viewModel: MainViewModel, state: MainUiState) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            GlassDock(
                selectedRoute = currentDestination?.hierarchy
                    ?.firstOrNull { dest -> bottomItems.any { it.route == dest.route } }?.route,
                dockLevel = state.settings.dockLevel,
                onSelect = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
            )
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding),
        ) {
            composable("home") {
                HomeScreen(
                    state = state,
                    viewModel = viewModel,
                    onOpenPanic = { navController.navigate("panic") },
                )
            }
            composable("stats") { StatsScreen(state = state, viewModel = viewModel) }
            composable("panic") {
                PanicScreen(
                    state = state,
                    onLogMood = { score -> viewModel.recordMood(score, "") },
                )
            }
            composable("settings") {
                SettingsScreen(state = state, viewModel = viewModel)
            }
        }
    }
}

/**
 * 悬浮液态玻璃 Dock 栏。
 * 半透明玻璃质感 = 双层渐变（玻璃底色 + 白色高光）+ 细描边 + 柔和投影；
 * 档位（0 紧凑 / 1 标准 / 2 宽大）控制尺寸与字重。
 */
@Composable
private fun GlassDock(
    selectedRoute: String?,
    dockLevel: Int,
    onSelect: (String) -> Unit,
) {
    val level = dockLevel.coerceIn(0, 2)
    val iconSize = listOf(20, 23, 27)[level].dp
    val verticalPadding = listOf(7, 10, 14)[level].dp
    val itemHPadding = listOf(11, 13, 16)[level].dp
    val labelStyle = when (level) {
        0 -> MaterialTheme.typography.labelSmall
        1 -> MaterialTheme.typography.labelMedium
        else -> MaterialTheme.typography.labelLarge
    }
    val shape = RoundedCornerShape(percent = 50)
    val dark = isSystemInDarkTheme()

    // 玻璃底色：上浅下深的半透明渐变
    val glassBrush = Brush.verticalGradient(
        listOf(
            MaterialTheme.colorScheme.surface.copy(alpha = if (dark) 0.66f else 0.80f),
            MaterialTheme.colorScheme.surface.copy(alpha = if (dark) 0.50f else 0.62f),
        )
    )
    // 顶部高光，模拟玻璃反光
    val sheenBrush = Brush.verticalGradient(
        listOf(
            Color.White.copy(alpha = if (dark) 0.10f else 0.30f),
            Color.White.copy(alpha = 0.00f),
        )
    )
    val edgeColor = Color.White.copy(alpha = if (dark) 0.16f else 0.45f)

    Row(
        modifier = Modifier
            .navigationBarsPadding()
            .padding(horizontal = 18.dp, vertical = 10.dp)
            .shadow(elevation = 22.dp, shape = shape, clip = false)
            .background(glassBrush, shape)
            .background(sheenBrush, shape)
            .border(1.dp, edgeColor, shape)
            .padding(horizontal = 6.dp, vertical = verticalPadding),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        bottomItems.forEach { item ->
            GlassDockItem(
                item = item,
                selected = selectedRoute == item.route,
                iconSize = iconSize,
                labelStyle = labelStyle,
                horizontalPadding = itemHPadding,
                showLabel = level > 0,
                onSelect = { onSelect(item.route) },
            )
        }
    }
}

@Composable
private fun GlassDockItem(
    item: BottomItem,
    selected: Boolean,
    iconSize: androidx.compose.ui.unit.Dp,
    labelStyle: androidx.compose.ui.text.TextStyle,
    horizontalPadding: androidx.compose.ui.unit.Dp,
    showLabel: Boolean,
    onSelect: () -> Unit,
) {
    val contentColor = if (selected) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(CircleShape)
            .background(
                if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.9f)
                else Color.Transparent
            )
            .clickable(onClick = onSelect)
            .padding(horizontal = horizontalPadding, vertical = 6.dp),
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(item.iconRes),
            contentDescription = item.label,
            tint = contentColor,
            modifier = Modifier.size(iconSize),
        )
        if (showLabel) {
            Text(
                text = item.label,
                style = labelStyle,
                color = contentColor,
            )
        }
    }
}
