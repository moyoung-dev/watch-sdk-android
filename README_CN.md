# Da Fit Watch Android SDK

[English](README.md) · **简体中文**

[![Maven Central](https://img.shields.io/badge/Maven_Central-2.1.0-3157B7)](https://central.sonatype.com/artifact/com.moyoung.android/lib-ble-watch/2.1.0)
![Android](https://img.shields.io/badge/Android-API_21%2B-14775B)

**MO YOUNG LIMITED** 提供的 SDK 可通过低功耗蓝牙将支持的 **Da Fit 智能手表**接入 Android 应用。本仓库提供可运行的示例应用、双语开发指南和 38 个 Java 示例，涵盖设备设置、运动健康、消息和文件传输功能。

[开发指南](https://moyoung-dev.github.io/watch-sdk-android/#home) · [接口速查](https://moyoung-dev.github.io/watch-sdk-android/#接口速查) · [常见问题](https://moyoung-dev.github.io/watch-sdk-android/#12-常见问题) · [离线指南](https://github.com/moyoung-dev/watch-sdk-android/releases/download/v2.1.0/MoYoung-Watch-Android-Guide-2.1.0.html) · [示例压缩包](https://github.com/moyoung-dev/watch-sdk-android/releases/download/v2.1.0/MoYoung-Watch-Android-SDK-2.1.0.zip)

<img src="screenshots/device.png" width="30%" alt="设备"> <img src="screenshots/features.png" width="30%" alt="功能"> <img src="screenshots/logs.png" width="30%" alt="日志">

SDK 2.1.0 对应[固定版本指南](https://moyoung-dev.github.io/watch-sdk-android/versions/2.1.0/#home)。下载 Release 压缩包后可离线打开 `docs/index.html`，指南内的 Java 源码链接需要联网。

## 引入 SDK

在依赖仓库中启用 `google()` 和 `mavenCentral()`，在应用模块添加以下依赖。

```groovy
implementation 'com.moyoung.android:lib-ble-watch:2.1.0'
```

Gradle 自动引入厂商组件和 Gson。若其他 BLE SDK 使用相同的库，请先核对[依赖与共存说明](https://moyoung-dev.github.io/watch-sdk-android/#dependencies)，再决定是否排除依赖。

## 运行示例

1. 用 Android Studio 打开仓库根目录，配置 JDK 17 和 Android SDK 37。运行 `sample` 模块，或连接手机后执行 `./gradlew :sample:installDebug`。
2. 开启蓝牙，进入**设备 → 扫描手表**，按提示授权。Android 6～11 还需开启系统定位并授予精确定位权限。
3. 按地址选择测试手表。收到 `STATE_CONNECTED` 后，[DeviceSession](sample/src/main/java/com/crrepa/sdk/sample/DeviceSession.java) 注册电量监听并发起查询。等待 `onDeviceBattery` 回调，确认电量读数。
4. 进入**功能**，搜索 `queryGoalStep` 并执行查询，在**日志**中查看回调名称。结束后选择**设备 → 断开连接**。

最低支持 Android 5.0（API 21），示例应用面向 Android 17（API 37）。功能取决于手表固件，海思图片压缩要求 API 23 及以上。仅使用与测试手表匹配的文件。固件升级示例支持 Nordic 和 Goodix，升级后请重连并核对固件版本。

## 示例索引

| 指南 | Java |
|---|---|
| [§5 电量](https://moyoung-dev.github.io/watch-sdk-android/#电量) | [BatteryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/BatteryExample.java) |
| [§5 同步时间](https://moyoung-dev.github.io/watch-sdk-android/#同步时间) | [TimeExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TimeExample.java) |
| [§5 目标步数](https://moyoung-dev.github.io/watch-sdk-android/#目标步数) | [GoalExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GoalExample.java) |
| [§5 公英制](https://moyoung-dev.github.io/watch-sdk-android/#公英制) | [UnitsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/UnitsExample.java) |
| [§5 时间制式](https://moyoung-dev.github.io/watch-sdk-android/#时间制式) | [ClockExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ClockExample.java) |
| [§5 屏幕亮度](https://moyoung-dev.github.io/watch-sdk-android/#屏幕亮度) | [LightExample](sample/src/main/java/com/crrepa/sdk/sample/examples/LightExample.java) |
| [§5 翻腕亮屏](https://moyoung-dev.github.io/watch-sdk-android/#翻腕亮屏) | [WristExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WristExample.java) |
| [§5 手表语言](https://moyoung-dev.github.io/watch-sdk-android/#手表语言) | [LanguageExample](sample/src/main/java/com/crrepa/sdk/sample/examples/LanguageExample.java) |
| [§5 用户信息](https://moyoung-dev.github.io/watch-sdk-android/#用户信息) | [ProfileExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ProfileExample.java) |
| [§5 配对](https://moyoung-dev.github.io/watch-sdk-android/#配对) | [PairExample](sample/src/main/java/com/crrepa/sdk/sample/examples/PairExample.java) |
| [§6 活动与步数](https://moyoung-dev.github.io/watch-sdk-android/#活动与步数) | [StepsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/StepsExample.java) |
| [§6 睡眠](https://moyoung-dev.github.io/watch-sdk-android/#睡眠) | [SleepExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SleepExample.java) |
| [§6 心率](https://moyoung-dev.github.io/watch-sdk-android/#心率) | [HeartExample](sample/src/main/java/com/crrepa/sdk/sample/examples/HeartExample.java) |
| [§6 血氧](https://moyoung-dev.github.io/watch-sdk-android/#血氧) | [OxygenExample](sample/src/main/java/com/crrepa/sdk/sample/examples/OxygenExample.java) |
| [§6 血压](https://moyoung-dev.github.io/watch-sdk-android/#血压) | [PressureExample](sample/src/main/java/com/crrepa/sdk/sample/examples/PressureExample.java) |
| [§6 体温](https://moyoung-dev.github.io/watch-sdk-android/#体温) | [TempExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TempExample.java) |
| [§6 HRV](https://moyoung-dev.github.io/watch-sdk-android/#hrv) | [HrvExample](sample/src/main/java/com/crrepa/sdk/sample/examples/HrvExample.java) |
| [§6 压力](https://moyoung-dev.github.io/watch-sdk-android/#压力) | [StressExample](sample/src/main/java/com/crrepa/sdk/sample/examples/StressExample.java) |
| [§6 锻炼](https://moyoung-dev.github.io/watch-sdk-android/#锻炼) | [TrainingExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TrainingExample.java) |
| [§6 AI 运动报告](https://moyoung-dev.github.io/watch-sdk-android/#ai-运动报告) | [ReportExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ReportExample.java) |
| [§6 AI 意图识别](https://moyoung-dev.github.io/watch-sdk-android/#ai-意图识别) | [IntentExample](sample/src/main/java/com/crrepa/sdk/sample/examples/IntentExample.java) |
| [§7 查找手表](https://moyoung-dev.github.io/watch-sdk-android/#查找手表) | [FindExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FindExample.java) |
| [§7 消息推送](https://moyoung-dev.github.io/watch-sdk-android/#消息推送) | [SmsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SmsExample.java) |
| [§7 自定义消息](https://moyoung-dev.github.io/watch-sdk-android/#自定义消息) | [CustomExample](sample/src/main/java/com/crrepa/sdk/sample/examples/CustomExample.java) |
| [§7 ReplyApp 通用回复](https://moyoung-dev.github.io/watch-sdk-android/#replyapp-通用回复) | [ReplyExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ReplyExample.java) |
| [§7 MessagingApp 第三方消息](https://moyoung-dev.github.io/watch-sdk-android/#messagingapp-第三方消息) | [MessagingExample](sample/src/main/java/com/crrepa/sdk/sample/examples/MessagingExample.java) |
| [§7 闹钟](https://moyoung-dev.github.io/watch-sdk-android/#闹钟) | [AlarmsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/AlarmsExample.java) |
| [§7 久坐提醒](https://moyoung-dev.github.io/watch-sdk-android/#久坐提醒) | [SedentaryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SedentaryExample.java) |
| [§7 喝水提醒](https://moyoung-dev.github.io/watch-sdk-android/#喝水提醒) | [WaterExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WaterExample.java) |
| [§8 表盘](https://moyoung-dev.github.io/watch-sdk-android/#表盘) | [FaceExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FaceExample.java) |
| [§8 联系人](https://moyoung-dev.github.io/watch-sdk-android/#联系人) | [ContactsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ContactsExample.java) |
| [§8 世界时钟](https://moyoung-dev.github.io/watch-sdk-android/#世界时钟) | [WorldExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WorldExample.java) |
| [§8 图库传输](https://moyoung-dev.github.io/watch-sdk-android/#图库传输) | [GalleryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GalleryExample.java) |
| [§9 固件版本](https://moyoung-dev.github.io/watch-sdk-android/#固件升级) | [FirmwareExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FirmwareExample.java) |
| [§9 固件升级](https://moyoung-dev.github.io/watch-sdk-android/#固件升级) | [OtaExample](sample/src/main/java/com/crrepa/sdk/sample/examples/OtaExample.java) |
| [§10 GPS](https://moyoung-dev.github.io/watch-sdk-android/#gps) | [GpsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GpsExample.java) |
| [§10 离线地图](https://moyoung-dev.github.io/watch-sdk-android/#离线地图) | [MapExample](sample/src/main/java/com/crrepa/sdk/sample/examples/MapExample.java) |
| [§10 AI 对话](https://moyoung-dev.github.io/watch-sdk-android/#ai-对话) | [AiExample](sample/src/main/java/com/crrepa/sdk/sample/examples/AiExample.java) |

## 支持与许可

[版本说明](CHANGELOG.md) · [技术支持](SUPPORT.md) · [报告安全问题](SECURITY.md)

[示例与文档版权声明](LICENSE) · [SDK 商业许可](https://cdn.moyoung.com/HTML/sdk-license.html) · [第三方声明](THIRD_PARTY_NOTICES.txt)
