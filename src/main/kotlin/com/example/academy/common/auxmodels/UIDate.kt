package com.example.academy.common.auxmodels

import java.time.LocalDate

data class UIDate(
    val year: Int,
    val month: Int,
    val day: Int
) {
    init {
        require(month in 1..12) { "Month must be between 1 and 12" }
        require(day in 1..31) { "Day must be between 1 and 31" }
        require(year > 0) { "Year must be non-zero" }
    }

    override fun toString(): String {
        val monthNames = listOf(
            "Jan", "Feb", "Mar", "Apr", "May", "Jun",
            "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
        )
        return String.format("%02d-%s-%04d", day, monthNames[month - 1], year)
    }

    companion object {
        fun getCurrentDate(): UIDate {
            val date = LocalDate.now()
            return UIDate(year = date.year, month = date.monthValue, day = date.dayOfMonth)
        }
    }
}
