package top.xing2387.mihotier.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import top.xing2387.mihotier.core.util.WifiStatus
import top.xing2387.mihotier.ui.theme.AppTheme
import top.xing2387.mihotier.ui.theme.appTextFieldColors

@Composable
internal fun NetworkCardSwitchItem(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    enabled: Boolean = true,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (enabled) Modifier.clickable { onCheckedChange(!checked) } else Modifier)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (enabled) AppTheme.colors.textPrimary else AppTheme.colors.textMuted
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = subtitle,
                fontSize = 12.5.sp,
                color = AppTheme.colors.textSecondary,
                lineHeight = 17.sp
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Switch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = AppTheme.colors.brandPrimary,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = AppTheme.colors.innerBorder
            )
        )
    }
}

@Composable
internal fun NetworkCardNavigationItem(
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = iconTint,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppTheme.colors.textPrimary
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = subtitle,
                fontSize = 12.5.sp,
                color = AppTheme.colors.textSecondary,
                lineHeight = 17.sp
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
            contentDescription = "Select",
            tint = AppTheme.colors.textMuted,
            modifier = Modifier.size(14.dp)
        )
    }
}

@Composable
internal fun AccessControlModePickerDialog(
    title: String,
    selectedMode: String,
    labelFormatter: (String) -> String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppTheme.colors.cardBackground,
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppTheme.colors.textPrimary
            )
        },
        text = {
            Column {
                listOf("Allow all apps", "Disallow selected apps", "Allow selected apps").forEach { mode ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelect(mode) }
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (selectedMode == mode),
                            onClick = { onSelect(mode) },
                            colors = RadioButtonDefaults.colors(
                                selectedColor = AppTheme.colors.brandPrimary,
                                unselectedColor = AppTheme.colors.textSecondary
                            )
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = labelFormatter(mode),
                            fontSize = 15.sp,
                            color = AppTheme.colors.textPrimary,
                            fontWeight = if (selectedMode == mode) FontWeight.SemiBold else FontWeight.Normal
                        )
                    }
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消", color = AppTheme.colors.textSecondary)
            }
        }
    )
}

