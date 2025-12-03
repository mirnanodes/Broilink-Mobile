package com.broilink.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.broilink.R
import com.broilink.utils.ChartHelper
import com.broilink.utils.DummyDataGenerator
import com.github.mikephil.charting.charts.BarChart

class AnalysisFragment : Fragment() {

    private lateinit var chartAnalysis: BarChart
    private lateinit var spinnerAnalysisType: Spinner
    private lateinit var spinnerAnalysisData: Spinner
    private lateinit var spinnerAnalysisTime: Spinner
    private lateinit var btnExportExcel: Button

    private var selectedType = "Mortalitas"
    private var selectedData = "Suhu Aktual"
    private var selectedTime = "1 Hari Terakhir"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_analysis, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupSpinners()
        setupChart()
    }

    private fun initViews(view: View) {
        chartAnalysis = view.findViewById(R.id.chartAnalysis)
        spinnerAnalysisType = view.findViewById(R.id.spinnerAnalysisType)
        spinnerAnalysisData = view.findViewById(R.id.spinnerAnalysisData)
        spinnerAnalysisTime = view.findViewById(R.id.spinnerAnalysisTime)
        btnExportExcel = view.findViewById(R.id.btnExportExcel)

        btnExportExcel.setOnClickListener {
            Toast.makeText(
                requireContext(),
                "Export to Excel - Coming Soon",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun setupSpinners() {
        val reportTypes = resources.getStringArray(R.array.report_types)
        val dataOptions = resources.getStringArray(R.array.data_options)
        val timeRangeOptions = resources.getStringArray(R.array.time_range_options)

        // Type Spinner
        val typeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            reportTypes
        )
        typeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAnalysisType.adapter = typeAdapter

        // Data Spinner
        val dataAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            dataOptions
        )
        dataAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAnalysisData.adapter = dataAdapter

        // Time Spinner
        val timeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            timeRangeOptions
        )
        timeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAnalysisTime.adapter = timeAdapter

        // Listeners
        spinnerAnalysisType.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedType = reportTypes[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerAnalysisData.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedData = dataOptions[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerAnalysisTime.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedTime = timeRangeOptions[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupChart() {
        ChartHelper.setupBarChart(chartAnalysis)
        updateChart()
    }

    private fun updateChart() {
        val chartData = DummyDataGenerator.generateAnalysisData(
            selectedType,
            selectedData,
            selectedTime
        )

        ChartHelper.updateBarChart(
            chartAnalysis,
            chartData.labels,
            chartData.values,
            "$selectedType - $selectedData",
            getChartColor(selectedType)
        )
    }

    private fun getChartColor(type: String): Int {
        return when (type) {
            "Mortalitas" -> Color.parseColor("#EF5350")
            "Pakan" -> Color.parseColor("#FFA726")
            "Minum" -> Color.parseColor("#42A5F5")
            "Bobot" -> Color.parseColor("#66BB6A")
            else -> Color.parseColor("#4CAF50")
        }
    }
}