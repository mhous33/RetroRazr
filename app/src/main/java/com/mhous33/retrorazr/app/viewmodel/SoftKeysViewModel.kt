package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Bindable
import com.mhous33.retrorazr.BR

class SoftKeysViewModel : BaseObservableViewModel() {
    @get:Bindable
    var leftSoftKeyText: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.leftSoftKeyText)
            }
        }

    @get:Bindable
    var rightSoftKeyText: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.rightSoftKeyText)
            }
        }
}
