package com.example.idroid

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.idroid.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )

        setContent {
            val ctx = LocalContext.current
            var locked by remember { mutableStateOf(true) }
            var drawerOpen by remember { mutableStateOf(false) }
            var apps by remember { mutableStateOf<List<InstalledApp>>(emptyList()) }
            var dock by remember { mutableStateOf<List<String>>(emptyList()) }

            LaunchedEffect(Unit) {
                apps = AppRepository.loadInstalledApps(ctx)
                dock = Prefs.getDock(ctx)
            }

            Surface(modifier = Modifier.fillMaxSize()) {
                when {
                    locked -> LockScreen(onUnlock = { locked = false })

                    drawerOpen -> AppDrawer(
                        apps = apps,
                        onLaunch = { app ->
                            AppRepository.launch(ctx, app.packageName)
                            drawerOpen = false
                        },
                        onClose = { drawerOpen = false }
                    )

                    else -> HomeScreen(
                        allApps = apps,
                        dockPackages = dock,
                        onLaunch = { app ->
                            AppRepository.launch(ctx, app.packageName)
                        },
                        onOpenDrawer = { drawerOpen = true }
                    )
                }
            }
        }
    }
}
