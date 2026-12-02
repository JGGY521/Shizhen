# 第三方许可 · Third-party licensing

QingZai v1.2.0（`9fcf1201cdac9f710ae17fd8e10ce907c6eea2e8`）的原始 MIT 许可证和 Yuki 版权声明保留于 [LICENSE](LICENSE)，并随 APK 分发。拾帧的应用源码沿用 MIT 条款。包含 GPL FFmpegKit 的合并 APK 按 GPLv3 条款分发，各组件的原始许可证仍然适用。GPLv3 全文见 [COPYING.GPL-3.0](COPYING.GPL-3.0)。

The application source is available under MIT. Distribute the combined APK under GPLv3, with the original notices and licenses for each component and equivalent access to its complete corresponding source as described in GPLv3 §6(d).

| 运行时组件 | 许可证 / 来源 |
| --- | --- |
| Kotlin 2.1.10、kotlinx.coroutines 1.10.2 | Apache-2.0 · [Kotlin](https://github.com/JetBrains/kotlin/tree/v2.1.10) · [Coroutines](https://github.com/Kotlin/kotlinx.coroutines/tree/1.10.2) |
| AndroidX Compose、Material 3、Activity、Lifecycle、Navigation、Room、WorkManager、Core、Media3 | Apache-2.0 · [AndroidX](https://github.com/androidx/androidx) · [Media3](https://github.com/androidx/media/tree/1.6.0) |
| Dagger / Hilt 2.56.1 | Apache-2.0 · [Dagger](https://github.com/google/dagger/tree/dagger-2.56.1) |
| OkHttp 4.12.0 及引入的 Okio | Apache-2.0 · [OkHttp](https://github.com/square/okhttp/tree/parent-4.12.0) · [Okio](https://github.com/square/okio) |
| Coil 2.7.0 | Apache-2.0 · [Coil](https://github.com/coil-kt/coil/tree/2.7.0) |
| FFmpegKit Android 16KB 6.1.1 | GPL 构建，子组件许可随 AAR 打包为 Android Raw Resources。见下方源码与二进制核对。 |

## FFmpegKit 对应源码 · Corresponding source

- Maven 坐标 [`com.moizhassan.ffmpeg:ffmpeg-kit-16kb:6.1.1`](https://central.sonatype.com/artifact/com.moizhassan.ffmpeg/ffmpeg-kit-16kb/6.1.1)。AAR SHA-256 为 `5b8da42b87d2e63292112f81c2611d4c208bade75c591426cae0d4c5c959d522`，Git blob `a4f85371fc0025879b26dcee26535447d5e065d8`，与 [6.1.1 标签中的 AAR](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/blob/0ea7de70ceb270dadb15e4468d94a7648babe1b3/ffmpeg-kit-6.1.1.aar) 一致。
- Maven POM 标注 LGPL。实际 `arm64-v8a/libavutil.so` 构建参数包含 `--enable-version3 --enable-gpl`，库内版本为 `n6.0`，AAR 内 `res/raw/license.txt` 为 GPLv3。
- [FFmpegKit Java/JNI 源码与构建脚本（固定提交）](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/tree/0ea7de70ceb270dadb15e4468d94a7648babe1b3) · [原生组件和源码版本表](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/blob/0ea7de70ceb270dadb15e4468d94a7648babe1b3/scripts/source.sh) · [FFmpeg n6.0](https://github.com/arthenica/FFmpeg/tree/n6.0) · [16 KB 构建脚本](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/blob/0ea7de70ceb270dadb15e4468d94a7648babe1b3/.github/workflows/android-build-scripts-16kb.yml)。
- APK 发布页应同时提供该 APK 的拾帧源码，以及与该 AAR 对应的 Java/JNI、FFmpeg、所启用的原生组件和构建脚本源码，或提供同等可获取的对应源码入口。上列标签和脚本已定位，原生 AAR 尚未从源码重建比对。公开分发前需确认对应源码可获取。参见 [GPLv3 §6](https://www.gnu.org/licenses/gpl-3.0.html#section6)。
