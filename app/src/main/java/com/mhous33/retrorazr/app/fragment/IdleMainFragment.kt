package com.mhous33.retrorazr.app.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.mhous33.retrorazr.R
import com.mhous33.retrorazr.app.manager.SkinManager
import com.mhous33.retrorazr.app.model.MenuAction
import com.mhous33.retrorazr.app.repository.SettingsRepository
import com.mhous33.retrorazr.app.statemachine.RazrAction
import com.mhous33.retrorazr.app.statemachine.RazrStateIdleMain
import com.mhous33.retrorazr.app.util.ActionMapper
import com.mhous33.retrorazr.app.viewmodel.ButtonsViewModel
import com.mhous33.retrorazr.app.viewmodel.ChargeState
import com.mhous33.retrorazr.app.viewmodel.ConnectionViewModel
import com.mhous33.retrorazr.app.viewmodel.GamesAppsViewModel
import com.mhous33.retrorazr.app.viewmodel.MainMenuGridViewModel
import com.mhous33.retrorazr.app.viewmodel.MultimediaGridViewModel
import com.mhous33.retrorazr.app.viewmodel.NotAvailableToastViewModel
import com.mhous33.retrorazr.app.viewmodel.OfficeToolsGridViewModel
import com.mhous33.retrorazr.app.viewmodel.PersonalizeViewModel
import com.mhous33.retrorazr.app.viewmodel.SettingsViewModel
import com.mhous33.retrorazr.app.viewmodel.SoftKeysViewModel
import com.mhous33.retrorazr.app.viewmodel.StateViewModel
import com.mhous33.retrorazr.app.viewmodel.StatusBarViewModel
import com.mhous33.retrorazr.core.extensions.logD
import com.mhous33.retrorazr.core.extensions.logE
import com.mhous33.retrorazr.databinding.IdleMainFragmentBinding
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import java.text.DateFormat
import java.util.Calendar

class IdleMainFragment : Fragment() {
    private lateinit var binding: IdleMainFragmentBinding
    private val settingsRepository: SettingsRepository by inject()
    private val skinManager: SkinManager by inject()
    private val buttonsViewModel: ButtonsViewModel by activityViewModel()
    private val softKeysViewModel: SoftKeysViewModel by activityViewModel()
    private val stateViewModel: StateViewModel by activityViewModel()
    private val statusBarViewModel: StatusBarViewModel by activityViewModel()
    private val mainMenuGridViewModel: MainMenuGridViewModel by activityViewModel()
    private val officeToolsGridViewModel: OfficeToolsGridViewModel by activityViewModel()
    private val gamesAppsViewModel: GamesAppsViewModel by activityViewModel()
    private val multimediaGridViewModel: MultimediaGridViewModel by activityViewModel()
    private val settingsViewModel: SettingsViewModel by activityViewModel()
    private val personalizeViewModel: PersonalizeViewModel by activityViewModel()
    private val connectionViewModel: ConnectionViewModel by activityViewModel()
    private val notAvailableToastViewModel: NotAvailableToastViewModel by activityViewModel()
    private val uiHandler = Handler(Looper.getMainLooper())
    private val timeChecker = Runnable { updateTime() }

    companion object {
        private const val TIMER_TICK = 60000L
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding =
            IdleMainFragmentBinding.inflate(inflater, container, false).apply {
                lifecycleOwner = this@IdleMainFragment.viewLifecycleOwner
                settingsRepository = this@IdleMainFragment.settingsRepository
                skinManager = this@IdleMainFragment.skinManager
                executePendingBindings()
            }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateSoftKeyText()
        createActionObserver()
        createChargeObserver()
        createSettingsObserver()
    }

    override fun onResume() {
        super.onResume()
        updateTime()
    }

    override fun onPause() {
        super.onPause()
        uiHandler.removeCallbacks(timeChecker)
    }

    private fun createSettingsObserver() {
        settingsRepository.apply {
            leftSoftKey.observe(viewLifecycleOwner) { updateSoftKeyText() }
            rightSoftKey.observe(viewLifecycleOwner) { updateSoftKeyText() }
        }
    }

    private fun createChargeObserver() {
        statusBarViewModel.chargeState.observe(viewLifecycleOwner) { chargeState ->
            when (chargeState) {
                ChargeState.CHARGING -> {
                    binding.apply {
                        date.text = getString(R.string.battery_charging)
                        dateBorder.text = getString(R.string.battery_charging)
                    }
                }
                ChargeState.CHARGE_COMPLETE -> {
                    binding.apply {
                        date.text = getString(R.string.battery_charge_complete)
                        dateBorder.text = getString(R.string.battery_charge_complete)
                    }
                }
                else -> {
                    updateTime()
                }
            }
        }
    }

