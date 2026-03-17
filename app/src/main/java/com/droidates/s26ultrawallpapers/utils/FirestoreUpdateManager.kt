package com.droidates.s26ultrawallpapers.utils

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages app update checking and notifications using Firestore AppUpdates collection
 */
@Singleton
class FirestoreUpdateManager @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    companion object {
        private const val TAG = "FirestoreUpdateManager"
        private const val COLLECTION_APP_UPDATES = "AppUpdates"
        private const val DOCUMENT_LATEST_VERSION = "latest_version"
        private const val FIELD_VERSION_CODE = "version_code"
        private const val FIELD_VERSION_NAME = "version_name"
        private const val FIELD_IS_MANDATORY = "is_mandatory"
        private const val FIELD_UPDATE_MESSAGE = "update_message"
    }

    /**
     * Check if an update is available and show dialog if needed
     * @param context The application context
     * @param activity The current activity (needed for showing dialog)
     * @param currentVersionCode The current app version code
     * @param onUpdateAvailable Callback when update is available with parameters (versionName, isMandatory, updateMessage)
     */
    fun checkForUpdates(
        context: Context,
        activity: Activity?,
        currentVersionCode: Int,
        onUpdateAvailable: ((String, Boolean, String) -> Unit)? = null
    ) {
        try {
            // Get latest version info from Firestore using callbacks instead of await()
            firestore.collection(COLLECTION_APP_UPDATES)
                .document(DOCUMENT_LATEST_VERSION)
                .get()
                .addOnSuccessListener { document ->
                    if (document.exists()) {
                        // Extract version information
                        val requiredVersionCode = document.getLong(FIELD_VERSION_CODE)?.toInt() ?: 0
                        val requiredVersionName = document.getString(FIELD_VERSION_NAME) ?: ""
                        val isMandatoryUpdate = document.getBoolean(FIELD_IS_MANDATORY) ?: false
                        val updateMessage = document.getString(FIELD_UPDATE_MESSAGE) ?: ""

                        Log.d(TAG, "Current version: $currentVersionCode, Required version: $requiredVersionCode")

                        // Check if update is needed
                        if (requiredVersionCode > currentVersionCode) {
                            Log.d(TAG, "Update required: $requiredVersionName (Mandatory: $isMandatoryUpdate)")
                            
                            // Notify callback
                            onUpdateAvailable?.invoke(requiredVersionName, isMandatoryUpdate, updateMessage)
                        } else {
                            Log.d(TAG, "App is up to date")
                        }
                    } else {
                        Log.d(TAG, "No update information available in Firestore")
                    }
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "Error checking for updates", e)
                }
        } catch (e: Exception) {
            Log.e(TAG, "Error checking for updates", e)
        }
    }

    /**
     * Open the Play Store to update the app
     * @param context The context to use for starting the activity
     */
    fun openPlayStore(context: Context) {
        try {
            val packageName = context.packageName
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(
                "https://play.google.com/store/apps/details?id=$packageName"
            ))
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } catch (e: Exception) {
            Log.e(TAG, "Error opening Play Store", e)
        }
    }

    /**
     * Get the app version name
     * @param context The context to use for getting the package info
     * @return The version name or an empty string if an error occurs
     */
    fun getAppVersionName(context: Context): String {
        return try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            packageInfo.versionName ?: ""
        } catch (e: PackageManager.NameNotFoundException) {
            Log.e(TAG, "Error getting version name", e)
            ""
        }
    }

    /**
     * Get the app version code
     * @param context The context to use for getting the package info
     * @return The version code or 0 if an error occurs
     */
    fun getAppVersionCode(context: Context): Int {
        return try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
                packageInfo.longVersionCode.toInt()
            } else {
                @Suppress("DEPRECATION")
                packageInfo.versionCode
            }
        } catch (e: PackageManager.NameNotFoundException) {
            Log.e(TAG, "Error getting version code", e)
            0
        }
    }
}
