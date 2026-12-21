# Da Fit Watch Android SDK

**English** · [简体中文](README_CN.md)

[![Maven Central](https://img.shields.io/badge/Maven_Central-2.1.0-3157B7)](https://central.sonatype.com/artifact/com.moyoung.android/lib-ble-watch/2.1.0)
![Android](https://img.shields.io/badge/Android-API_21%2B-14775B)

Developed by **MO YOUNG LIMITED**, this SDK connects Android apps to supported **Da Fit smartwatches** over Bluetooth LE. This repository includes a runnable sample app, bilingual documentation and 38 Java examples for settings, activity, health, messaging and file transfers.

[Developer guide](https://moyoung-dev.github.io/watch-sdk-android/#en-home) · [API reference](https://moyoung-dev.github.io/watch-sdk-android/#en-api-quick-reference) · [FAQ](https://moyoung-dev.github.io/watch-sdk-android/#en-12-faq) · [Offline guide](https://github.com/moyoung-dev/watch-sdk-android/releases/download/v2.1.0/MoYoung-Watch-Android-Guide-2.1.0.html) · [Sample ZIP](https://github.com/moyoung-dev/watch-sdk-android/releases/download/v2.1.0/MoYoung-Watch-Android-SDK-2.1.0.zip)

<img src="screenshots/device.png" width="30%" alt="Device"> <img src="screenshots/features.png" width="30%" alt="Features"> <img src="screenshots/logs.png" width="30%" alt="Logs">

For SDK 2.1.0, see the [versioned guide](https://moyoung-dev.github.io/watch-sdk-android/versions/2.1.0/#en-home). In the release ZIP, open `docs/index.html` offline. The Java source links in the guide require network access.

## Add the SDK

Enable `google()` and `mavenCentral()` in your dependency repositories. In the app module, add

```groovy
implementation 'com.moyoung.android:lib-ble-watch:2.1.0'
```

Gradle resolves the vendor components and Gson transitively. If another BLE SDK uses the same libraries, check [dependency compatibility](https://moyoung-dev.github.io/watch-sdk-android/#en-dependencies) before excluding anything.

## Run the sample

1. Open the repository root in Android Studio with JDK 17 and Android SDK 37. Select the `sample` module or run `./gradlew :sample:installDebug` with a phone attached.
2. Enable Bluetooth and open **Device → Scan for watches**. Grant the requested permissions. Android 6–11 also requires location services and precise location permission.
3. Choose your test watch by address. After `STATE_CONNECTED`, [DeviceSession](sample/src/main/java/com/crrepa/sdk/sample/DeviceSession.java) registers the battery listener and starts a query. Wait for `onDeviceBattery` and check the reading.
4. Open **Features**, search for `queryGoalStep` and run the query. Inspect callback names in **Logs**. When finished, select **Device → Disconnect**.

Android 5.0+ (API 21). The sample targets Android 17 (API 37). Features depend on watch firmware. HiSilicon image compression requires API 23+. Use only compatible test files. The firmware update example supports Nordic and Goodix. Reconnect and check the firmware version after an update.

## Examples

| Guide | Java |
|---|---|
| [§5 Battery](https://moyoung-dev.github.io/watch-sdk-android/#en-battery) | [BatteryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/BatteryExample.java) |
| [§5 Sync time](https://moyoung-dev.github.io/watch-sdk-android/#en-sync-time) | [TimeExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TimeExample.java) |
| [§5 Step goal](https://moyoung-dev.github.io/watch-sdk-android/#en-step-goal) | [GoalExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GoalExample.java) |
| [§5 Distance units](https://moyoung-dev.github.io/watch-sdk-android/#en-measurement-units) | [UnitsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/UnitsExample.java) |
| [§5 Time format](https://moyoung-dev.github.io/watch-sdk-android/#en-time-format) | [ClockExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ClockExample.java) |
| [§5 Screen brightness](https://moyoung-dev.github.io/watch-sdk-android/#en-screen-brightness) | [LightExample](sample/src/main/java/com/crrepa/sdk/sample/examples/LightExample.java) |
| [§5 Raise to wake](https://moyoung-dev.github.io/watch-sdk-android/#en-raise-to-wake) | [WristExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WristExample.java) |
| [§5 Watch language](https://moyoung-dev.github.io/watch-sdk-android/#en-watch-language) | [LanguageExample](sample/src/main/java/com/crrepa/sdk/sample/examples/LanguageExample.java) |
| [§5 User profile](https://moyoung-dev.github.io/watch-sdk-android/#en-user-profile) | [ProfileExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ProfileExample.java) |
| [§5 Pairing](https://moyoung-dev.github.io/watch-sdk-android/#en-device-binding) | [PairExample](sample/src/main/java/com/crrepa/sdk/sample/examples/PairExample.java) |
| [§6 Activity and steps](https://moyoung-dev.github.io/watch-sdk-android/#en-activity-and-steps) | [StepsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/StepsExample.java) |
| [§6 Sleep](https://moyoung-dev.github.io/watch-sdk-android/#en-sleep) | [SleepExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SleepExample.java) |
| [§6 Heart rate](https://moyoung-dev.github.io/watch-sdk-android/#en-heart-rate) | [HeartExample](sample/src/main/java/com/crrepa/sdk/sample/examples/HeartExample.java) |
| [§6 Blood oxygen](https://moyoung-dev.github.io/watch-sdk-android/#en-blood-oxygen-saturation-spo) | [OxygenExample](sample/src/main/java/com/crrepa/sdk/sample/examples/OxygenExample.java) |
| [§6 Blood pressure](https://moyoung-dev.github.io/watch-sdk-android/#en-blood-pressure) | [PressureExample](sample/src/main/java/com/crrepa/sdk/sample/examples/PressureExample.java) |
| [§6 Temperature](https://moyoung-dev.github.io/watch-sdk-android/#en-body-temperature) | [TempExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TempExample.java) |
| [§6 HRV](https://moyoung-dev.github.io/watch-sdk-android/#en-hrv) | [HrvExample](sample/src/main/java/com/crrepa/sdk/sample/examples/HrvExample.java) |
| [§6 Stress](https://moyoung-dev.github.io/watch-sdk-android/#en-stress) | [StressExample](sample/src/main/java/com/crrepa/sdk/sample/examples/StressExample.java) |
| [§6 Workouts](https://moyoung-dev.github.io/watch-sdk-android/#en-workouts) | [TrainingExample](sample/src/main/java/com/crrepa/sdk/sample/examples/TrainingExample.java) |
| [§6 AI workout report](https://moyoung-dev.github.io/watch-sdk-android/#en-ai-workout-reports) | [ReportExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ReportExample.java) |
| [§6 AI intent recognition](https://moyoung-dev.github.io/watch-sdk-android/#en-ai-intent-recognition) | [IntentExample](sample/src/main/java/com/crrepa/sdk/sample/examples/IntentExample.java) |
| [§7 Find watch](https://moyoung-dev.github.io/watch-sdk-android/#en-find-watch) | [FindExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FindExample.java) |
| [§7 Push SMS](https://moyoung-dev.github.io/watch-sdk-android/#en-notifications) | [SmsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SmsExample.java) |
| [§7 Custom messages](https://moyoung-dev.github.io/watch-sdk-android/#en-custom-messages) | [CustomExample](sample/src/main/java/com/crrepa/sdk/sample/examples/CustomExample.java) |
| [§7 ReplyApp](https://moyoung-dev.github.io/watch-sdk-android/#en-replyapp-replies) | [ReplyExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ReplyExample.java) |
| [§7 MessagingApp](https://moyoung-dev.github.io/watch-sdk-android/#en-messagingapp-third-party-messages) | [MessagingExample](sample/src/main/java/com/crrepa/sdk/sample/examples/MessagingExample.java) |
| [§7 Alarms](https://moyoung-dev.github.io/watch-sdk-android/#en-alarms) | [AlarmsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/AlarmsExample.java) |
| [§7 Sedentary reminder](https://moyoung-dev.github.io/watch-sdk-android/#en-sedentary-reminders) | [SedentaryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/SedentaryExample.java) |
| [§7 Hydration](https://moyoung-dev.github.io/watch-sdk-android/#en-hydration-reminders) | [WaterExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WaterExample.java) |
| [§8 Watch face](https://moyoung-dev.github.io/watch-sdk-android/#en-watch-faces) | [FaceExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FaceExample.java) |
| [§8 Contacts](https://moyoung-dev.github.io/watch-sdk-android/#en-contacts) | [ContactsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/ContactsExample.java) |
| [§8 World clock](https://moyoung-dev.github.io/watch-sdk-android/#en-world-clock) | [WorldExample](sample/src/main/java/com/crrepa/sdk/sample/examples/WorldExample.java) |
| [§8 Gallery](https://moyoung-dev.github.io/watch-sdk-android/#en-gallery-transfers) | [GalleryExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GalleryExample.java) |
| [§9 Firmware version](https://moyoung-dev.github.io/watch-sdk-android/#en-firmware-updates) | [FirmwareExample](sample/src/main/java/com/crrepa/sdk/sample/examples/FirmwareExample.java) |
| [§9 Firmware update](https://moyoung-dev.github.io/watch-sdk-android/#en-firmware-updates) | [OtaExample](sample/src/main/java/com/crrepa/sdk/sample/examples/OtaExample.java) |
| [§10 GPS](https://moyoung-dev.github.io/watch-sdk-android/#en-gps) | [GpsExample](sample/src/main/java/com/crrepa/sdk/sample/examples/GpsExample.java) |
| [§10 Offline maps](https://moyoung-dev.github.io/watch-sdk-android/#en-offline-maps) | [MapExample](sample/src/main/java/com/crrepa/sdk/sample/examples/MapExample.java) |
| [§10 AI chat](https://moyoung-dev.github.io/watch-sdk-android/#en-ai-chat) | [AiExample](sample/src/main/java/com/crrepa/sdk/sample/examples/AiExample.java) |

## Support and licensing

[Release notes](CHANGELOG.md) · [Support](SUPPORT.md) · [Report a security issue](SECURITY.md)

[Sample and documentation copyright](LICENSE) · [Commercial SDK license](https://cdn.moyoung.com/HTML/sdk-license.html) · [Third-party notices](THIRD_PARTY_NOTICES.txt)
