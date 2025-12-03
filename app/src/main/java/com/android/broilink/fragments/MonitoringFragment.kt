package com.broilink.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.broilink.R
import com.broilink.utils.ChartHelper
import com.broilink.utils.DummyDataGenerator
import com.github.mikephil.charting.charts.LineChart

class MonitoringFragment : Fragment() {

    private lateinit var tvCurrentTemp: TextView
    private lateinit var tvCurrentHumidity: TextView
    private lateinit var tvAmmonia: TextView
    private lateinit var tvCageStatus: TextView
    private lateinit var chartSensorData: LineChart
    private lateinit var spinnerData1: Spinner
    private lateinit var spinnerData2: Spinner
    private lateinit var spinnerTimeRange: Spinner

    private var selectedData1 = "Suhu Aktual"
    private var selectedData2 = "Kelembapan Aktual"
    private var selectedTimeRange = "1 Hari Terakhir"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_monitoring, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupSpinners()
        setupChart()
        loadCurrentData()
    }

    private fun initViews(view: View) {
        tvCurrentTemp = view.findViewById(R.id.tvCurrentTemp)
        tvCurrentHumidity = view.findViewById(R.id.tvCurrentHumidity)
        tvAmmonia = view.findViewById(R.id.tvAmmonia)
        tvCageStatus = view.findViewById(R.id.tvCageStatus)
        chartSensorData = view.findViewById(R.id.chartSensorData)
        spinnerData1 = view.findViewById(R.id.spinnerData1)
        spinnerData2 = view.findViewById(R.id.spinnerData2)
        spinnerTimeRange = view.findViewById(R.id.spinnerTimeRange)
    }

    private fun setupSpinners() {
        val dataOptions = resources.getStringArray(R.array.data_options)
        val timeRangeOptions = resources.getStringArray(R.array.time_range_options)

        // Setup Data 1 Spinner
        val data1Adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            dataOptions
        )
        data1Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerData1.adapter = data1Adapter

        // Setup Data 2 Spinner
        val data2Adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            dataOptions
        )
        data2Adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerData2.adapter = data2Adapter
        spinnerData2.setSelection(1) // Default to Kelembapan

        // Setup Time Range Spinner
        val timeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            timeRangeOptions
        )
        timeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTimeRange.adapter = timeAdapter

        // Listeners
        spinnerData1.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedData1 = dataOptions[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerData2.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedData2 = dataOptions[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerTimeRange.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                selectedTimeRange = timeRangeOptions[position]
                updateChart()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupChart() {
        ChartHelper.setupLineChart(chartSensorData)
        updateChart()
    }

    private fun updateChart() {
        val data1 = DummyDataGenerator.generateSensorData(selectedData1, selectedTimeRange)
        val data2 = DummyDataGenerator.generateSensorData(selectedData2, selectedTimeRange)

        ChartHelper.updateLineChart(
            chartSensorData,
            data1.labels,
            listOf(
                Pair(selectedData1, data1.values),
                Pair(selectedData2, data2.values)
            ),
            listOf(
                Color.parseColor("#42A5F5"),
                Color.parseColor("#66BB6A")
            )
        )
    }

    private fun loadCurrentData() {
        val condition = DummyDataGenerator.generateCageCondition()

        tvCurrentTemp.text = "${condition.temperature}°C"
        tvCurrentHumidity.text = "${condition.humidity}%"
        tvAmmonia.text = "${condition.ammonia} ppm"

        when (condition.status) {
            com.broilink.models.Status.NORMAL -> {
                tvCageStatus.text = "Normal"
                tvCageStatus.setTextColor(Color.parseColor("#4CAF50"))
            }
            com.broilink.models.Status.WARNING -> {
                tvCageStatus.text = "Waspada"
                tvCageStatus.setTextColor(Color.parseColor("#FFC107"))
            }
            com.broilink.models.Status.DANGER -> {
                tvCageStatus.text = "Bahaya"
                tvCageStatus.setTextColor(Color.parseColor("#EF5350"))
            }
        }
    }
}