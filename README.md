# <img src="app/store-assets/icon-512.svg" alt="FitFace Studio 图标" width="23"> FitFace Studio

<p align="center">
  <strong>简体中文</strong> · <a href="README.en.md">English</a>
</p>

[![构建状态](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml/badge.svg)](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml)
[![下载中文 APK](https://img.shields.io/badge/下载-中文_APK-00897B)](https://github.com/loveeasy233/fitface-studio/releases/latest)

在 Android 手机上浏览、编辑 Fit3（SM-R390）表盘，并通过蓝牙安装到手环。
选择一个表盘，调整背景和组件，检查预览后即可发送。修改直接作用于表盘的二进制容器，
不会重新签名表盘包，也不会把它作为应用安装到手环。

本仓库是 [satvikgosai/fitface-studio](https://github.com/satvikgosai/fitface-studio) 的简体中文分支。
项目独立、具有实验性质，仅供个人使用，与任何设备厂商均无关联，也未获得厂商背书。
表盘包和图像资源由应用从厂商商店获取，不随本仓库分发。

| 项目 | 信息 |
| --- | --- |
| 应用标识 | `dev.fitface.studio` |
| 版本 | `0.3.3`（版本号 `33`） |
| 系统要求 | Android 9.0（SDK 28）及以上 |
| 界面语言 | 简体中文、英语 |

## 中文支持

- 中文系统自动使用中文界面；Android 13 及以上还可在系统设置的“应用语言”中单独选择简体中文。
- 表盘库、项目管理、编辑器、照片和字体工具、蓝牙安装说明、辅助功能标签及应用生成的错误提示均提供中文。
- 应用名称、型号、文件格式、用户自定义名称和诊断协议标识保留原样。
- 商店返回的表盘名称、图片中的文字及外部发布说明属于内容数据，不会自动改写。
- 应用内更新检查本仓库发布的版本。

<a id="what-it-looks-like"></a>

## 界面预览

以下截图由原项目提供，来自较早的英文版本，用于展示操作布局；部分标签和控件已更新，
当前分支在中文系统上显示中文。实物照片展示的是原项目的蓝牙安装效果。

<table>
  <tr>
    <th>浏览表盘目录</th>
    <th>编辑实际布局</th>
    <th>预览不同样式</th>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/catalogue.png" alt="表盘目录与预览图片" width="260"></td>
    <td align="center"><img src="docs/screenshots/canvas.png" alt="画布中选中的组件及移动控件" width="260"></td>
    <td align="center"><img src="docs/screenshots/styles.png" alt="以表盘预览展示各个样式" width="260"></td>
  </tr>
  <tr>
    <th>通过蓝牙安装</th>
    <th colspan="2">SM-R390 实物效果</th>
  </tr>
  <tr>
    <td align="center"><img src="docs/screenshots/install.png" alt="安装页面中的表盘预览与连接检查清单" width="260"></td>
    <td colspan="2" align="center"><img src="docs/screenshots/on-watch.jpg" alt="通过蓝牙发送到 SM-R390 并显示的已编辑表盘" width="540"></td>
  </tr>
</table>

表盘图像的权利归其发布者所有，此处仅用于演示应用。

<a id="what-you-can-do"></a>

## 主要功能

- 搜索、排序表盘目录，或直接继续编辑已保存的项目，无需重新下载。
  项目可导出为 ZIP 文件，稍后在本机或其他手机导入。
- 在表盘空间允许时替换或添加背景，也可从其他表盘复制背景。
- 移动、缩放、复制和删除支持的组件，为文字、线条及圆弧仪表设置颜色，从其他表盘导入组件。
  可调整图层前后顺序，并以 15° 步进或精确角度旋转文字、线条、圆弧仪表及图片。
  旋转支持恢复原始角度，图片始终根据原始图像重绘。
- 只修改当前样式，也可选择同时修改其他样式中的匹配组件；息屏显示可单独编辑。
- 删除未使用的样式，并预览可释放的准确空间，为接近手环 4 MiB 上限的修改腾出空间。
- 将自己的图片或文字添加为组件，文字可使用手机字体或导入的字体文件。
  表盘中“步数”等固定标签也可用其他字体重绘。
- 用其他字体重绘由数字图片组成的时钟，仍可正常计时。
- 从 GIF 或短视频片段添加动态背景，或在表盘上方添加动态图片。
  像静态图片一样调整位置，在空间允许时保留更多帧，并在画布上预览播放效果。
- 从只有时钟的空白面板开始创建自定义表盘。以下载的 `Info_4` 为基础，
  使用 201 至 250 中的独立编号安装，与其他表盘并存。
- 在“安装”页面检查预览和验证结果，然后发送到已配对的手环。

修改会自动保存到项目。画布顶部的“已修改”标记表示表盘已有改动。

预览使用示例读数，并非手环的实时数据；字体可能与手环不同，部分内容无法预览。

<a id="get-the-app"></a>

## 下载与安装应用

手机需要已配对的 Fit3，以及手环配套应用和原厂插件。
下载表盘目录、表盘包和应用更新需要联网。

### 下载中文 APK

打开 [Releases](https://github.com/loveeasy233/fitface-studio/releases/latest)，在 **Assets** 中下载
`fitface-studio-0.3.3-debug.apk`，直接安装即可，无需解压。旁边的 `SHA256SUMS.txt` 可用于核对文件。

也可通过 GitHub Actions 下载构建产物：

1. 打开本仓库的 [Check 构建页面](https://github.com/loveeasy233/fitface-studio/actions/workflows/check.yml)。
2. 选择最近一次成功完成的运行记录，进入页面下方的 **Artifacts**。
3. 下载 **fitface-studio-zh-debug**，解压得到 `app-debug.apk`。下载构建产物需要登录 GitHub。
4. 在手机上打开 APK；如 Android 提示，请允许对应浏览器或文件管理器安装应用，再确认安装。

Actions 构建产物保留 30 天；Releases 中的 APK 附件不受这一保留期限制。

覆盖安装要求签名密钥一致。此分支的构建签名与原作者版本不同；CI 未配置固定签名密钥时，
不同构建之间也可能无法覆盖安装。**请先导出需要保留的项目，卸载会删除本机保存的项目。**

### 本地构建

安装 Android Studio 和 Android SDK 36，使用 Android Studio 自带的 JBR。
以下为 macOS 示例，其他系统请调整 JBR 路径；Windows 使用 `gradlew.bat`。

```bash
./gradlew \
  -Dorg.gradle.java.home='/Applications/Android Studio.app/Contents/jbr/Contents/Home' \
  :app:assembleDebug
```

APK 输出到 `app/build/outputs/apk/debug/`。首次构建会下载两个未提交到仓库的配件 SDK JAR，
并核对其哈希值；环境配置和测试说明见[开发文档](docs/development.md)。

<a id="installing-to-the-watch"></a>

## 安装到手环

打开编辑器的“安装”页面，检查预览和验证结果，按四步清单操作：

1. 在手环配套应用中连接手环。
2. Android 12 及以上系统如有提示，授予 FitFace Studio“附近的设备”权限。
3. 保持原厂插件连接，发现手环的两个服务。
4. 释放插件占用的蓝牙通道，再发送表盘。Android 12 及以上系统需关闭插件的“附近的设备”权限；
   较旧系统请参考[冻结插件说明（英文）](docs/direct-install.md#android-11-and-earlier-freezing-the-plugin)。

发现服务时需要插件保持连接，传输时则需要插件释放通道。“请求已发送”仅表示请求已送达，
请在手环上确认结果，然后恢复插件并重新连接。
如果发现服务后连接发生变化，请先使用“重新连接并查找手环”，再重试。

<a id="watch-someone-do-it"></a>

### 视频演示

VMG Channel 的独立[视频教程](https://youtu.be/ecUBemqNc9U)展示了从选择表盘到发送到手环的流程。
如果视频与当前界面不同，请以应用内的最新清单为准。

[![在 YouTube 观看 VMG Channel 的操作演示](https://img.youtube.com/vi/ecUBemqNc9U/hqdefault.jpg)](https://youtu.be/ecUBemqNc9U)

<a id="scope-and-limits"></a>

## 适用范围与限制

照片表盘没有可编辑的布局。可从“表盘”页面打开，向其发送最多 7 张自己的照片，并选择时钟样式和颜色。

原项目已在手环实物上验证多项编辑操作，但未覆盖所有组件类型和固件。
本中文分支已通过单元测试、Lint 和 APK 构建，尚未进行中文界面的真机验证。
应用会执行手环的 4 MiB 容器上限；详细编辑限制和硬件验证范围见
[格式参考（英文）](docs/bin-format.md#editing-contracts)。

<a id="documentation"></a>

## 文档与贡献

[文档索引](docs/README.md)包含架构、表盘格式与编辑、界面、传输及开发参考，技术文档目前主要为英文。
[贡献指南](CONTRIBUTING.md)和 [AGENTS](AGENTS.md)介绍协作约定，
[更新日志](CHANGELOG.md)记录已发布的用户可见变化。

相关独立项目：[galaxy-fit3-parser](https://github.com/Ahmadjerj/galaxy-fit3-parser)。
[格式参考](docs/bin-format.md#14-related-work)说明了相关工作的范围；本项目的解析器由原作者独立推导。

<a id="legal"></a>

## 许可与声明

项目源代码采用 [MIT 许可证](LICENSE)。厂商 SDK 和表盘内容仍受各自权利人的条款约束，
本项目不授予对这些内容的任何权利。
[NOTICE.md](NOTICE.md)包含无关联声明、第三方组件和使用条款。
请仅在自己拥有的硬件上修改有权修改的表盘。本项目不提供任何担保。
