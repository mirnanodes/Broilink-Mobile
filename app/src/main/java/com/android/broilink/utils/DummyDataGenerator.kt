package com.broilink.utils  // ✅ BENAR

import com.broilink.models.CageCondition  // ✅ BENAR
import com.broilink.models.ChartData  // ✅ BENAR
import com.broilink.models.Status  // ✅ BENAR
import kotlin.math.roundToInt
import kotlin.random.Random

object DummyDataGenerator {

    fun generateCageCondition(): CageCondition {
        val temp = (Random.nextDouble(32.0, 38.0) * 10).roundToInt() / 10.0f
        val humidity = Random.nextInt(65, 85).toFloat()
        val ammonia = Random.nextInt(15, 25).toFloat()

        return CageCondition(
            cageName = "Kandang A",
            temperature = temp,
            humidity = humidity,
            ammonia = ammonia,
            status = determineStatus(temp, humidity, ammonia)
        )
    }

    private fun determineStatus(temp: Float, humidity: Float, ammonia: Float): Status {
        return when {
            temp > 36 || humidity > 80 || ammonia > 20 -> Status.WARNING
            temp > 38 || humidity > 85 || ammonia > 25 -> Status.DANGER
            else -> Status.NORMAL
        }
    }

    fun generateReportData(reportType: String): ChartData {
        val labels: List<String>
        val values: List<Float>

        when (reportType) {
            "Mortalitas" -> {
                labels = listOf("00:00", "06:00\nJam", "12:00", "18:00")
                values = listOf(2f, 5f, 3f, 7f)
            }
            "Pakan" -> {
                labels = listOf("00:00", "06:00\nJam", "12:00", "18:00")
                values = listOf(15f, 25f, 20f, 18f)
            }
            "Minum" -> {
                labels = listOf("00:00", "06:00\nJam", "12:00", "18:00")
                values = listOf(10f, 20f, 30f, 15f)
            }
            "Bobot" -> {
                labels = listOf("00:00", "06:00\nJam", "12:00", "18:00")
                values = listOf(8f, 12f, 15f, 10f)
            }
            else -> {
                labels = listOf("00:00", "06:00\nJam", "12:00", "18:00")
                values = listOf(5f, 10f, 7f, 12f)
            }
        }

        return ChartData(labels, values, reportType)
    }

    fun generateSensorData(dataType: String, timeRange: String): ChartData {
        val labels: List<String>
        val values: List<Float>

        when (timeRange) {
            "1 Hari Terakhir" -> {
                labels = listOf("00:00", "04:00", "08:00", "12:00", "16:00", "20:00")
                values = when (dataType) {
                    "Suhu Aktual" -> listOf(32f, 33f, 35f, 36f, 35f, 33f)
                    "Kelembapan Aktual" -> listOf(70f, 72f, 75f, 78f, 76f, 73f)
                    "Kadar Amonia" -> listOf(15f, 16f, 18f, 20f, 19f, 17f)
                    else -> listOf(10f, 15f, 20f, 18f, 16f, 12f)
                }
            }
            "1 Minggu Terakhir" -> {
                labels = listOf("Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min")
                values = when (dataType) {
                    "Suhu Aktual" -> listOf(34f, 35f, 33f, 36f, 35f, 34f, 33f)
                    "Kelembapan Aktual" -> listOf(72f, 74f, 71f, 76f, 75f, 73f, 72f)
                    "Kadar Amonia" -> listOf(16f, 18f, 17f, 19f, 18f, 17f, 16f)
                    else -> listOf(12f, 14f, 13f, 16f, 15f, 14f, 13f)
                }
            }
            "1 Bulan Terakhir" -> {
                labels = listOf("Week 1", "Week 2", "Week 3", "Week 4")
                values = when (dataType) {
                    "Suhu Aktual" -> listOf(34f, 35f, 36f, 35f)
                    "Kelembapan Aktual" -> listOf(72f, 74f, 76f, 75f)
                    "Kadar Amonia" -> listOf(16f, 18f, 19f, 18f)
                    else -> listOf(12f, 14f, 15f, 14f)
                }
            }
            else -> {
                labels = listOf("M1", "M2", "M3", "M4", "M5", "M6")
                values = when (dataType) {
                    "Suhu Aktual" -> listOf(33f, 34f, 35f, 36f, 35f, 34f)
                    "Kelembapan Aktual" -> listOf(71f, 72f, 74f, 76f, 75f, 73f)
                    "Kadar Amonia" -> listOf(15f, 16f, 18f, 19f, 18f, 17f)
                    else -> listOf(11f, 12f, 14f, 15f, 14f, 13f)
                }
            }
        }

        return ChartData(labels, values, dataType)
    }

    fun generateAnalysisData(
        analysisType: String,
        dataType: String,
        timeRange: String
    ): ChartData {
        val labels = when (timeRange) {
            "1 Hari Terakhir" -> listOf("00:00", "04:00", "08:00", "12:00", "16:00", "20:00")
            "1 Minggu Terakhir" -> listOf("Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min")
            "1 Bulan Terakhir" -> listOf("W1", "W2", "W3", "W4")
            else -> listOf("M1", "M2", "M3", "M4", "M5", "M6")
        }

        val values = labels.map {
            Random.nextInt(5, 25).toFloat()
        }

        return ChartData(labels, values, "$analysisType - $dataType")
    }
}