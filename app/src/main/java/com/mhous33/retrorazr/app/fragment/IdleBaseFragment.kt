package com.mhous33.retrorazr.app.fragment

import android.graphics.drawable.AnimationDrawable
import android.graphics.drawable.StateListDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.listener.StatusBarUpdateListener
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrState
import com.mhous33.retrorazr.app.statemachine.RazrStateClock
import com.mhous33.retrorazr.app.statemachine.RazrStateConnection
import com.mhous33.retrorazr.app.statemachine.RazrStateDialNumber
import com.mhous33.retrorazr.app.statemachine.RazrStateDialingMenu
import com.mhous33.retrorazr.app.statemachine.RazrStateGamesApps
import com.mhous33.retrorazr.app.statemachine.RazrStateHomeKeys
import com.mhous33.retrorazr.app.statemachine.RazrStateHomeScreen
import com.mhous33.retrorazr.app.statemachine.RazrStateIcons
import com.mhous33.retrorazr.app.statemachine.RazrStateIdleMain
import com.mhous33.retrorazr.app.statemachine.RazrStateKeyMenu
import com.mhous33.retrorazr.app.statemachine.RazrStateLayout
import com.mhous33.retrorazr.app.statemachine.RazrStateMainMenu
import com.mhous33.retrorazr.app.statemachine.RazrStateMultimedia
import com.mhous33.retrorazr.app.statemachine.RazrStateOfficeTools
import com.mhous33.retrorazr.app.statemachine.RazrStatePersonalize
import com.mhous33.retrorazr.app.statemachine.RazrStateScreenSaver
import com.mhous33.retrorazr.app.statemachine.RazrStateScreenSaverDelay
import com.mhous33.retrorazr.app.statemachine.RazrStateScreenSaverDisplay
import com.mhous33.retrorazr.app.statemachine.RazrStateScreenSaverMenu
import com.mhous33.retrorazr.app.statemachine.RazrStateSettings
import com.mhous33.retrorazr.app.statemachine.RazrStateSkin
import com.mhous33.retrorazr.app.statemachine.RazrStateWallpaper
import com.mhous33.retrorazr.app.statemachine.RazrStateWallpaperLayout
import com.mhous33.retrorazr.app.statemachine.RazrStateWallpaperMenu
import com.mhous33.retrorazr.app.util.LaunchAppIntentCreator
import com.mhous33.retrorazr.app.view.SoftKeyBar
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.DialNumberViewModel
import com.mhous33.retrorazr.app.viewmodel.GamesAppsViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.app.viewmodel.SoftKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.app.viewmodel.StatusBarViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.core.extensions.onTransaction
import com.mhous33.retrorazr.databinding.IdleBaseFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

open class IdleBaseFragment : Fragment() {
    private lateinit var binding: IdleBaseFragmentBinding
    private val settingsRepository: SettingsRepository by inject()
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val softKeysViewModel: SoftKeysViewModel by activityViewModel()
    private val stateViewModel: StateViewModel by activityViewModel()
    private val statusBarViewModel: StatusBarViewModel by activityViewModel()
    private val dialNumberViewModel: DialNumberViewModel by activityViewModel()
    private val gamesAppsViewModel: GamesAppsViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private var statusBarUpdateListener: StatusBarUpdateListener? = null
    private val uiHandler = Handler(Looper.getMainLooper())
    private val screenSaverRunnable = Runnable {
        handleStateChangeAction(RazrAction.ScreenSaverDisplayButtonClick)
    }
    private var startupToastFragment: StartupToastFragment? = null
    private var browserToastFragment: BrowserToastFragment? = null
    private var javaToastFragment: JavaToastFragment? = null
    private var notAvailableToastFragment: NotAvailableToastFragment? = null
    private var personalizeToastFragment: PersonalizeToastFragment? = null
    private var screenSaverDisplayFragment: ScreenSaverDisplayFragment? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            IdleBaseFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@IdleBaseFragment.viewLifecycleOwner
                softKeysViewModel = this@IdleBaseFragment.softKeysViewModel
                statusBarViewModel = this@IdleBaseFragment.statusBarViewModel
                skinManager = this@IdleBaseFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showStartupToast()
        createCurrentStateObserver()
        createActionObserver()
        handleStateChangeAction(RazrAction.IdleCreated)

