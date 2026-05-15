package com.example.karunadavanya

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, @StringRes val resourceId: Int, val icon: ImageVector) {
    object Home : Screen("home", R.string.nav_home, Icons.Default.Home)
    object Wiki : Screen("wiki", R.string.nav_wiki, Icons.Default.Search)
    object Alerts : Screen("alerts", R.string.nav_alerts, Icons.Default.Notifications)
    object Safety : Screen("safety", R.string.nav_safety, Icons.Default.Info)
    object Sounds : Screen("sounds", R.string.nav_sounds, Icons.Default.PlayArrow)
    
    // Non-bottom bar screens
    object AlertDetail : Screen("alert_detail/{alertId}", R.string.nav_alerts, Icons.Default.Notifications) {
        fun createRoute(alertId: String) = "alert_detail/$alertId"
    }
}
