# <img src="app/store-assets/icon-512.svg" alt="FitFace Studio logo" width="23"> FitFace Studio

<p align="center">
  <a href="README.md">简体中文</a> · <strong>English</strong>
</p>

[![Build status](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml/badge.svg)](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml)
[![Download APK](https://img.shields.io/badge/Download-Chinese_APK-00897B)](https://github.com/loveeasy233/fitface-studio/releases/latest)

This is the Simplified Chinese fork of [satvikgosai/fitface-studio](https://github.com/satvikgosai/fitface-studio).

| Application ID | `dev.fitface.studio` |
| --- | --- |
| Version | `0.3.2` (code `32`) |
| Android | 9.0 (SDK 28) or newer |
| UI languages | Simplified Chinese and English |

An Android app for browsing, editing and installing Fit3 (SM-R390) watch faces.
Pick a face, change its background or widgets, check the preview, and send it to
your watch over Bluetooth. Edits change the face's binary container; nothing is
re-signed or installed on the watch as an app.

Independent, experimental and for personal use. Not affiliated with or endorsed
by any device vendor. Face packages and artwork are fetched from the vendor's
store, never bundled here.

## Language support

- Chinese system locales automatically use the Chinese interface. On Android 13 and newer,
  you can also select Simplified Chinese in the system's per-app language settings.
- The library, project controls, editor, photo and font tools, installation instructions,
  accessibility labels and application-generated errors have Chinese translations.
- The app name, model numbers, file formats, user-defined names and diagnostic protocol
  identifiers remain unchanged.
- Store-provided face names, text embedded in images and external release notes are content
  data and are not automatically rewritten.
- In-app updates check this fork's published releases.

## What it looks like

These screenshots come from an earlier English build of the upstream project and illustrate
its layout. Some labels and controls have changed; this fork displays Chinese on Chinese
system locales. The watch photo shows the upstream project's hardware install.

<table>
  <tr>
    <th>Browse the catalogue</th>
    <th>Edit the real layout</th>
    <th>Styles, as pictures</th>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/catalogue.png" alt="Catalogue of watch-face previews" width="260"></td>
    <td align="center"><img src="docs/screenshots/canvas.png" alt="Canvas with a selected widget and movement controls" width="260"></td>
    <td align="center"><img src="docs/screenshots/styles.png" alt="Styles page showing each variant as a watch-face preview" width="260"></td>
  </tr>
  <tr>
    <th>Install over Bluetooth</th>
    <th colspan="2">On a real SM-R390</th>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/install.png" alt="Install page with the face preview and connection checklist" width="260"></td>
    <td colspan="2" align="center"><img src="docs/screenshots/on-watch.jpg" alt="An edited face sent over Bluetooth and rendering on an SM-R390 watch" width="540"></td>
  </tr>
</table>

The watch-face artwork belongs to its publishers and appears here to demonstrate
the app. The watch photo shows a real Bluetooth install.

## What you can do

- Search and sort the catalogue, or reopen saved projects without downloading again.
  Export a project to a ZIP file and import it later, on this phone or another.
- Replace or add a background where the face has room for it, including
  copying the background from another face.
- Move, resize, duplicate and remove supported widgets, and set text, lines and arc
  gauges to any colour. Add widgets from other faces.
  Arrange widgets in front of or behind each other. Rotate text, lines, arc gauges and
  pictures in 15° steps or to an exact angle, with an original-angle reset; pictures are
  redrawn from their original artwork.
- Edit the selected style, opt into matching widgets across styles, or edit the
  always-on display separately.
- Delete unused styles with an exact space-saving review, including when an edit
  needs more room under the watch's 4 MiB limit.
- Add your own pictures, and text in any of your phone's fonts or a font file, as
  widgets. A face's fixed labels, such as "steps", can be redrawn in another font.
- Redraw a clock drawn as pictures of digits in another font. It still tells the time.
- Add a moving background, or a moving picture on top of the face, from a GIF or a short
  clip of a video: placed like a still one, with as many frames as fit. The face plays on
  Canvas as it will on the watch.
- Start a custom face with a clock on an empty panel. It uses the downloaded Info_4
  face as its base and installs as a face of its own, numbered 201 to 250, beside your
  other faces.
- Review the preview and checks on **Install**, then send to a paired watch.

Edits save automatically to your project. The **EDITED** chip on Canvas identifies
a changed face.

The preview uses sample readings, not live watch data. Fonts can differ from the
watch, and some content cannot be previewed.

## Get the app

You need a paired Fit3 with its companion app and stock plugin installed on your phone.
Internet is needed for catalogue, package and app-update downloads.

### Download the APK

Open [Releases](https://github.com/loveeasy233/fitface-studio/releases/latest) and download
`fitface-studio-0.3.2-debug.apk` under **Assets**. Install the APK directly; no extraction is
needed. `SHA256SUMS.txt` is available alongside it for checking file integrity.

Alternatively, download a workflow artifact through GitHub Actions:

1. Open this fork's [Check workflow](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml).
2. Select the latest successful run and scroll to **Artifacts**.
3. Download **fitface-studio-zh-debug** and extract `app-debug.apk`. Downloading workflow
   artifacts requires signing in to GitHub.
4. Open the APK on your phone, allow installation from that browser or file manager if
   Android asks, and confirm installation.

Workflow artifacts are retained for 30 days. APK assets on Releases are not subject to this
artifact retention period.

Updating an installed app requires the same signing key. This fork's builds are signed
differently from the upstream APK; without a fixed CI signing key, separate builds may also
be unable to update each other. **Export projects you need to keep first: uninstalling deletes
projects saved on this device.**

### Build locally

To build locally, install Android Studio and SDK 36, then use its bundled JBR
(adjust this macOS installation path for your system; use `gradlew.bat` on Windows):

```bash
./gradlew \
  -Dorg.gradle.java.home='/Applications/Android Studio.app/Contents/jbr/Contents/Home' \
  :app:assembleDebug
```

The APK is in `app/build/outputs/apk/debug/`. The first build fetches two uncommitted
accessory SDK JARs; [Development](docs/development.md) covers setup and tests.

## Installing to the watch

Open the editor's **Install** page, review the preview and checks, then follow its
four-step checklist:

1. Connect the watch through its companion app.
2. Grant FitFace Studio **Nearby devices** access when requested on Android 12 or newer.
3. Discover both watch peers while the stock plugin is still connected.
4. Release the plugin's Bluetooth channel, then send. On Android 12 or newer, turn
   off the plugin's **Nearby devices** permission. For older phones, follow the
   [plugin-freezing guide](docs/direct-install.md#android-11-and-earlier-freezing-the-plugin).

Discovery needs the plugin connected; transfer needs it released. **Request sent**
means the request was delivered: check the result on the watch, restore the plugin
and reconnect. If the connection changes after discovery, use **Reconnect the watch
and discover again** before retrying.

### Watch someone do it

VMG Channel's independent [video walkthrough](https://youtu.be/ecUBemqNc9U) shows
the catalogue-to-watch flow. Follow the current app checklist if the video differs.

[![Watch VMG Channel's walkthrough on YouTube](https://img.youtube.com/vi/ecUBemqNc9U/hqdefault.jpg)](https://youtu.be/ecUBemqNc9U)

## Scope and limits

The Photos face has nothing to edit. Open it in **Watch faces** to send it up to 7 of your
own photos and choose its clock style and colour.
Several editing operations have been watch-tested upstream, but not every widget type or
firmware is covered. This Chinese fork has passed unit tests, lint and an APK build;
its Chinese interface has not been verified on physical hardware.
The app enforces the watch's 4 MiB container limit; detailed editing limits and
hardware coverage are in the [format reference](docs/bin-format.md#editing-contracts).

## Documentation

See the [documentation index](docs/README.md) for architecture, format/editing,
UI, delivery and development references. Technical documentation is currently mostly in English. [Contributing](CONTRIBUTING.md) and
[AGENTS](AGENTS.md) cover working conventions;
[Changelog](CHANGELOG.md) records released user-facing changes.

Related independent work: [galaxy-fit3-parser](https://github.com/Ahmadjerj/galaxy-fit3-parser).
The [format reference](docs/bin-format.md#14-related-work) describes its scope;
this project's parser was independently derived.

## Legal

Project source is licensed under [MIT](LICENSE). Vendor SDKs and watch-face content
remain subject to their owners' terms; this project grants no rights in them.
[NOTICE.md](NOTICE.md) covers non-affiliation, third-party components and terms of use.
Use only faces you are authorised to modify on hardware you own. There is no warranty.
