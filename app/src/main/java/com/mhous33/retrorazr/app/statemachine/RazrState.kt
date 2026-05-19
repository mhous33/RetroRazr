package com.mhous33.retrorazr.app.statemachine

import java.io.Serializable

interface RazrState : Serializable {
    fun handleAction(action: RazrAction): RazrState
}
