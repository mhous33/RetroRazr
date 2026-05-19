package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Bindable
import com.mhous33.retrorazr.BR
import com.mhous33.retrorazr.R

class PersonalizeToastViewModel : BaseObservableViewModel() {
    @get:Bindable
    var settingLabel: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.settingLabel)
            }
        }

    @get:Bindable
    var imageIcon: Int = R.drawable.icon_image_small
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.imageIcon)
            }
        }

    @get:Bindable
    var showImageIcon: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.showImageIcon)
            }
        }

    @get:Bindable
    var settingValue: String = ""
        set(value) {
            if (field != value) {
                field = value
                notifyPropertyChanged(BR.settingValue)
            }
        }
}
