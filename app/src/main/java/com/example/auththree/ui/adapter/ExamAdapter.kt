package com.example.auththree.ui.adapter
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.auththree.data.model.ExamItem
import com.example.auththree.databinding.ItemExamBinding

class ExamAdapter(private var exams: List<ExamItem>) :
    RecyclerView.Adapter<ExamAdapter.ExamViewHolder>() {

    inner class ExamViewHolder(val binding: ItemExamBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        val binding = ItemExamBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExamViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        val item = exams[position]
        holder.binding.examTitle.text = item.title
        holder.binding.examDate.text = item.date
    }

    override fun getItemCount(): Int = exams.size

    fun updateExams(newList: List<ExamItem>) {
        exams = newList
        notifyDataSetChanged()
    }
}
