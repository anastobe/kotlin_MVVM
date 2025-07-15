package com.example.auththree

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.auththree.databinding.FragmentExamBinding
import com.example.auththree.ui.adapter.ExamAdapter
import com.example.auththree.ui.viewmodel.ExamViewModel

class ExamFragment : Fragment() {

    private lateinit var binding: FragmentExamBinding
    private lateinit var viewModel: ExamViewModel
    private lateinit var adapter: ExamAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentExamBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ExamAdapter(listOf())
        binding.examRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.examRecyclerView.adapter = adapter

        viewModel = ViewModelProvider(this)[ExamViewModel::class.java]

        viewModel.exams.observe(viewLifecycleOwner) { list ->
            adapter.updateExams(list)
        }

        viewModel.fetchExams()
    }
}
