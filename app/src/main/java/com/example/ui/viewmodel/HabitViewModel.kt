package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.DailyCheckIn
import com.example.data.local.RelapseEntry
import com.example.data.local.UrgeEntry
import com.example.data.model.AppLanguage
import com.example.data.model.HabitStats
import com.example.data.model.MonthComparisonItem
import com.example.data.model.MonthSummary
import com.example.data.repository.HabitRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar

class HabitViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HabitRepository
    private val _currentTime = MutableStateFlow(System.currentTimeMillis())

    // Selected Month & Year for the Monthly Tracker Screen
    private val calendar = Calendar.getInstance()
    private val _selectedYear = MutableStateFlow(calendar.get(Calendar.YEAR))
    private val _selectedMonth = MutableStateFlow(calendar.get(Calendar.MONTH) + 1) // 1-12

    val selectedYear: StateFlow<Int> = _selectedYear.asStateFlow()
    val selectedMonth: StateFlow<Int> = _selectedMonth.asStateFlow()

    private val _language = MutableStateFlow(AppLanguage.HINGLISH)
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _isDiscreetMode = MutableStateFlow(false)
    val isDiscreetMode: StateFlow<Boolean> = _isDiscreetMode.asStateFlow()

    // Dialog & Screen UI States
    private val _showRelapseDialog = MutableStateFlow(false)
    val showRelapseDialog: StateFlow<Boolean> = _showRelapseDialog.asStateFlow()

    private val _showUrgeScreen = MutableStateFlow(false)
    val showUrgeScreen: StateFlow<Boolean> = _showUrgeScreen.asStateFlow()

    private val _showCheckInDialog = MutableStateFlow(false)
    val showCheckInDialog: StateFlow<Boolean> = _showCheckInDialog.asStateFlow()

    private val _lastRelapseLogged = MutableStateFlow<RelapseEntry?>(null)
    val lastRelapseLogged: StateFlow<RelapseEntry?> = _lastRelapseLogged.asStateFlow()

    private val _showRelapseEncouragement = MutableStateFlow(false)
    val showRelapseEncouragement: StateFlow<Boolean> = _showRelapseEncouragement.asStateFlow()

    init {
        val db = AppDatabase.getDatabase(application)
        repository = HabitRepository(db.trackerDao(), application)
        _language.value = repository.getLanguage()
        _isDiscreetMode.value = repository.isDiscreetMode()

        // 1-second interval ticker for live streak timer
        viewModelScope.launch {
            while (isActive) {
                _currentTime.value = System.currentTimeMillis()
                delay(1000)
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    val habitStats: StateFlow<HabitStats> = _currentTime.flatMapLatest { time ->
        repository.getHabitStats(time)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HabitStats(
            streakStartTimestamp = System.currentTimeMillis(),
            daysClean = 0,
            hoursClean = 0,
            minutesClean = 0,
            secondsClean = 0,
            totalSecondsClean = 0,
            bestStreakDays = 0,
            totalRelapsesRecorded = 0,
            totalUrgesDefeated = 0,
            currentMilestone = null,
            nextMilestone = null,
            progressToNextMilestone = 0f
        )
    )

    @OptIn(ExperimentalCoroutinesApi::class)
    val currentMonthSummary: StateFlow<MonthSummary> = kotlinx.coroutines.flow.combine(
        _selectedYear,
        _selectedMonth
    ) { y, m -> Pair(y, m) }.flatMapLatest { (y, m) ->
        repository.getMonthSummary(y, m)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MonthSummary(
            year = calendar.get(Calendar.YEAR),
            month = calendar.get(Calendar.MONTH) + 1,
            title = "",
            totalDaysInMonth = 30,
            pastDaysCount = 1,
            totalRelapses = 0,
            cleanDaysCount = 1,
            cleanPercentage = 100,
            days = emptyList(),
            triggerCounts = emptyMap(),
            relapses = emptyList()
        )
    )

    val monthComparison: StateFlow<List<MonthComparisonItem>> =
        repository.getLast6MonthsComparison().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val todayCheckIn: StateFlow<DailyCheckIn?> = repository.getTodayCheckIn().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val allRelapses: StateFlow<List<RelapseEntry>> = repository.allRelapses.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val allUrgeLogs: StateFlow<List<UrgeEntry>> = repository.allUrgeLogs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // --- Navigation & Month Switching ---
    fun selectMonth(year: Int, month: Int) {
        _selectedYear.value = year
        _selectedMonth.value = month
    }

    fun goToPreviousMonth() {
        if (_selectedMonth.value == 1) {
            _selectedYear.value -= 1
            _selectedMonth.value = 12
        } else {
            _selectedMonth.value -= 1
        }
    }

    fun goToNextMonth() {
        if (_selectedMonth.value == 12) {
            _selectedYear.value += 1
            _selectedMonth.value = 1
        } else {
            _selectedMonth.value += 1
        }
    }

    fun goToCurrentMonth() {
        val now = Calendar.getInstance()
        _selectedYear.value = now.get(Calendar.YEAR)
        _selectedMonth.value = now.get(Calendar.MONTH) + 1
    }

    // --- Logging & Actions ---
    fun openRelapseDialog() {
        _showRelapseDialog.value = true
    }

    fun closeRelapseDialog() {
        _showRelapseDialog.value = false
    }

    fun openUrgeScreen() {
        _showUrgeScreen.value = true
    }

    fun closeUrgeScreen() {
        _showUrgeScreen.value = false
    }

    fun openCheckInDialog() {
        _showCheckInDialog.value = true
    }

    fun closeCheckInDialog() {
        _showCheckInDialog.value = false
    }

    fun closeRelapseEncouragement() {
        _showRelapseEncouragement.value = false
    }

    fun logRelapse(
        timestamp: Long,
        trigger: String,
        location: String,
        mood: String,
        notes: String
    ) {
        viewModelScope.launch {
            val id = repository.logRelapse(timestamp, trigger, location, mood, notes)
            val entry = RelapseEntry(
                id = id,
                timestamp = timestamp,
                trigger = trigger,
                location = location,
                mood = mood,
                notes = notes
            )
            _lastRelapseLogged.value = entry
            _showRelapseDialog.value = false
            _showRelapseEncouragement.value = true
        }
    }

    fun deleteRelapse(id: Long) {
        viewModelScope.launch {
            repository.deleteRelapse(id)
        }
    }

    fun logUrgeDefeated(intensity: Int, strategy: String, notes: String = "") {
        viewModelScope.launch {
            repository.logUrgeDefeated(intensity, strategy, notes)
            _showUrgeScreen.value = false
        }
    }

    fun submitDailyCheckIn(pledgeCompleted: Boolean, urgeLevel: Int, mood: String, note: String) {
        viewModelScope.launch {
            repository.submitDailyCheckIn(pledgeCompleted, urgeLevel, mood, note)
            _showCheckInDialog.value = false
        }
    }

    fun setLanguage(lang: AppLanguage) {
        _language.value = lang
        repository.setLanguage(lang)
    }

    fun toggleDiscreetMode() {
        val newVal = !_isDiscreetMode.value
        _isDiscreetMode.value = newVal
        repository.setDiscreetMode(newVal)
    }

    fun resetStreakStart(timestamp: Long = System.currentTimeMillis()) {
        viewModelScope.launch {
            repository.setJourneyStartTimestamp(timestamp)
        }
    }
}
