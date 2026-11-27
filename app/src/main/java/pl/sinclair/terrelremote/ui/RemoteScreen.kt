package pl.sinclair.terrelremote.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AcUnit
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Autorenew
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.PowerSettingsNew
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SettingsRemote
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.Waves
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pl.sinclair.terrelremote.model.AcMode
import pl.sinclair.terrelremote.model.AcState
import pl.sinclair.terrelremote.model.FanSpeed
import pl.sinclair.terrelremote.model.HorizontalSwing
import pl.sinclair.terrelremote.model.TransportMode
import pl.sinclair.terrelremote.model.VerticalSwing

data class RemotePalette(
    val bg: Color,
    val shell: Color,
    val border: Color,
    val pillBg: Color,
    val lcdOnTop: Color,
    val lcdOnBottom: Color,
    val lcdOffTop: Color,
    val lcdOffBottom: Color,
    val lcdBorder: Color,
    val lcdInk: Color,
    val lcdInkOff: Color,
    val lcdInkMuted: Color,
    val accent: Color,
    val red: Color,
    val green: Color,
    val buttonSurface: Color,
    val buttonActive: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val errorBg: Color,
    val errorBorder: Color,
    val brandText: Color
)

fun remotePalette(isDark: Boolean): RemotePalette = if (isDark) {
    RemotePalette(
        bg = Color(0xFF0B1017),
        shell = Color(0xFF151C26),
        border = Color(0xFF283446),
        pillBg = Color(0xFF1D2634),
        lcdOnTop = Color(0xFF172D29),
        lcdOnBottom = Color(0xFF10221F),
        lcdOffTop = Color(0xFF151B22),
        lcdOffBottom = Color(0xFF11161C),
        lcdBorder = Color(0xFF2D5148),
        lcdInk = Color(0xFF8EF4D2),
        lcdInkOff = Color(0xFF536B64),
        lcdInkMuted = Color(0xFF34564C),
        accent = Color(0xFF58A6FF),
        red = Color(0xFFE55353),
        green = Color(0xFF2EA043),
        buttonSurface = Color(0xFF1D2634),
        buttonActive = Color(0xFF1B3252),
        textPrimary = Color(0xFFF1F5F9),
        textSecondary = Color(0xFF94A3B8),
        errorBg = Color(0xFF2F1519),
        errorBorder = Color(0xFF6E2931),
        brandText = Color(0xFF64748B)
    )
} else {
    RemotePalette(
        bg = Color(0xFFEEF2F6),
        shell = Color(0xFFFFFFFF),
        border = Color(0xFFD8E0E9),
        pillBg = Color(0xFFE2E8F0),
        lcdOnTop = Color(0xFFD5E2D4),
        lcdOnBottom = Color(0xFFC8D9C7),
        lcdOffTop = Color(0xFFC9D1C9),
        lcdOffBottom = Color(0xFFBFC8BF),
        lcdBorder = Color(0xFF9EB1A0),
        lcdInk = Color(0xFF1A281E),
        lcdInkOff = Color(0xFF4F5D51),
        lcdInkMuted = Color(0xFF8AA08D),
        accent = Color(0xFF1F6FEB),
        red = Color(0xFFDC3545),
        green = Color(0xFF198754),
        buttonSurface = Color(0xFFF7F9FC),
        buttonActive = Color(0xFFE3EEFF),
        textPrimary = Color(0xFF1E293B),
        textSecondary = Color(0xFF64748B),
        errorBg = Color(0xFFFDECEC),
        errorBorder = Color(0xFFF5B7B1),
        brandText = Color(0xFF94A3B8)
    )
}

