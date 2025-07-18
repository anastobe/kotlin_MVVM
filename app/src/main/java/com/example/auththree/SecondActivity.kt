package com.example.auththree

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.example.auththree.databinding.ActivitySecondBinding
import com.example.auththree.ui.viewmodel.SecondViewModel

class SecondActivity : ComponentActivity() {

    private lateinit var binding: ActivitySecondBinding
    private val viewModel: SecondViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set up view binding
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Start Foreground Service via ViewModel (MVVM approach)
        viewModel.startMyService(this)
    }
}
