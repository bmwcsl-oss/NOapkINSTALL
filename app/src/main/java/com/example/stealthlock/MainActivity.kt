package com.example.stealthlock

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("lock_prefs", Context.MODE_PRIVATE)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(64, 64, 64, 64)
        }

        val apkSwitch = Switch(this).apply {
            text = "Allow APK Installs  "
            textSize = 20f
            setPadding(0, 0, 0, 48)
            isChecked = prefs.getBoolean("allow_apk", false)
            setOnCheckedChangeListener { _, isChecked ->
                prefs.edit().putBoolean("allow_apk", isChecked).apply()
            }
        }

        val playStoreSwitch = Switch(this).apply {
            text = "Allow Play Store  "
            textSize = 20f
            setPadding(0, 0, 0, 64)
            isChecked = prefs.getBoolean("allow_play_store", true)
            setOnCheckedChangeListener { _, isChecked ->
                prefs.edit().putBoolean("allow_play_store", isChecked).apply()
            }
        }

        val serviceBtn = Button(this).apply {
            text = "Enable Service"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(apkSwitch)
        layout.addView(playStoreSwitch)
        layout.addView(serviceBtn)
        setContentView(layout)
    }
}
