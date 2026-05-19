package com.mhous33.retrorazr.core.extensions

import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction

fun FragmentManager?.onTransaction(body: (FragmentTransaction) -> Unit) {
    val transaction = this?.beginTransaction() ?: return
    body(transaction)
    transaction.commit()
}
