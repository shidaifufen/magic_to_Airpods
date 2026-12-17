# MagicToAirPods

荣耀 MagicOS 的 AirPods 适配与控制模块。原项目名为 MagicToAirPods5。v1.3 保留原应用包名 `com.shidaifufen.magic2airpods5` 和发布证书，现有 v1.2 可覆盖安装。

## 选择功能

| 功能 | 用法 | LSPosed 作用域与依赖 | 风险与限制 |
| --- | --- | --- | --- |
| 原生耳机桌面组件 | 从桌面添加「原生耳机控制」。可调节组件尺寸，显示设备支持的左右耳及充电盒电量、充电状态和噪声模式。控件包括降噪、关闭、通透和自适应 | 荣耀音频配件服务 `com.hihonor.audioaccessorymanager`。原生组件需要 Android 15 或更高版本及兼容的 MagicOS 服务 | 支持模式由耳机与佩戴状态决定。首次可打开系统蓝牙耳机详情以初始化；未连时按模式按钮可请求回连最近设备。回连可能唤起荣耀原生配件服务并申请 Root |
| 耳机通知 | 在「原生耳机控制」开启通知。点击模式标签按勾选项循环，使用系统展开按钮查看完整面板 | 音频配件服务、通知权限。额外选择 `com.android.systemui`，可在兼容的 MagicOS 上点击折叠通知主体展开 | 依赖系统通知行实现。系统更新后可先用系统展开按钮，异常时关闭 SystemUI 作用域 |
| 耳机设备图 | 使用荣耀设备中心的耳机图；未取得设备图时显示默认图 | 可选荣耀互联设备中心 `com.hihonor.controlcenter` | 依赖系统设备图的可用性，系统未识别的耳机可能没有对应图片 |
| AirPods 5 原生识别适配 | 在荣耀设备互联中心使用原项目支持的耳机卡片 | 荣耀智慧空间 `com.hihonor.magichome` | 延续 v1.2 的判定适配。读取到官方支持标记后跳过，系统版本变化可能影响型号判断，异常时可撤掉智慧空间作用域 |
| LibrePods 三档组件 | 添加「LibrePods 降噪控制」，切换降噪、通透、关闭 | LibrePods `me.kavishdevar.librepods`。已配对的耳机需由 LibrePods 管理 | 高亮记录最近点击，实际模式取决于 LibrePods 和耳机。程序未运行、型号不支持或耳机未连接时切换可能无效 |

## 安装与升级

1. 从 [GitHub Releases](https://github.com/shidaifufen/magic_to_Airpods/releases) 下载 APK。
2. 在支持 libxposed API 102 的 LSPosed 中启用 **MagicToAirPods**，按实际功能勾选上表的作用域。手机需具备 Root 和可用的 LSPosed 环境。
3. 重载受影响的应用进程。原生小组件首次使用时先连耳机并打开系统耳机详情，然后添加小组件。
4. 从 OHealthBridge 总版迁移时，重新添加本项目的小组件并重选通知循环项。避免同时使用两个原生组件发命令，原总版其他模块可继续使用。

原生控制复用荣耀当前的已配对耳机管理器，电量和模式来自原生回报。没有配置网络权限。耳机名称、蓝牙标识、设置及图片可能保存在应用私有目录。回连、模式切换等操作由用户点击发起。遇到通话、蓝牙或系统界面异常，可停用相应作用域并重载该进程。

## 适配与验证

源码和 APK 构建已检查。v1.3 的新包完成签名连续性核验，仍需在实物上验证独立模块的首次加载、电量更新、四档切换、通知展开与点击回连。原生路径主要来自荣耀 MagicOS 11 的适配，其他 MagicOS 版本及各 AirPods 代际的兼容性仍需分别验证。

## 构建与许可

使用 PowerShell 7、JDK 17、Android SDK platform 36、build-tools 36 及 [libxposed API 102](https://central.sonatype.com/artifact/io.github.libxposed/api)。将 API AAR 里的 `classes.jar` 路径设为 `LIBXPOSED_JAR`，执行 `pwsh -File build.ps1`。构建脚本输出到 `release/`。

本项目遵循 [MIT](LICENSE)。原生耳机组件移植自 [OHealthBridge-Honor](https://github.com/shidaifufen/OHealthBridge-Honor)。LibrePods 独立获取。本项目由第三方维护，与荣耀、Apple、LibrePods 无隶属关系。
