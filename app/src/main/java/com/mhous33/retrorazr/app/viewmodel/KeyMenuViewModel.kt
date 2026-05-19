package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import androidx.lifecycle.viewModelScope
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.AppCacheItem
import com.mhous33.retrorazr.app.repository.AppRepository
import kotlinx.coroutines.launch

class KeyMenuViewModel(private val appRepository: AppRepository) : ListMenuViewModel() {
    private var selectedValueString: String? = null

    private val appsObserver = Observer<List<AppCacheItem>> { initItems() }

    init {
        appRepository.installedApps.observeForever(appsObserver)
    }

    override fun onCleared() {
        super.onCleared()
        appRepository.installedApps.removeObserver(appsObserver)
    }

    fun setSelectedValue(valueString: String?) {
        selectedValueString = valueString
        initItems()
    }

    override fun initItems() {
        viewModelScope.launch {
            val items =
                listOf(
                    createItem(
                        labelRes = R.string.menu_item_phonebook,
                        iconRes = R.drawable.ic_phonebook_small,
                        actionId = "action:menu_item_phonebook",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_recent_calls,
                        iconRes = R.drawable.ic_recent_calls_small,
                        actionId = "action:menu_item_recent_calls",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_messages,
                        iconRes = R.drawable.ic_messages_small,
                        actionId = "action:menu_item_messages",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_office_tools,
                        iconRes = R.drawable.ic_office_tools_small,
                        actionId = "action:menu_item_office_tools",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_sim_applications,
                        iconRes = R.drawable.ic_sim_applications_small,
                        actionId = "action:menu_item_sim_applications",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_calculator,
                        iconRes = R.drawable.ic_calculator_small,
                        actionId = "action:menu_item_calculator",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_datebook,
                        iconRes = R.drawable.ic_datebook_small,
                        actionId = "action:menu_item_datebook",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_voice_records,
                        iconRes = R.drawable.ic_voice_records_small,
                        actionId = "action:menu_item_voice_records",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_alarm_clock,
                        iconRes = R.drawable.ic_alarm_clock_small,
                        actionId = "action:menu_item_alarm_clock",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_games_apps,
                        iconRes = R.drawable.ic_games_apps_small,
                        actionId = "action:menu_item_games_apps",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_browser,
                        iconRes = R.drawable.ic_browser_small,
                        actionId = "action:menu_item_browser",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_multimedia,
                        iconRes = R.drawable.ic_multimedia_small,
                        actionId = "action:menu_item_multimedia",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_camera,
                        iconRes = R.drawable.ic_camera_small,
                        actionId = "action:menu_item_camera",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_pictures,
                        iconRes = R.drawable.ic_pictures_small,
                        actionId = "action:menu_item_pictures",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_sounds,
                        iconRes = R.drawable.ic_sounds_small,
                        actionId = "action:menu_item_sounds",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_video_camera,
                        iconRes = R.drawable.ic_video_camera_small,
                        actionId = "action:menu_item_video_camera",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_videos,
                        iconRes = R.drawable.ic_videos_small,
                        actionId = "action:menu_item_videos",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_im,
                        iconRes = R.drawable.ic_im_small,
                        actionId = "action:menu_item_im",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_settings,
                        iconRes = R.drawable.ic_settings_small,
                        actionId = "action:menu_item_settings",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_personalize,
                        iconRes = R.drawable.ic_personalize_small,
                        actionId = "action:menu_item_personalize",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_ring_styles,
                        iconRes = R.drawable.ic_ring_styles_small,
                        actionId = "action:menu_item_ring_styles",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_connection,
                        iconRes = R.drawable.ic_connection_small,
                        actionId = "action:menu_item_connection",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_bluetooth_link,
                        iconRes = R.drawable.ic_bluetooth_link_small,
                        actionId = "action:menu_item_bluetooth_link",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_sync,
                        iconRes = R.drawable.ic_sync_small,
                        actionId = "action:menu_item_sync",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_initial_setup,
                        iconRes = R.drawable.ic_initial_setup_small,
                        actionId = "action:menu_item_initial_setup",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_phone_status,
                        iconRes = R.drawable.ic_phone_status_small,
                        actionId = "action:menu_item_phone_status",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_network,
                        iconRes = R.drawable.ic_network_small,
                        actionId = "action:menu_item_network",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_security,
                        iconRes = R.drawable.ic_security_small,
                        actionId = "action:menu_item_security",
                    ),
                    createItem(
                        labelRes = R.string.menu_item_java_settings,
                        iconRes = R.drawable.ic_java_settings_small,
                        actionId = "action:menu_item_java_settings",
                    ),
                )

            val cachedApps = appRepository.installedApps.value ?: emptyList()
            val apps = cachedApps.map { app ->
                val appId = "app:${app.packageName}"
                MenuItem(
                    labelRes = R.string.string_null,
                    labelString = app.labelRes,
                    iconDrawable = app.iconRes,
                    valueString = appId,
                    isChecked = selectedValueString == appId,
                )
            }
            setItems(items + apps)
        }
    }

    private fun createItem(labelRes: Int, iconRes: Int, actionId: String): MenuItem =
        MenuItem(
            labelRes = labelRes,
            iconRes = iconRes,
            valueString = actionId,
            isChecked = actionId == selectedValueString,
        )
}
