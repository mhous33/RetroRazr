package com.mhous33.retrorazr.core.injection

import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.repository.AppRepository
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.repository.SkinRepository
import com.mhous33.retrorazr.app.repository.WallpaperRepository
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.ClockViewModel
import com.mhous33.retrorazr.app.viewmodel.ConnectionViewModel
import com.mhous33.retrorazr.app.viewmodel.DialNumberViewModel
import com.mhous33.retrorazr.app.viewmodel.DialingMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.GamesAppsViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.HomeScreenViewModel
import com.mhous33.retrorazr.app.viewmodel.IconsViewModel
import com.mhous33.retrorazr.app.viewmodel.KeyMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.LayoutViewModel
import com.mhous33.retrorazr.app.viewmodel.MainMenuGridViewModel
import com.mhous33.retrorazr.app.viewmodel.MultimediaGridViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.app.viewmodel.OfficeToolsGridViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeToastViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeViewModel
import com.mhous33.retrorazr.app.viewmodel.ScreenSaverDelayViewModel
import com.mhous33.retrorazr.app.viewmodel.ScreenSaverMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.ScreenSaverViewModel
import com.mhous33.retrorazr.app.viewmodel.SettingsViewModel
import com.mhous33.retrorazr.app.viewmodel.SkinViewModel
import com.mhous33.retrorazr.app.viewmodel.SoftKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.app.viewmodel.StatusBarViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperLayoutViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperMenuViewModel
import com.mhous33.retrorazr.app.viewmodel.WallpaperViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::ButtonsViewModel)
    viewModelOf(::SoftKeysViewModel)
    viewModelOf(::StatusBarViewModel)
    viewModelOf(::DialNumberViewModel)
    viewModelOf(::StateViewModel)

    singleOf(::AppRepository)
    singleOf(::SettingsRepository)
    singleOf(::SkinManager)
    singleOf(::SkinRepository)
    singleOf(::WallpaperRepository)
    viewModelOf(::ClockViewModel)
    viewModelOf(::ConnectionViewModel)
    viewModelOf(::DialingMenuViewModel)
    viewModelOf(::GamesAppsViewModel)
    viewModelOf(::HomeKeysViewModel)
    viewModelOf(::HomeScreenViewModel)
    viewModelOf(::IconsViewModel)
    viewModelOf(::KeyMenuViewModel)
    viewModelOf(::LayoutViewModel)
    viewModelOf(::MainMenuGridViewModel)
    viewModelOf(::MultimediaGridViewModel)
    viewModelOf(::NotAvailableToastViewModel)
    viewModelOf(::OfficeToolsGridViewModel)
    viewModelOf(::PersonalizeToastViewModel)
    viewModelOf(::PersonalizeViewModel)
    viewModelOf(::ScreenSaverDelayViewModel)
    viewModelOf(::ScreenSaverMenuViewModel)
    viewModelOf(::ScreenSaverViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::SkinViewModel)
    viewModelOf(::WallpaperLayoutViewModel)
    viewModelOf(::WallpaperMenuViewModel)
    viewModelOf(::WallpaperViewModel)
}
