package com.mhous33.retrorazr.app.viewmodel

import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator

class MultimediaGridViewModel : GridMenuViewModel() {
    init {
        initItems()
    }

    override fun initItems() {
        setItems(
            listOf(
                MenuItem(
                    labelRes = R.string.menu_item_camera,
                    iconRes = R.drawable.ic_camera,
                    highlightIconRes = R.drawable.ic_camera_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchCameraIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_pictures,
                    iconRes = R.drawable.ic_pictures,
                    highlightIconRes = R.drawable.ic_pictures_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchPicturesIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_sounds,
                    iconRes = R.drawable.ic_sounds,
                    highlightIconRes = R.drawable.ic_sounds_highlighted,
                    action =
                        MenuAction.LaunchIntent(LaunchAppIntentCreator.createLaunchSoundsIntent()),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_video_camera,
                    iconRes = R.drawable.ic_video_camera,
                    highlightIconRes = R.drawable.ic_video_camera_highlighted,
                    action =
                        MenuAction.LaunchIntent(
                            LaunchAppIntentCreator.createLaunchVideoCameraIntent()
                        ),
                ),
                MenuItem(
                    labelRes = R.string.menu_item_videos,
                    iconRes = R.drawable.ic_videos,
                    highlightIconRes = R.drawable.ic_videos_highlighted,
                    action =
                        MenuAction.LaunchIntentWithContext { context ->
                            LaunchAppIntentCreator.createLaunchVideosIntent(context)
                        },
                ),
            )
        )
    }
}