        context?.let { statusBarUpdateListener = StatusBarUpdateListener(it, statusBarViewModel) }
    }

    override fun onResume() {
        super.onResume()
        statusBarUpdateListener?.startListening()
        resetScreenSaverTimer()

        if (binding.centerAction.isVisible) {
            binding.centerAction.post {
                val animDrawable =
                    (binding.centerAction.background as? StateListDrawable)?.current
                        as? AnimationDrawable
                animDrawable?.apply {
                    stop()
                    start()
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
        statusBarUpdateListener?.stopListening()
        uiHandler.removeCallbacks(screenSaverRunnable)
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            resetScreenSaverTimer()
            when (action) {
                is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                is RazrAction.RightSoftKeyButtonClick -> handleRightSoftKeyClicked()
                is RazrAction.CenterSoftKeyButtonClick -> handleCenterSoftKeyClicked()
                is RazrAction.BrowserButtonClick -> handleBrowserButtonClicked()
                else -> handleStateChangeAction(action)
            }
        }
    }

    private fun resetScreenSaverTimer() {
        uiHandler.removeCallbacks(screenSaverRunnable)
        val screenSaver = settingsRepository.screenSaver.value
        val delay =
            when (settingsRepository.screenSaverDelay.value) {
                R.string.value_one_minute -> 60000L
                R.string.value_two_minutes -> 120000L
                else -> 0L
            }
        if (screenSaver != R.string.wallpaper_none && delay != 0L) {
            uiHandler.postDelayed(screenSaverRunnable, delay)
        }
    }

    private fun handleState(state: RazrState) {
        if (state !is RazrStateScreenSaverDisplay) {
            buttonsViewModel.action.value = RazrAction.None
            removeScreenSaverDisplay()
        }

        when (state) {
            is RazrStateDialNumber -> {
                animateCenterAction()
                showDialedNumber()
            }

            is RazrStateDialingMenu -> {
                uiHandler.postDelayed({ binding.centerAction.isVisible = false }, 150L)
                showDialingMenu()
            }

            is RazrStateIdleMain -> {
                dialNumberViewModel.dialedNumber = ""
                handleStatusIconElevation(1f)
                animateCenterAction()
                showIdleMenu()
            }

            is RazrStateMainMenu -> {
                handleStatusIconElevation(0f)
                uiHandler.postDelayed({ binding.centerAction.isVisible = false }, 150L)
                showMainMenu(state.backState)
            }

            is RazrStateOfficeTools -> {
                binding.centerAction.isVisible = false
                showOfficeTools(state.backState)
            }

            is RazrStateGamesApps -> {
                if (!gamesAppsViewModel.hasShownJavaToast) {
                    showJavaToast { showGamesApps() }
                    gamesAppsViewModel.hasShownJavaToast = true
                } else {
                    showGamesApps()
                }
                handleStatusIconElevation(1f)
                animateCenterAction()
            }

            is RazrStateMultimedia -> {
                binding.centerAction.isVisible = false
                showMultimedia(state.backState)
            }

            is RazrStateSettings -> {
                if (state.backState is RazrStateMainMenu) {
                    handleStatusIconElevation(0f)
                }
                binding.centerAction.isVisible = false
                showSettings(state.backState)
            }

            is RazrStatePersonalize -> {
                handleStatusIconElevation(1f)
                binding.centerAction.isVisible = false
                showPersonalize()
            }

            is RazrStateHomeScreen -> {
                showHomeScreen()
            }

            is RazrStateHomeKeys -> {
                showHomeKeys()
            }

            is RazrStateIcons -> {
                showIcons()
            }

            is RazrStateKeyMenu -> {
                showKeyMenu()
            }

            is RazrStateLayout -> {
                showLayout()
            }

            is RazrStateClock -> {
                showClock()
            }

            is RazrStateSkin -> {
                showSkin()
            }

            is RazrStateWallpaper -> {
                handleStatusIconElevation(1f)
                showWallpaper()
            }

            is RazrStateWallpaperMenu -> {
                handleStatusIconElevation(0f)
                showWallpaperMenu()
            }

            is RazrStateWallpaperLayout -> {
                showWallpaperLayout()
            }

            is RazrStateScreenSaver -> {
                handleStatusIconElevation(1f)
                showScreenSaver()
            }

            is RazrStateScreenSaverMenu -> {
                handleStatusIconElevation(0f)
                showScreenSaverMenu()
            }

            is RazrStateScreenSaverDelay -> {
                showScreenSaverDelay()
            }

            is RazrStateConnection -> {
                binding.centerAction.isVisible = false
                showConnection(state.backState)
            }

            is RazrStateScreenSaverDisplay -> {
                showScreenSaverDisplay()
            }

            else -> {
                logD { "State not observed here." }
            }
        }
    }

    private fun animateCenterAction() {
        binding.centerAction.apply {
            isVisible = true
            post {
                val animDrawable = (background as? StateListDrawable)?.current as? AnimationDrawable
                animDrawable?.apply {
                    stop()
                    start()
                }
            }
        }
    }

    private fun handleStatusIconElevation(elevation: Float) {
        binding.apply {
            signalIcon.elevation = elevation
            batteryChargingIcon.elevation = elevation
            batteryIcon.elevation = elevation
            bluetoothIcon.elevation = elevation
            gprsIcon.elevation = elevation
            ringStyleIcon.elevation = elevation
        }
    }

    private fun handleStateChangeAction(action: RazrAction) {
        stateViewModel.handleStateChangeAction(action)
    }

    private fun createCurrentStateObserver() {
        stateViewModel.currentState.observe(viewLifecycleOwner) { state -> handleState(state) }
    }

    private fun handleBrowserButtonClicked() {
        showBrowserToast { startActivity(LaunchAppIntentCreator.createLaunchBrowserIntent()) }
    }

    private fun handleLeftSoftKeyClicked() {
        binding.apply {
            leftAction.isPressed = true
            softKeyBar.setKeyPressed(true, SoftKeyBar.LEFT)
        }
        uiHandler.postDelayed(
            {
                binding.apply {
                    leftAction.isPressed = false
                    softKeyBar.setKeyPressed(false)
                }
            },
            150L,
        )
    }

    private fun handleRightSoftKeyClicked() {
        binding.apply {
            rightAction.isPressed = true
            softKeyBar.setKeyPressed(true, SoftKeyBar.RIGHT)
        }
        uiHandler.postDelayed(
            {
                binding.apply {
                    rightAction.isPressed = false
                    softKeyBar.setKeyPressed(false)
                }
            },
            150L,
        )
    }

    private fun handleCenterSoftKeyClicked() {
        binding.apply {
            centerAction.isPressed = true
            softKeyBar.setKeyPressed(true, SoftKeyBar.CENTER)
        }
        uiHandler.postDelayed(
            {
                binding.apply {
                    centerAction.isPressed = false
                    softKeyBar.setKeyPressed(false)
                }
            },
            150L,
        )
    }

    private fun showIdleMenu() {
        logD { "showIdleMenu" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, IdleMainFragment())
        }
    }

    private fun showDialedNumber() {
        logD { "showDialedNumber" }
        childFragmentManager.onTransaction { transaction ->
            transaction.replace(R.id.idle_body_content, IdleMainFragment())
            transaction.add(R.id.idle_body_content, DialNumberFragment())
        }
    }

    private fun showDialingMenu() {
        logD { "showDialingMenu" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, DialingMenuFragment())
        }
    }

    private fun showMainMenu(backState: RazrState) {
        logD { "showMainMenu" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, MainMenuGridFragment(backState))
        }
    }

    private fun showOfficeTools(backState: RazrState) {
        logD { "showOfficeTools" }
        childFragmentManager.onTransaction {
            it.add(R.id.idle_body_content, OfficeToolsGridFragment(backState))
        }
    }

    private fun showGamesApps() {
        logD { "showGamesApps" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, GamesAppsFragment())
        }
    }

    private fun showMultimedia(backState: RazrState) {
        logD { "showMultimedia" }
        childFragmentManager.onTransaction {
            it.add(R.id.idle_body_content, MultimediaGridFragment(backState))
        }
    }

    private fun showSettings(backState: RazrState) {
        logD { "showSettings" }
        childFragmentManager.onTransaction { transaction ->
            val backgroundFragment =
                when (backState) {
                    is RazrStateIdleMain -> {
                        IdleMainFragment()
                    }
                    is RazrStateMainMenu -> {
                        MainMenuGridFragment(backState)
                    }
                    else -> {
                        null
                    }
                }
            if (backgroundFragment != null) {
                transaction.replace(R.id.idle_body_content, backgroundFragment)
            }
            transaction.add(R.id.idle_body_content, SettingsFragment(backState))
        }
    }

    private fun showPersonalize() {
        logD { "showPersonalize" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, PersonalizeFragment())
        }
    }

    private fun showConnection(backState: RazrState) {
        logD { "showConnection" }
        childFragmentManager.onTransaction {
            it.add(R.id.idle_body_content, ConnectionFragment(backState))
        }
    }

    private fun showHomeScreen() {
        logD { "showHomeScreen" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, HomeScreenFragment())
        }
    }

    private fun showHomeKeys() {
        logD { "showHomeKeys" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, HomeKeysFragment())
        }
    }

    private fun showIcons() {
        logD { "showIcons" }
        childFragmentManager.onTransaction { it.add(R.id.idle_body_content, IconsFragment()) }
    }

    private fun showKeyMenu() {
        logD { "showKeyMenu" }
        childFragmentManager.onTransaction { it.replace(R.id.idle_body_content, KeyMenuFragment()) }
    }

    private fun showLayout() {
        logD { "showLayout" }
        childFragmentManager.onTransaction { it.add(R.id.idle_body_content, LayoutFragment()) }
    }

    private fun showClock() {
        logD { "showClock" }
        childFragmentManager.onTransaction { it.add(R.id.idle_body_content, ClockFragment()) }
    }

    private fun showSkin() {
        logD { "showSkin" }
        childFragmentManager.onTransaction { it.add(R.id.idle_body_content, SkinFragment()) }
    }

    private fun showWallpaper() {
        logD { "showWallpaper" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, WallpaperFragment())
        }
    }

    private fun showWallpaperMenu() {
        logD { "showWallpaperMenu" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, WallpaperMenuFragment())
        }
    }

    private fun showWallpaperLayout() {
        logD { "showWallpaperLayout" }
        childFragmentManager.onTransaction {
            it.add(R.id.idle_body_content, WallpaperLayoutFragment())
        }
    }

    private fun showScreenSaver() {
        logD { "showScreenSaver" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, ScreenSaverFragment())
        }
    }

    private fun showScreenSaverMenu() {
        logD { "showScreenSaverMenu" }
        childFragmentManager.onTransaction {
            it.replace(R.id.idle_body_content, ScreenSaverMenuFragment())
        }
    }

    private fun showScreenSaverDelay() {
        logD { "showScreenSaverDelay" }
        childFragmentManager.onTransaction {
            it.add(R.id.idle_body_content, ScreenSaverDelayFragment())
        }
    }

    private fun showScreenSaverDisplay() {
        logD { "showScreenSaverDisplay" }
        if (screenSaverDisplayFragment == null) {
            val fragment = ScreenSaverDisplayFragment()
            screenSaverDisplayFragment = fragment
            val fragmentManager = parentFragmentManager
            fragmentManager.onTransaction { it.add(R.id.display_full_content, fragment) }
        }
    }

    private fun removeScreenSaverDisplay() {
        screenSaverDisplayFragment?.let { fragment ->
            parentFragmentManager.beginTransaction().remove(fragment).commitAllowingStateLoss()
            screenSaverDisplayFragment = null
        }
    }

    fun showStartupToast() {
        if (startupToastFragment == null) {
            val toast = StartupToastFragment()
            startupToastFragment = toast
            val fragmentManager = childFragmentManager
            fragmentManager.onTransaction { it.add(R.id.toast_content, toast) }
            val duration = if (settingsRepository.greeting.value.isNullOrEmpty()) 980L else 1960L
            uiHandler.postDelayed(
                {
                    startupToastFragment?.let { fragment ->
                        fragmentManager
                            .beginTransaction()
                            .remove(fragment)
                            .commitAllowingStateLoss()
                    }
                    startupToastFragment = null
                },
                duration,
            )
        }
    }

    fun showBrowserToast(onComplete: () -> Unit) {
        if (browserToastFragment == null) {
            val toast = BrowserToastFragment()
            browserToastFragment = toast
            val fragmentManager = parentFragmentManager
            fragmentManager.onTransaction { it.add(R.id.display_full_content, toast) }
            uiHandler.postDelayed(
                {
                    browserToastFragment?.let { fragment ->
                        fragmentManager
                            .beginTransaction()
                            .remove(fragment)
                            .commitAllowingStateLoss()
                    }
                    browserToastFragment = null
                    try {
                        onComplete()
                    } catch (_: Exception) {
                        logE { "Failed to launch browser intent" }
                        notAvailableToastViewModel.labelRes = getString(R.string.menu_item_browser)
                        showNotAvailableToast()
                    }
                },
                // 8 * 70 = 560
                560L,
            )
        }
    }

    private fun showJavaToast(onComplete: () -> Unit) {
        if (javaToastFragment == null) {
            val toast = JavaToastFragment()
            javaToastFragment = toast
            val fragmentManager = parentFragmentManager
            fragmentManager.onTransaction { it.add(R.id.display_full_content, toast) }
            uiHandler.postDelayed(
                {
                    javaToastFragment?.let { fragment ->
                        fragmentManager
                            .beginTransaction()
                            .remove(fragment)
                            .commitAllowingStateLoss()
                    }
                    javaToastFragment = null
                    onComplete()
                },
                980L,
            )
        }
    }

    fun showNotAvailableToast() {
        if (notAvailableToastFragment == null) {
            val toast = NotAvailableToastFragment()
            notAvailableToastFragment = toast
            val fragmentManager = childFragmentManager
            fragmentManager.onTransaction { it.add(R.id.toast_content, toast) }
            uiHandler.postDelayed(
                {
                    notAvailableToastFragment?.let { fragment ->
                        fragmentManager
                            .beginTransaction()
                            .remove(fragment)
                            .commitAllowingStateLoss()
                    }
                    notAvailableToastFragment = null
                },
                980L,
            )
        }
    }

    fun showPersonalizeToast() {
        if (personalizeToastFragment == null) {
            val toast = PersonalizeToastFragment()
            personalizeToastFragment = toast
            val fragmentManager = childFragmentManager
            fragmentManager.onTransaction { it.add(R.id.toast_content, toast) }
            uiHandler.postDelayed(
                {
                    personalizeToastFragment?.let { fragment ->
                        fragmentManager
                            .beginTransaction()
                            .remove(fragment)
                            .commitAllowingStateLoss()
                    }
                    personalizeToastFragment = null
                },
                980L,
            )
        }
    }
}
