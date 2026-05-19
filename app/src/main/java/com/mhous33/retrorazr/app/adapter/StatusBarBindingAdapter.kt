package com.mhous33.retrorazr.app.adapter

import android.view.View
import android.view.animation.AlphaAnimation
import android.view.animation.Animation
import android.view.animation.Interpolator
import android.widget.ImageView
import androidx.appcompat.content.res.AppCompatResources
import androidx.databinding.BindingAdapter
import com.mhous33.retrorazr.app.viewmodel.ChargeState

object StatusBarBindingAdapter {
    @JvmStatic
    @BindingAdapter("srcCompat")
    fun setSrcCompat(v: ImageView, srcRes: Int) {
        v.setImageDrawable(AppCompatResources.getDrawable(v.context, srcRes))
    }

    @JvmStatic
    @BindingAdapter("chargingAnimation")
    fun setChargingAnimation(v: View, state: ChargeState?) {
        if (state == ChargeState.CHARGING) {
            val animation = AlphaAnimation(1f, 0f)
            animation.apply {
                duration = 980L
                interpolator = Interpolator { if (it < 0.5f) 0f else 1f }
                repeatCount = Animation.INFINITE
            }
            v.startAnimation(animation)
        } else {
            v.apply {
                clearAnimation()
                alpha = 1f
            }
        }
    }
}
