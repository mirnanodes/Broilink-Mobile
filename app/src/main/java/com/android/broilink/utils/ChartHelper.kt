package com.broilink.utils

import android.graphics.Color
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet

object ChartHelper {

    fun setupBarChart(chart: BarChart) {
        chart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setDrawBorders(false)
            legend.isEnabled = false
            setTouchEnabled(true)
            isDragEnabled = true
            setScaleEnabled(false)
            setPinchZoom(false)

            // X Axis
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                textColor = Color.parseColor("#B0BEC5")
                textSize = 10f
                granularity = 1f
                axisMinimum = -0.5f // Prevent first label from being cut
            }

            // Left Axis
            axisLeft.apply {
                setDrawGridLines(true)
                gridColor = Color.parseColor("#37474F")
                textColor = Color.parseColor("#B0BEC5")
                textSize = 10f
                axisMinimum = 0f
            }

            // Right Axis
            axisRight.isEnabled = false

            animateY(800)
        }
    }

    fun updateBarChart(
        chart: BarChart,
        labels: List<String>,
        values: List<Float>,
        label: String,
        color: Int
    ) {
        val entries = values.mapIndexed { index, value ->
            BarEntry(index.toFloat(), value)
        }

        val dataSet = BarDataSet(entries, label).apply {
            this.color = color
            valueTextColor = Color.parseColor("#FFFFFF")
            valueTextSize = 10f
            setDrawValues(false)
        }

        val barData = BarData(dataSet).apply {
            barWidth = 0.4f
        }

        chart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        chart.xAxis.axisMaximum = labels.size - 0.5f // Prevent last label from being cut
        chart.xAxis.labelCount = labels.size
        chart.data = barData
        chart.invalidate()
    }

    fun setupLineChart(chart: LineChart) {
        chart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setDrawBorders(false)
            legend.textColor = Color.parseColor("#FFFFFF")
            legend.textSize = 12f
            setTouchEnabled(true)
            isDragEnabled = true
            setScaleEnabled(false)
            setPinchZoom(false)

            // X Axis
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                textColor = Color.parseColor("#B0BEC5")
                textSize = 10f
                granularity = 1f
                axisMinimum = -0.5f // Prevent first label from being cut
            }

            // Left Axis
            axisLeft.apply {
                setDrawGridLines(true)
                gridColor = Color.parseColor("#37474F")
                textColor = Color.parseColor("#B0BEC5")
                textSize = 10f
            }

            // Right Axis
            axisRight.isEnabled = false

            animateX(800)
        }
    }

    fun updateLineChart(
        chart: LineChart,
        labels: List<String>,
        dataSets: List<Pair<String, List<Float>>>,
        colors: List<Int>
    ) {
        val lineDataSets = dataSets.mapIndexed { index, (label, values) ->
            val entries = values.mapIndexed { i, value ->
                Entry(i.toFloat(), value)
            }

            LineDataSet(entries, label).apply {
                color = colors.getOrElse(index) { Color.parseColor("#4CAF50") }
                lineWidth = 2.5f
                setCircleColor(color)
                circleRadius = 4f
                setDrawCircleHole(false)
                valueTextColor = Color.parseColor("#FFFFFF")
                valueTextSize = 9f
                setDrawValues(false)
                mode = LineDataSet.Mode.CUBIC_BEZIER
            }
        }

        val lineData = LineData(lineDataSets as List<ILineDataSet>)

        chart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        chart.xAxis.labelCount = labels.size
        chart.xAxis.axisMaximum = labels.size - 0.5f // Prevent last label from being cut
        chart.data = lineData
        chart.invalidate()
    }
}