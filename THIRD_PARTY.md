# 第三方许可与对应源码

## 应用源码与 APK

拾帧基于 QingZai v1.2.0，提交 `9fcf1201cdac9f710ae17fd8e10ce907c6eea2e8`。原始 MIT 许可证及 `Copyright (c) 2026 Yuki` 保存在 [LICENSE](LICENSE)，同一份许可也随 APK 分发。拾帧应用源码沿用 MIT。含 GPL 构建 FFmpegKit 的合并 APK 按 [GPL-3.0](COPYING.GPL-3.0) 的条件分发，并保留每个组件的许可证及版权声明。

GPLv3 第 1、5、6 条涵盖合并作品的许可、对应源码、构建脚本及其提供方式。以 GitHub Release 提供 APK 时，可以在同一 Release 提供对应源码附件，或在下载入口旁给出同等可获取的源码地址。源码无需与原 APK 产生完全相同的哈希，但必须对应实际分发的二进制。参见 [GPLv3 正文](https://www.gnu.org/licenses/gpl-3.0.en.html) 和 [GNU GPL FAQ](https://www.gnu.org/licenses/gpl-faq.html)。

The Shizhen application source remains available under MIT. The combined APK is distributed under the terms of GPLv3. Retain the original notices and provide equivalent access to the complete corresponding source under GPLv3 §6(d).

## 当前 APK 的 FFmpegKit

- Maven 坐标为 [`com.moizhassan.ffmpeg:ffmpeg-kit-16kb:6.1.1`](https://central.sonatype.com/artifact/com.moizhassan.ffmpeg/ffmpeg-kit-16kb/6.1.1)。该 AAR 的 SHA-256 为 `5b8da42b87d2e63292112f81c2611d4c208bade75c591426cae0d4c5c959d522`。AAR 中 10 个 ARM64 原生库均逐字节匹配签名 APK。
- Maven POM 标注 LGPL。实际 `libavutil.so` 标识 FFmpeg `n6.0`，配置含 `--enable-version3 --enable-gpl`。AAR 内的 `res/raw/license.txt` 为 GPLv3，外部原生库的许可也作为原始资源随包分发。
- [AAR 发布者固定提交及构建树](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/tree/0ea7de70ceb270dadb15e4468d94a7648babe1b3) · [原生库源码版本表](https://github.com/moizhassankh/ffmpeg-kit-android-16KB/blob/0ea7de70ceb270dadb15e4468d94a7648babe1b3/scripts/source.sh) · [FFmpeg n6.0](https://github.com/arthenica/FFmpeg/tree/n6.0) · [Smart Exception 0.2.1](https://github.com/tanersener/smart-exception/tree/e77d0004790d39e5e57888ae8e7292f85711d12f)（BSD-3-Clause）。
- 已测得编译器为 NDK r25c 的 `clang-r450784d1`。LLVM 基础提交为 [`282c83c3`](https://github.com/llvm/llvm-project/tree/282c83c32384cb2f37030c28650fef4150a8b67c)，Android 补丁位于 [`91fdeab4`](https://android.googlesource.com/toolchain/llvm_android/+/91fdeab43d29b1f228113859da8ee238bc8c2f16/patches/)。
- 其余主要运行时组件包括 AndroidX、Kotlin、Coroutines、Hilt、OkHttp、Okio 和 Coil。各组件的确切版本和源码包见本地源码核验附件中的 `runtime-artifacts.tsv` 和 `runtime-source-manifest.tsv`。

## 发布状态

本地 `dist/Shizhen-1.0.0-source-review.zip` 保存已取得的构建树、依赖源码、许可证、校验值及尚待确认的项目。该附件供核验。公开上传 APK 前，须确认签名包中的原生二进制能由对应源码和构建配置产生，同时补齐清单中仍未对应到源码的已打包组件。应用源码 ZIP 和 GitHub 自动生成的源码 ZIP 都只包含本仓库。

实际 FFmpeg 配置还启用了 OpenH264。Cisco 的专利许可覆盖其自行分发的模块，本 APK 中的嵌入式构建需要按发布地区单独核对。参见 [Cisco OpenH264 FAQ](https://www.openh264.org/faq.html) 和 [FFmpeg 法律说明](https://ffmpeg.org/legal.html)。

发布操作见 [手动发布说明](docs/RELEASING.md)。
