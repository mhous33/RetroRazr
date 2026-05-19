package com.mhous33.retrorazr.app.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mhous33.retrorazr.R

class SettingsRepository(private val context: Context) {
    companion object {
        private const val PREFS_NAME = "com.mhous33.retrorazr.preferences"
        private const val KEY_ICONS_HIDE = "icons_hide"
        private const val KEY_LAYOUT_LEFT_JUSTIFIED = "layout_left_justified"
        private const val KEY_CLOCK_ANALOG = "clock_analog"
        private const val KEY_WALLPAPER_LAYOUT_FIT_TO_SCREEN = "wallpaper_layout_fit_to_screen"
        private const val KEY_GREETING = "key_greeting"
        private const val KEY_UP_KEY = "up_key"
        private const val KEY_DOWN_KEY = "down_key"
        private const val KEY_LEFT_KEY = "left_key"
        private const val KEY_RIGHT_KEY = "right_key"
        private const val KEY_LEFT_SOFT_KEY = "left_soft_key"
        private const val KEY_RIGHT_SOFT_KEY = "right_soft_key"
        private const val KEY_SCREEN_SAVER = "screen_saver"
        private const val KEY_SCREEN_SAVER_DELAY = "screen_saver_delay"
        private const val KEY_SKIN = "skin"
        private const val KEY_WALLPAPER = "wallpaper"
    }

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _iconsHide = MutableLiveData<Boolean>()
    val iconsHide: LiveData<Boolean> = _iconsHide

    private val _layoutLeftJustified = MutableLiveData<Boolean>()
    val layoutLeftJustified: LiveData<Boolean> = _layoutLeftJustified

    private val _clockAnalog = MutableLiveData<Boolean>()
    val clockAnalog: LiveData<Boolean> = _clockAnalog

    private val _wallpaperLayoutFitToScreen = MutableLiveData<Boolean>()
    val wallpaperLayoutFitToScreen: LiveData<Boolean> = _wallpaperLayoutFitToScreen

    private val _greeting = MutableLiveData<String>()
    val greeting: LiveData<String> = _greeting

    private val _upKey = MutableLiveData<String>()
    val upKey: LiveData<String> = _upKey

    private val _downKey = MutableLiveData<String>()
    val downKey: LiveData<String> = _downKey

    private val _leftKey = MutableLiveData<String>()
    val leftKey: LiveData<String> = _leftKey

    private val _rightKey = MutableLiveData<String>()
    val rightKey: LiveData<String> = _rightKey

    private val _leftSoftKey = MutableLiveData<String>()
    val leftSoftKey: LiveData<String> = _leftSoftKey

    private val _rightSoftKey = MutableLiveData<String>()
    val rightSoftKey: LiveData<String> = _rightSoftKey

    private val _screenSaver = MutableLiveData<Int>()
    val screenSaver: LiveData<Int> = _screenSaver

    private val _screenSaverDelay = MutableLiveData<Int>()
    val screenSaverDelay: LiveData<Int> = _screenSaverDelay

    private val _skin = MutableLiveData<Int>()
    val skin: LiveData<Int> = _skin

    private val _wallpaper = MutableLiveData<Int>()
    val wallpaper: LiveData<Int> = _wallpaper

    private val resourceMap =
        mapOf(
            "skin_moto" to R.string.skin_moto,
            "skin_scarlet" to R.string.skin_scarlet,
            "skin_silver" to R.string.skin_silver,
            "skin_neon" to R.string.skin_neon,
            "skin_techno" to R.string.skin_techno,
            "value_analog" to R.string.value_analog,
            "value_center" to R.string.value_center,
            "value_centered" to R.string.value_centered,
            "value_digital" to R.string.value_digital,
            "value_fit_to_screen" to R.string.value_fit_to_screen,
            "value_hide" to R.string.value_hide,
            "value_left_justified" to R.string.value_left_justified,
            "value_off" to R.string.value_off,
            "value_one_minute" to R.string.value_one_minute,
            "value_show" to R.string.value_show,
            "value_two_minutes" to R.string.value_two_minutes,
            "wallpaper_caribbean" to R.string.wallpaper_caribbean,
            "wallpaper_food" to R.string.wallpaper_food,
            "wallpaper_higher_plane" to R.string.wallpaper_higher_plane,
            "wallpaper_luminescence" to R.string.wallpaper_luminescence,
            "wallpaper_moto" to R.string.wallpaper_moto,
            "wallpaper_none" to R.string.wallpaper_none,
            "wallpaper_pacific" to R.string.wallpaper_pacific,
            "wallpaper_passion" to R.string.wallpaper_passion,
            "wallpaper_silver" to R.string.wallpaper_silver,
            "wallpaper_ss_metal" to R.string.wallpaper_ss_metal,
            "wallpaper_ss_moto" to R.string.wallpaper_ss_moto,
            "wallpaper_ss_nocturne" to R.string.wallpaper_ss_nocturne,
            "wallpaper_ss_sapphire" to R.string.wallpaper_ss_sapphire,
            "wallpaper_ss_silver" to R.string.wallpaper_ss_silver,
            "wallpaper_ss_streaks" to R.string.wallpaper_ss_streaks,
            "wallpaper_neon" to R.string.wallpaper_neon,
            "wallpaper_techno" to R.string.wallpaper_techno,
            "wallpaper_ss_fan" to R.string.wallpaper_ss_fan,
        )

