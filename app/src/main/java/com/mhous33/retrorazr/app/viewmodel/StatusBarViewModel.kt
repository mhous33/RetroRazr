package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Bindable
import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.BR
import com.mhous33.retrorazr.R

enum class ChargeState {
    CHARGING,
    CHARGE_COMPLETE,
    NOT_CHARGING,
}

class StatusBarViewModel : BaseObservableViewModel() {
    val chargeState = MutableLiveData(ChargeState.NOT_CHARGING)

    @get:Bindable
    var batteryIcon: Int = R.drawable.status_battery_full
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.batteryIcon)
            }
        }

    @get:Bindable
    var batteryChargingIcon: Int = R.drawable.transparent
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.batteryChargingIcon)
            }
        }

    @get:Bindable
    var signalIcon: Int = R.drawable.status_signal_full
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.signalIcon)
            }
        }

    @get:Bindable
    var bluetoothEnabled: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.bluetoothEnabled)
            }
        }

    @get:Bindable
    var ringStyleIcon: Int = R.drawable.status_ringstyle_loud
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.ringStyleIcon)
            }
        }
}
