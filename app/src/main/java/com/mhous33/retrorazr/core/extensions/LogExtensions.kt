package com.mhous33.retrorazr.core.extensions

import android.util.Log
import com.mhous33.retrorazr.core.log.Logger

inline fun logD(tag: String = Logger.tag, desc: () -> String) {
    if (Logger.DEBUG) {
        Log.d(tag, desc())
    }
}

inline fun logV(tag: String = Logger.tag, desc: () -> String) {
    if (Logger.DEBUG) {
        Log.v(tag, desc())
    }
}

inline fun logE(tag: String = Logger.tag, desc: () -> String) {
    Log.e(tag, desc())
}

inline fun logE(tag: String = Logger.tag, desc: () -> String, tr: () -> Throwable) {
    Log.e(tag, desc(), tr())
}

inline fun logW(tag: String = Logger.tag, desc: () -> String) {
    if (Logger.DEBUG) {
        Log.w(tag, desc())
    }
}

inline fun logW(tag: String = Logger.tag, desc: () -> String, tr: () -> Throwable) {
    if (Logger.DEBUG) {
        Log.w(tag, desc(), tr())
    }
}
