package com.mhous33.retrorazr.app.adapter

import android.view.View
import android.view.ViewGroup
import androidx.annotation.DimenRes
import androidx.constraintlayout.widget.Guideline
import androidx.databinding.BindingAdapter

object LayoutBindingAdapter {
    @JvmStatic
    @BindingAdapter("layout_constraintGuide_begin")
    fun setLayoutConstraintGuideBegin(guideline: Guideline, resId: Int?) {
        if (resId != null) {
            val dimen = guideline.resources.getDimensionPixelSize(resId)
            guideline.setGuidelineBegin(dimen)
        }
    }

    @JvmStatic
    @BindingAdapter("layout_constraintGuide_end")
    fun setLayoutConstraintGuideEnd(guideline: Guideline, resId: Int?) {
        if (resId != null) {
            val dimen = guideline.resources.getDimensionPixelSize(resId)
            guideline.setGuidelineEnd(dimen)
        }
    }

    @JvmStatic
    @BindingAdapter("layout_constraintGuide_percent")
    fun setLayoutConstraintGuidePercent(guideline: Guideline, percent: Float?) {
        if (percent != null) {
            guideline.setGuidelinePercent(percent)
        }
    }

    @JvmStatic
    @BindingAdapter(
        value =
            [
                "android:layout_marginTop",
                "android:layout_marginBottom",
                "android:layout_marginStart",
                "android:layout_marginEnd",
                "android:layout_width",
                "android:layout_height",
            ],
        requireAll = false,
    )
    fun setViewDimensions(
        view: View,
        @DimenRes marginTop: Int?,
        @DimenRes marginBottom: Int?,
        @DimenRes marginStart: Int?,
        @DimenRes marginEnd: Int?,
        @DimenRes width: Int?,
        @DimenRes height: Int?,
    ) {
        val layoutParams = view.layoutParams as? ViewGroup.MarginLayoutParams ?: return

        marginTop.ifValidRes(view) { layoutParams.topMargin = it }
        marginBottom.ifValidRes(view) { layoutParams.bottomMargin = it }
        marginStart.ifValidRes(view) { layoutParams.marginStart = it }
        marginEnd.ifValidRes(view) { layoutParams.marginEnd = it }
        width.ifValidRes(view) { layoutParams.width = it }
        height.ifValidRes(view) { layoutParams.height = it }

        view.layoutParams = layoutParams
    }

    private inline fun Int?.ifValidRes(view: View, action: (Int) -> Unit) {
        if (this != null) {
            action(view.resources.getDimensionPixelSize(this))
        }
    }
}
