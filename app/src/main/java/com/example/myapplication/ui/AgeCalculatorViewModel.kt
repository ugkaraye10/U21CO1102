package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.time.Period
import java.time.temporal.ChronoUnit

data class AgeResult(
    val years: Int,
    val months: Int,
    val days: Int,
    val totalMonths: Long,
    val totalDays: Long,
    val nextBirthdayDays: Long,
    val dayOfWeekBorn: String,
    val zodiacSign: String
)

class AgeCalculatorViewModel : ViewModel() {

    private val _ageResult = MutableStateFlow<AgeResult?>(null)
    val ageResult: StateFlow<AgeResult?> = _ageResult.asStateFlow()

    fun calculateAge(birthDate: LocalDate) {
        val today = LocalDate.now()
        val period = Period.between(birthDate, today)

        val totalMonths = ChronoUnit.MONTHS.between(birthDate, today)
        val totalDays = ChronoUnit.DAYS.between(birthDate, today)

        val nextBirthday = if (birthDate.withYear(today.year).isBefore(today) || birthDate.withYear(today.year) == today) {
            birthDate.withYear(today.year + 1)
        } else {
            birthDate.withYear(today.year)
        }
        val nextBirthdayDays = ChronoUnit.DAYS.between(today, nextBirthday)

        _ageResult.value = AgeResult(
            years = period.years,
            months = period.months,
            days = period.days,
            totalMonths = totalMonths,
            totalDays = totalDays,
            nextBirthdayDays = nextBirthdayDays,
            dayOfWeekBorn = birthDate.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() },
            zodiacSign = getZodiacSign(birthDate.monthValue, birthDate.dayOfMonth)
        )
    }

    private fun getZodiacSign(month: Int, day: Int): String {
        return when (month) {
            1 -> if (day < 20) "Capricorn" else "Aquarius"
            2 -> if (day < 19) "Aquarius" else "Pisces"
            3 -> if (day < 21) "Pisces" else "Aries"
            4 -> if (day < 20) "Aries" else "Taurus"
            5 -> if (day < 21) "Taurus" else "Gemini"
            6 -> if (day < 21) "Gemini" else "Cancer"
            7 -> if (day < 23) "Cancer" else "Leo"
            8 -> if (day < 23) "Leo" else "Virgo"
            9 -> if (day < 23) "Virgo" else "Libra"
            10 -> if (day < 23) "Libra" else "Scorpio"
            11 -> if (day < 22) "Scorpio" else "Sagittarius"
            12 -> if (day < 22) "Sagittarius" else "Capricorn"
            else -> ""
        }
    }
}
