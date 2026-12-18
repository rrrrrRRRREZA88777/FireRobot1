package com.firerobot.android

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * اسکلت سرویس دسترس‌پذیری.
 * در نسخه 0.1 هیچ gesture یا کلیک خودکاری ارسال نمی‌کند.
 * فعال‌سازی سرویس فقط با انتخاب صریح کاربر در تنظیمات اندروید انجام می‌شود.
 */
class RobotAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) = Unit
    override fun onInterrupt() = Unit
}
