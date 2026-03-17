package com.droidates.s26ultrawallpapers.data.preferences

import androidx.compose.runtime.staticCompositionLocalOf

val LocalUserPreferences = staticCompositionLocalOf<UserPreferences> {
    error("No UserPreferences provided")
} 