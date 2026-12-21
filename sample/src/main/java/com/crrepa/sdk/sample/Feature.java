package com.crrepa.sdk.sample;

import com.crrepa.sdk.sample.examples.*;

enum Feature {
    BATTERY(5, R.string.f_battery, "queryDeviceBattery", "onDeviceBattery", "", "queryDeviceBattery setDeviceBatteryListener CRPDeviceBatteryListener onSubscribe", new BatteryExample()),
    TIME(5, R.string.f_time, "syncTime", "-", "", "syncTime", new TimeExample()),
    GOAL(5, R.string.f_goal, "queryGoalStep", "onGoalStep", "sendGoalSteps", "queryGoalStep sendGoalSteps CRPDeviceGoalStepCallback", new GoalExample()),
    UNITS(5, R.string.f_units, "queryMetricSystem", "onMetricSystem", "sendMetricSystem", "queryMetricSystem sendMetricSystem CRPDeviceMetricSystemCallback", new UnitsExample()),
    CLOCK(5, R.string.f_clock, "queryTimeSystem", "onTimeSystem", "sendTimeSystem", "queryTimeSystem sendTimeSystem CRPDeviceTimeSystemCallback", new ClockExample()),
    LIGHT(5, R.string.f_light, "queryBrightness", "onBrightness", "", "queryBrightness CRPDeviceBrightnessCallback", new LightExample()),
    WRIST(5, R.string.f_wrist, "queryQuickView", "onQuickView", "sendQuickView", "queryQuickView sendQuickView CRPDeviceQuickViewCallback", new WristExample()),
    LANGUAGE(5, R.string.f_language, "queryDeviceLanguage", "onDeviceLanguage", "", "queryDeviceLanguage CRPDeviceLanguageCallback", new LanguageExample()),
    PROFILE(5, R.string.f_profile, "sendUserInfo", "-", "", "sendUserInfo", new ProfileExample()),
    PAIR(5, R.string.f_pair, "createBond", "onBondState", "", "createBond CRPDeviceBondStateCallback", new PairExample()),
    STEPS(6, R.string.f_steps, "syncStep", "onStepChange", "", "setStepChangeListener syncStep CRPStepChangeListener onStepChange onHistoryStepChange", new StepsExample()),
    SLEEP(6, R.string.f_sleep, "syncSleep", "onSleepChange", "", "setSleepChangeListener syncSleep CRPSleepChangeListener onSleepChange onHistorySleepChange onHistoryNapSleepChange", new SleepExample()),
    HEART(6, R.string.f_heart, "startMeasureOnceHeartRate", "onOnceMeasureComplete", "stopMeasureOnceHeartRate", "setHeartRateChangeListener startMeasureOnceHeartRate stopMeasureOnceHeartRate CRPHeartRateChangeListener onMeasuring onOnceMeasureComplete onHistoryHeartRate onMeasureComplete onMovementMeasureResult", new HeartExample()),
    OXYGEN(6, R.string.f_oxygen, "startMeasureBloodOxygen", "onBloodOxygen", "stopMeasureBloodOxygen", "setBloodOxygenChangeListener startMeasureBloodOxygen stopMeasureBloodOxygen CRPBloodOxygenChangeListener onContinueState onTimingMeasure onBloodOxygen onHistoryBloodOxygen onContinueBloodOxygen", new OxygenExample()),
    PRESSURE(6, R.string.f_pressure, "startMeasureBloodPressure", "onBloodPressureChange", "stopMeasureBloodPressure", "setBloodPressureChangeListener startMeasureBloodPressure stopMeasureBloodPressure CRPBloodPressureChangeListener onContinueState onBloodPressureChange onHistoryBloodPressure onContinueBloodPressure", new PressureExample()),
    TEMP(6, R.string.f_temp, "startMeasureTemp", "onMeasureTemp", "stopMeasureTemp", "setTempChangeListener startMeasureTemp stopMeasureTemp CRPTempChangeListener onContinueState onMeasureTemp onMeasureState onContinueTemp", new TempExample()),
    HRV(6, R.string.f_hrv, "queryAllDayHrv", "onAllDayHrv", "", "queryAllDayHrv CRPAllDayHrvCallback", new HrvExample()),
    STRESS(6, R.string.f_stress, "queryAllDayStress", "onAllDayStress", "", "queryAllDayStress CRPAllDayStressCallback", new StressExample()),
    TRAINING(6, R.string.f_training, "queryHistoryTraining", "onHistoryTrainingChange", "", "setTrainingListener queryHistoryTraining CRPTrainingChangeListener onHistoryTrainingChange onTrainingChange onRealtimeTrainingChange onPerformanceInsightsChange", new TrainingExample()),
    REPORT(6, R.string.f_report, "querySupportAiTrainingReport", "onSupportAiTrainingReport", "", "querySupportAiTrainingReport CRPAiTrainingReportSupportCallback", new ReportExample()),
    INTENT(6, R.string.f_intent, "querySupportAiIntent", "onSupportAiIntent", "", "querySupportAiIntent CRPAiIntentSupportCallback", new IntentExample()),
    FIND(7, R.string.f_find, "findDevice", "-", "", "findDevice", new FindExample()),
    SMS(7, R.string.f_sms, "sendMessage", "-", "", "sendMessage", new SmsExample()),
    CUSTOM(7, R.string.f_custom, "queryCustomMessageConfig", "onConfig", "sendCustomMessage", "queryCustomMessageConfig sendCustomMessage CRPCustomMessageCallback onConfig onRegisterSuccess onRegisterError onRegisterEntry", new CustomExample()),
    REPLY(7, R.string.f_reply, "queryReplyAppConfig", "onConfig", "sendReplyAppMessage", "setReplyAppListener queryReplyAppConfig sendReplyAppMessage CRPReplyAppListener onConfig onSubscribeMessage onActivateRecording onStartRecording onStopRecording onSendMessage onCancel onQuickReplyConfig onQuickReply", new ReplyExample()),
    MESSAGING(7, R.string.f_messaging, "queryMessagingAppConfig", "onConfig", "sendMessagingAppMessages", "setMessagingAppListener queryMessagingAppConfig sendMessagingAppMessages CRPMessagingAppListener onConfig onLoginInfo onBindingRequested onLogoutRequested onQuickReplyConfig onQuickReplies onMessagePageChanged onReplyRequested onRecordingRequested onRecordingData onRecordingCompleted onRecordingTerminated onAudioDataRequested", new MessagingExample()),
    ALARMS(7, R.string.f_alarms, "queryAllAlarm", "onAlarmList", "sendNewAlarm", "queryAllAlarm queryAllNewAlarm sendNewAlarm CRPAlarmCallback onAlarmList onNewAlarmList", new AlarmsExample()),
    SEDENTARY(7, R.string.f_sedentary, "querySedentaryReminder", "onSedentaryReminder", "sendSedentaryReminder", "querySedentaryReminder sendSedentaryReminder CRPDeviceSedentaryReminderCallback", new SedentaryExample()),
    WATER(7, R.string.f_water, "queryDrinkWaterGoals", "onDrinkWaterGoals", "", "setDrinkWaterListener queryDrinkWaterGoals CRPDeviceDrinkWaterListener onDrinkWaterPeriod onNewDrinkWaterPeriod onDrinkWaterGoals onTodayWaterIntake onWaterIntakeChange onDeleteWaterIntake onTodayWaterIntakeHistoryChange", new WaterExample()),
    FACE(8, R.string.f_face, "queryDisplayWatchFace", "onDisplayWatchFace", "sendWatchFace", "queryDisplayWatchFace sendWatchFace abortWatchFace onTransProgressStarting onTransProgressChanged onTransCompleted onError CRPWatchFaceTransListener onInstallStateChange CRPDeviceDisplayWatchFaceCallback", new FaceExample()),
    CONTACTS(8, R.string.f_contacts, "queryContactCount", "onContactCount", "", "queryContactCount CRPContactCountCallback", new ContactsExample()),
    WORLD(8, R.string.f_world, "querySupportWorldClock", "onSupportWorldClock", "", "setWorldClockListener querySupportWorldClock CRPWorldClockListener onSupportWorldClock onWorldClock", new WorldExample()),
    GALLERY(8, R.string.f_gallery, "queryGalleryInfo", "onGalleryInfo", "sendGallery", "setGalleryChangeListener queryGalleryInfo sendGallery abortSendGallery CRPGalleryChangeListener onGalleryInfo onResult onTransProgressStarting onTransProgressChanged onTransCompleted onError CRPGalleryTransListener onTransPhotoChanged", new GalleryExample()),
    FIRMWARE(9, R.string.f_firmware, "queryFrimwareVersion", "onDeviceFirmwareVersion", "", "queryFrimwareVersion CRPDeviceFirmwareVersionCallback", new FirmwareExample()),
    OTA(9, R.string.f_ota, "queryDeviceDfuStatus", "onDeviceDfuStatus", "startFirmwareUpgrade", "queryDeviceDfuStatus startFirmwareUpgrade abortFirmwareUpgrade CRPBleFirmwareUpgradeListener onFirmwareDownloadStarting onFirmwareDownloadComplete onUpgradeProgressStarting onUpgradeProgressChanged onUpgradeCompleted onUpgradeAborted onError CRPDeviceDfuStatusCallback", new OtaExample()),
    GPS(10, R.string.f_gps, "queryHistoryGps", "onHistoryGpsPathChange", "", "setGpsChangeListener queryHistoryGps CRPGpsChangeListener onHistoryGpsPathChange onGpsPathChange onLocationChanged onUpdateEpoChange onUpdateHisiliconEpoChange onUpdateGpsLocationChange onUpdateGpsFirmware", new GpsExample()),
    MAP(10, R.string.f_map, "queryOfflineMapConfig", "onMapsConfig", "", "setOfflineMapListener queryOfflineMapConfig CRPOfflineMapListener onMapsConfig", new MapExample()),
    AI(10, R.string.f_ai, "querySupportAi", "onSupportAiFeature", "", "querySupportAi CRPAiCallback onSupportAiModelProvider onSupportAiModel onSupportAiFeature", new AiExample());

    final int chapter, title;
    final String method, callback, secondary, keywords;
    final Example example;
    Feature(int chapter, int title, String method, String callback,
            String secondary, String keywords, Example example) {
        this.chapter = chapter;
        this.title = title;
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
