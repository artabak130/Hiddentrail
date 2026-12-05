# HiddenTrail VPN

Android VPN client project.

## Supported proxy link formats

- VLESS (Reality and TLS)
- VMess
- Shadowsocks
- Trojan
- Hysteria2
- TUIC

## Build

GitHub Actions builds a debug APK on pushes to `main`, pull requests, or manual dispatch.

Open **Actions → Android APK** and download the `HiddenTrail-debug-apk` artifact after a successful run.

## Development status

The initial Android project structure, dark home screen, proxy URI parser foundation, VPN service entry point, and CI build workflow are in place.

**Not implemented yet:** sing-box runtime lifecycle, conversion of imported links into sing-box configurations, server source fetching, source freshness enforcement, latency and tunnel testing, automatic server selection, and actual VPN connection. The first APK is a development shell, not yet a working VPN client.
