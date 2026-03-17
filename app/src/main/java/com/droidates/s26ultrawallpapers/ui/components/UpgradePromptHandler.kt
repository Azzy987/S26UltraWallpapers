package com.droidates.s26ultrawallpapers.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import com.droidates.s26ultrawallpapers.navigation.NavigationState
import com.droidates.s26ultrawallpapers.utils.AdManager
import com.droidates.s26ultrawallpapers.utils.LocalAdManager

/**
 * A component that watches the AdManager and shows the UpgradePromptDialog when needed.
 * This should be placed at the root of the app.
 */
@Composable
fun UpgradePromptHandler(
    navigationState: NavigationState,
    adManager: AdManager = LocalAdManager.current
) {
    val showUpgradePrompt by adManager.showUpgradePrompt.collectAsState()
    
    if (showUpgradePrompt) {
        UpgradePromptDialog(
            onDismiss = { adManager.dismissUpgradePrompt() },
            onUpgrade = {
                adManager.dismissUpgradePrompt()
                navigationState.navigateToPremium()
            }
        )
    }
} 