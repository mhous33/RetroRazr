package com.mhous33.retrorazr.app.model

import android.content.Context
import android.content.Intent
import com.mhous33.retrorazr.app.statemachine.RazrAction

sealed interface MenuAction {
    data class StateChange(val action: RazrAction) : MenuAction

    data class LaunchIntent(val intent: Intent) : MenuAction

    data class LaunchIntentWithContext(val intentCreator: (Context) -> Intent) : MenuAction

    data class LaunchBrowserIntent(val intent: Intent) : MenuAction

    data class InsertChar(val char: String) : MenuAction

    data object SendMessage : MenuAction
}
