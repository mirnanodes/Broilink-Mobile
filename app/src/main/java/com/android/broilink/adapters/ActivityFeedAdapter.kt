package com.broilink.adapters

import com.broilink.R
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.broilink.models.ActivityFeedItem
import com.broilink.models.ActivityType

class ActivityFeedAdapter(
    private val items: List<ActivityFeedItem>,
    private val onInfoClick: (ActivityFeedItem) -> Unit
) : RecyclerView.Adapter<ActivityFeedAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iconIndicator: View = view.findViewById(R.id.iconIndicator)
        val tvActivityTitle: TextView = view.findViewById(R.id.tvActivityTitle)
        val tvActivityTime: TextView = view.findViewById(R.id.tvActivityTime)
        val btnInfo: Button = view.findViewById(R.id.btnInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_activity_feed, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.tvActivityTitle.text = item.title
        holder.tvActivityTime.text = item.time

        // Set icon color based on activity type
        val iconColor = when (item.type) {
            ActivityType.FEEDING -> Color.parseColor("#FFA726")
            ActivityType.DRINKING -> Color.parseColor("#42A5F5")
            ActivityType.MONITORING -> Color.parseColor("#66BB6A")
            ActivityType.ALERT -> Color.parseColor("#EF5350")
        }
        holder.iconIndicator.setBackgroundColor(iconColor)

        holder.btnInfo.setOnClickListener {
            onInfoClick(item)
        }
    }

    override fun getItemCount() = items.size
}