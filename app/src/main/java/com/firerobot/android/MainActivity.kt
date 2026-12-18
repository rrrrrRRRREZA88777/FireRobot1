package com.firerobot.android

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        status = TextView(this).apply {
            textSize = 17f
            text = "FireRobot Android 0.1.0\n\nگوشی هدف: Galaxy M12\nحالت: آماده‌سازی اولیه"
            gravity = Gravity.CENTER
        }
        layout.addView(status)

        layout.addView(makeButton("۱. مجوز نمایش روی برنامه‌ها") {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")))
            } else updateStatus()
        })

        layout.addView(makeButton("۲. تنظیم سرویس دسترس‌پذیری") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        })

        layout.addView(makeButton("۳. نمایش دکمه شناور") {
            if (Settings.canDrawOverlays(this)) {
                startService(Intent(this, FloatingButtonService::class.java))
                status.text = "دکمه شناور اجرا شد.\nاین نسخه هنوز لمس خودکار انجام نمی‌دهد."
            } else {
                status.text = "ابتدا مجوز نمایش روی برنامه‌ها را فعال کن."
            }
        })

        layout.addView(makeButton("توقف دکمه شناور") {
            stopService(Intent(this, FloatingButtonService::class.java))
            status.text = "دکمه شناور متوقف شد."
        })

        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        if (::status.isInitialized) updateStatus()
    }

    private fun updateStatus() {
        val overlay = if (Settings.canDrawOverlays(this)) "فعال" else "نیازمند مجوز"
        status.text = "FireRobot Android 0.1.0\nGalaxy M12 • Android 13 • ARM64\nمجوز شناور: $overlay\nلمس خودکار: در این نسخه غیرفعال"
    }

    private fun makeButton(label: String, action: () -> Unit) =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }
}
