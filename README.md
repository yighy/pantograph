<h1 align="center">Pantograph</h1>
<p align=center><image src="assets/logo.png" height="140" /></p>
<p align="center">A cursor-based drawing app for Android.</p>
<p align="center">
</p>

<p align=center>
<image src="assets/1.gif" height="512"/>
</p>

## Overview

You draw by driving a **precision cursor** rather than by touching the artwork. Your finger
stays off the canvas and the reticle lays the stroke, so nothing hides the end of your line.

Named after the 1821 drafting instrument that reproduced a drawing elsewhere as you traced it.

## How it works

- **Drag anywhere** on the canvas to move the cursor — the stroke happens at the reticle, not under your finger.
- **Tap** the screen or **hold** the floating button to lower and raise the pen.
- **Tap with two fingers** to undo, with three to redo.
- While the pen is down the cursor moves slower than your finger, for precision — how much is up to you.
- Every tool you turn on shows as a **chip**, with a line on how to use it until you start: tap the chip to turn the tool off, drag it to adjust the tool's settings.

### Satellite gates

Four arcs ring the round floating button, held and dragged like a gear stick so you never look
away from the canvas.

- **Top — colour.** Hue, saturation, brightness, and the eyedropper.
- **Right — brush.** Size, opacity, flow, softness.
- **Bottom — mode and shortcuts.** Straight line, eraser, undo, and a flip back to your previous brush.
- **Left — quick tools.** Four tools of your choosing; long-press one in the tools menu to pin it.

## Features

**Brush**
- Size, opacity, flow, softness, smoothing, spacing and rotation.
- Round or square tip with an adjustable ratio, anti-aliasing on or off.
- Jitter on size, rotation, scatter, flow and colour.
- Smudge, velocity dynamics, custom tips and textures.
- Presets in folders, a Brush Studio with a live preview, and nine starter brushes.
- Your brush carries over between projects; each drawing keeps its own colour.

**Tools**
- Freehand, straight line, eraser, bucket fill, linear gradient.
- Lasso fill: trace a shape, freehand or with straight sides, to fill it or erase it.
- Path: place points and bend a curve through them.
- Selection: lasso, rectangle, magic wand, colour select — move, transform, duplicate, invert.
- Lazy mode, for smooth curves.
- Anchor: while you hold the button, every line starts from the same point, which the finger on the button moves.
- Chain: while you hold the button, straight lines follow on end to end, one corner each time you lift your finger.
- Fine: slow the cursor down even with the pen up.
- Loupe: a magnified view of the canvas under the brush.

**Canvas**
- Layers with opacity, blend modes, alpha lock, visibility, locking, reordering, duplicate and merge.
- Undo and redo — optionally returning the cursor to the undone stroke, and leaving it behind as a trace to redraw over.
- Image import, a floating reference image, colour history.
- Fullscreen, leaving only the floating button, its satellites and the chips.
- Export as PNG.
- Timelapse (experimental, turn on Experimental features in Settings): record a drawing as you make it, and export it as an MP4 of 15 s, 30 s or its own pace.

## Install

Download the APK from [Releases](https://github.com/yighy/pantograph/releases). 
What changed in each version is in the [changelog](CHANGELOG.md).

> **Before 1.0, an update can clear your projects.** When the storage format changes, the app
> starts from an empty database rather than migrating the old one. Releases that do this say so
> at the top of their notes, and the changelog marks them — export anything you want to keep first.

## Build

Requirements: Android Studio (or a JDK 17+), Android SDK 37, min SDK 31.

```bash
git clone https://github.com/yighy/pantograph.git
cd Pantograph
./gradlew assembleDebug
```

The debug APK lands in `app/build/outputs/apk/debug/`. Release builds are signed through a local
`keystore.properties` (see `keystore.properties.example`); without it `assembleRelease` produces
an unsigned APK.

Tests:

```bash
./gradlew testDebugUnitTest
```

## Tech Stack

Kotlin, Jetpack Compose, Material 3, Room, DataStore, Coil.

## License

This project is licensed under the [GNU General Public License v3.0](LICENSE).
