package com.example.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.data.local.DailyCheckIn
import com.example.data.local.RelapseEntry
import com.example.data.local.TrackerDao
import com.example.data.local.UrgeEntry
import com.example.data.model.AppLanguage
import com.example.data.model.DayStatus
import com.example.data.model.HabitStats
import com.example.data.model.MilestoneData
import com.example.data.model.MonthComparisonItem
import com.example.data.model.MonthSummary
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class HabitRepository(
    private val trackerDao: TrackerDao,
    private val context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("sankalp_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_JOURNEY_START = "journey_start_timestamp"
        private const val KEY_LANGUAGE = "app_language"
        private const val KEY_DISCREET_MODE = "discreet_mode"
        private const val KEY_CUSTOM_PLEDGE = "custom_pledge"
    }

    // Initialize journey start date if not set
    init {
        if (!prefs.contains(KEY_JOURNEY_START)) {
            prefs.edit().putLong(KEY_JOURNEY_START, System.currentTimeMillis()).apply()
        }
    }

    fun getJourneyStartTimestamp(): Long {
        return prefs.getLong(KEY_JOURNEY_START, System.currentTimeMillis())
    }

    fun setJourneyStartTimestamp(timestamp: Long) {
        prefs.edit().putLong(KEY_JOURNEY_START, timestamp).apply()
    }

    fun getLanguage(): AppLanguage {
        val langStr = prefs.getString(KEY_LANGUAGE, AppLanguage.HINGLISH.name)
        return try {
            AppLanguage.valueOf(langStr ?: AppLanguage.HINGLISH.name)
        } catch (e: Exception) {
            AppLanguage.HINGLISH
        }
    }

    fun setLanguage(lang: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, lang.name).apply()
    }

    fun isDiscreetMode(): Boolean {
        return prefs.getBoolean(KEY_DISCREET_MODE, false)
    }

    fun setDiscreetMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_DISCREET_MODE, enabled).apply()
    }

    fun getCustomPledge(): String {
        return prefs.getString(
            KEY_CUSTOM_PLEDGE,
            "Main aaj apne sankalp aur brahmacharya par dridh rahunga."
        ) ?: "Main aaj apne sankalp aur brahmacharya par dridh rahunga."
    }

    fun setCustomPledge(pledge: String) {
        prefs.edit().putString(KEY_CUSTOM_PLEDGE, pledge).apply()
    }

    // --- Relapse Operations ---
    val allRelapses: Flow<List<RelapseEntry>> = trackerDao.getAllRelapses()
    val latestRelapse: Flow<RelapseEntry?> = trackerDao.getLatestRelapse()
    val totalRelapsesCount: Flow<Int> = trackerDao.getTotalRelapsesCount()

    suspend fun logRelapse(
        timestamp: Long = System.currentTimeMillis(),
        trigger: String,
        location: String,
        mood: String,
        notes: String
    ): Long {
        val entry = RelapseEntry(
            timestamp = timestamp,
            trigger = trigger,
            location = location,
            mood = mood,
            notes = notes
        )
        return trackerDao.insertRelapse(entry)
    }

    suspend fun deleteRelapse(id: Long) {
        trackerDao.deleteRelapseById(id)
    }

    suspend fun updateRelapse(entry: RelapseEntry) {
        trackerDao.updateRelapse(entry)
    }

    // --- Urge Victory Operations ---
    val allUrgeLogs: Flow<List<UrgeEntry>> = trackerDao.getAllUrgeLogs()
    val totalUrgesDefeated: Flow<Int> = trackerDao.getOvercomeUrgesCount()

    suspend fun logUrgeDefeated(
        intensity: Int,
        strategyUsed: String,
        notes: String = ""
    ): Long {
        val entry = UrgeEntry(
            timestamp = System.currentTimeMillis(),
            intensity = intensity,
            overcome = true,
            strategyUsed = strategyUsed,
            notes = notes
        )
        return trackerDao.insertUrge(entry)
    }

    // --- Daily Check-ins ---
    val allCheckIns: Flow<List<DailyCheckIn>> = trackerDao.getAllCheckIns()

    fun getTodayCheckIn(): Flow<DailyCheckIn?> {
        val todayKey = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        return trackerDao.getCheckInByDate(todayKey)
    }

    suspend fun submitDailyCheckIn(
        pledgeCompleted: Boolean,
        urgeLevel: Int,
        mood: String,
        journalNote: String
    ) {
        val todayKey = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val checkIn = DailyCheckIn(
            dateKey = todayKey,
            timestamp = System.currentTimeMillis(),
            pledgeCompleted = pledgeCompleted,
            urgeLevel = urgeLevel,
            mood = mood,
            journalNote = journalNote
        )
        trackerDao.insertOrUpdateCheckIn(checkIn)
    }

    // --- Habit Statistics Calculation ---
    fun getHabitStats(currentTime: Long = System.currentTimeMillis()): Flow<HabitStats> {
        return combine(
            trackerDao.getAllRelapses(),
            trackerDao.getOvercomeUrgesCount()
        ) { relapses, urgesDefeated ->
            val startTs = getJourneyStartTimestamp()
            val lastSlipTs = relapses.maxByOrNull { it.timestamp }?.timestamp ?: startTs

            val cleanTimeMillis = if (currentTime > lastSlipTs) currentTime - lastSlipTs else 0L
            val totalSeconds = cleanTimeMillis / 1000
            val daysClean = totalSeconds / 86400
            val hoursClean = (totalSeconds % 86400) / 3600
            val minutesClean = (totalSeconds % 3600) / 60
            val secondsClean = totalSeconds % 60

            // Calculate Best Streak achieved
            var bestStreakDays = daysClean
            val sortedRelapses = relapses.sortedBy { it.timestamp }
            if (sortedRelapses.isNotEmpty()) {
                var prevTs = startTs
                for (r in sortedRelapses) {
                    if (r.timestamp > prevTs) {
                        val streakDays = (r.timestamp - prevTs) / (1000 * 86400)
                        if (streakDays > bestStreakDays) {
                            bestStreakDays = streakDays
                        }
                    }
                    prevTs = r.timestamp
                }
            }

            // Determine Milestones
            val milestones = MilestoneData.allMilestones
            val currentMilestone = milestones.lastOrNull { daysClean >= it.targetDays }
            val nextMilestone = milestones.firstOrNull { daysClean < it.targetDays }

            val progressToNext: Float = if (nextMilestone != null) {
                val prevTarget = currentMilestone?.targetDays ?: 0
                val span = nextMilestone.targetDays - prevTarget
                if (span > 0) {
                    val currentInSpan = daysClean - prevTarget
                    (currentInSpan.toFloat() / span).coerceIn(0.05f, 1.0f)
                } else 0f
            } else 1.0f

            HabitStats(
                streakStartTimestamp = lastSlipTs,
                daysClean = daysClean,
                hoursClean = hoursClean,
                minutesClean = minutesClean,
                secondsClean = secondsClean,
                totalSecondsClean = totalSeconds,
                bestStreakDays = bestStreakDays,
                totalRelapsesRecorded = relapses.size,
                totalUrgesDefeated = urgesDefeated,
                currentMilestone = currentMilestone,
                nextMilestone = nextMilestone,
                progressToNextMilestone = progressToNext
            )
        }
    }

    // --- Monthly Summary & Breakdown calculation ---
    fun getMonthSummary(year: Int, month: Int): Flow<MonthSummary> {
        // month is 1-based (1 = Jan, 12 = Dec)
        val cal = Calendar.getInstance()
        cal.set(Calendar.YEAR, year)
        cal.set(Calendar.MONTH, month - 1)
        cal.set(Calendar.DAY_OF_MONTH, 1)
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        val startOfMonth = cal.timeInMillis

        val maxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        cal.set(Calendar.DAY_OF_MONTH, maxDays)
        cal.set(Calendar.HOUR_OF_DAY, 23)
        cal.set(Calendar.MINUTE, 59)
        cal.set(Calendar.SECOND, 59)
        cal.set(Calendar.MILLISECOND, 999)
        val endOfMonth = cal.timeInMillis

        val monthNameFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        val monthTitle = monthNameFormat.format(Date(startOfMonth))

        return trackerDao.getRelapsesBetween(startOfMonth, endOfMonth).map { monthRelapses ->
            val nowCal = Calendar.getInstance()
            val currentYear = nowCal.get(Calendar.YEAR)
            val currentMonth = nowCal.get(Calendar.MONTH) + 1
            val currentDay = nowCal.get(Calendar.DAY_OF_MONTH)

            val isCurrentMonth = (year == currentYear && month == currentMonth)
            val isPastMonth = (year < currentYear || (year == currentYear && month < currentMonth))

            val pastDaysCount = when {
                isPastMonth -> maxDays
                isCurrentMonth -> currentDay
                else -> 0
            }

            // Map day of month -> relapses
            val dayRelapsesMap = mutableMapOf<Int, MutableList<RelapseEntry>>()
            for (r in monthRelapses) {
                val rCal = Calendar.getInstance()
                rCal.timeInMillis = r.timestamp
                val day = rCal.get(Calendar.DAY_OF_MONTH)
                dayRelapsesMap.getOrPut(day) { mutableListOf() }.add(r)
            }

            val dayStatusList = mutableListOf<DayStatus>()
            var cleanDays = 0

            for (d in 1..maxDays) {
                val isToday = (isCurrentMonth && d == currentDay)
                val isFuture = (year > currentYear) || (year == currentYear && month > currentMonth) || (isCurrentMonth && d > currentDay)
                val relapsesForDay = dayRelapsesMap[d] ?: emptyList()
                val isClean = !isFuture && relapsesForDay.isEmpty()

                if (isClean && !isFuture) {
                    cleanDays++
                }

                val dayDateKey = String.format(Locale.US, "%04d-%02d-%02d", year, month, d)
                val dayTs = Calendar.getInstance().apply {
                    set(year, month - 1, d, 12, 0, 0)
                }.timeInMillis

                dayStatusList.add(
                    DayStatus(
                        dayOfMonth = d,
                        dateKey = dayDateKey,
                        timestamp = dayTs,
                        relapsesCount = relapsesForDay.size,
                        isClean = isClean,
                        isToday = isToday,
                        isFuture = isFuture
                    )
                )
            }

            val totalRelapsesInMonth = monthRelapses.size
            val cleanPercentage = if (pastDaysCount > 0) {
                ((cleanDays.toFloat() / pastDaysCount) * 100).toInt().coerceIn(0, 100)
            } else 100

            // Trigger breakdown
            val triggerCounts = monthRelapses.groupingBy { it.trigger }.eachCount()

            MonthSummary(
                year = year,
                month = month,
                title = monthTitle,
                totalDaysInMonth = maxDays,
                pastDaysCount = pastDaysCount,
                totalRelapses = totalRelapsesInMonth,
                cleanDaysCount = cleanDays,
                cleanPercentage = cleanPercentage,
                days = dayStatusList,
                triggerCounts = triggerCounts,
                relapses = monthRelapses
            )
        }
    }

    // Get last 6 months comparison for progress chart
    fun getLast6MonthsComparison(): Flow<List<MonthComparisonItem>> {
        return trackerDao.getAllRelapses().map { allList ->
            val result = mutableListOf<MonthComparisonItem>()
            val cal = Calendar.getInstance()
            val currentYear = cal.get(Calendar.YEAR)
            val currentMonth = cal.get(Calendar.MONTH) + 1

            for (i in 5 downTo 0) {
                val checkCal = Calendar.getInstance()
                checkCal.add(Calendar.MONTH, -i)
                val y = checkCal.get(Calendar.YEAR)
                val m = checkCal.get(Calendar.MONTH) + 1
                val monthName = SimpleDateFormat("MMM", Locale.getDefault()).format(checkCal.time)

                // Start and end of that month
                val sCal = Calendar.getInstance().apply {
                    set(y, m - 1, 1, 0, 0, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                val eCal = Calendar.getInstance().apply {
                    val maxD = sCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                    set(y, m - 1, maxD, 23, 59, 59)
                    set(Calendar.MILLISECOND, 999)
                }
                val sTs = sCal.timeInMillis
                val eTs = eCal.timeInMillis

                val count = allList.count { it.timestamp in sTs..eTs }
                val isCur = (y == currentYear && m == currentMonth)

                val pastDays = if (isCur) cal.get(Calendar.DAY_OF_MONTH) else sCal.getActualMaximum(Calendar.DAY_OF_MONTH)
                val cleanDays = (pastDays - count).coerceAtLeast(0)
                val cleanPercent = if (pastDays > 0) ((cleanDays.toFloat() / pastDays) * 100).toInt() else 100

                result.add(
                    MonthComparisonItem(
                        monthLabel = monthName,
                        relapsesCount = count,
                        cleanPercentage = cleanPercent,
                        isCurrentMonth = isCur
                    )
                )
            }
            result
        }
    }
}
