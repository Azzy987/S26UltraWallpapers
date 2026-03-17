package com.droidates.walls.utils

import com.google.firebase.firestore.DocumentSnapshot
import com.droidates.s26ultrawallpapers.model.Wallpaper
import com.google.firebase.Timestamp
import android.util.Log
import com.droidates.s26ultrawallpapers.utils.ImageUtils

fun DocumentSnapshot.toWallpaper(isFavorite: Boolean = false): Wallpaper {
    return try {
        Wallpaper(
            id = id,
            wallpaperName = getString("wallpaperName") ?: "",
            imageUrl = getString("imageUrl") ?:"",
            thumbnail = getString("thumbnail") ?: "",
            category = getString("category") ?: "",
            dimensions = getString("dimensions") ?: "",
            size = getString("size") ?: "",
            downloads = getLong("downloads")?.toInt() ?: 0,
            views = getLong("views")?.toInt() ?: 0,
            timestamp = getTimestamp("timestamp") ?: Timestamp.now(),
            source = getString("source") ?: "",
            exclusive = getBoolean("exclusive") ?: false,
            depthEffect = getBoolean("depthEffect"),
            series = getString("series") ?: "",
            subCategory = getString("subCategory"),
            isFavorite = isFavorite
        )
    } catch (e: Exception) {
        Log.e("FirestoreExtensions", "Error converting document ${id}", e)
        Wallpaper()
    }
} 