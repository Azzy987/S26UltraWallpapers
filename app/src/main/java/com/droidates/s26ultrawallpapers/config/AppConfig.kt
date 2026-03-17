package com.droidates.s26ultrawallpapers.config

/**
 * Central configuration object for all project-wide constants.
 *
 * When rebranding or starting a new project, only this file needs to be updated.
 * All classes, ViewModels, repositories, and utilities reference constants from here.
 */
object AppConfig {

    // ─────────────────────────────────────────────────────────────────────────
    // App Identity
    // ─────────────────────────────────────────────────────────────────────────

    const val APP_NAME = "S26 Ultra Wallpapers"
    const val DEVELOPER_NAME = "Droidates"
    const val SUPPORT_EMAIL = "droidates@gmail.com"

    // ─────────────────────────────────────────────────────────────────────────
    // Firestore — Wallpaper Collections
    // ─────────────────────────────────────────────────────────────────────────

    /** Main/Home tab wallpaper collection */
    const val COLLECTION_HOME = "Samsung"

    /** Trending tab wallpaper collection */
    const val COLLECTION_TRENDING = "TrendingWallpapers"

    /** Firestore collection storing category metadata documents */
    const val COLLECTION_CATEGORIES = "Categories"

    /** Sub-collection under a category document containing wallpaper references */
    const val COLLECTION_CATEGORY_WALLPAPERS = "wallpapers"

    /** Firestore collection where feature/update requests are stored */
    const val COLLECTION_FEATURE_REQUESTS = "RequestedUpdates"

    /** All collections to search when looking up a wallpaper by ID */
    val WALLPAPER_SEARCH_COLLECTIONS = listOf(COLLECTION_HOME, COLLECTION_TRENDING)

    // ─────────────────────────────────────────────────────────────────────────
    // Firestore — Banner Collection Path
    // ─────────────────────────────────────────────────────────────────────────

    const val COLLECTION_BANNERS = "Banners"
    const val DOCUMENT_BANNERS_APP = "SamsungWallpapers"
    const val COLLECTION_BANNERS_SUB = "S26UltraWallpapersBanners"

    // ─────────────────────────────────────────────────────────────────────────
    // Firestore — Users Collection Path
    // ─────────────────────────────────────────────────────────────────────────

    /** Root collection for all user records */
    const val COLLECTION_USERS = "Users"

    /** Document inside COLLECTION_USERS that acts as the app-level namespace */
    const val DOCUMENT_USERS_APP = "SamsungWallpapers"

    /** Sub-collection under DOCUMENT_USERS_APP that stores per-user documents */
    const val COLLECTION_USERS_SUB = "S26UltraAndroidUsers"

    // ─────────────────────────────────────────────────────────────────────────
    // Firestore — App Update Collection
    // ─────────────────────────────────────────────────────────────────────────

    const val COLLECTION_APP_UPDATE = "AppUpdate"
    const val DOCUMENT_APP_UPDATE = "S26UltraWallpapers"

    // Firestore field names used in the AppUpdate document
    const val FIELD_UPDATE_VERSION = "version"
    const val FIELD_UPDATE_MANDATORY = "mandatoryUpdate"
    const val FIELD_UPDATE_MESSAGE = "message"

    // Common Firestore field names used across wallpaper documents
    const val FIELD_TIMESTAMP = "timestamp"

    // ─────────────────────────────────────────────────────────────────────────
    // Room Database
    // ─────────────────────────────────────────────────────────────────────────

    const val DATABASE_NAME = "wallpaper_database"

    /**
     * Room table name for saved favourites.
     * NOTE: Room's @Entity(tableName=...) and @Query strings require compile-time string literals
     * and cannot reference this constant — those must stay as literal strings in FavoriteEntity
     * and FavoriteDao. This constant IS used in FavoritesManager for SharedPreferences keys.
     */
    const val TABLE_FAVORITES = "s26ultrafavorites"

    // ─────────────────────────────────────────────────────────────────────────
    // SharedPreferences
    // ─────────────────────────────────────────────────────────────────────────

    const val PREFS_NAME = "s26ultra_wallpapers_prefs"

    // ─────────────────────────────────────────────────────────────────────────
    // File System
    // ─────────────────────────────────────────────────────────────────────────

    /** Folder name created in external Downloads directory for saved wallpapers */
    const val DOWNLOAD_FOLDER_NAME = "S26UltraWallpapers"

    // ─────────────────────────────────────────────────────────────────────────
    // Google Sign-In
    // ─────────────────────────────────────────────────────────────────────────

    const val GOOGLE_WEB_CLIENT_ID =
        "352408897001-k4f317q8jsrr1bm3rn9bah919ofg9eou.apps.googleusercontent.com"

    // ─────────────────────────────────────────────────────────────────────────
    // AdMob
    // ─────────────────────────────────────────────────────────────────────────

    const val AD_INTERSTITIAL_ID = "ca-app-pub-6427410984085546/3948588790"
    const val AD_REWARDED_ID = "ca-app-pub-6427410984085546/7907180954"
    const val AD_NATIVE_ID = "ca-app-pub-6427410984085546/5864740469"

    // ─────────────────────────────────────────────────────────────────────────
    // Google Play Billing — Product IDs
    // ─────────────────────────────────────────────────────────────────────────

    const val BILLING_LIFETIME_ID = "s26ultralifetime"

    // Fallback display price shown when Play Console price hasn't loaded yet.
    // Keep in sync with the price set in Play Console.
    const val BILLING_LIFETIME_FALLBACK_PRICE = "₹199"

    // ─────────────────────────────────────────────────────────────────────────
    // Links
    // ─────────────────────────────────────────────────────────────────────────

    const val URL_PRIVACY_POLICY =
        "https://www.droidates.com/p/privacy-policy-for-s26-ultra-wallpapers.html"
    const val URL_TERMS_OF_USE =
        "https://www.droidates.com/p/terms-of-use-s26-ultra-wallpapers.html"
    const val URL_LICENSES =
        "https://www.droidates.com/p/s26-ultra-wallpapers-licenses-credits.html"
    const val URL_DEVELOPER_PAGE =
        "https://play.google.com/store/apps/developer?id=$DEVELOPER_NAME"

    // ─────────────────────────────────────────────────────────────────────────
    // Share / Social
    // ─────────────────────────────────────────────────────────────────────────

    /** Used in the share-app sheet subject line */
    const val SHARE_APP_SUBJECT = "Check out $APP_NAME!"

    /** Body text for the share-app sheet — packageName is appended at runtime */
    const val SHARE_APP_TEXT_PREFIX =
        "I've been using $APP_NAME and it's amazing! Download it here: "

    /** Used in the share-wallpaper sheet */
    const val SHARE_WALLPAPER_TEXT_SUFFIX =
        " from $APP_NAME App!\n\nGet more wallpapers: "
}
