package com.david.adoptmeai

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {
    private lateinit var status: TextView
    private val requestCapture = 4101
    private val requestNotifications = 4102

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(0xFF101827.toInt())
        }

        val title = TextView(this).apply {
            text = "🐾 AdoptMe AI"
            textSize = 28f
            setTextColor(0xFF69E0D1.toInt())
            gravity = Gravity.CENTER
        }
        status = TextView(this).apply {
            text = "Noch keine Bildschirmfreigabe."
            textSize = 16f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        }

        val start = Button(this).apply {
            text = "Bildschirmfreigabe starten"
            setOnClickListener { askForCapture() }
        }
        val stop = Button(this).apply {
            text = "Freigabe stoppen"
            setOnClickListener {
                stopService(Intent(this@MainActivity, ScreenCaptureService::class.java))
                status.text = "Bildschirmfreigabe gestoppt."
            }
        }
        val accessibility = Button(this).apply {
            text = "Android-Bedienungshilfe öffnen"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        val note = TextView(this).apply {
            text = "Dies ist zunächst nur die sichere Bildschirm-Verbindung. Sie erkennt noch keine Adopt-Me-Aufgaben und tippt noch nicht im Spiel."
            textSize = 13f
            setTextColor(0xFFB7C7D9.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        layout.addView(stop)
        layout.addView(accessibility)
        layout.addView(note)
        setContentView(layout)

        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), requestNotifications)
        }
    }

    private fun askForCapture() {
        val manager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        startActivityForResult(manager.createScreenCaptureIntent(), requestCapture)
    }

    @Deprecated("Deprecated by Android API; retained for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == requestCapture) {
            if (resultCode == RESULT_OK && data != null) {
                val service = Intent(this, ScreenCaptureService::class.java).apply {
                    action = ScreenCaptureService.ACTION_START
                    putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, resultCode)
                    putExtra(ScreenCaptureService.EXTRA_RESULT_DATA, data)
                }
                if (Build.VERSION.SDK_INT >= 26) startForegroundService(service) else startService(service)
                status.text = "Bildschirmfreigabe aktiv. Android zeigt eine dauerhafte Anzeige."
            } else {
                status.text = "Bildschirmfreigabe wurde abgelehnt."
            }
        }
    }
}