@Composable
fun RemoteScreen(viewModel: RemoteViewModel) {
    val ui by viewModel.uiState.collectAsState()
    val colors = remember(ui.isDarkMode) { remotePalette(ui.isDarkMode) }
    val haptic = LocalHapticFeedback.current

    var showFanMenu by remember { mutableStateOf(false) }
    var showVerticalSwingMenu by remember { mutableStateOf(false) }
    var showHorizontalSwingMenu by remember { mutableStateOf(false) }

    fun tap(action: () -> Unit) {
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        action()
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = colors.bg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Header: Hybrid Switch + Dark Mode Toggle + Wi-Fi Setup
            TopHeaderBar(
                transportMode = ui.transportMode,
                hasIrBlaster = ui.hasIrBlaster,
                isDarkMode = ui.isDarkMode,
                colors = colors,
                onSelectMode = { tap { viewModel.setTransportMode(it) } },
                onToggleDarkMode = { tap { viewModel.toggleDarkMode() } },
                onOpenSetup = { tap { viewModel.openSetupDialog() } }
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Main Remote Body
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                color = colors.shell,
                shadowElevation = if (ui.isDarkMode) 2.dp else 6.dp,
                border = BorderStroke(1.dp, colors.border)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Authentic LCD Display with live louver & fan visualizations
                    Yac1Fb9LcdDisplay(
                        state = ui.acState,
                        transportMode = ui.transportMode,
                        colors = colors,
                        onSelectMode = { mode -> tap { viewModel.selectMode(mode) } },
                        onClickVerticalLouver = { tap { showVerticalSwingMenu = true } },
                        onClickHorizontalLouver = { tap { showHorizontalSwingMenu = true } },
                        onClickFanBars = { tap { showFanMenu = true } }
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Row 1: Power + Mode
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val powerActive = ui.acState.power
                        Button(
                            onClick = { tap { viewModel.togglePower() } },
                            modifier = Modifier
                                .weight(1.1f)
                                .height(56.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (powerActive) colors.red else colors.green,
                                contentColor = Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 10.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PowerSettingsNew,
                                contentDescription = "Zasilanie",
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (powerActive) "WYŁĄCZ" else "WŁĄCZ",
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        RemoteWideButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(56.dp),
                            title = "TRYB",
                            subtitle = ui.acState.mode.labelPl,
                            icon = modeIcon(ui.acState.mode),
                            isActive = ui.acState.power,
                            colors = colors,
                            onClick = { tap { viewModel.cycleMode() } }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row 2: Temperature Rocker (- 1°C / + 1°C) without duplicate symbols
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = colors.buttonSurface,
                        border = BorderStroke(1.dp, colors.border)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            FilledTempButton(
                                icon = Icons.Rounded.Remove,
                                label = "1°C",
                                colors = colors,
                                onClick = { tap { viewModel.changeTemperature(-1) } },
                                modifier = Modifier.weight(1f)
                            )

                            Column(
                                modifier = Modifier.padding(horizontal = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "TEMP",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colors.textSecondary,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = if (ui.acState.heating8C) "8°C" else "${ui.acState.temperature}°C",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = colors.textPrimary,
                                    maxLines = 1
                                )
                            }

                            FilledTempButton(
                                icon = Icons.Rounded.Add,
                                label = "1°C",
                                colors = colors,
                                onClick = { tap { viewModel.changeTemperature(+1) } },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row 3: FAN (dropdown menu), TURBO, QUIET
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            val fanActive = ui.acState.power &&
                                (ui.acState.fanSpeed != FanSpeed.AUTO || ui.acState.turbo || ui.acState.quiet)
                            val fanSub = when {
                                ui.acState.turbo -> "TURBO"
                                ui.acState.quiet -> "CICHY"
                                else -> ui.acState.fanSpeed.labelPl
                            }
                            RemoteTileButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(66.dp),
                                title = "FAN",
                                subtitle = fanSub,
                                isActive = fanActive,
                                showDropdownChevron = true,
                                colors = colors,
                                iconContent = { tint ->
                                    FanBarsVisual(
                                        bars = ui.acState.fanSpeed.bars,
                                        isAuto = ui.acState.fanSpeed == FanSpeed.AUTO && !ui.acState.turbo && !ui.acState.quiet,
                                        isTurbo = ui.acState.turbo,
                                        isQuiet = ui.acState.quiet,
                                        activeColor = tint,
                                        mutedColor = colors.textSecondary,
                                        modifier = Modifier.size(width = 24.dp, height = 16.dp)
                                    )
                                },
                                onClick = { tap { showFanMenu = true } }
                            )

                            FanDropdownMenu(
                                expanded = showFanMenu,
                                state = ui.acState,
                                colors = colors,
                                onDismiss = { showFanMenu = false },
                                onSelectFan = { speed ->
                                    showFanMenu = false
                                    tap { viewModel.selectFanSpeed(speed) }
                                },
                                onSelectQuiet = {
                                    showFanMenu = false
                                    tap { if (!ui.acState.quiet) viewModel.toggleQuiet() }
                                },
                                onSelectTurbo = {
                                    showFanMenu = false
                                    tap { if (!ui.acState.turbo) viewModel.toggleTurbo() }
                                }
                            )
                        }

                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(66.dp),
                            title = "TURBO",
                            subtitle = if (ui.acState.turbo) "WŁ" else "WYŁ",
                            isActive = ui.acState.turbo,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(
                                    imageVector = Icons.Rounded.Speed,
                                    contentDescription = "Turbo",
                                    tint = tint,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            onClick = { tap { viewModel.toggleTurbo() } }
                        )

                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(66.dp),
                            title = "QUIET",
                            subtitle = if (ui.acState.quiet) "CICHY" else "WYŁ",
                            isActive = ui.acState.quiet,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(
                                    imageVector = Icons.Rounded.VolumeOff,
                                    contentDescription = "Quiet",
                                    tint = tint,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            onClick = { tap { viewModel.toggleQuiet() } }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row 4: SWING Vertical & Horizontal (both with visual icon dropdown menus)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            RemoteSwingButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(62.dp),
                                title = "ŻALUZJA PION",
                                subtitle = ui.acState.verticalSwing.shortLabel,
                                isActive = ui.acState.verticalSwing != VerticalSwing.OFF,
                                colors = colors,
                                visualContent = { tint ->
                                    VerticalLouverVisual(
                                        swing = ui.acState.verticalSwing,
                                        activeColor = tint,
                                        mutedColor = colors.textSecondary,
                                        modifier = Modifier.size(width = 30.dp, height = 26.dp)
                                    )
                                },
                                onClick = { tap { showVerticalSwingMenu = true } }
                            )

                            VerticalSwingDropdownMenu(
                                expanded = showVerticalSwingMenu,
                                selected = ui.acState.verticalSwing,
                                colors = colors,
                                onDismiss = { showVerticalSwingMenu = false },
                                onSelect = { swing ->
                                    showVerticalSwingMenu = false
                                    tap { viewModel.selectVerticalSwing(swing) }
                                }
                            )
                        }

                        Box(modifier = Modifier.weight(1f)) {
                            RemoteSwingButton(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(62.dp),
                                title = "ŻALUZJA POZ.",
                                subtitle = ui.acState.horizontalSwing.shortLabel,
                                isActive = ui.acState.horizontalSwing != HorizontalSwing.OFF,
                                colors = colors,
                                visualContent = { tint ->
                                    HorizontalLouverVisual(
                                        swing = ui.acState.horizontalSwing,
                                        activeColor = tint,
                                        mutedColor = colors.textSecondary,
                                        modifier = Modifier.size(width = 30.dp, height = 26.dp)
                                    )
                                },
                                onClick = { tap { showHorizontalSwingMenu = true } }
                            )

                            HorizontalSwingDropdownMenu(
                                expanded = showHorizontalSwingMenu,
                                selected = ui.acState.horizontalSwing,
                                colors = colors,
                                onDismiss = { showHorizontalSwingMenu = false },
                                onSelect = { swing ->
                                    showHorizontalSwingMenu = false
                                    tap { viewModel.selectHorizontalSwing(swing) }
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Row 5: LIGHT, X-FAN, HEALTH
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = "LIGHT",
                            subtitle = if (ui.acState.light) "LED WŁ" else "LED WYŁ",
                            isActive = ui.acState.light,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Lightbulb, contentDescription = "Light", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.toggleLight() } }
                        )
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = "X-FAN",
                            subtitle = if (ui.acState.xFan) "OSUSZ." else "WYŁ",
                            isActive = ui.acState.xFan,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Waves, contentDescription = "X-Fan", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.toggleXFan() } }
                        )
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = "HEALTH",
                            subtitle = if (ui.acState.health) "PLASMA" else "WYŁ",
                            isActive = ui.acState.health,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Spa, contentDescription = "Health", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.toggleHealth() } }
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Row 6: SLEEP, 8°C, ODŚWIEŻ/WYŚLIJ
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = "SLEEP",
                            subtitle = if (ui.acState.sleep) "NOC WŁ" else "WYŁ",
                            isActive = ui.acState.sleep,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Bedtime, contentDescription = "Sleep", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.toggleSleep() } }
                        )
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = "8°C",
                            subtitle = if (ui.acState.heating8C) "DYŻUR" else "WYŁ",
                            isActive = ui.acState.heating8C,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Thermostat, contentDescription = "8C", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.toggleHeating8C() } }
                        )
                        RemoteTileButton(
                            modifier = Modifier
                                .weight(1f)
                                .height(64.dp),
                            title = if (ui.transportMode == TransportMode.WIFI) "ODŚWIEŻ" else "WYŚLIJ",
                            subtitle = if (ui.transportMode == TransportMode.WIFI) "SYNC" else "IR",
                            isActive = false,
                            colors = colors,
                            iconContent = { tint ->
                                Icon(Icons.Rounded.Refresh, contentDescription = "Odśwież", tint = tint, modifier = Modifier.size(18.dp))
                            },
                            onClick = { tap { viewModel.syncOrResend() } }
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "SINCLAIR TERREL • YAC1FB9",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 2.sp,
                        color = colors.brandText
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Bottom status strip
            StatusFooter(
                message = ui.statusMessage,
                isError = ui.isError,
                isBusy = ui.isBusy,
                colors = colors,
                deviceLabel = if (ui.transportMode == TransportMode.WIFI) {
                    ui.savedDevice?.let { "${it.name} • ${it.ip}" } ?: "Brak sparowanej klimy"
                } else {
                    if (ui.hasIrBlaster) "Nadajnik IR 38 kHz gotowy" else "Brak nadajnika IR"
                }
            )
        }
    }

    if (ui.showSetupDialog) {
        WifiSetupDialog(
            ui = ui,
            colors = colors,
            onDismiss = { viewModel.closeSetupDialog() },
            onScan = { ip -> viewModel.scanWifiDevices(ip) },
            onSelectDevice = { viewModel.pairDevice(it) },
            onForget = { viewModel.forgetDevice() }
        )
    }
}

