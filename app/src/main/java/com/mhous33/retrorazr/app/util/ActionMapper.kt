package com.mhous33.retrorazr.app.util

import android.content.Context
import android.content.Intent
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.statemachine.RazrAction

object ActionMapper {
    private val mapping: Map<String, MenuItem> by lazy {
        mapOf(
            "action:menu_item_phonebook" to
                MenuItem(
                    labelRes = R.string.action_phonebook,
                    iconRes = R.drawable.ic_phonebook_selector,
                    valueRes = R.string.menu_item_phonebook,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchPhonebookIntent()
                        ),
                ),
            "action:menu_item_recent_calls" to
                MenuItem(
                    labelRes = R.string.action_recent_calls,
                    iconRes = R.drawable.ic_recent_calls_selector,
                    valueRes = R.string.menu_item_recent_calls,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            LaunchAppIntentCreator.createLaunchRecentCallsIntent(context)
                        },
                ),
            "action:menu_item_messages" to
                MenuItem(
                    labelRes = R.string.action_messages,
                    iconRes = R.drawable.ic_messages_selector,
                    valueRes = R.string.menu_item_messages,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchMessagesIntent()),
                ),
            "action:menu_item_office_tools" to
                MenuItem(
                    labelRes = R.string.action_office_tools,
                    iconRes = R.drawable.ic_office_tools_selector,
                    valueRes = R.string.menu_item_office_tools,
                    action = MenuAction.StateChange(RazrAction.OfficeToolsButtonClick),
                ),
            "action:menu_item_sim_applications" to
                MenuItem(
                    labelRes = R.string.action_sim_applications,
                    iconRes = R.drawable.ic_sim_applications_selector,
                    valueRes = R.string.menu_item_sim_applications,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchSIMApplicationsIntent()
                        ),
                ),
            "action:menu_item_calculator" to
                MenuItem(
                    labelRes = R.string.action_calculator,
                    iconRes = R.drawable.ic_calculator_selector,
                    valueRes = R.string.menu_item_calculator,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchCalculatorIntent()
                        ),
                ),
            "action:menu_item_datebook" to
                MenuItem(
                    labelRes = R.string.action_datebook,
                    iconRes = R.drawable.ic_datebook_selector,
                    valueRes = R.string.menu_item_datebook,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchDatebookIntent()),
                ),
            "action:menu_item_voice_records" to
                MenuItem(
                    labelRes = R.string.action_voice_records,
                    iconRes = R.drawable.ic_voice_records_selector,
                    valueRes = R.string.menu_item_voice_records,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchVoiceRecordsIntent()
                        ),
                ),
            "action:menu_item_alarm_clock" to
                MenuItem(
                    labelRes = R.string.action_alarm_clock,
                    iconRes = R.drawable.ic_alarm_clock_selector,
                    valueRes = R.string.menu_item_alarm_clock,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchAlarmClockIntent()
                        ),
                ),
            "action:menu_item_games_apps" to
                MenuItem(
                    labelRes = R.string.action_games_apps,
                    iconRes = R.drawable.ic_games_apps_selector,
                    valueRes = R.string.menu_item_games_apps,
                    action = MenuAction.StateChange(RazrAction.GamesAppsButtonClick),
                ),
            "action:menu_item_browser" to
                MenuItem(
                    labelRes = R.string.action_browser,
                    iconRes = R.drawable.ic_browser_selector,
                    valueRes = R.string.menu_item_browser,
                    action =
                        MenuAction.LaunchBrowserIntent(
                            LaunchAppIntentCreator.createLaunchBrowserIntent()
                        ),
                ),
            "action:menu_item_multimedia" to
                MenuItem(
                    labelRes = R.string.action_multimedia,
                    iconRes = R.drawable.ic_multimedia_selector,
                    valueRes = R.string.menu_item_multimedia,
                    action = MenuAction.StateChange(RazrAction.MultimediaButtonClick),
                ),
            "action:menu_item_camera" to
                MenuItem(
                    labelRes = R.string.action_camera,
                    iconRes = R.drawable.ic_camera_selector,
                    valueRes = R.string.menu_item_camera,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchCameraIntent()),
                ),
            "action:menu_item_pictures" to
                MenuItem(
                    labelRes = R.string.action_pictures,
                    iconRes = R.drawable.ic_pictures_selector,
                    valueRes = R.string.menu_item_pictures,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchPicturesIntent()),
                ),
            "action:menu_item_sounds" to
                MenuItem(
                    labelRes = R.string.action_sounds,
                    iconRes = R.drawable.ic_sounds_selector,
                    valueRes = R.string.menu_item_sounds,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSoundsIntent()),
                ),
            "action:menu_item_video_camera" to
                MenuItem(
                    labelRes = R.string.action_video_camera,
                    iconRes = R.drawable.ic_video_camera_selector,
                    valueRes = R.string.menu_item_video_camera,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchVideoCameraIntent()
                        ),
                ),
            "action:menu_item_videos" to
                MenuItem(
                    labelRes = R.string.action_videos,
                    iconRes = R.drawable.ic_videos_selector,
                    valueRes = R.string.menu_item_videos,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            LaunchAppIntentCreator.createLaunchVideosIntent(context)
                        },
                ),
            "action:menu_item_im" to
                MenuItem(
                    labelRes = R.string.action_im,
                    iconRes = R.drawable.ic_im_selector,
                    valueRes = R.string.menu_item_im,
                    action = MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchIMIntent()),
                ),
            "action:menu_item_settings" to
                MenuItem(
                    labelRes = R.string.action_settings,
                    iconRes = R.drawable.ic_settings_selector,
                    valueRes = R.string.menu_item_settings,
                    action = MenuAction.StateChange(RazrAction.SettingsButtonClick),
                ),
            "action:menu_item_personalize" to
                MenuItem(
                    labelRes = R.string.action_personalize,
                    iconRes = R.drawable.ic_personalize_selector,
                    valueRes = R.string.menu_item_personalize,
                    action = MenuAction.StateChange(RazrAction.PersonalizeButtonClick),
                ),
            "action:menu_item_ring_styles" to
                MenuItem(
                    labelRes = R.string.action_ring_styles,
                    iconRes = R.drawable.ic_ring_styles_selector,
                    valueRes = R.string.menu_item_ring_styles,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchRingStylesIntent()
                        ),
                ),
            "action:menu_item_connection" to
                MenuItem(
                    labelRes = R.string.action_connection,
                    iconRes = R.drawable.ic_connection_selector,
                    valueRes = R.string.menu_item_connection,
                    action = MenuAction.StateChange(RazrAction.ConnectionButtonClick),
                ),
            "action:menu_item_bluetooth_link" to
                MenuItem(
                    labelRes = R.string.action_bluetooth_link,
                    iconRes = R.drawable.ic_bluetooth_link_selector,
                    valueRes = R.string.menu_item_bluetooth_link,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchBluetoothLinkIntent()
                        ),
                ),
            "action:menu_item_sync" to
                MenuItem(
                    labelRes = R.string.action_sync,
                    iconRes = R.drawable.ic_sync_selector,
                    valueRes = R.string.menu_item_sync,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSyncIntent()),
                ),
            "action:menu_item_initial_setup" to
                MenuItem(
                    labelRes = R.string.action_initial_setup,
                    iconRes = R.drawable.ic_initial_setup_selector,
                    valueRes = R.string.menu_item_initial_setup,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchInitialSetupIntent()
                        ),
                ),
            "action:menu_item_phone_status" to
                MenuItem(
                    labelRes = R.string.action_phone_status,
                    iconRes = R.drawable.ic_phone_status_selector,
                    valueRes = R.string.menu_item_phone_status,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchPhoneStatusIntent()
                        ),
                ),
            "action:menu_item_network" to
                MenuItem(
                    labelRes = R.string.action_network,
                    iconRes = R.drawable.ic_network_selector,
                    valueRes = R.string.menu_item_network,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchNetworkIntent()),
                ),
            "action:menu_item_security" to
                MenuItem(
                    labelRes = R.string.action_security,
                    iconRes = R.drawable.ic_security_selector,
                    valueRes = R.string.menu_item_security,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSecurityIntent()),
                ),
            "action:menu_item_java_settings" to
                MenuItem(
                    labelRes = R.string.action_java_settings,
                    iconRes = R.drawable.ic_java_settings_selector,
                    valueRes = R.string.menu_item_java_settings,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchJavaSettingsIntent()
                        ),
                ),
        )
    }

    fun getActionData(actionId: String?): MenuItem? =
        when {
            actionId == null -> {
                null
            }
            actionId.startsWith("app:") -> {
                val packageName = actionId.substring(4)
                MenuItem(
                    labelRes = R.string.string_null,
                    iconRes = R.drawable.ic_java_selector,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            context.packageManager.getLaunchIntentForPackage(packageName)
                                ?: Intent()
                        },
                )
            }
            else -> {
                mapping[actionId]
            }
        }

    fun getActionValueLabel(context: Context, actionId: String?): String? =
        when {
            actionId == null -> null
            actionId.startsWith("app:") -> getAppLabel(context, actionId.substring(4))
            else -> getActionData(actionId)?.valueRes?.let { context.getString(it) } ?: actionId
        }

    fun getActionSoftKeyLabel(context: Context, actionId: String?): String? =
        when {
            actionId == null -> null
            actionId.startsWith("app:") -> getAppLabel(context, actionId.substring(4)).uppercase()
            else -> getActionData(actionId)?.labelRes?.let { context.getString(it) } ?: actionId
        }

    private fun getAppLabel(context: Context, packageName: String): String {
        val pm = context.packageManager
        val intent =
            Intent(Intent.ACTION_MAIN, null).apply {
                addCategory(Intent.CATEGORY_LAUNCHER)
                setPackage(packageName)
            }
        return pm.queryIntentActivities(intent, 0).firstOrNull()?.loadLabel(pm)?.toString()
            ?: packageName
    }
}
