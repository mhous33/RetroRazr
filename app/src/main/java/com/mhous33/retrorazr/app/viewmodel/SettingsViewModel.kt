package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class SettingsViewModel : ListMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.title_personalize,
                    iconRes = R.drawable.ic_personalize_small,
                    action = MenuAction.StateChange(RazrAction.PersonalizeButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_ring_styles,
                    iconRes = R.drawable.ic_ring_styles_small,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchRingStylesIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_connection,
                    iconRes = R.drawable.ic_connection_small,
                    action = MenuAction.StateChange(RazrAction.ConnectionButtonClick),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_initial_setup,
                    iconRes = R.drawable.ic_initial_setup_small,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchInitialSetupIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_phone_status,
                    iconRes = R.drawable.ic_phone_status_small,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchPhoneStatusIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_network,
                    iconRes = R.drawable.ic_network_small,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchNetworkIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_security,
                    iconRes = R.drawable.ic_security_small,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSecurityIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_java_settings,
                    iconRes = R.drawable.ic_java_settings_small,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchJavaSettingsIntent()
                        ),
                ),
            )
        )
    }
}
