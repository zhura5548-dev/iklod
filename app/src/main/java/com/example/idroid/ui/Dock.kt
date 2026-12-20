package com.example.idroid.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.idroid.InstalledApp

@Composable
fun RealDock(
    allApps: List<InstalledApp>,
    dockPackages: List<String>,
    onLaunch: (InstalledApp) -> Unit,
    onOpenDrawer: () -> Unit
) {
    val ctx = LocalContext.current
    val dockApps = dockPackages.mapNotNull { pkg ->
        allApps.find { it.packageName == pkg }
    }.take(4)
    // Если известных пакетов меньше четырёх — добираем первыми из списка
    val filler = allApps
        .filter { app -> dockApps.none { it.packageName == app.packageName } }
        .take(4 - dockApps.size)
    val finalDock = dockApps + filler

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        PageDots(count = 2, current = 0)
        Dock {
            finalDock.forEach { app ->
                RealAppIcon(
                    drawable = app.icon,
                    label = app.label,
                    onClick = { onLaunch(app) }
                )
            }
            RealAppIcon(
                drawable = ctx.packageManager.defaultActivityIcon,
                label = "Ещё",
                onClick = onOpenDrawer
            )
        }
    }
}
