package live.shahin.helper

import android.annotation.SuppressLint
import java.util.Locale

object CalculateHelper {

    private const val PERSIAN_ZERO = '۰' // ۰

    /**
     * Renders the ASCII digits of a formatted string in Persian digits when [locale] is fa
     * (e.g. "24.8K" → "۲۴.۸K", "18:56" → "۱۸:۵۶"). Non-digit chars (separators, K/M, %, ∞)
     * are left untouched. Null becomes "". No-op for any other locale.
     */
    fun String?.localizeDigits(locale: Locale): String {
        val s = this ?: return ""
        if (locale.language != "fa") return s
        return buildString(s.length) {
            for (c in s) {
                append(if (c in '0'..'9') PERSIAN_ZERO + (c - '0') else c)
            }
        }
    }

    fun calculatePercent(today: Int?, yesterday: Int?): String {
        if (yesterday == null || yesterday == 0) return "∞"
        if (today == null) return "0"
        val percent = ((today - yesterday) * 100.0 / yesterday).toInt()
        return percent.toString()
    }

    fun mapToRange0to4(input: List<Int>): List<Int> {
        require(input.size == 7) { "List must contain exactly 7 elements." }

        val sorted = input.distinct().sorted()
        val ranks = sorted.mapIndexed { index, value -> value to index }.toMap()

        val maxRank = (sorted.size - 1).coerceAtLeast(1)

        return input.map { value ->
            val rank = ranks[value] ?: 0
            (rank * 4) / maxRank
        }
    }

    fun Int.formatNumber(): String {
        return when {
            this < 1_000 -> this.toString()
            this < 1_000_000 -> {
                val value = this / 1_000.0
                "${formatSmart(value)}k"
            }

            else -> {
                val value = this / 1_000_000.0
                "${formatSmart(value)}m"
            }
        }
    }

    @SuppressLint("DefaultLocale")
    fun formatSmart(value: Double): String {
        val intPart = value.toInt()

        return if (intPart < 10) {
            String.format("%.2f", value).stripTrailingZeros()
        } else {
            String.format("%.1f", value).stripTrailingZeros()
        }
    }

    private fun String.stripTrailingZeros(): String {
        return this.trimEnd('0').trimEnd('.')
    }
}