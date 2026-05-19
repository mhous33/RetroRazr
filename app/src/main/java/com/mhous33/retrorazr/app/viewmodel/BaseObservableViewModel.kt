package com.mhous33.retrorazr.app.viewmodel

import androidx.databinding.Observable
import androidx.databinding.PropertyChangeRegistry
import androidx.lifecycle.ViewModel
import com.mhous33.retrorazr.core.extensions.logD

abstract class BaseObservableViewModel : ViewModel(), Observable {
    private val callbacks = PropertyChangeRegistry()

    protected fun notifyPropertyChanged(fieldId: Int) {
        logD { "notifyPropertyChanged" }
        callbacks.notifyCallbacks(this, fieldId, null)
    }

    override fun addOnPropertyChangedCallback(callback: Observable.OnPropertyChangedCallback) {
        logD { "addOnPropertyChangedCallback" }
        callbacks.add(callback)
    }

    override fun removeOnPropertyChangedCallback(callback: Observable.OnPropertyChangedCallback) {
        logD { "removeOnPropertyChangedCallback" }
        callbacks.remove(callback)
    }
}
