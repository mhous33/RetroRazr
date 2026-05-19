package com.mhous33.retrorazr.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.TelephonyManager
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator
import com.mhous33.retrorazr.core.extensions.logV

class EnableRetroModeReceiver : BroadcastReceiver() {
    companion object {
        private const val SECRET_CODE = "7297"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (TelephonyManager.ACTION_SECRET_CODE == intent.action) {
            val host = intent.data?.host
            if (SECRET_CODE == host) {
                logV { "Start RetroRazr!" }
                context.startActivity(
                    LaunchAppIntentCreator.createLaunchRazrActivityIntent(context)
                )
            }
        }
    }
}