    init {
        _iconsHide.value = sharedPreferences.getBoolean(KEY_ICONS_HIDE, true)
        _layoutLeftJustified.value = sharedPreferences.getBoolean(KEY_LAYOUT_LEFT_JUSTIFIED, true)
        _clockAnalog.value = sharedPreferences.getBoolean(KEY_CLOCK_ANALOG, true)
        _wallpaperLayoutFitToScreen.value =
            sharedPreferences.getBoolean(KEY_WALLPAPER_LAYOUT_FIT_TO_SCREEN, true)
        _greeting.value = sharedPreferences.getString(KEY_GREETING, "")
        _upKey.value =
            sharedPreferences.getString(
                KEY_UP_KEY,
                "action:" + getResName(R.string.menu_item_bluetooth_link),
            )!!
        _downKey.value =
            sharedPreferences.getString(
                KEY_DOWN_KEY,
                "action:" + getResName(R.string.menu_item_phonebook),
            )!!
        _leftKey.value =
            sharedPreferences.getString(
                KEY_LEFT_KEY,
                "action:" + getResName(R.string.menu_item_recent_calls),
            )!!
        _rightKey.value =
            sharedPreferences.getString(
                KEY_RIGHT_KEY,
                "action:" + getResName(R.string.menu_item_ring_styles),
            )!!
        _leftSoftKey.value =
            sharedPreferences.getString(
                KEY_LEFT_SOFT_KEY,
                "action:" + getResName(R.string.menu_item_video_camera),
            )!!
        _rightSoftKey.value =
            sharedPreferences.getString(
                KEY_RIGHT_SOFT_KEY,
                "action:" + getResName(R.string.menu_item_camera),
            )!!
        _screenSaver.value =
            getResIdByName(
                sharedPreferences.getString(
                    KEY_SCREEN_SAVER,
                    getResName(R.string.wallpaper_ss_moto),
                )!!
            )
        _screenSaverDelay.value =
            getResIdByName(
                sharedPreferences.getString(
                    KEY_SCREEN_SAVER_DELAY,
                    getResName(R.string.value_one_minute),
                )!!
            )
        _skin.value =
            getResIdByName(sharedPreferences.getString(KEY_SKIN, getResName(R.string.skin_moto))!!)
        _wallpaper.value =
            getResIdByName(
                sharedPreferences.getString(KEY_WALLPAPER, getResName(R.string.wallpaper_moto))!!
            )
    }

    private fun getResName(resId: Int): String = context.resources.getResourceEntryName(resId)

    private fun getResIdByName(resName: String): Int = resourceMap[resName] ?: 0

    fun setIconsHide(hide: Boolean) {
        _iconsHide.value = hide
        sharedPreferences.edit { putBoolean(KEY_ICONS_HIDE, hide) }
    }

    fun setLayoutLeftJustified(leftJustified: Boolean) {
        _layoutLeftJustified.value = leftJustified
        sharedPreferences.edit { putBoolean(KEY_LAYOUT_LEFT_JUSTIFIED, leftJustified) }
    }

    fun setClockAnalog(analog: Boolean) {
        _clockAnalog.value = analog
        sharedPreferences.edit { putBoolean(KEY_CLOCK_ANALOG, analog) }
    }

    fun setWallpaperLayoutFitToScreen(fitToScreen: Boolean) {
        _wallpaperLayoutFitToScreen.value = fitToScreen
        sharedPreferences.edit { putBoolean(KEY_WALLPAPER_LAYOUT_FIT_TO_SCREEN, fitToScreen) }
    }

    fun setGreeting(greeting: String) {
        _greeting.value = greeting
        sharedPreferences.edit { putString(KEY_GREETING, greeting) }
    }

    fun setUpKey(value: String) {
        _upKey.value = value
        sharedPreferences.edit { putString(KEY_UP_KEY, value) }
    }

    fun setDownKey(value: String) {
        _downKey.value = value
        sharedPreferences.edit { putString(KEY_DOWN_KEY, value) }
    }

    fun setLeftKey(value: String) {
        _leftKey.value = value
        sharedPreferences.edit { putString(KEY_LEFT_KEY, value) }
    }

    fun setRightKey(value: String) {
        _rightKey.value = value
        sharedPreferences.edit { putString(KEY_RIGHT_KEY, value) }
    }

    fun setLeftSoftKey(value: String) {
        _leftSoftKey.value = value
        sharedPreferences.edit { putString(KEY_LEFT_SOFT_KEY, value) }
    }

    fun setRightSoftKey(value: String) {
        _rightSoftKey.value = value
        sharedPreferences.edit { putString(KEY_RIGHT_SOFT_KEY, value) }
    }

    fun setScreenSaver(resId: Int) {
        _screenSaver.value = resId
        sharedPreferences.edit { putString(KEY_SCREEN_SAVER, getResName(resId)) }
    }

    fun setScreenSaverDelay(resId: Int) {
        _screenSaverDelay.value = resId
        sharedPreferences.edit { putString(KEY_SCREEN_SAVER_DELAY, getResName(resId)) }
    }

    fun setSkin(resId: Int) {
        _skin.value = resId
        sharedPreferences.edit { putString(KEY_SKIN, getResName(resId)) }
    }

    fun setWallpaper(resId: Int) {
        _wallpaper.value = resId
        sharedPreferences.edit { putString(KEY_WALLPAPER, getResName(resId)) }
    }
}
