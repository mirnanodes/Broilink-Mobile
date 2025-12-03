package com.broilink.models

data class ChartData(
    val labels: List<String>,
    val values: List<Float>,
    val dataType: String
)