@Composable
internal fun WifiDirectBypassDetailsSection(
    wifiStatus: WifiStatus,
    ssids: Set<String>,
    showBackgroundLocationHint: Boolean,
    onRefreshWifi: () -> Unit,
    onRequestLocationPermission: () -> Unit,
    onOpenLocationSettings: () -> Unit,
    onOpenAppSettings: () -> Unit,
    onAddSsid: (String) -> Unit,
    onRemoveSsid: (String) -> Unit,
    onOpenAddDialog: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        // Current Wi-Fi status bar
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = AppTheme.colors.surfaceVariant,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (wifiStatus.isWifiConnected) Icons.Default.Wifi else Icons.Default.WifiOff,
                    contentDescription = null,
                    tint = if (wifiStatus.ssid != null) AppTheme.colors.statusSuccessText else AppTheme.colors.textSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    val statusTitle = when {
                        !wifiStatus.hasLocationPermission -> "需要位置权限以读取 Wi-Fi 名称"
                        !wifiStatus.isLocationServiceEnabled -> "系统位置开关未开启，无法读取 SSID"
                        wifiStatus.ssid != null -> "当前 Wi-Fi: ${wifiStatus.ssid}"
                        wifiStatus.isWifiConnected -> "已连接 Wi-Fi（未获取到 SSID）"
                        else -> "当前未连接 Wi-Fi"
                    }
                    Text(
                        text = statusTitle,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = AppTheme.colors.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                when {
                    !wifiStatus.hasLocationPermission -> {
                        TextButton(
                            onClick = onRequestLocationPermission,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text("去授权", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AppTheme.colors.brandPrimary)
                        }
                    }
                    !wifiStatus.isLocationServiceEnabled -> {
                        TextButton(
                            onClick = onOpenLocationSettings,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text("开定位", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = AppTheme.colors.brandPrimary)
                        }
                    }
                    wifiStatus.ssid != null -> {
                        val currentSsid = wifiStatus.ssid!!
                        val alreadyAdded = ssids.any { it.trim() == currentSsid.trim() }
                        if (alreadyAdded) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = AppTheme.colors.statusSuccessBg
                            ) {
                                Text(
                                    text = "已加入",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = AppTheme.colors.statusSuccessText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        } else {
                            TextButton(
                                onClick = { onAddSsid(currentSsid) },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                colors = ButtonDefaults.textButtonColors(contentColor = AppTheme.colors.brandPrimary)
                            ) {
                                Text("+ 添加当前", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                IconButton(
                    onClick = onRefreshWifi,
                    modifier = Modifier.size(28.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "刷新当前 Wi-Fi",
                        tint = AppTheme.colors.textSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        if (showBackgroundLocationHint) {
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = AppTheme.colors.statusInfoBg.copy(alpha = if (AppTheme.colors.isDark) 0.35f else 0.75f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "提示：若需在后台/息屏切换 Wi-Fi 时自动识别，请将位置权限设为「始终允许」",
                        fontSize = 11.5.sp,
                        color = AppTheme.colors.statusInfoText,
                        lineHeight = 16.sp,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(
                        onClick = onOpenAppSettings,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text("去设置", fontSize = 11.5.sp, fontWeight = FontWeight.Bold, color = AppTheme.colors.brandPrimary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Header + Manual Add button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "直连 Wi-Fi 列表 (${ssids.size})",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = AppTheme.colors.textSecondary
            )
            TextButton(
                onClick = onOpenAddDialog,
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    tint = AppTheme.colors.brandPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text("手动添加", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = AppTheme.colors.brandPrimary)
            }
        }

        val sortedSsids = remember(ssids) { ssids.map { it.trim() }.filter { it.isNotEmpty() }.distinct().sorted() }
        if (sortedSsids.isEmpty()) {
            Text(
                text = "暂无已配置 Wi-Fi，可点击上方「+ 添加当前」或「手动添加」填写路由器的 Wi-Fi 名称 (SSID)",
                fontSize = 12.sp,
                color = AppTheme.colors.textMuted,
                lineHeight = 17.sp,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        } else {
            Spacer(modifier = Modifier.height(6.dp))
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                sortedSsids.forEach { ssid ->
                    val isCurrent = wifiStatus.ssid?.trim() == ssid
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isCurrent) AppTheme.colors.statusWarningBg.copy(alpha = 0.65f) else AppTheme.colors.surfaceSubtle,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 12.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Wifi,
                                contentDescription = null,
                                tint = if (isCurrent) AppTheme.colors.statusWarningText else AppTheme.colors.textSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = ssid,
                                fontSize = 13.5.sp,
                                fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                color = AppTheme.colors.textPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (isCurrent) {
                                Text(
                                    text = "当前连接",
                                    fontSize = 11.sp,
                                    color = AppTheme.colors.statusWarningText,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(end = 4.dp)
                                )
                            }
                            IconButton(
                                onClick = { onRemoveSsid(ssid) },
                                modifier = Modifier.size(30.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "删除 $ssid",
                                    tint = AppTheme.colors.textMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
internal fun AddWifiSsidDialog(
    suggestedSsid: String?,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var input by remember { mutableStateOf(suggestedSsid.orEmpty()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = AppTheme.colors.cardBackground,
        shape = RoundedCornerShape(20.dp),
        title = {
            Text(
                text = "添加直连 Wi-Fi (SSID)",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppTheme.colors.textPrimary
            )
        },
        text = {
            Column {
                Text(
                    text = "输入连接到时希望自动绕过手机端代理、全流量直连的 Wi-Fi 名称（区分大小写）。",
                    fontSize = 13.sp,
                    color = AppTheme.colors.textSecondary,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    singleLine = true,
                    label = { Text("Wi-Fi 名称 (SSID)") },
                    placeholder = { Text("例如: Home_Mihomo_5G") },
                    colors = appTextFieldColors(),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val trimmed = input.trim()
                    if (trimmed.isNotEmpty()) {
                        onConfirm(trimmed)
                    }
                },
                enabled = input.trim().isNotEmpty()
            ) {
                Text("添加", color = AppTheme.colors.brandPrimary, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消", color = AppTheme.colors.textSecondary)
            }
        }
    )
}
