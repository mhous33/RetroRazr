package com.mhous33.retrorazr.app.listener

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.database.ContentObserver
import android.media.AudioManager
import android.os.BatteryManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.telephony.SignalStrength
import android.telephony.TelephonyCallback
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.viewmodel.ChargeState
import com.mhous33.retrorazr.app.viewmodel.StatusBarViewModel
import com.mhous33.retrorazr.core.extensions.logD

class StatusBarUpdateListener(
    private val context: Context,
    private val statusBarViewModel: StatusBarViewModel,
) {
    private val telephonyManager: TelephonyManager =
        context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager

    private val audioManager: AudioManager =
        context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    private val bluetoothManager: BluetoothManager? =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as? BluetoothManager

    private val batteryStatusReceiver =
        object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                updateBatteryStatus(intent)
            }
        }

    private val bluetoothReceiver =
        object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                updateBluetoothStatus()
            }
        }

    private val ringerModeReceiver =
        object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                updateRingStyleStatus()
            }
        }

    private val vibrationSettingsObserver =
        object : ContentObserver(Handler(Looper.getMainLooper())) {
            override fun onChange(selfChange: Boolean) {
                logD { "vibration setting changed" }
                updateRingStyleStatus()
            }
        }

    private var telephonyCallback: TelephonyCallback? = null

    @Suppress("DEPRECATION")
    private val phoneStateListener =
        object : android.telephony.PhoneStateListener() {
            @Deprecated("Deprecated in Java")
            override fun onSignalStrengthsChanged(signalStrength: SignalStrength?) {
                updateSignalStatus(signalStrength?.level ?: 0)
            }
        }

    fun startListening() {
        registerBatteryStatusReceiver()
        registerSignalStrengthListener()
        registerBluetoothReceiver()
        registerRingerModeReceiver()
        registerVibrationObservers()
    }

    fun stopListening() {
        unregisterBatteryStatusReceiver()
        unregisterSignalStrengthListener()
        unregisterBluetoothReceiver()
        unregisterRingerModeReceiver()
        unregisterVibrationObservers()
    }

    private fun registerSignalStrengthListener() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val callback =
                object : TelephonyCallback(), TelephonyCallback.SignalStrengthsListener {
                    override fun onSignalStrengthsChanged(signalStrength: SignalStrength) {
                        updateSignalStatus(signalStrength.level)
                    }
                }
            telephonyCallback = callback
            telephonyManager.registerTelephonyCallback(context.mainExecutor, callback)
        } else {
            @Suppress("DEPRECATION")
            telephonyManager.listen(
                phoneStateListener,
                android.telephony.PhoneStateListener.LISTEN_SIGNAL_STRENGTHS,
            )
        }
    }

    private fun unregisterSignalStrengthListener() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            telephonyCallback?.let {
                telephonyManager.unregisterTelephonyCallback(it)
                telephonyCallback = null
            }
        } else {
            @Suppress("DEPRECATION")
            telephonyManager.listen(
                phoneStateListener,
                android.telephony.PhoneStateListener.LISTEN_NONE,
            )
        }
    }

    private fun registerBatteryStatusReceiver() {
        val intentFilter = IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        val batteryStatus =
            ContextCompat.registerReceiver(
                context,
                batteryStatusReceiver,
                intentFilter,
                ContextCompat.RECEIVER_EXPORTED,
            )
        updateBatteryStatus(batteryStatus)
    }

    private fun unregisterBatteryStatusReceiver() {
        context.unregisterReceiver(batteryStatusReceiver)
    }

    private fun registerBluetoothReceiver() {
        val intentFilter = IntentFilter(BluetoothAdapter.ACTION_STATE_CHANGED)
        ContextCompat.registerReceiver(
            context,
            bluetoothReceiver,
            intentFilter,
            ContextCompat.RECEIVER_EXPORTED,
        )
        updateBluetoothStatus()
    }

    private fun unregisterBluetoothReceiver() {
        context.unregisterReceiver(bluetoothReceiver)
    }

    private fun registerRingerModeReceiver() {
        val intentFilter =
            IntentFilter(AudioManager.RINGER_MODE_CHANGED_ACTION).apply {
                addAction("android.media.VOLUME_CHANGED_ACTION")
            }
        ContextCompat.registerReceiver(
            context,
            ringerModeReceiver,
            intentFilter,
            ContextCompat.RECEIVER_EXPORTED,
        )
        updateRingStyleStatus()
    }

    private fun unregisterRingerModeReceiver() {
        context.unregisterReceiver(ringerModeReceiver)
    }

    private fun registerVibrationObservers() {
        @Suppress("DEPRECATION")
        val vibrateUri = Settings.System.getUriFor(Settings.System.VIBRATE_WHEN_RINGING)
        context.contentResolver.registerContentObserver(
            vibrateUri,
            false,
            vibrationSettingsObserver,
        )
        val rampingGlobalUri = Settings.Global.getUriFor("apply_ramping_ringer")
        context.contentResolver.registerContentObserver(
            rampingGlobalUri,
            false,
            vibrationSettingsObserver,
        )
        val rampingSystemUri = Settings.System.getUriFor("apply_ramping_ringer")
        context.contentResolver.registerContentObserver(
            rampingSystemUri,
            false,
            vibrationSettingsObserver,
        )
    }

    private fun unregisterVibrationObservers() {
        context.contentResolver.unregisterContentObserver(vibrationSettingsObserver)
    }

    private fun updateBatteryStatus(batteryStatus: Intent?) {
        val status = batteryStatus?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        val chargePlug = batteryStatus?.getIntExtra(BatteryManager.EXTRA_PLUGGED, -1) ?: -1
        val level = batteryStatus?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = batteryStatus?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val batteryPct = if (scale > 0) level / scale.toFloat() else 0f
        val isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING && batteryPct < 1f
        val isChargeComplete = (chargePlug > 0) && (batteryPct >= 1f)
        logD { "isCharging: $isCharging - source: $chargePlug - level: $batteryPct" }

        val chargeState =
            when {
                isCharging -> ChargeState.CHARGING
                isChargeComplete -> ChargeState.CHARGE_COMPLETE
                else -> ChargeState.NOT_CHARGING
            }

        if (statusBarViewModel.chargeState.value != chargeState) {
            statusBarViewModel.chargeState.value = chargeState
        }

        statusBarViewModel.batteryChargingIcon =
            when {
                batteryPct > 0.9 -> R.drawable.status_battery_charging_3bar
                batteryPct > 0.5 -> R.drawable.status_battery_charging_2bar
                batteryPct > 0.2 -> R.drawable.status_battery_charging_1bar
                else -> R.drawable.transparent
            }

        statusBarViewModel.batteryIcon =
            when {
                batteryPct > 0.9 -> R.drawable.status_battery_full
                batteryPct > 0.5 -> R.drawable.status_battery_2bar
                batteryPct > 0.2 -> R.drawable.status_battery_1bar
                else -> R.drawable.status_battery_0bar_red
            }
    }

    private fun updateSignalStatus(level: Int) {
        logD { "signal level: $level" }
        statusBarViewModel.signalIcon =
            when (level) {
                0 -> R.drawable.status_signal_1bar
                1 -> R.drawable.status_signal_2bar
                2 -> R.drawable.status_signal_3bar
                3 -> R.drawable.status_signal_4bar
                else -> R.drawable.status_signal_full
            }
    }

    private fun updateBluetoothStatus() {
        bluetoothManager?.adapter?.isEnabled?.let { statusBarViewModel.bluetoothEnabled = it }
    }

    private fun updateRingStyleStatus() {
        statusBarViewModel.ringStyleIcon =
            when (audioManager.ringerMode) {
                AudioManager.RINGER_MODE_SILENT -> R.drawable.status_ringstyle_silent
                AudioManager.RINGER_MODE_VIBRATE -> R.drawable.status_ringstyle_vibrate
                // RINGER_MODE_NORMAL
                else -> {
                    @Suppress("DEPRECATION")
                    val vibrateWhenRinging =
                        Settings.System.getInt(
                            context.contentResolver,
                            Settings.System.VIBRATE_WHEN_RINGING,
                            0,
                        ) == 1

                    val applyRampingRinger =
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            audioManager.isRampingRingerEnabled
                        } else {
                            val globalRamping =
                                Settings.Global.getInt(
                                    context.contentResolver,
                                    "apply_ramping_ringer",
                                    0,
                                ) == 1
                            val systemRamping =
                                Settings.System.getInt(
                                    context.contentResolver,
                                    "apply_ramping_ringer",
                                    0,
                                ) == 1
                            globalRamping || systemRamping
                        }

                    if (vibrateWhenRinging) {
                        if (applyRampingRinger) R.drawable.status_ringstyle_vibe_then_ring
                        else R.drawable.status_ringstyle_vibe_and_ring
                    } else {
                        val currentVol = audioManager.getStreamVolume(AudioManager.STREAM_RING)
                        val maxVol = audioManager.getStreamMaxVolume(AudioManager.STREAM_RING)
                        if (currentVol < maxVol / 2) R.drawable.status_ringstyle_soft
                        else R.drawable.status_ringstyle_loud
                    }
                }
            }
    }
}
