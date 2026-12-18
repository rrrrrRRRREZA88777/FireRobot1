# FireRobot Android

نسخه پایه 0.1 برای Samsung Galaxy M12، Android 13 و ARM64.

## امکانات فعلی
- اپلیکیشن پایه Kotlin
- درخواست مجوز نمایش روی برنامه‌ها
- دکمه شناور قابل جابه‌جایی/نمایش (مکان اولیه ثابت در این نسخه)
- اسکلت AccessibilityService با قابلیت gesture
- توقف دکمه با لمس طولانی

## مواردی که هنوز پیاده‌سازی نشده‌اند
- دریافت تصویر با MediaProjection
- تشخیص آتش و گربه با OpenCV
- تشخیص زاویه شلنگ
- ارسال لمس و شلیک خودکار
- گزارش عملکرد و ذخیره CSV

## ساخت در Android Studio
1. Android Studio را نصب و اجرا کنید.
2. از File > Open پوشه `FireRobot-Android` را انتخاب کنید.
3. در صورت درخواست، Android SDK 35 و JDK 17 را نصب کنید.
4. پس از Gradle Sync، از Build > Build APK(s) خروجی بگیرید.

این پروژه در محیط فعلی با Android SDK/Gradle اجرا و روی گوشی آزمایش نشده است.
