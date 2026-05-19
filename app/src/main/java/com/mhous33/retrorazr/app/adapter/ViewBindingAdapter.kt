package com.mhous33.retrorazr.app.adapter

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.databinding.BindingAdapter
import androidx.recyclerview.widget.RecyclerView
import com.mhous33.retrorazr.app.util.ActionMapper
import com.mhous33.retrorazr.app.view.AnalogClockView
import com.mhous33.retrorazr.app.view.BorderedTextView

object ViewBindingAdapter {
    @JvmStatic
    @BindingAdapter("android:background")
    fun setBackground(view: View, resId: Int?) {
        if (resId != null) {
            view.setBackgroundResource(resId)
        }
    }

    @JvmStatic
    @BindingAdapter("android:paddingBottom")
    fun setPaddingBottom(view: View, resId: Int?) {
        if (resId != null) {
            val padding = view.resources.getDimensionPixelSize(resId)
            view.setPadding(view.paddingLeft, view.paddingTop, view.paddingRight, padding)
        }
    }

    @JvmStatic
    @BindingAdapter("android:paddingTop")
    fun setPaddingTop(view: View, resId: Int?) {
        if (resId != null) {
            val padding = view.resources.getDimensionPixelSize(resId)
            view.setPadding(view.paddingLeft, padding, view.paddingRight, view.paddingBottom)
        }
    }

    @JvmStatic
    @BindingAdapter("android:scrollbarThumbVertical")
    fun setScrollbarThumbVertical(view: View, resId: Int?) {
        if (resId != null) {
            view.verticalScrollbarThumbDrawable =
                AppCompatResources.getDrawable(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("android:scrollbarTrackVertical")
    fun setScrollbarTrackVertical(view: View, resId: Int?) {
        if (resId != null) {
            view.verticalScrollbarTrackDrawable =
                AppCompatResources.getDrawable(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("layout_constraintHorizontal_bias")
    fun setLayoutConstraintHorizontalBias(view: View, bias: Float?) {
        val params = view.layoutParams as? ConstraintLayout.LayoutParams
        if (params != null && bias != null) {
            params.horizontalBias = bias
            view.layoutParams = params
        }
    }

    @JvmStatic
    @BindingAdapter("tint")
    fun setTint(view: ImageView, resId: Int?) {
        if (resId != null) {
            view.imageTintList = AppCompatResources.getColorStateList(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("actionIcon")
    fun setActionIcon(view: ImageView, actionId: String?) {
        val iconRes = ActionMapper.getActionData(actionId)?.iconRes
        if (iconRes != null) {
            view.setImageResource(iconRes)
        }
    }

    @JvmStatic
    @BindingAdapter("clockFace")
    fun setClockFace(view: AnalogClockView, resId: Int?) {
        if (resId != null) {
            view.clockFace = AppCompatResources.getDrawable(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("clockHandsColor")
    fun setClockHandsColor(view: AnalogClockView, resId: Int?) {
        if (resId != null) {
            view.clockHandsColor = ContextCompat.getColor(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("clockHandsShadowColor")
    fun setClockHandsShadowColor(view: AnalogClockView, resId: Int?) {
        if (resId != null) {
            view.clockHandsShadowColor = ContextCompat.getColor(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter("razrTextColor")
    fun setTextColor(view: TextView, resId: Int?) {
        if (resId != null) {
            view.setTextColor(ContextCompat.getColor(view.context, resId))
        }
    }

    @JvmStatic
    @BindingAdapter("razrTextColorStateList")
    fun setTextColorStateList(view: TextView, resId: Int?) {
        if (resId != null) {
            view.setTextColor(AppCompatResources.getColorStateList(view.context, resId))
        }
    }

    @JvmStatic
    @BindingAdapter("underlineColor")
    fun setUnderlineColor(view: BorderedTextView, resId: Int?) {
        if (resId != null) {
            view.underlineColor = AppCompatResources.getColorStateList(view.context, resId)
        }
    }

    @JvmStatic
    @BindingAdapter(value = ["scrollbarTrackVisibility", "targetRecyclerView"], requireAll = true)
    fun setScrollbarTrackVisibility(
        view: ImageView,
        alwaysVisible: Boolean,
        recyclerView: RecyclerView?,
    ) {
        if (recyclerView == null) {
            view.visibility = if (alwaysVisible) View.VISIBLE else View.GONE
            return
        }

        val updateVisibility = {
            if (alwaysVisible) {
                view.visibility = View.VISIBLE
            } else {
                val isScrollable = recyclerView.computeVerticalScrollRange() > recyclerView.height
                view.visibility = if (isScrollable) View.VISIBLE else View.GONE
            }
        }

        if (recyclerView.isLaidOut) {
            updateVisibility()
        }

        recyclerView.viewTreeObserver.addOnGlobalLayoutListener { updateVisibility() }
    }
}
