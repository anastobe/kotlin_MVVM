package com.example.auththree

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.auththree.databinding.FragmentClockBinding
import com.example.auththree.ui.adapter.ClockAdapter
import com.example.auththree.ui.viewmodel.ClockViewModel

class ClockFragment : Fragment() {

    private lateinit var binding: FragmentClockBinding
    private lateinit var viewModel: ClockViewModel
    private lateinit var adapter: ClockAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentClockBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ClockAdapter(listOf())
        binding.examRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.examRecyclerView.adapter = adapter

        // ✅ Updated ViewModel provider
        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory.getInstance(requireActivity().application)
        )[ClockViewModel::class.java]

        // ✅ Observe LiveData
        viewModel.clocks.observe(viewLifecycleOwner) { list ->
            adapter.updateClock(list)
        }

        // ✅ Load from DB first (fast UI)
        viewModel.loadFromDb()

        // ✅ Then refresh from API and store in DB
        viewModel.fetchClocksFromApi()
    }
}
