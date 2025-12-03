package com.broilink.models

data class ActivityFeedItem(
    val title: String,
    val time: String,
    val type: ActivityType
)

enum class ActivityType {
    FEEDING,
    DRINKING,
    MONITORING,
    ALERT
}