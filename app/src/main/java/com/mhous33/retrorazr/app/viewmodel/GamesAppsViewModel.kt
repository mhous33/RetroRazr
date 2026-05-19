package com.mhous33.retrorazr.app.viewmodel

import androidx.lifecycle.Observer
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.model.MenuItem
import com.mhous33.retrorazr.app.repository.AppCacheItem
import com.mhous33.retrorazr.app.repository.AppRepository

class GamesAppsViewModel(private val appRepository: AppRepository) : ListMenuViewModel() {
    var hasShownJavaToast: Boolean = false

    private val appsObserver = Observer<List<AppCacheItem>> { initItems() }

    init {
        appRepository.installedApps.observeForever(appsObserver)
    }

    override fun onCleared() {
        super.onCleared()
        appRepository.installedApps.removeObserver(appsObserver)
    }

    override fun initItems() {
        val cachedApps = appRepository.installedApps.value ?: emptyList()
        val menuItems = cachedApps.map { app ->
            MenuItem(
                labelRes = R.string.string_null,
                labelString = app.labelRes,
                iconDrawable = app.iconRes,
                valueString = app.packageName,
            )
        }
        setItems(menuItems)
        resetIndex()
    }
}
