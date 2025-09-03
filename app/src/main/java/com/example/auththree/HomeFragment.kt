package com.example.auththree

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.bottomsheet.BottomSheetDialog

class HomeFragment : Fragment(R.layout.fragment_home), OnMapReadyCallback {


    private lateinit var mapView: MapView
    private lateinit var googleMap: GoogleMap

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val btnAddFunds = view.findViewById<ImageView>(R.id.btnAddFunds)
        val btnNewAccount = view.findViewById<ImageView>(R.id.btnNewAccount)
        val tvAccountName = view.findViewById<TextView>(R.id.tvAccountName)
        val tvTotalBalance = view.findViewById<TextView>(R.id.tvTotalBalance)
        val tvOnHold = view.findViewById<TextView>(R.id.tvOnHold)
        val tvAvailable = view.findViewById<TextView>(R.id.tvAvailable)

        // Set values dynamically
        tvAccountName.text = "My Ac... (•••• 9999)"
        tvTotalBalance.text = "€90,000.00"
        tvOnHold.text = "€100.00"
        tvAvailable.text = "€9,900.00"

        // Handle button click → show bottom sheet
        btnNewAccount.setOnClickListener {
            showBottomSheet("New Account Clicked!")
        }

        btnAddFunds.setOnClickListener {
            showCustomModal("You clicked Add Funds")
        }

        mapView = view.findViewById(R.id.mapView)
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

    }

    private fun showBottomSheet(message: String) {
        val bottomSheetDialog = BottomSheetDialog(requireContext())
        val sheetView = layoutInflater.inflate(R.layout.bottom_sheet_layout, null)

        val tvMessage = sheetView.findViewById<TextView>(R.id.bottomSheetText)
        tvMessage.text = message

        bottomSheetDialog.setContentView(sheetView)
        bottomSheetDialog.show()
    }


    private fun showCustomModal(message: String) {
        val dialog = androidx.appcompat.app.AlertDialog.Builder(requireContext()).create()
        val view = layoutInflater.inflate(R.layout.custom_modal, null)

        val tvMessage = view.findViewById<TextView>(R.id.modalText)
        val btnClose = view.findViewById<Button>(R.id.btnCloseModal)

        tvMessage.text = message
        btnClose.setOnClickListener { dialog.dismiss() }

        dialog.setView(view)
        dialog.show()
    }


    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        val karachi = LatLng(24.8607, 67.0011)
        googleMap.addMarker(MarkerOptions().position(karachi).title("Marker in Karachi"))
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(karachi, 12f))
    }

    // Handle lifecycle of MapView
    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }


}
