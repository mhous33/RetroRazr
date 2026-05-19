package com.mhous33.retrorazr.app.model

import android.graphics.drawable.Drawable
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class MenuItem(
    @param:StringRes val labelRes: Int,
    val labelString: String? = null,
    @param:DrawableRes val iconRes: Int? = null,
    val iconDrawable: Drawable? = null,
    @param:DrawableRes val highlightIconRes: Int? = null,
    @param:StringRes val valueRes: Int? = null,
    val valueString: String? = null,
    val valueId: String? = null,
    val isChecked: Boolean = false,
    val action: MenuAction? = null,
    val isPhantom: Boolean = false,
    // wallpaper
    val sizeValue: String? = null,
    val indexPercent: Float = 0f,
    @param:DrawableRes val toastIconRes: Int? = null,
)
