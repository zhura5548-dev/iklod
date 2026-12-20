package com.example.idroid.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.idroid.InstalledApp

@Composable
fun HomeScreen(
    allApps: List<InstalledApp>,
    dockPackages: List<String>,
    onLaunch: (InstalledApp) -> Unit,
    onOpenDrawer: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFFDFE9F5), Color(0xFFF2F2F7)))
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 40.dp, start = 16.dp, end = 16.dp, bottom = 160.dp)
        ) {
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Москва", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                        Text("+18°", fontSize = 48.sp, fontWeight = FontWeight.Thin)
                        Text("Ясно", fontSize = 13.sp, color = IOS27Colors.TextSecondary)
                    }
                    Icon(
                        imageVector = Icons.Filled.WbSunny,
                        contentDescription = null,
                        tint = Color(0xFFFF9500),
                        modifier = Modifier.size(56.dp)
                    )
                }
            }

            Spacer(Modifier.height(18.dp))

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "Пятница",
                    fontSize = 13.sp,
                    color = Color(0xFFFF3B30),
                    fontWeight = FontWeight.SemiBold
                )
                Text("18", fontSize = 40.sp, fontWeight = FontWeight.Bold)
                Text(
                    "Установлено приложений: ${'$'}{allApps.size}",
                    fontSize = 13.sp,
                    color = IOS27Colors.TextSecondary
                )
            }

            Spacer(Modifier.height(24.dp))

            val top = allApps.take(12)
            top.chunked(4).forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    row.forEach { app ->
                        RealAppIcon(
                            drawable = app.icon,
                            label = app.label,
                            onClick = { onLaunch(app) }
                        )
                    }
                    repeat(4 - row.size) { Spacer(Modifier.width(60.dp)) }
                }
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            RealDock(
                allApps = allApps,
                dockPackages = dockPackages,
                onLaunch = onLaunch,
                onOpenDrawer = onOpenDrawer
            )
        }
    }
}
