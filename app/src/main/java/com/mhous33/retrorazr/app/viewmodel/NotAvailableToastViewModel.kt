package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Bindable
import com.mhous33.retrorazr.BR

class NotAvailableToastViewModel : BaseObservableViewModel() {
    @get:Bindable
    var labelRes: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.labelRes)
            }
        }
}
