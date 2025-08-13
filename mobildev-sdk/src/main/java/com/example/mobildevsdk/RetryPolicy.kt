package com.example.mobildevsdk
import kotlin.math.pow

internal object RetryPolicy {
    fun canRetry(attempts: Int, max: Int) = attempts < max
    fun delayMillis(attempts: Int): Long {
        val capped = attempts.coerceAtMost(6)
        return (2.0.pow(capped)).times(250).toLong()
    }
}