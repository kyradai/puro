# Puro

Puro is a touch-first smart-home dashboard for browsers and installable PWAs.

## GitHub Pages deployment

The workflow in `.github/workflows/pages.yml` deploys the static site to GitHub Pages after pushes to `main`.

1. In GitHub, open **Settings → Pages**.
2. Set the build/deployment source to **GitHub Actions**.
3. Push to `main` or run **Deploy Puro to GitHub Pages** from the Actions tab.
4. The project site is normally available at `https://kyradai.github.io/puro/`.

## Local development

Serve this directory over HTTP (for example, `python -m http.server 8080`) and open `http://localhost:8080`. Browser geolocation and microphone APIs require a secure context and permission.

## Local device control

Puro connects directly to a Home Assistant instance on your local network. Configure its URL and a dedicated long-lived access token in **Settings → Local connection**, then choose **Connect and load entities**. Puro reads entity states and invokes Home Assistant services for supported entity domains.

This is a browser-to-local-network connection: CORS, mixed-content rules, network isolation, and Home Assistant configuration can prevent it from working from the public HTTPS site. No token is included in this repository or in exported settings. The token is stored in this browser's local storage and is accessible to JavaScript running on this site; use a dedicated token and revoke it when no longer needed. Do not expose Home Assistant directly to the Internet.

See [the local bridge guide](docs/local-bridge.html) for setup and troubleshooting. A real Home Assistant instance is required to validate device control.
