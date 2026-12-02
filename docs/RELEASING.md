# 手动发布 Shizhen v1.0.0

先核对 [第三方许可与对应源码](../THIRD_PARTY.md) 中的发布状态，并记录 ARM64 真机上的动图取流和合并结果。许可证正文和版权声明随项目保留。发布签名密钥只存于本机，用同一个密钥签后续更新。

## 上传源码

1. 在 GitHub 的个人账号下新建名为 `Shizhen` 的空仓库。保留 README、许可证和 .gitignore 初始化选项为空。若要先准备 Release 草稿或等待真机复测，可先选择 Private。
2. 在 PowerShell 进入拾帧源码目录。将 `YOUR_GITHUB_USERNAME` 替换为自己的账号名，确认 `git remote -v` 中 `origin` 指向自己的仓库，再推送当前分支到 `main`。

   ```powershell
   Set-Location -LiteralPath 'D:\Shizhen-v1.0.0'
   git status --short --branch
   git remote add origin https://github.com/YOUR_GITHUB_USERNAME/Shizhen.git
   git remote -v
   git push --no-follow-tags -u origin HEAD:main
   ```

3. 确认 GitHub 的 `main` 显示「拾帧 · Shizhen」，中文和英文 README、三张截图及许可证可打开。原克隆含 QingZai 自己的 `v1.0.0` 标签。只推送上面的分支，避免使用 `git push --tags`、`--follow-tags` 或 `--mirror`。

## 创建 Release

1. 在你的仓库打开 **Releases → Draft a new release**。输入 `v1.0.0` 并选 **Create new tag**，目标选择已核对的 `main`。标题填写「拾帧 Shizhen v1.0.0」。
2. 在说明中注明基于 [QingZai v1.2.0](https://github.com/Yukioooooo0/QingZai/releases/tag/v1.2.0) 及原作者 Yuki，注明合并 APK 的 GPL-3.0 分发方式，并列出实际验证结果和适用的 ARM64 Android 版本。把对应源码入口放在 APK 下载说明旁。
3. GPL 对应源码核对完成后，将 `dist/Shizhen-1.0.0.apk`、`dist/Shizhen-1.0.0.apk.sha256` 和可下载的完整对应源码一并附到同一 Release。也可以用已验证的外部对应源码入口，须与 APK 下载同等易于访问、无需额外付费，并在提供 APK 的期间保持可用。GitHub 随标签生成的 Source code ZIP 仅包括 Git 仓库内容，FFmpegKit 和依赖源码需要另外提供。参见 [GPLv3 第 6(d) 条](https://www.gnu.org/licenses/gpl-3.0.en.html#section6)。
4. 先保存草稿。核对标签目标、APK 文件的 SHA-256、附件和源码入口。确认后选择 **Publish release**。公开仓库和 Release 后，再用未登录的浏览器检查 APK 和对应源码都能下载。

GitHub 官方指引见 [创建仓库](https://docs.github.com/en/repositories/creating-and-managing-repositories/creating-a-new-repository) 和 [管理 Releases](https://docs.github.com/en/repositories/releasing-projects-on-github/managing-releases-in-a-repository)。
