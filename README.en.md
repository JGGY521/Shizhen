# Shizhen · 拾帧

[简体中文](README.md) · [Releases](https://github.com/JGGY521/Shizhen/releases) · [Licensing](THIRD_PARTY.md)

Shizhen is a Douyin downloader for Android. Paste a Douyin share link or share a post directly to Shizhen. Parsing and downloads run on the device.

<img src="docs/screenshots/home.png" alt="Link entry in light mode" width="220"> <img src="docs/screenshots/downloads.png" alt="Download manager and completed items" width="220"> <img src="docs/screenshots/settings.png" alt="Settings and credits in dark mode" width="220">

## Features

- Download videos or save selected images from photo posts.
- Download supported motion clips with the original post's music.
- Follow background download progress and reopen results from your history.
- Use the device's light or dark theme.

## Install

The APK has not been published yet.

1. Once published, download `Shizhen-1.0.0.apk` from the [Releases page](https://github.com/JGGY521/Shizhen/releases).
2. Open the APK on an ARM64 Android device. If prompted, allow your browser or file manager to install unknown apps.
3. Open Shizhen, paste a Douyin share link, and tap the parse button.

The minimum Android version for installation is 8.0. Android 10 or later is recommended for the upstream MediaStore video-saving path. Photos are saved to the device's photo library and videos can also be found in Downloads. The package ID is `io.github.shizhen.downloader`, which allows it to be installed alongside QingZai. Compare the download with the SHA-256 file attached to the release. On macOS or Linux, run `shasum -a 256 Shizhen-1.0.0.apk`.

## Build

Install JDK 17 or 21 and Android SDK Platform 35. Clone `Shizhen` and open it in Android Studio, or set `ANDROID_HOME` and run the Gradle wrapper from the repository root.

```sh
./gradlew :app:assembleDebug
```

On Windows, run `.\gradlew.bat :app:assembleDebug`. The debug APK is written to `app/build/outputs/apk/debug/`. Use `:app:assembleRelease` for an unsigned release build, then sign it with your release key.

## Credits and licenses

Shizhen is based on [QingZai v1.2.0](https://github.com/Yukioooooo0/QingZai/releases/tag/v1.2.0) by Yuki. It uses the upstream Kotlin and Jetpack Compose stack, parser, and download pipeline. The original MIT license and copyright notice are preserved in [LICENSE](LICENSE).

The APK embeds a GPL build of FFmpegKit. See [THIRD_PARTY.md](THIRD_PARTY.md) for the combined APK's license and source references.

Maintainers can use the [manual release guide](docs/RELEASING.md) (Chinese).
