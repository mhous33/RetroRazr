package com.mhous33.retrorazr.core.log

import android.os.Build
import java.util.regex.Pattern

object Logger {
    private const val DEFAULT_TAG = "TTM.TalkToMe"
    private const val TAG_PREFIX = "TTM."
    private const val CLASS_STACK_INDEX = 3
    private val ANONYMOUS_CLASS_PATTERN = Pattern.compile("(\\$\\d+)+$")
    val isProductBuild: Boolean = Build.TYPE == "user" && !(Build.TAGS?.contains("intcfg") ?: false)
    val DEBUG: Boolean = !isProductBuild

    val tag: String
        get() {
            if (!DEBUG) {
                return DEFAULT_TAG
            }
            val stackTrace = Thread.currentThread().stackTrace
            if (stackTrace.size <= CLASS_STACK_INDEX) {
                return DEFAULT_TAG
            }
            var tag = stackTrace[CLASS_STACK_INDEX].className
            val matcher = ANONYMOUS_CLASS_PATTERN.matcher(tag)
            if (matcher.find()) {
                tag = matcher.replaceAll("")
            }
            return TAG_PREFIX + tag.substringAfterLast('.')
        }
}
