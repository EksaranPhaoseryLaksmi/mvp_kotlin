package com.example.mvptaskapp.views.home.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mvptaskapp.R

class DateAdapter(
    private val dates: List<String>,
    var selectedIndex: Int,
    private val onClick: (position: Int) -> Unit
) : RecyclerView.Adapter<DateAdapter.DateViewHolder>() {

    class DateViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DateViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_date, parent, false)
        return DateViewHolder(view)
    }

    override fun onBindViewHolder(holder: DateViewHolder, position: Int) {
        val date = dates[position]
        holder.tvDate.text = date

        if (position == selectedIndex) {
            holder.tvDate.setBackgroundColor(Color.BLUE)
            holder.tvDate.setTextColor(Color.WHITE)
        } else {
            holder.tvDate.setBackgroundColor(Color.TRANSPARENT)
            holder.tvDate.setTextColor(Color.BLACK)
        }

        holder.itemView.setOnClickListener {
            onClick(position)
        }
    }

    override fun getItemCount(): Int = dates.size
}