    private fun createActionObserver() {
        buttonsViewModel.action.observe(viewLifecycleOwner) { action ->
            if (stateViewModel.currentState.value is RazrStateIdleMain) {
                when (action) {
                    is RazrAction.LeftButtonClick -> handleLeftKey()
                    is RazrAction.RightButtonClick -> handleRightKey()
                    is RazrAction.UpButtonClick -> handleUpKey()
                    is RazrAction.DownButtonClick -> handleDownKey()
                    is RazrAction.LeftSoftKeyButtonClick -> handleLeftSoftKeyClicked()
                    is RazrAction.RightSoftKeyButtonClick -> handleRightSoftKeyClicked()
                    is RazrAction.CenterSoftKeyButtonClick,
                    is RazrAction.CenterButtonClick -> handleCenterSoftKeyClicked()
                    else -> logD { "Button not mapped" }
                }
            }
        }
    }

    private fun handleLeftSoftKeyClicked() {
        val setting = settingsRepository.leftSoftKey.value
        executeAction(setting)
    }

    private fun handleRightSoftKeyClicked() {
        val setting = settingsRepository.rightSoftKey.value
        executeAction(setting)
    }

    private fun handleCenterSoftKeyClicked() {
        if (skinManager.currentSkin.value?.technoBgVisible == true) {
            mainMenuGridViewModel.setIndex(0)
        } else {
            mainMenuGridViewModel.resetIndex()
        }
        stateViewModel.handleStateChangeAction(RazrAction.MainMenuButtonClick)
    }

    private fun handleUpKey() {
        highlightIcon(binding.iconTop) {
            val setting = settingsRepository.upKey.value
            executeAction(setting)
        }
    }

    private fun handleDownKey() {
        highlightIcon(binding.iconBottom) {
            val setting = settingsRepository.downKey.value
            executeAction(setting)
        }
    }

    private fun handleLeftKey() {
        highlightIcon(binding.iconLeft) {
            val setting = settingsRepository.leftKey.value
            executeAction(setting)
        }
    }

    private fun handleRightKey() {
        highlightIcon(binding.iconRight) {
            val setting = settingsRepository.rightKey.value
            executeAction(setting)
        }
    }

    private fun highlightIcon(icon: ImageView, onComplete: () -> Unit) {
        icon.isPressed = true
        /* val drawable = icon.drawable as? StateListDrawable
        (drawable?.current as? AnimationDrawable)?.start() */
        uiHandler.postDelayed(
            {
                // (drawable?.current as? AnimationDrawable)?.stop()
                icon.isPressed = false
                onComplete()
            },
            150L,
        )
    }

    private fun updateSoftKeyText() {
        val leftRes = settingsRepository.leftSoftKey.value
        val rightRes = settingsRepository.rightSoftKey.value

        softKeysViewModel.apply {
            leftSoftKeyText = resolveSoftKeyText(leftRes)
            rightSoftKeyText = resolveSoftKeyText(rightRes)
        }
    }

    private fun resolveSoftKeyText(actionId: String?): String {
        val label = ActionMapper.getActionSoftKeyLabel(requireContext(), actionId)
        return label ?: getString(R.string.string_null)
    }

    private fun executeAction(settingRes: String?) {
        val actionData = ActionMapper.getActionData(settingRes ?: "")
        notAvailableToastViewModel.labelRes =
            getString(actionData?.valueRes ?: R.string.string_null)

        when (val action = actionData?.action) {
            is MenuAction.StateChange -> {
                when (action.action) {
                    is RazrAction.OfficeToolsButtonClick -> officeToolsGridViewModel.resetIndex()
                    is RazrAction.GamesAppsButtonClick -> gamesAppsViewModel.resetIndex()
                    is RazrAction.MultimediaButtonClick -> multimediaGridViewModel.resetIndex()
                    is RazrAction.SettingsButtonClick -> settingsViewModel.resetIndex()
                    is RazrAction.PersonalizeButtonClick -> personalizeViewModel.resetIndex()
                    is RazrAction.ConnectionButtonClick -> connectionViewModel.resetIndex()
                    else -> Unit
                }
                stateViewModel.handleStateChangeAction(action.action)
            }
            is MenuAction.LaunchIntent -> {
                try {
                    startActivity(action.intent)
                } catch (_: Exception) {
                    logE { "Failed to launch intent" }
                    (parentFragment as IdleBaseFragment).showNotAvailableToast()
                }
            }
            is MenuAction.LaunchIntentWithContext -> {
                try {
                    context?.let { startActivity(action.intentCreator(it)) }
                } catch (_: Exception) {
                    logE { "Failed to launch intent with context" }
                    (parentFragment as IdleBaseFragment).showNotAvailableToast()
                }
            }
            is MenuAction.LaunchBrowserIntent -> {
                (parentFragment as IdleBaseFragment).showBrowserToast {
                    startActivity(action.intent)
                }
            }
            else -> Unit
        }
    }

    private fun updateTime() {
        uiHandler.removeCallbacks(timeChecker)
        val calendar = Calendar.getInstance()
        val timeStr = DateFormat.getTimeInstance(DateFormat.SHORT).format(calendar.time)

        binding.apply {
            time.text = timeStr
            timeBorder.text = timeStr
            if (statusBarViewModel.chargeState.value == ChargeState.NOT_CHARGING) {
                val dateStr = DateFormat.getDateInstance(DateFormat.SHORT).format(calendar.time)
                date.text = dateStr
                dateBorder.text = dateStr
            }
        }
        uiHandler.postDelayed(timeChecker, TIMER_TICK)
    }
}
