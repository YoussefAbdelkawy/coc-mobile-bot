# CoC Mobile Bot

An Android app that farms Clash of Clans on the phone itself, with no PC and no root.
It reads the screen and taps the way a person would. It never modifies the game, its files or its network traffic.

> **Use a spare account.** Botting breaks Supercell's Terms of Service and can get an account banned.

## How it works

Every PC bot (MyBot, auto-coc and others) runs the same loop: take a screenshot, recognise the screen, decide, tap.
This project keeps that loop and swaps the PC parts for Android ones:

| Part | PC bots | This app |
|---|---|---|
| See the screen | Emulator screenshot over ADB | AccessibilityService screenshot (Android 11+) or MediaProjection |
| Tap and swipe | ADB input | AccessibilityService gestures, or Shizuku |
| Recognise | Image templates and OCR | OpenCV templates and ML Kit text recognition |
| Control | Desktop window | Floating bubble over the game |

## Goals

- Works for **any Town Hall level and any army**. At first launch it asks a few setup questions, then checks the answers against what it reads on screen.
- Armies are **data, not code**. Each army is a profile listing its troops, deploy order and placement style.
- Phones running **Android 8.0 or newer**.

## Phases

| Phase | What | Status |
|---|---|---|
| 0 | Ground truth: project skeleton, CI, reference images from public sources | In progress |
| 1 | Eyes and hands: bubble, screen capture, taps | |
| 2 | Know where it is: screen classifier, state machine, collecting | |
| 3 | Train, search, read loot | |
| 4 | Attack: the full farm loop | |
| 5 | Long runs and reporting | |
| 6 | Spending: upgrades, walls, lab | |
| 7 | Extras | |

The full research and plan: see `docs/`.

## Build

CI builds a debug APK on every push (Actions tab, artifact `coc-bot-debug-apk`).
Locally: open in Android Studio, or run `./gradlew assembleDebug` with the Android SDK installed.

## Reference images

See [docs/screenshot-guide.md](docs/screenshot-guide.md) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md).
