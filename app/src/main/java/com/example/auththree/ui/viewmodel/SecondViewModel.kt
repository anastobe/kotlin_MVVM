package com.example.auththree.ui.viewmodel
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.content.ContextCompat.startForegroundService
import androidx.lifecycle.ViewModel
import com.example.auththree.data.service.MusicService

class SecondViewModel : ViewModel() {

    fun startMyService(context: Context) {
        val intent = Intent(context, MusicService::class.java)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }

    fun stopMyService(context: Context) {
        val stopIntent = Intent(context, MusicService::class.java)
        context.stopService(stopIntent)
    }

}
