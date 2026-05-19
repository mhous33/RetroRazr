package com.mhous33.retrorazr.app.viewmodel

import android.view.HapticFeedbackConstants
import android.view.View
import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.core.extensions.logD

class ButtonsViewModel : BaseObservableViewModel() {
    val action: MutableLiveData<RazrAction> by lazy { MutableLiveData<RazrAction>() }

    fun doLongClickAction(v: View, performedAction: RazrAction) {
        v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        action.value = performedAction
    }

    fun doClickAction(v: View, performedAction: RazrAction) {
        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
        action.value = performedAction
    }

    fun onEndButtonLongClick(v: View): Boolean {
        logD { "onEndButtonLongClick" }
        doLongClickAction(v, RazrAction.EndButtonLongClick)
        return true
    }

    fun onEndButtonClick(v: View) {
        logD { "onEndButtonClick" }
        doClickAction(v, RazrAction.EndButtonClick)
    }

    fun onCallButtonClick(v: View) {
        logD { "onCallButtonClick" }
        doClickAction(v, RazrAction.CallButtonClick)
    }

    fun onBrowserButtonClick(v: View) {
        logD { "onBrowserButtonClick" }
        doClickAction(v, RazrAction.BrowserButtonClick)
    }

    fun onClearButtonClick(v: View) {
        logD { "onClearButtonClick" }
        doClickAction(v, RazrAction.ClearButtonClick)
    }

    fun onClearButtonLongClick(v: View): Boolean {
        logD { "onClearButtonLongClick" }
        doLongClickAction(v, RazrAction.ClearButtonLongClick)
        return true
    }

    fun onDigitButtonLongClick(v: View, digit: Char): Boolean {
        logD { "onDigitButtonLongClick" }
        doLongClickAction(v, RazrAction.DigitButtonClick(digit))
        return true
    }

    fun onDigitButtonClick(v: View, digit: Char) {
        logD { "onDigitButtonClick: $digit" }
        doClickAction(v, RazrAction.DigitButtonClick(digit))
    }

    fun onCenterSoftKeyClick(v: View) {
        logD { "onCenterSoftKeyClick" }
        doClickAction(v, RazrAction.CenterSoftKeyButtonClick)
    }

    fun onLeftSoftKeyClick(v: View) {
        logD { "onLeftSoftKeyClick" }
        doClickAction(v, RazrAction.LeftSoftKeyButtonClick)
    }

    fun onRightSoftKeyClick(v: View) {
        logD { "onRightSoftKeyClick" }
        doClickAction(v, RazrAction.RightSoftKeyButtonClick)
    }

    fun onClickUp(v: View) {
        logD { "onClickUp" }
        doClickAction(v, RazrAction.UpButtonClick)
    }

    fun onClickDown(v: View) {
        logD { "onClickDown" }
        doClickAction(v, RazrAction.DownButtonClick)
    }

    fun onClickLeft(v: View) {
        logD { "onClickLeft" }
        doClickAction(v, RazrAction.LeftButtonClick)
    }

    fun onClickRight(v: View) {
        logD { "onClickRight" }
        doClickAction(v, RazrAction.RightButtonClick)
    }

    fun onClickCenter(v: View) {
        logD { "onClickCenter" }
        doClickAction(v, RazrAction.CenterButtonClick)
    }
}
