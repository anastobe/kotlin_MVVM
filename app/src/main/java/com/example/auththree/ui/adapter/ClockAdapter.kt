package com.example.auththree.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.auththree.data.model.ClockItem
import com.example.auththree.databinding.ItemClockBinding

class ClockAdapter(private var clocks: List<ClockItem>) :
    RecyclerView.Adapter<ClockAdapter.ClockViewHolder>() {

    inner class ClockViewHolder(val binding: ItemClockBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClockViewHolder {
        val binding = ItemClockBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ClockViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ClockViewHolder, position: Int) {
        val item = clocks[position]
        holder.binding.examTitle.text = item.title
        holder.binding.examDate.text = item.date
    }

    override fun getItemCount(): Int = clocks.size

    fun updateClock(newList: List<ClockItem>) {
        clocks = newList
        notifyDataSetChanged()
    }
}
