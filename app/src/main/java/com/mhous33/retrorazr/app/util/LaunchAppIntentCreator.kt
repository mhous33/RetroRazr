package com.mhous33.retrorazr.app.util

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.Intent.ACTION_MAIN
import android.content.Intent.CATEGORY_APP_BROWSER
import android.content.Intent.CATEGORY_APP_CALCULATOR
import android.content.Intent.CATEGORY_APP_CALENDAR
import android.content.Intent.CATEGORY_APP_CONTACTS
import android.content.Intent.CATEGORY_APP_GALLERY
import android.content.Intent.CATEGORY_APP_MESSAGING
import android.content.Intent.CATEGORY_APP_MUSIC
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.AlarmClock
import android.provider.ContactsContract
import android.provider.MediaStore
import android.provider.Settings
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.GreetingInputActivity
import com.mhous33.retrorazr.app.RazrActivity
import com.mhous33.retrorazr.core.extensions.logE
import java.io.File
import java.io.FileOutputStream

object LaunchAppIntentCreator {
    fun createLaunchDialerIntent(context: Context, phoneNumber: String = ""): Intent {
        val hasCallPermission =
            ContextCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) ==
                PackageManager.PERMISSION_GRANTED

        val action = if (hasCallPermission) Intent.ACTION_CALL else Intent.ACTION_DIAL
        return Intent(action).apply { data = Uri.fromParts("tel", phoneNumber, null) }
    }

    fun createSendSmsIntent(phoneNumber: String, body: String = ""): Intent =
        Intent(Intent.ACTION_SENDTO, Uri.fromParts("smsto", phoneNumber, null)).apply {
            putExtra("sms_body", body)
        }

    fun createInsertContactIntent(phoneNumber: String): Intent =
        Intent(Intent.ACTION_INSERT).apply {
            type = ContactsContract.RawContacts.CONTENT_TYPE
            putExtra(ContactsContract.Intents.Insert.PHONE, phoneNumber)
        }

    fun createLaunchRazrActivityIntent(context: Context): Intent =
        Intent(context, RazrActivity::class.java).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }

    fun createLaunchAlarmClockIntent(): Intent = Intent(AlarmClock.ACTION_SHOW_ALARMS)

    fun createLaunchAppInfoIntent(packageName: String): Intent =
        Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.fromParts("package", packageName, null)
        }

    fun createLaunchBluetoothLinkIntent(): Intent = Intent(Settings.ACTION_BLUETOOTH_SETTINGS)

    fun createLaunchBrowserIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_BROWSER)

    fun createLaunchCalculatorIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_CALCULATOR)

    fun createLaunchCameraIntent(): Intent = Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)

    fun createLaunchDatebookIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_CALENDAR)

    fun createLaunchGreetingInputActivityIntent(context: Context): Intent =
        Intent(context, GreetingInputActivity::class.java)

    fun createLaunchIMIntent(): Intent =
        Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            // putExtra(Intent.EXTRA_TEXT, "")
            putExtra(Intent.EXTRA_TEXT, "\u200B")
        }

    fun createLaunchInitialSetupIntent(): Intent = Intent(Settings.ACTION_SETTINGS)

    fun createLaunchJavaSettingsIntent(): Intent =
        Intent(Settings.ACTION_MANAGE_ALL_APPLICATIONS_SETTINGS)

    fun createLaunchMessagesIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_MESSAGING)

    fun createLaunchNetworkIntent(): Intent = Intent(Settings.ACTION_NETWORK_OPERATOR_SETTINGS)

    fun createLaunchPhonebookIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_CONTACTS)

    fun createLaunchPhoneStatusIntent(): Intent = Intent(Settings.ACTION_DEVICE_INFO_SETTINGS)

    fun createLaunchPicturesIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_GALLERY)

    /* fun createLaunchRecentCallsIntent(): Intent =
    Intent(Intent.ACTION_VIEW, CallLog.Calls.CONTENT_URI) */

    fun createLaunchRecentCallsIntent(context: Context): Intent {
        val dialIntent = Intent(Intent.ACTION_DIAL)
        val packageName = dialIntent.resolveActivity(context.packageManager)?.packageName
        val launchIntent = packageName?.let { context.packageManager.getLaunchIntentForPackage(it) }
        return launchIntent ?: dialIntent
    }

    fun createLaunchRingStylesIntent(): Intent = Intent(Settings.ACTION_SOUND_SETTINGS)

    fun createLaunchSecurityIntent(): Intent = Intent(Settings.ACTION_SECURITY_SETTINGS)

    fun createLaunchSIMApplicationsIntent(): Intent =
        // Intent(Settings.ACTION_MANAGE_ALL_SIM_PROFILES_SETTINGS)
        Intent("android.settings.MANAGE_ALL_SIM_PROFILES_SETTINGS")

    fun createLaunchSoundsIntent(): Intent =
        Intent.makeMainSelectorActivity(ACTION_MAIN, CATEGORY_APP_MUSIC)

    fun createLaunchSyncIntent(): Intent = Intent(Settings.ACTION_SYNC_SETTINGS)

    fun createLaunchVideoCameraIntent(): Intent = Intent(MediaStore.INTENT_ACTION_VIDEO_CAMERA)

    fun createLaunchVideosIntent(context: Context): Intent {
        val cacheDir = File(context.cacheDir, "video")
        if (!cacheDir.exists()) {
            cacheDir.mkdirs()
        }
        val videoFile = File(cacheDir, "video_motorazr.webm")
        try {
            val inputStream = context.resources.openRawResource(R.raw.video_motorazr)
            val outputStream = FileOutputStream(videoFile)
            inputStream.use { input -> outputStream.use { output -> input.copyTo(output) } }
        } catch (_: Exception) {
            logE { "Failed to copy video to cache" }
            return createLaunchPicturesIntent()
        }
        val authority = "${context.packageName}.fileprovider"
        val videoUri = FileProvider.getUriForFile(context, authority, videoFile)
        return Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(videoUri, "video/webm")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
    }

    fun createLaunchVoiceRecordsIntent(): Intent =
        Intent(MediaStore.Audio.Media.RECORD_SOUND_ACTION)
}
