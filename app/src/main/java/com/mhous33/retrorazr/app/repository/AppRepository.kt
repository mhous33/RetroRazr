package com.mhous33.retrorazr.app.repository

import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.drawable.Drawable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class AppCacheItem(val packageName: String, val labelRes: String, val iconRes: Drawable)

class AppRepository(private val application: Application) {
    private val scope = CoroutineScope(Dispatchers.IO)
    private val _installedApps = MutableLiveData<List<AppCacheItem>>()
    val installedApps: LiveData<List<AppCacheItem>> = _installedApps

    private val packageReceiver =
        object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                loadApps()
            }
        }

    init {
        val filter =
            IntentFilter().apply {
                addAction(Intent.ACTION_PACKAGE_ADDED)
                addAction(Intent.ACTION_PACKAGE_REMOVED)
                addAction(Intent.ACTION_PACKAGE_CHANGED)
                addAction(Intent.ACTION_PACKAGE_REPLACED)
                addDataScheme("package")
            }
        application.registerReceiver(packageReceiver, filter)
        loadApps()
    }

    private fun loadApps() {
        scope.launch {
            val appsList =
                withContext(Dispatchers.IO) {
                    val pm = application.packageManager
                    val intent =
                        Intent(Intent.ACTION_MAIN, null).apply {
                            addCategory(Intent.CATEGORY_LAUNCHER)
                        }
                    val currentPackageName = application.packageName
                    val resolveInfos = pm.queryIntentActivities(intent, 0)
                    resolveInfos
                        .filter { it.activityInfo.packageName != currentPackageName }
                        .map { resolveInfo ->
                            AppCacheItem(
                                packageName = resolveInfo.activityInfo.packageName,
                                labelRes = resolveInfo.loadLabel(pm).toString(),
                                iconRes = resolveInfo.loadIcon(pm),
                            )
                        }
                        .sortedBy { it.labelRes.lowercase() }
                }
            _installedApps.postValue(appsList)
        }
    }
}
