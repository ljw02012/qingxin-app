package com.qingxin.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.qingxin.app.data.ThemeMode
import com.qingxin.app.ui.AppViewModelProvider
import com.qingxin.app.ui.MainViewModel
import com.qingxin.app.ui.QingXinApp
import com.qingxin.app.ui.theme.QingXinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel(factory = AppViewModelProvider.Factory)
            val state by viewModel.uiState.collectAsStateWithLifecycle()

            val darkTheme = when (state.settings.themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            QingXinTheme(
                darkTheme = darkTheme,
                dynamicColor = state.settings.dynamicColor,
                seed = com.qingxin.app.ui.theme.ThemeSeed.of(state.settings.themeSeed),
            ) {
                QingXinApp(viewModel = viewModel, state = state)
            }
        }
    }
}
