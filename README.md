# Puro

Puro is a cross-platform, touch-first smart-home dashboard designed for browsers and installable PWAs.

## Current status

This repository is the initial static-web prototype. It works without a Raspberry Pi; local integrations are optional and documented in `docs/local-bridge.md`.

## Run locally

Serve this directory over HTTP (for example, `python -m http.server 8080`) and open `http://localhost:8080`. Geolocation and microphone features require a secure context (HTTPS or localhost) and browser permission.

## GitHub Pages

In GitHub, open **Settings → Pages**, choose **Deploy from a branch**, select `main` and `/ (root)`, then save. The site will be published at `https://kyradai.github.io/puro/` after deployment.

## Safety

Do not put SmartThings, Home Assistant, or other private tokens in this public repository or frontend code. Use a trusted local bridge or a secure backend for authenticated integrations.
