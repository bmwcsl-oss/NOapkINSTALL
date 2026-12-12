package com.example.stealthlock

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.view.accessibility.AccessibilityEvent

class InstallBlockerService : AccessibilityService() {

    private val apkInstallers = setOf(
        "com.android.packageinstaller",
        "com.google.android.packageinstaller",
        "com.samsung.android.packageinstaller",
        "com.miui.packageinstaller"
    )

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) {
            val pkgName = event.packageName?.toString() ?: return
            val prefs = getSharedPreferences("lock_prefs", Context.MODE_PRIVATE)

            if (pkgName in apkInstallers) {
                val allowApk = prefs.getBoolean("allow_apk", false)
                if (!allowApk) {
                    performGlobalAction(GLOBAL_ACTION_HOME)
                }
            } else if (pkgName == "com.android.vending") {
                val allowPlayStore = prefs.getBoolean("allow_play_store", true)
                if (!allowPlayStore) {
                    performGlobalAction(GLOBAL_ACTION_HOME)
                }
            }
        }
    }

    override fun onInterrupt() {}
}
