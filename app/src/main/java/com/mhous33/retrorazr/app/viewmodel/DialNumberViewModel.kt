package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Bindable
import com.mhous33.retrorazr.BR

class DialNumberViewModel : BaseObservableViewModel() {
    var dialedNumber: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.displayedNumber)
            }
        }

    @get:Bindable
    var displayedNumber: String
        get() {
            val displayStr = dialedNumber.replace(',', 'p').replace(';', 'w')
            return if (displayStr.isNotEmpty()) displayStr + "\u200A" else ""
        }
        set(value) {
            dialedNumber = value.replace('p', ',').replace('w', ';').replace("\u200A", "")
        }
}
