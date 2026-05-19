package com.mhous33.retrorazr.app.quicksettings

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.os.Build
import android.service.quicksettings.TileService
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator
import com.mhous33.retrorazr.core.extensions.logV

class LaunchRetroModeTileService : TileService() {
    @SuppressLint("StartActivityAndCollapseDeprecated")
    override fun onClick() {
        logV { "Start RetroRazr from Quick Settings tile!" }
        val intent = LaunchAppIntentCreator.createLaunchRazrActivityIntent(this)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            val pendingIntent =
                PendingIntent.getActivity(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                )
            startActivityAndCollapse(pendingIntent)
        } else {
            @Suppress("DEPRECATION") startActivityAndCollapse(intent)
        }
    }
}