@Composable
private fun TopHeaderBar(
    transportMode: TransportMode,
    hasIrBlaster: Boolean,
    isDarkMode: Boolean,
    colors: RemotePalette,
    onSelectMode: (TransportMode) -> Unit,
    onToggleDarkMode: () -> Unit,
    onOpenSetup: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Hybrid Wi-Fi / IR Switch
        Surface(
            shape = RoundedCornerShape(50),
            color = colors.pillBg,
            modifier = Modifier.weight(1f)
        ) {
            Row(
                modifier = Modifier.padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                HybridSegment(
                    modifier = Modifier.weight(1f),
                    label = "Wi-Fi",
                    icon = Icons.Rounded.Wifi,
                    selected = transportMode == TransportMode.WIFI,
                    colors = colors,
                    onClick = { onSelectMode(TransportMode.WIFI) }
                )
                HybridSegment(
                    modifier = Modifier.weight(1f),
                    label = if (hasIrBlaster) "IR Pilot" else "IR",
                    icon = Icons.Rounded.SettingsRemote,
                    selected = transportMode == TransportMode.IR,
                    colors = colors,
                    onClick = { onSelectMode(TransportMode.IR) }
                )
            }
        }

        // Dark / Light mode toggle
        Surface(
            shape = CircleShape,
            color = colors.shell,
            border = BorderStroke(1.dp, colors.border),
            shadowElevation = if (isDarkMode) 0.dp else 2.dp
        ) {
            IconButton(
                onClick = onToggleDarkMode,
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                    contentDescription = if (isDarkMode) "Tryb jasny" else "Tryb ciemny",
                    tint = if (isDarkMode) Color(0xFFFBBF24) else colors.textPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // Wi-Fi settings gear
        Surface(
            shape = CircleShape,
            color = colors.shell,
            border = BorderStroke(1.dp, colors.border),
            shadowElevation = if (isDarkMode) 0.dp else 2.dp
        ) {
            IconButton(
                onClick = onOpenSetup,
                modifier = Modifier.size(44.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Settings,
                    contentDescription = "Ustawienia Wi-Fi",
                    tint = colors.textPrimary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun HybridSegment(
    modifier: Modifier,
    label: String,
    icon: ImageVector,
    selected: Boolean,
    colors: RemotePalette,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) colors.shell else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) colors.accent else colors.textSecondary,
            modifier = Modifier.size(17.dp)
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) colors.textPrimary else colors.textSecondary,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
private fun Yac1Fb9LcdDisplay(
    state: AcState,
    transportMode: TransportMode,
    colors: RemotePalette,
    onSelectMode: (AcMode) -> Unit,
    onClickVerticalLouver: () -> Unit,
    onClickHorizontalLouver: () -> Unit,
    onClickFanBars: () -> Unit
) {
    val bgTop = if (state.power) colors.lcdOnTop else colors.lcdOffTop
    val bgBottom = if (state.power) colors.lcdOnBottom else colors.lcdOffBottom
    val ink = if (state.power) colors.lcdInk else colors.lcdInkOff

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.verticalGradient(listOf(bgTop, bgBottom)))
            .border(2.dp, colors.lcdBorder, RoundedCornerShape(18.dp))
            .padding(12.dp)
    ) {
        // Clickable Mode strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AcMode.entries.forEach { mode ->
                val active = state.power && state.mode == mode
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { onSelectMode(mode) }
                        .background(if (active) ink.copy(alpha = 0.14f) else Color.Transparent)
                        .padding(horizontal = 6.dp, vertical = 3.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = modeIcon(mode),
                        contentDescription = mode.labelPl,
                        tint = if (active) ink else colors.lcdInkMuted,
                        modifier = Modifier.size(17.dp)
                    )
                    Text(
                        text = mode.shortLabel,
                        fontSize = 9.sp,
                        fontWeight = if (active) FontWeight.ExtraBold else FontWeight.Medium,
                        color = if (active) ink else colors.lcdInkMuted,
                        maxLines = 1
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Main center temperature + live Fan & Louver angle graphics
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left: Big Temperature + Room Sensor
            Column(modifier = Modifier.weight(1.1f)) {
                Text(
                    text = when {
                        !state.power -> "WYŁ."
                        state.heating8C -> "8°C"
                        else -> "${state.temperature}°C"
                    },
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Monospace,
                    color = ink,
                    lineHeight = 50.sp,
                    maxLines = 1
                )
                val roomText = when {
                    transportMode == TransportMode.IR -> "Tryb IR (jednokier.)"
                    state.roomTemperature != null -> "W pokoju: ${state.roomTemperature}°C"
                    else -> "Wi-Fi • brak czujnika"
                }
                Text(
                    text = roomText,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = ink.copy(alpha = 0.80f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Right: Authentic LCD Fan bars + Vertical & Horizontal Louver angle diagrams
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Clickable Fan visualization on LCD
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onClickFanBars)
                        .background(ink.copy(alpha = 0.08f))
                        .padding(horizontal = 7.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = when {
                            !state.power -> "FAN"
                            state.turbo -> "TURBO"
                            state.quiet -> "QUIET"
                            state.fanSpeed == FanSpeed.AUTO -> "AUTO"
                            else -> "BIEG ${state.fanSpeed.bars}"
                        },
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = ink,
                        maxLines = 1
                    )
                    FanBarsVisual(
                        bars = state.fanSpeed.bars,
                        isAuto = state.fanSpeed == FanSpeed.AUTO && !state.turbo && !state.quiet,
                        isTurbo = state.turbo,
                        isQuiet = state.quiet,
                        activeColor = ink,
                        mutedColor = colors.lcdInkMuted,
                        enabled = state.power,
                        modifier = Modifier.size(width = 36.dp, height = 20.dp)
                    )
                }

                // Clickable Vertical + Horizontal Louver angle diagrams on LCD
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onClickVerticalLouver)
                            .background(
                                if (state.verticalSwing != VerticalSwing.OFF) ink.copy(alpha = 0.11f)
                                else Color.Transparent
                            )
                            .padding(horizontal = 5.dp, vertical = 3.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        VerticalLouverVisual(
                            swing = state.verticalSwing,
                            activeColor = ink,
                            mutedColor = colors.lcdInkMuted,
                            enabled = state.power,
                            modifier = Modifier.size(width = 38.dp, height = 30.dp)
                        )
                        Text(
                            text = state.verticalSwing.shortLabel,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (state.verticalSwing != VerticalSwing.OFF) ink else colors.lcdInkMuted,
                            maxLines = 1
                        )
                    }

                    Column(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onClickHorizontalLouver)
                            .background(
                                if (state.horizontalSwing != HorizontalSwing.OFF) ink.copy(alpha = 0.11f)
                                else Color.Transparent
                            )
                            .padding(horizontal = 5.dp, vertical = 3.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        HorizontalLouverVisual(
                            swing = state.horizontalSwing,
                            activeColor = ink,
                            mutedColor = colors.lcdInkMuted,
                            enabled = state.power,
                            modifier = Modifier.size(width = 38.dp, height = 30.dp)
                        )
                        Text(
                            text = state.horizontalSwing.shortLabel,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (state.horizontalSwing != HorizontalSwing.OFF) ink else colors.lcdInkMuted,
                            maxLines = 1
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = ink.copy(alpha = 0.18f))
        Spacer(modifier = Modifier.height(6.dp))

        // Bottom status icons strip
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            LcdBadge("LED", state.light, ink, colors.lcdInkMuted)
            LcdBadge("X-FAN", state.xFan, ink, colors.lcdInkMuted)
            LcdBadge("PLASMA", state.health, ink, colors.lcdInkMuted)
            LcdBadge("SLEEP", state.sleep, ink, colors.lcdInkMuted)
            LcdBadge("8°C", state.heating8C, ink, colors.lcdInkMuted)
        }
    }
}

@Composable
private fun LcdBadge(text: String, active: Boolean, ink: Color, muted: Color) {
    Text(
        text = text,
        fontSize = 10.sp,
        fontWeight = if (active) FontWeight.ExtraBold else FontWeight.Medium,
        color = if (active) ink else muted.copy(alpha = 0.7f),
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (active) ink.copy(alpha = 0.14f) else Color.Transparent)
            .padding(horizontal = 5.dp, vertical = 2.dp),
        maxLines = 1
    )
}

@Composable
private fun FilledTempButton(
    icon: ImageVector,
    label: String,
    colors: RemotePalette,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colors.shell,
            contentColor = colors.textPrimary
        ),
        border = BorderStroke(1.dp, colors.border),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Icon(imageVector = icon, contentDescription = label, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
    }
}

@Composable
private fun RemoteWideButton(
    modifier: Modifier,
    title: String,
    subtitle: String,
    icon: ImageVector,
    isActive: Boolean,
    colors: RemotePalette,
    onClick: () -> Unit
) {
    val tint = if (isActive) colors.accent else colors.textPrimary
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = if (isActive) colors.buttonActive else colors.buttonSurface,
        border = BorderStroke(
            width = if (isActive) 1.5.dp else 1.dp,
            color = if (isActive) colors.accent else colors.border
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = tint,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.Start) {
                Text(
                    text = title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = tint,
                    maxLines = 1
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isActive) colors.accent.copy(alpha = 0.85f) else colors.textSecondary,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun RemoteSwingButton(
    modifier: Modifier,
    title: String,
    subtitle: String,
    isActive: Boolean,
    colors: RemotePalette,
    visualContent: @Composable (Color) -> Unit,
    onClick: () -> Unit
) {
    val tint = if (isActive) colors.accent else colors.textPrimary
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (isActive) colors.buttonActive else colors.buttonSurface,
        border = BorderStroke(
            width = if (isActive) 1.5.dp else 1.dp,
            color = if (isActive) colors.accent else colors.border
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            visualContent(tint)
            Spacer(modifier = Modifier.width(6.dp))
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = title,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = tint,
                    maxLines = 1,
                    softWrap = false
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isActive) colors.accent else colors.textSecondary,
                    maxLines = 1,
                    softWrap = false
                )
            }
            Icon(
                imageVector = Icons.Rounded.ExpandMore,
                contentDescription = "Rozwiń",
                tint = colors.textSecondary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * Stacked icon-on-top tile button for 3-column rows so labels never truncate on narrow screens.
 */
@Composable
private fun RemoteTileButton(
    modifier: Modifier,
    title: String,
    subtitle: String,
    isActive: Boolean,
    colors: RemotePalette,
    showDropdownChevron: Boolean = false,
    iconContent: @Composable (Color) -> Unit,
    onClick: () -> Unit
) {
    val tint = if (isActive) colors.accent else colors.textPrimary
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = if (isActive) colors.buttonActive else colors.buttonSurface,
        border = BorderStroke(
            width = if (isActive) 1.5.dp else 1.dp,
            color = if (isActive) colors.accent else colors.border
        )
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (showDropdownChevron) {
                Icon(
                    imageVector = Icons.Rounded.ExpandMore,
                    contentDescription = "Rozwiń",
                    tint = colors.textSecondary,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 4.dp, end = 4.dp)
                        .size(15.dp)
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 4.dp, vertical = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                iconContent(tint)
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = title,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = tint,
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = subtitle,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isActive) colors.accent.copy(alpha = 0.85f) else colors.textSecondary,
                    maxLines = 1,
                    softWrap = false,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun VerticalSwingDropdownMenu(
    expanded: Boolean,
    selected: VerticalSwing,
    colors: RemotePalette,
    onDismiss: () -> Unit,
    onSelect: (VerticalSwing) -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        containerColor = colors.shell,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier.widthIn(min = 248.dp)
    ) {
        DropdownSectionHeader("ŻALUZJA PIONOWA (KĄT I ZAKRES)", colors)
        VerticalSwing.entries.forEach { option ->
            val isSelected = option == selected
            DropdownMenuItem(
                onClick = { onSelect(option) },
                modifier = Modifier.background(
                    if (isSelected) colors.buttonActive else Color.Transparent
                ),
                leadingIcon = {
                    VerticalLouverVisual(
                        swing = option,
                        activeColor = if (isSelected) colors.accent else colors.textPrimary,
                        mutedColor = colors.textSecondary,
                        modifier = Modifier.size(width = 36.dp, height = 30.dp)
                    )
                },
                text = {
                    Column {
                        Text(
                            text = option.labelPl,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                            color = if (isSelected) colors.accent else colors.textPrimary
                        )
                        Text(
                            text = option.subtitlePl,
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                    }
                },
                trailingIcon = {
                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Aktywne",
                            tint = colors.accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            )
        }
    }
}

@Composable
private fun HorizontalSwingDropdownMenu(
    expanded: Boolean,
    selected: HorizontalSwing,
    colors: RemotePalette,
    onDismiss: () -> Unit,
    onSelect: (HorizontalSwing) -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        containerColor = colors.shell,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier.widthIn(min = 248.dp)
    ) {
        DropdownSectionHeader("ŻALUZJA POZIOMA (LEWO–PRAWO)", colors)
        HorizontalSwing.entries.forEach { option ->
            val isSelected = option == selected
            DropdownMenuItem(
                onClick = { onSelect(option) },
                modifier = Modifier.background(
                    if (isSelected) colors.buttonActive else Color.Transparent
                ),
                leadingIcon = {
                    HorizontalLouverVisual(
                        swing = option,
                        activeColor = if (isSelected) colors.accent else colors.textPrimary,
                        mutedColor = colors.textSecondary,
                        modifier = Modifier.size(width = 36.dp, height = 30.dp)
                    )
                },
                text = {
                    Column {
                        Text(
                            text = option.labelPl,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                            color = if (isSelected) colors.accent else colors.textPrimary
                        )
                        Text(
                            text = option.subtitlePl,
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                    }
                },
                trailingIcon = {
                    if (isSelected) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Aktywne",
                            tint = colors.accent,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            )
        }
    }
}

@Composable
private fun FanDropdownMenu(
    expanded: Boolean,
    state: AcState,
    colors: RemotePalette,
    onDismiss: () -> Unit,
    onSelectFan: (FanSpeed) -> Unit,
    onSelectQuiet: () -> Unit,
    onSelectTurbo: () -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismiss,
        containerColor = colors.shell,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, colors.border),
        modifier = Modifier.widthIn(min = 244.dp)
    ) {
        DropdownSectionHeader("PRĘDKOŚĆ WENTYLATORA (FAN)", colors)

        // Quiet special mode
        DropdownMenuItem(
            onClick = onSelectQuiet,
            modifier = Modifier.background(
                if (state.quiet) colors.buttonActive else Color.Transparent
            ),
            leadingIcon = {
                FanBarsVisual(
                    bars = 1,
                    isAuto = false,
                    isTurbo = false,
                    isQuiet = true,
                    activeColor = if (state.quiet) colors.accent else colors.textPrimary,
                    mutedColor = colors.textSecondary,
                    modifier = Modifier.size(width = 34.dp, height = 22.dp)
                )
            },
            text = {
                Column {
                    Text(
                        text = "Cichy (Quiet)",
                        fontSize = 13.sp,
                        fontWeight = if (state.quiet) FontWeight.Bold else FontWeight.SemiBold,
                        color = if (state.quiet) colors.accent else colors.textPrimary
                    )
                    Text(
                        text = "Minimalny hałas",
                        fontSize = 11.sp,
                        color = colors.textSecondary
                    )
                }
            },
            trailingIcon = {
                if (state.quiet) {
                    Icon(Icons.Rounded.Check, contentDescription = "Aktywne", tint = colors.accent, modifier = Modifier.size(18.dp))
                }
            }
        )

        // Standard Fan speeds (Auto + 1..5)
        FanSpeed.entries.forEach { speed ->
            val isSelected = !state.quiet && !state.turbo && state.fanSpeed == speed
            DropdownMenuItem(
                onClick = { onSelectFan(speed) },
                modifier = Modifier.background(
                    if (isSelected) colors.buttonActive else Color.Transparent
                ),
                leadingIcon = {
                    FanBarsVisual(
                        bars = speed.bars,
                        isAuto = speed == FanSpeed.AUTO,
                        isTurbo = false,
                        isQuiet = false,
                        activeColor = if (isSelected) colors.accent else colors.textPrimary,
                        mutedColor = colors.textSecondary,
                        modifier = Modifier.size(width = 34.dp, height = 22.dp)
                    )
                },
                text = {
                    Column {
                        Text(
                            text = speed.labelPl,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                            color = if (isSelected) colors.accent else colors.textPrimary
                        )
                        Text(
                            text = speed.subtitlePl,
                            fontSize = 11.sp,
                            color = colors.textSecondary
                        )
                    }
                },
                trailingIcon = {
                    if (isSelected) {
                        Icon(Icons.Rounded.Check, contentDescription = "Aktywne", tint = colors.accent, modifier = Modifier.size(18.dp))
                    }
                }
            )
        }

        // Turbo special mode
        DropdownMenuItem(
            onClick = onSelectTurbo,
            modifier = Modifier.background(
                if (state.turbo) colors.buttonActive else Color.Transparent
            ),
            leadingIcon = {
                FanBarsVisual(
                    bars = 5,
                    isAuto = false,
                    isTurbo = true,
                    isQuiet = false,
                    activeColor = if (state.turbo) colors.accent else colors.textPrimary,
                    mutedColor = colors.textSecondary,
                    modifier = Modifier.size(width = 34.dp, height = 22.dp)
                )
            },
            text = {
                Column {
                    Text(
                        text = "Turbo",
                        fontSize = 13.sp,
                        fontWeight = if (state.turbo) FontWeight.Bold else FontWeight.SemiBold,
                        color = if (state.turbo) colors.accent else colors.textPrimary
                    )
                    Text(
                        text = "Pełna moc nawiewu",
                        fontSize = 11.sp,
                        color = colors.textSecondary
                    )
                }
            },
            trailingIcon = {
                if (state.turbo) {
                    Icon(Icons.Rounded.Check, contentDescription = "Aktywne", tint = colors.accent, modifier = Modifier.size(18.dp))
                }
            }
        )
    }
}

@Composable
private fun DropdownSectionHeader(text: String, colors: RemotePalette) {
    Text(
        text = text,
        fontSize = 10.sp,
        fontWeight = FontWeight.ExtraBold,
        letterSpacing = 0.8.sp,
        color = colors.textSecondary,
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
    )
    HorizontalDivider(color = colors.border)
}

@Composable
private fun StatusFooter(
    message: String,
    isError: Boolean,
    isBusy: Boolean,
    colors: RemotePalette,
    deviceLabel: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = if (isError) colors.errorBg else colors.shell,
        border = BorderStroke(1.dp, if (isError) colors.errorBorder else colors.border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isBusy) {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp),
                    strokeWidth = 2.dp,
                    color = colors.accent
                )
                Spacer(modifier = Modifier.width(10.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = message,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isError) colors.red else colors.textPrimary
                )
                Text(
                    text = deviceLabel,
                    fontSize = 11.sp,
                    color = colors.textSecondary
                )
            }
        }
    }
}

