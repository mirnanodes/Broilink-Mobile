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
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.broilink.R
import com.broilink.adapters.ActivityFeedAdapter
import com.broilink.models.ActivityFeedItem
import com.broilink.models.ActivityType
import com.broilink.models.Status
import com.broilink.utils.ChartHelper
import com.broilink.utils.DummyDataGenerator
import com.broilink.utils.toTemperatureString
import com.github.mikephil.charting.charts.BarChart
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputEditText

class DashboardFragment : Fragment() {

    private lateinit var chartRecentReports: BarChart
    private lateinit var spinnerReportType: Spinner
    private lateinit var recyclerActivities: RecyclerView
    private lateinit var tvTemperature: TextView
    private lateinit var tvStatus: TextView
    private lateinit var btnAddRequest: Button

    private lateinit var activityAdapter: ActivityFeedAdapter

    private var currentReportType = "Mortalitas"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupSpinners()
        setupChart()
        setupRecyclerView()
        loadCageCondition()
    }

    private fun initViews(view: View) {
        chartRecentReports = view.findViewById(R.id.chartRecentReports)
        spinnerReportType = view.findViewById(R.id.spinnerReportType)
        recyclerActivities = view.findViewById(R.id.recyclerActivities)
        tvTemperature = view.findViewById(R.id.tvTemperature)
        tvStatus = view.findViewById(R.id.tvStatus)
        btnAddRequest = view.findViewById(R.id.btnAddRequest)

        btnAddRequest.setOnClickListener {
            showRequestDialog()
        }
    }

    private fun showRequestDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_request, null)

        val etRequestType = dialogView.findViewById<TextInputEditText>(R.id.etRequestType)
        val etDescription = dialogView.findViewById<TextInputEditText>(R.id.etDescription)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Pengajuan Permintaan")
            .setView(dialogView)
            .setPositiveButton("Kirim") { dialog, _ ->
                val requestType = etRequestType.text.toString()
                val description = etDescription.text.toString()

                if (requestType.isNotEmpty() && description.isNotEmpty()) {
                    Toast.makeText(
                        requireContext(),
                        "Permintaan terkirim: $requestType",
                        Toast.LENGTH_SHORT
                    ).show()

                    view?.let {
                        Snackbar.make(it, "Pengajuan berhasil dikirim!", Snackbar.LENGTH_LONG).show()
                    }
                } else {
                    Toast.makeText(
                        requireContext(),
                        "Harap isi semua field",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun setupSpinners() {
        val reportTypes = resources.getStringArray(R.array.report_types)
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            reportTypes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerReportType.adapter = adapter

        spinnerReportType.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                currentReportType = reportTypes[position]
                updateChart(currentReportType)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupChart() {
        ChartHelper.setupBarChart(chartRecentReports)
        updateChart("Mortalitas")
    }

    private fun updateChart(reportType: String) {
        val chartData = DummyDataGenerator.generateReportData(reportType)
        ChartHelper.updateBarChart(
            chartRecentReports,
            chartData.labels,
            chartData.values,
            reportType,
            getChartColor(reportType)
        )
    }

    private fun getChartColor(reportType: String): Int {
        return when (reportType) {
            "Mortalitas" -> Color.parseColor("#EF5350")
            "Pakan" -> Color.parseColor("#FFA726")
            "Minum" -> Color.parseColor("#42A5F5")
            "Bobot" -> Color.parseColor("#66BB6A")
            else -> Color.parseColor("#4CAF50")
        }
    }

    private fun setupRecyclerView() {
        val activities = listOf(
            ActivityFeedItem(title = "Pemberian Pakan", time = "08:00", type = ActivityType.FEEDING),
            ActivityFeedItem(title = "Monitoring", time = "10:00", type = ActivityType.MONITORING),
            ActivityFeedItem(title = "Pemberian Minum", time = "15:00", type = ActivityType.DRINKING)
        )

        activityAdapter = ActivityFeedAdapter(activities) { item ->
            Toast.makeText(
                requireContext(),
                "Info: ${item.title} - ${item.time}",
                Toast.LENGTH_SHORT
            ).show()
        }

        recyclerActivities.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = activityAdapter
        }
    }

    private fun loadCageCondition() {
        val condition = DummyDataGenerator.generateCageCondition()

        // Format dengan 1 desimal pakai extension function
        tvTemperature.text = "${condition.temperature.toTemperatureString()}°C"

        when (condition.status) {
            Status.NORMAL -> {
                tvStatus.text = "✓ Normal"
                tvStatus.setBackgroundColor(Color.parseColor("#4CAF50"))
            }
            Status.WARNING -> {
                tvStatus.text = "⚠️ Waspada"
                tvStatus.setBackgroundColor(Color.parseColor("#FFC107"))
            }
            Status.DANGER -> {
                tvStatus.text = "⚠️ Bahaya"
                tvStatus.setBackgroundColor(Color.parseColor("#EF5350"))
            }
        }
    }
}