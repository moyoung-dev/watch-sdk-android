package com.crrepa.sdk.sample;

import com.crrepa.sdk.sample.examples.*;

enum Feature {
    BATTERY(5, R.string.f_battery, "电量", "Battery", "queryDeviceBattery", "onDeviceBattery", "", "queryDeviceBattery setDeviceBatteryListener CRPDeviceBatteryListener onSubscribe", new BatteryExample()),
    TIME(5, R.string.f_time, "同步时间", "Sync time", "syncTime", "-", "", "syncTime", new TimeExample()),
    GOAL(5, R.string.f_goal, "目标步数", "Step goal", "queryGoalStep", "onGoalStep", "sendGoalSteps", "queryGoalStep sendGoalSteps CRPDeviceGoalStepCallback", new GoalExample()),
    UNITS(5, R.string.f_units, "公英制", "Distance units", "queryMetricSystem", "onMetricSystem", "sendMetricSystem", "queryMetricSystem sendMetricSystem CRPDeviceMetricSystemCallback", new UnitsExample()),
    CLOCK(5, R.string.f_clock, "时间制式", "Time format", "queryTimeSystem", "onTimeSystem", "sendTimeSystem", "queryTimeSystem sendTimeSystem CRPDeviceTimeSystemCallback", new ClockExample()),
    LIGHT(5, R.string.f_light, "屏幕亮度", "Screen brightness", "queryBrightness", "onBrightness", "", "queryBrightness CRPDeviceBrightnessCallback", new LightExample()),
    WRIST(5, R.string.f_wrist, "翻腕亮屏", "Raise to wake", "queryQuickView", "onQuickView", "sendQuickView", "queryQuickView sendQuickView CRPDeviceQuickViewCallback", new WristExample()),
    LANGUAGE(5, R.string.f_language, "手表语言", "Watch language", "queryDeviceLanguage", "onDeviceLanguage", "", "queryDeviceLanguage CRPDeviceLanguageCallback", new LanguageExample()),
    PROFILE(5, R.string.f_profile, "用户信息", "User profile", "sendUserInfo", "-", "", "sendUserInfo", new ProfileExample()),
    PAIR(5, R.string.f_pair, "配对", "Pairing", "createBond", "onBondState", "", "createBond CRPDeviceBondStateCallback", new PairExample()),
    STEPS(6, R.string.f_steps, "活动与步数", "Activity and steps", "syncStep", "onStepChange", "", "setStepChangeListener syncStep CRPStepChangeListener onStepChange onHistoryStepChange", new StepsExample()),
    SLEEP(6, R.string.f_sleep, "睡眠", "Sleep", "syncSleep", "onSleepChange", "", "setSleepChangeListener syncSleep CRPSleepChangeListener onSleepChange onHistorySleepChange onHistoryNapSleepChange", new SleepExample()),
    HEART(6, R.string.f_heart, "心率", "Heart rate", "startMeasureOnceHeartRate", "onOnceMeasureComplete", "stopMeasureOnceHeartRate", "setHeartRateChangeListener startMeasureOnceHeartRate stopMeasureOnceHeartRate CRPHeartRateChangeListener onMeasuring onOnceMeasureComplete onHistoryHeartRate onMeasureComplete onMovementMeasureResult", new HeartExample()),
    OXYGEN(6, R.string.f_oxygen, "血氧", "Blood oxygen · SpO₂", "startMeasureBloodOxygen", "onBloodOxygen", "stopMeasureBloodOxygen", "setBloodOxygenChangeListener startMeasureBloodOxygen stopMeasureBloodOxygen CRPBloodOxygenChangeListener onContinueState onTimingMeasure onBloodOxygen onHistoryBloodOxygen onContinueBloodOxygen", new OxygenExample()),
    PRESSURE(6, R.string.f_pressure, "血压", "Blood pressure", "startMeasureBloodPressure", "onBloodPressureChange", "stopMeasureBloodPressure", "setBloodPressureChangeListener startMeasureBloodPressure stopMeasureBloodPressure CRPBloodPressureChangeListener onContinueState onBloodPressureChange onHistoryBloodPressure onContinueBloodPressure", new PressureExample()),
    TEMP(6, R.string.f_temp, "体温", "Temperature", "startMeasureTemp", "onMeasureTemp", "stopMeasureTemp", "setTempChangeListener startMeasureTemp stopMeasureTemp CRPTempChangeListener onContinueState onMeasureTemp onMeasureState onContinueTemp", new TempExample()),
    HRV(6, R.string.f_hrv, "HRV", "HRV", "queryAllDayHrv", "onAllDayHrv", "", "queryAllDayHrv CRPAllDayHrvCallback", new HrvExample()),
    STRESS(6, R.string.f_stress, "压力", "Stress", "queryAllDayStress", "onAllDayStress", "", "queryAllDayStress CRPAllDayStressCallback", new StressExample()),
    TRAINING(6, R.string.f_training, "锻炼", "Workouts", "queryHistoryTraining", "onHistoryTrainingChange", "", "setTrainingListener queryHistoryTraining CRPTrainingChangeListener onHistoryTrainingChange onTrainingChange onRealtimeTrainingChange onPerformanceInsightsChange", new TrainingExample()),
    REPORT(6, R.string.f_report, "AI 运动报告", "AI workout report", "querySupportAiTrainingReport", "onSupportAiTrainingReport", "", "querySupportAiTrainingReport CRPAiTrainingReportSupportCallback", new ReportExample()),
    INTENT(6, R.string.f_intent, "AI 意图识别", "AI intent recognition", "querySupportAiIntent", "onSupportAiIntent", "", "querySupportAiIntent CRPAiIntentSupportCallback", new IntentExample()),
    FIND(7, R.string.f_find, "查找手表", "Find watch", "findDevice", "-", "", "findDevice", new FindExample()),
    SMS(7, R.string.f_sms, "消息推送", "Push SMS", "sendMessage", "-", "", "sendMessage", new SmsExample()),
    CUSTOM(7, R.string.f_custom, "自定义消息", "Custom messages", "queryCustomMessageConfig", "onConfig", "sendCustomMessage", "queryCustomMessageConfig sendCustomMessage CRPCustomMessageCallback onConfig onRegisterSuccess onRegisterError onRegisterEntry", new CustomExample()),
    REPLY(7, R.string.f_reply, "ReplyApp 通用回复", "ReplyApp", "queryReplyAppConfig", "onConfig", "sendReplyAppMessage", "setReplyAppListener queryReplyAppConfig sendReplyAppMessage CRPReplyAppListener onConfig onSubscribeMessage onActivateRecording onStartRecording onStopRecording onSendMessage onCancel onQuickReplyConfig onQuickReply", new ReplyExample()),
    MESSAGING(7, R.string.f_messaging, "MessagingApp 第三方消息", "MessagingApp", "queryMessagingAppConfig", "onConfig", "sendMessagingAppMessages", "setMessagingAppListener queryMessagingAppConfig sendMessagingAppMessages CRPMessagingAppListener onConfig onLoginInfo onBindingRequested onLogoutRequested onQuickReplyConfig onQuickReplies onMessagePageChanged onReplyRequested onRecordingRequested onRecordingData onRecordingCompleted onRecordingTerminated onAudioDataRequested", new MessagingExample()),
    ALARMS(7, R.string.f_alarms, "闹钟", "Alarms", "queryAllAlarm", "onAlarmList", "sendNewAlarm", "queryAllAlarm queryAllNewAlarm sendNewAlarm CRPAlarmCallback onAlarmList onNewAlarmList", new AlarmsExample()),
    SEDENTARY(7, R.string.f_sedentary, "久坐提醒", "Sedentary reminder", "querySedentaryReminder", "onSedentaryReminder", "sendSedentaryReminder", "querySedentaryReminder sendSedentaryReminder CRPDeviceSedentaryReminderCallback", new SedentaryExample()),
    WATER(7, R.string.f_water, "喝水提醒", "Hydration", "queryDrinkWaterGoals", "onDrinkWaterGoals", "", "setDrinkWaterListener queryDrinkWaterGoals CRPDeviceDrinkWaterListener onDrinkWaterPeriod onNewDrinkWaterPeriod onDrinkWaterGoals onTodayWaterIntake onWaterIntakeChange onDeleteWaterIntake onTodayWaterIntakeHistoryChange", new WaterExample()),
    FACE(8, R.string.f_face, "表盘", "Watch face", "queryDisplayWatchFace", "onDisplayWatchFace", "sendWatchFace", "queryDisplayWatchFace sendWatchFace abortWatchFace onTransProgressStarting onTransProgressChanged onTransCompleted onError CRPWatchFaceTransListener onInstallStateChange CRPDeviceDisplayWatchFaceCallback", new FaceExample()),
    CONTACTS(8, R.string.f_contacts, "联系人", "Contacts", "queryContactCount", "onContactCount", "", "queryContactCount CRPContactCountCallback", new ContactsExample()),
    WORLD(8, R.string.f_world, "世界时钟", "World clock", "querySupportWorldClock", "onSupportWorldClock", "", "setWorldClockListener querySupportWorldClock CRPWorldClockListener onSupportWorldClock onWorldClock", new WorldExample()),
    GALLERY(8, R.string.f_gallery, "图库传输", "Gallery", "queryGalleryInfo", "onGalleryInfo", "sendGallery", "setGalleryChangeListener queryGalleryInfo sendGallery abortSendGallery CRPGalleryChangeListener onGalleryInfo onResult onTransProgressStarting onTransProgressChanged onTransCompleted onError CRPGalleryTransListener onTransPhotoChanged", new GalleryExample()),
    FIRMWARE(9, R.string.f_firmware, "固件升级", "Firmware version", "queryFrimwareVersion", "onDeviceFirmwareVersion", "", "queryFrimwareVersion CRPDeviceFirmwareVersionCallback", new FirmwareExample()),
    OTA(9, R.string.f_ota, "固件升级", "Firmware update", "queryDeviceDfuStatus", "onDeviceDfuStatus", "startFirmwareUpgrade", "queryDeviceDfuStatus startFirmwareUpgrade abortFirmwareUpgrade CRPBleFirmwareUpgradeListener onFirmwareDownloadStarting onFirmwareDownloadComplete onUpgradeProgressStarting onUpgradeProgressChanged onUpgradeCompleted onUpgradeAborted onError CRPDeviceDfuStatusCallback", new OtaExample()),
    GPS(10, R.string.f_gps, "GPS", "GPS", "queryHistoryGps", "onHistoryGpsPathChange", "", "setGpsChangeListener queryHistoryGps CRPGpsChangeListener onHistoryGpsPathChange onGpsPathChange onLocationChanged onUpdateEpoChange onUpdateHisiliconEpoChange onUpdateGpsLocationChange onUpdateGpsFirmware", new GpsExample()),
    MAP(10, R.string.f_map, "离线地图", "Offline maps", "queryOfflineMapConfig", "onMapsConfig", "", "setOfflineMapListener queryOfflineMapConfig CRPOfflineMapListener onMapsConfig", new MapExample()),
    AI(10, R.string.f_ai, "AI 对话", "AI chat", "querySupportAi", "onSupportAiFeature", "", "querySupportAi CRPAiCallback onSupportAiModelProvider onSupportAiModel onSupportAiFeature", new AiExample());

    final int chapter, title;
    final String zh, en, method, callback, secondary, keywords;
    final Example example;
    Feature(int chapter, int title, String zh, String en, String method, String callback,
            String secondary, String keywords, Example example) {
        this.chapter = chapter;
        this.title = title;
        this.zh = zh;
        this.en = en;
        this.method = method;
        this.callback = callback;
        this.secondary = secondary;
        this.keywords = keywords;
        this.example = example;
    }

    boolean message() { return this == REPLY || this == MESSAGING || this == CUSTOM; }
    boolean measure() { return secondary.startsWith("stop"); }
    boolean transfer() { return this == FACE || this == GALLERY || this == OTA; }
    boolean configurable() { return !secondary.isEmpty() && !measure() && !transfer(); }
}
