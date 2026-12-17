<div align="center">

# RabbitVPN: a free VPN for Android

**Free Cloudflare WARP in 12 countries, Firefox VPN in 33, and a V2Ray / Xray / sing-box client for your own servers — with the light dance: the ring around the button, the speeds and the live wave change colour every second.**

</div>

## At a glance

| You want to… | Use | Cost |
|---|---|---|
| Just get online, no setup | **Free WARP** (Cloudflare) | Free, no account |
| Leave from another country | **Free WARP + Psiphon**: 12 countries | Free, no account |
| Another free way in | **Firefox VPN**: Mozilla's proxies in 33 countries | Free Mozilla account |
| Use servers you already have | VLESS, VMess, Trojan, Shadowsocks, Hysteria2, TUIC | Your server |
| Send only some apps through the VPN | **Per-App** mode | Free |

## The light dance

- **Connect button:** a **canary-yellow** ring until you connect; once connected it changes colour every second with a faint halo turning around it.
- **Download / upload:** the frame around both speeds recolours every second.
- **Protocol / server:** the server box's frame is in the dance too.
- **Live wave:** a sea-like wave under the connection card, moving and recolouring every second.
- **Settings → Light dance:** switch the whole dance off, and choose its shape (a ring, or a flower of overlapping arcs) with a live preview.

## Build

GitHub Actions builds everything; see [`build.yml`](.github/workflows/build.yml).

By hand, with JDK 17: put `libbox.aar` in `app/libs/` and the rule sets in `app/src/main/assets/rules/`, then:

```bash
bash .github/get-xray.sh
bash .github/get-aether.sh
bash .github/get-fox.sh
gradle :app:assembleDebug
```

## Third-party software

The APK includes these programs, unmodified; their licences are in it.

- [sing-box](https://github.com/SagerNet/sing-box) (GPL-3.0-or-later) runs the VPN.
- [Xray-core](https://github.com/XTLS/Xray-core) (MPL-2.0).
- [Aether](https://github.com/CluvexStudio/Aether) (AGPL-3.0) with [Psiphon](https://github.com/Psiphon-Labs/psiphon-tunnel-core) (GPL-3.0) runs Free WARP.
- [Arman VPN](https://github.com/armanlife/arman-vpn-client)'s core (GPL-3.0) runs Firefox VPN.
- QR: ZXing (Apache-2.0). Fonts: Geist and Vazirmatn (SIL OFL 1.1). Icons: Lucide (ISC) and Phosphor (MIT).

## Licence

GPL-3.0-or-later. Built on [m4hdisa/Bridge-Android](https://github.com/m4hdisa/Bridge-Android), rebranded; the original copyright stays.
