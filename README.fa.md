<div dir="rtl" align="center">

# RabbitVPN: فیلترشکن رایگان برای اندروید

**WARP رایگان کلادفلر در ۱۲ کشور، Firefox VPN در ۳۳ کشور، و کانفیگ‌های V2Ray / Xray / sing-box خودتان — با «رقص نور»: دور تا دور دکمه، سرعت‌ها و نمودار، هر ثانیه رنگ عوض می‌شود.**

</div>

<div dir="rtl">

## امکانات

| می‌خواهید… | از این استفاده کنید | هزینه |
|---|---|---|
| فقط وصل شوید، بدون تنظیم | **WARP رایگان** (Cloudflare) | رایگان، بدون حساب |
| از کشور دیگری خارج شوید | **WARP + Psiphon**: ۱۲ کشور | رایگان، بدون حساب |
| راه دیگری وقتی WARP بسته است | **Firefox VPN**: ۳۳ کشور | حساب رایگان موزیلا |
| سرورهای خودتان | VLESS، VMess، Trojan، Shadowsocks، Hysteria2، TUIC | سرور خودتان |
| فقط بعضی برنامه‌ها از VPN بروند | حالت **Per-App** | رایگان |

## رقص نور

- **دکمه اتصال:** قبل از اتصال، حلقه‌ی **زرد قناری**؛ بعد از اتصال، هر ثانیه رنگ عوض می‌شود و دور تا دورش هاله می‌چرخد.
- **دانلود / آپلود:** قاب دور هر دو سرعت هر ثانیه رنگ عوض می‌کند.
- **پروتکل / سرور:** قاب دور باکس سرور هم در رقص نور است.
- **نمودار زنده:** موج دریا زیر کارت اتصال، هر ثانیه رنگ عوض می‌کند و حرکت می‌کند.
- **تنظیمات → رقص نور:** روشن/خاموش کردن کل رقص نور، و انتخاب شکل‌ها (حلقه یا گلبرگ‌های همپوشان) با پیش‌نمایش زنده.

## ساخت

GitHub Actions همه‌چیز را می‌سازد؛ فایل [`build.yml`](.github/workflows/build.yml) را ببینید.

برای ساخت دستی با JDK 17:

```bash
# libbox.aar را در app/libs/ بگذارید و فایل‌های rule را در app/src/main/assets/rules/
bash .github/get-xray.sh
bash .github/get-aether.sh
bash .github/get-fox.sh
gradle :app:assembleDebug
```

## نرم‌افزارهای ثالث

APK این برنامه‌ها را بدون تغییر در خود دارد و با هیچ‌کدام از آن‌ها وابسته نیست:

- [sing-box](https://github.com/SagerNet/sing-box) (GPL-3.0-or-later) — هسته VPN
- [Xray-core](https://github.com/XTLS/Xray-core) (MPL-2.0)
- [Aether](https://github.com/CluvexStudio/Aether) (AGPL-3.0) با [Psiphon](https://github.com/Psiphon-Labs/psiphon-tunnel-core) (GPL-3.0) — WARP رایگان
- هسته [Arman VPN](https://github.com/armanlife/arman-vpn-client) (GPL-3.0) — Firefox VPN
- QR: ZXing (Apache-2.0) · فونت‌ها: Geist و Vazirmatn (SIL OFL 1.1) · آیکون‌ها: Lucide (ISC) و Phosphor (MIT)

## مجوز

GPL-3.0-or-later. این پروژه بر پایه [m4hdisa/Bridge-Android](https://github.com/m4hdisa/Bridge-Android) ساخته شده و تغییر نام و ظاهر داده است؛ کپی‌رایت اصلی محفوظ است.
