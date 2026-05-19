package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateOff

class StateViewModel : BaseObservableViewModel() {
    val currentState = MutableLiveData<RazrState>()

    fun handleStateChangeAction(action: RazrAction) {
        val value = getState()
        val newState = value?.handleAction(action)
        if (newState != null && newState != value) {
            setState(newState)
        }
    }

    fun start() {
        currentState.value = RazrStateOff()
    }

    fun setState(state: RazrState) {
        currentState.value = state
    }

    fun getState(): RazrState? = currentState.value
}
