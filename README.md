# مدیریت مشتریان (Android CRM)

اپلیکیشن اندرویدی برای ثبت و مدیریت مشتریان، ساخته‌شده با Kotlin و Jetpack Compose.

## امکانات

- ثبت مشتری جدید با نام، شماره تماس، ایمیل، شرکت، آدرس، یادداشت و وضعیت (بالقوه / فعال / غیرفعال)
- فهرست مشتریان با جستجوی زنده بر اساس نام، شماره تماس یا شرکت
- صفحه جزئیات مشتری با دکمه‌های سریع تماس، پیامک و ایمیل
- ویرایش و حذف مشتری (با تأیید حذف)
- ذخیره‌سازی محلی و پایدار با Room، بدون نیاز به اینترنت

## تکنولوژی‌ها

- Kotlin، Jetpack Compose (Material 3)
- Room برای پایگاه داده محلی
- Navigation Compose
- ViewModel + StateFlow (MVVM)
- Kotlin Coroutines

## ساختار پروژه

```
app/src/main/java/com/mrmdcode/crm/
├── data/         # Entity، DAO، Database، Repository
├── viewmodel/    # ViewModel های صفحات مختلف
├── ui/
│   ├── theme/       # تم Material 3
│   ├── navigation/  # گراف ناوبری Compose
│   ├── components/  # کامپوننت‌های قابل استفاده مجدد
│   └── screens/     # صفحات فهرست، جزئیات، افزودن/ویرایش
├── CrmApplication.kt
└── MainActivity.kt
```

## اجرا

پروژه را در Android Studio باز کنید (حداقل Android Studio Koala) و روی دستگاه یا شبیه‌ساز با Android 7.0 (API 24) یا بالاتر اجرا کنید.

```
./gradlew assembleDebug
```
