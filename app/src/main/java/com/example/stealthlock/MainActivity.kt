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

        val toggleSwitch = Switch(this).apply {
            text = "Allow Installations  "
            textSize = 20f
            isChecked = prefs.getBoolean("allow_installs", false)
            setOnCheckedChangeListener { _, isChecked ->
                prefs.edit().putBoolean("allow_installs", isChecked).apply()
            }
        }

        val serviceBtn = Button(this).apply {
            text = "Enable Service"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(toggleSwitch)
        layout.addView(serviceBtn)
        setContentView(layout)
    }
}
