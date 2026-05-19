package com.mhous33.retrorazr.app.repository

import android.content.Context
import android.util.TypedValue
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import org.xmlpull.v1.XmlPullParser

class WallpaperRepository(private val context: Context) {
    private val _wallpapers: List<MenuItem> by lazy {
        val items =
            listOf(
                MenuItem(labelRes = R.string.wallpaper_none, iconRes = R.drawable.transparent),
                MenuItem(labelRes = R.string.wallpaper_techno, iconRes = R.drawable.wp_techno_c),
                MenuItem(labelRes = R.string.wallpaper_neon, iconRes = R.drawable.wp_neon_c),
                MenuItem(labelRes = R.string.wallpaper_ss_fan, iconRes = R.drawable.ss_fan),
                MenuItem(
                    labelRes = R.string.wallpaper_ss_sapphire,
                    iconRes = R.drawable.ss_sapphire,
                ),
                MenuItem(labelRes = R.string.wallpaper_ss_silver, iconRes = R.drawable.ss_silver),
                MenuItem(labelRes = R.string.wallpaper_ss_moto, iconRes = R.drawable.ss_moto),
                MenuItem(
                    labelRes = R.string.wallpaper_ss_nocturne,
                    iconRes = R.drawable.ss_nocturne,
                ),
                MenuItem(labelRes = R.string.wallpaper_ss_streaks, iconRes = R.drawable.ss_streaks),
                MenuItem(labelRes = R.string.wallpaper_ss_metal, iconRes = R.drawable.ss_metal),
                MenuItem(
                    labelRes = R.string.wallpaper_caribbean,
                    iconRes = R.drawable.wp_caribbean,
                ),
                MenuItem(labelRes = R.string.wallpaper_passion, iconRes = R.drawable.wp_passion),
                MenuItem(labelRes = R.string.wallpaper_silver, iconRes = R.drawable.wp_silver),
                MenuItem(labelRes = R.string.wallpaper_moto, iconRes = R.drawable.wp_moto),
                MenuItem(labelRes = R.string.wallpaper_pacific, iconRes = R.drawable.wp_pacific),
                MenuItem(
                    labelRes = R.string.wallpaper_luminescence,
                    iconRes = R.drawable.wp_luminescence,
                ),
                MenuItem(labelRes = R.string.wallpaper_food, iconRes = R.drawable.wp_food),
                MenuItem(
                    labelRes = R.string.wallpaper_higher_plane,
                    iconRes = R.drawable.wp_higher_plane,
                ),
            )

        items.mapIndexed { index, item ->
            val sizeBytes = getFileSize(item.iconRes)
            val labelBytes = context.getString(R.string.label_bytes)
            val labelK = context.getString(R.string.label_k)
            item.copy(
                sizeValue = if (sizeBytes == 0L) "0$labelBytes" else "${sizeBytes / 1024}$labelK",
                indexPercent = index.toFloat() / (items.size - 1),
                toastIconRes =
                    if (item.labelRes == R.string.wallpaper_none) {
                        R.drawable.icon_none_small
                    } else {
                        R.drawable.icon_image_small
                    },
            )
        }
    }

    fun getWallpapers(): List<MenuItem> = _wallpapers

    fun getDrawableForLabel(labelRes: Int?, returnAnimation: Boolean): Int {
        val item = getWallpapers().find { it.labelRes == labelRes }
        val resId = item?.iconRes ?: return R.drawable.wp_moto
        if (returnAnimation || resId == R.drawable.transparent || !isXmlResource(resId)) {
            return resId
        }
        return getAnimationFrames(resId).firstOrNull() ?: resId
    }

    fun getLabelForDrawable(drawableRes: Int): Int? =
        getWallpapers().find { it.iconRes == drawableRes }?.labelRes

    private fun getFileSize(resId: Int?): Long {
        if (resId == null || resId == R.drawable.transparent) return 0L
        if (isXmlResource(resId)) {
            val frames = getAnimationFrames(resId)
            if (frames.isNotEmpty()) {
                return frames.sumOf { getFileSize(it) }
            }
        }
        return context.resources.openRawResource(resId).use { it.available().toLong() }
    }

    private fun isXmlResource(resId: Int): Boolean {
        val value = TypedValue()
        context.resources.getValue(resId, value, true)
        return value.string?.endsWith(".xml") == true
    }

    private fun getAnimationFrames(resId: Int): List<Int> {
        val frames = mutableListOf<Int>()
        val parser = context.resources.getXml(resId)
        var eventType = parser.eventType
        while (eventType != XmlPullParser.END_DOCUMENT) {
            if (eventType == XmlPullParser.START_TAG && parser.name == "item") {
                val drawableRes =
                    parser.getAttributeResourceValue(
                        "http://schemas.android.com/apk/res/android",
                        "drawable",
                        0,
                    )
                if (drawableRes != 0) {
                    frames.add(drawableRes)
                }
            }
            eventType = parser.next()
        }
        return frames
    }
}
