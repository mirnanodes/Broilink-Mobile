package com.broilink.models

data class CageCondition(
    val cageName: String,
    val temperature: Float,
    val humidity: Float,
    val ammonia: Float,
    val status: Status
)

enum class Status {
    NORMAL,
    WARNING,
    DANGER
}