@Composable
private fun WifiSetupDialog(
    ui: RemoteUiState,
    colors: RemotePalette,
    onDismiss: () -> Unit,
    onScan: (String?) -> Unit,
    onSelectDevice: (pl.sinclair.terrelremote.model.DiscoveredAcDevice) -> Unit,
    onForget: () -> Unit
) {
    var manualIp by remember { mutableStateOf(ui.savedDevice?.ip ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = colors.shell,
        titleContentColor = colors.textPrimary,
        textContentColor = colors.textPrimary,
        title = {
            Text(
                text = "Połączenie Wi-Fi (Sinclair / Gree)",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (ui.savedDevice != null) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = colors.buttonActive,
                        border = BorderStroke(1.dp, colors.accent.copy(alpha = 0.4f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Sparowany: ${ui.savedDevice.name}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = colors.textPrimary
                                )
                                Text(
                                    text = "${ui.savedDevice.ip} • ${if (ui.savedDevice.useGcm) "GCM v2" else "ECB v1"}",
                                    fontSize = 11.sp,
                                    color = colors.textSecondary
                                )
                            }
                            TextButton(onClick = onForget) {
                                Text("Usuń", color = colors.red)
                            }
                        }
                    }
                }

                Button(
                    onClick = { onScan(null) },
                    enabled = !ui.isScanning,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = colors.accent)
                ) {
                    if (ui.isScanning) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Skanowanie sieci...")
                    } else {
                        Icon(Icons.Rounded.Search, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Skanuj sieć Wi-Fi automatycznie")
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = manualIp,
                        onValueChange = { manualIp = it },
                        label = { Text("Lub wpisz IP klimy") },
                        placeholder = { Text("np. 192.168.50.29") },
                        singleLine = true,
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(
                        onClick = { if (manualIp.isNotBlank()) onScan(manualIp) },
                        enabled = !ui.isScanning && manualIp.isNotBlank()
                    ) {
                        Text("Szukaj")
                    }
                }

                if (ui.discoveredDevices.isNotEmpty()) {
                    Text(
                        text = "Znalezione urządzenia (kliknij, aby sparować):",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.textSecondary
                    )
                    ui.discoveredDevices.forEach { dev ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectDevice(dev) },
                            shape = RoundedCornerShape(12.dp),
                            color = colors.buttonSurface,
                            border = BorderStroke(1.dp, colors.border)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = dev.name,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = colors.textPrimary
                                )
                                Text(
                                    text = "IP: ${dev.ip} • MAC: ${dev.mac} • ${if (dev.useGcm) "v2 GCM" else "v1 ECB"}",
                                    fontSize = 11.sp,
                                    color = colors.textSecondary
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("Zamknij")
            }
        }
    )
}

private fun modeIcon(mode: AcMode): ImageVector = when (mode) {
    AcMode.AUTO -> Icons.Rounded.Autorenew
    AcMode.COOL -> Icons.Rounded.AcUnit
    AcMode.DRY -> Icons.Rounded.WaterDrop
    AcMode.FAN -> Icons.Rounded.Air
    AcMode.HEAT -> Icons.Rounded.WbSunny
}
