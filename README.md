# 拾帧 · Shizhen

[English](README.en.md) · [下载 APK](https://github.com/JGGY521/Shizhen/releases/download/v1.0.0/Shizhen-1.0.0.apk) · [开源许可](THIRD_PARTY.md)

拾帧是一款 Android 抖音下载工具。复制分享链接或从抖音直接分享至拾帧，即可解析视频、图文和动图。解析和下载均在手机上运行。

<img src="docs/screenshots/home.png" alt="浅色模式解析首页" width="220"> <img src="docs/screenshots/downloads.png" alt="下载管理和完成记录" width="220"> <img src="docs/screenshots/settings.png" alt="深色模式设置与关于" width="220">

## 功能

- 下载视频，或选中图文中的图片逐张保存。
- 识别可用的动图视频并合并原帖音乐。
- 在下载管理中查看后台任务的进度与记录，从解析历史重新打开结果。
- 跟随 Android 的浅色和深色模式。

## 安装

1. 从 [v1.0.0 发布页](https://github.com/JGGY521/Shizhen/releases/tag/v1.0.0) 下载 `Shizhen-1.0.0.apk`。
2. 在 ARM64 Android 设备上打开 APK。如果系统提示，请为打开文件的浏览器或文件管理器允许「安装未知应用」。
3. 安装后打开拾帧，粘贴抖音分享链接并点「解析链接」。

最低安装版本为 Android 8.0。建议用 Android 10 及以上，视频存储沿用上游的 MediaStore 下载集合。图片可在相册中查看，视频也可在系统「下载」中找到。包名为 `io.github.shizhen.downloader`，可与 QingZai 同时安装。可用 SHA-256 校验文件核对下载完整性。Windows 运行 `Get-FileHash .\Shizhen-1.0.0.apk -Algorithm SHA256`。

## 从源码构建

安装 JDK 17 或 21 和 Android SDK Platform 35。克隆 `Shizhen` 后，用 Android Studio 打开项目，或在仓库根目录设置 `ANDROID_HOME` 后运行：

```sh
./gradlew :app:assembleDebug
```

Windows 使用 `.\gradlew.bat :app:assembleDebug`。APK 位于 `app/build/outputs/apk/debug/`。构建未签名 APK 使用 `:app:assembleRelease`。发行构建使用维护者自己的密钥签名。

## 致谢与许可

拾帧基于 [QingZai v1.2.0](https://github.com/Yukioooooo0/QingZai/releases/tag/v1.2.0)，沿用 Kotlin、Jetpack Compose 和原项目的解析与下载流程。原作者 Yuki 的版权声明及 MIT 全文见 [LICENSE](LICENSE)。

发布 APK 包含以 GPL 配置构建的 FFmpegKit。应用源码许可、APK 分发许可与对应源码入口见 [THIRD_PARTY.md](THIRD_PARTY.md)。

维护者可查看 [手动发布说明](docs/RELEASING.md)。
