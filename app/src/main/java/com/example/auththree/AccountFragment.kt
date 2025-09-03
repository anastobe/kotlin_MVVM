package com.example.auththree

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class AccountsFragment : Fragment(R.layout.fragment_account) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Example click listeners
//        view.findViewById<LinearLayout>(R.id.itemProfile).setOnClickListener {
//            Toast.makeText(requireContext(), "Profile Clicked", Toast.LENGTH_SHORT).show()
//        }
//
//        view.findViewById<LinearLayout>(R.id.itemChangePassword).setOnClickListener {
//            Toast.makeText(requireContext(), "Change Password Clicked", Toast.LENGTH_SHORT).show()
//        }
//
//        view.findViewById<LinearLayout>(R.id.itemContact).setOnClickListener {
//            Toast.makeText(requireContext(), "Contact & Address Clicked", Toast.LENGTH_SHORT).show()
//        }
//
//        view.findViewById<LinearLayout>(R.id.itemSecurity).setOnClickListener {
//            Toast.makeText(requireContext(), "Security Clicked", Toast.LENGTH_SHORT).show()
//        }
    }
}
