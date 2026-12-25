package com.oplus.systemui.aod.stat.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.aod.OplusPanoramicAodStatControllerEx;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.google.gson.Gson;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanoramicAodStatControllerImpl extends OplusPanoramicAodStatControllerEx {
    public static final Companion Companion = new Companion();
    public static final String EVENT_PANORAMIC_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES = "panoramic_aod_brightness_level_change_times";
    public static final String EVENT_PANORAMIC_AOD_SHOW_DURATION_BY_BRIGHTNESS_LEVEL = "panoramic_aod_show_duration_by_brightness_level";
    public static final String KEY_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES = "aod_brightness_level_change_times";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_0 = "aod_duration_brightness_level_0";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_1 = "aod_duration_brightness_level_1";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_10 = "aod_duration_brightness_level_10";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_11 = "aod_duration_brightness_level_11";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_12 = "aod_duration_brightness_level_12";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_13 = "aod_duration_brightness_level_13";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_14 = "aod_duration_brightness_level_14";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_15 = "aod_duration_brightness_level_15";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_16 = "aod_duration_brightness_level_16";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_17 = "aod_duration_brightness_level_17";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_18 = "aod_duration_brightness_level_18";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_2 = "aod_duration_brightness_level_2";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_3 = "aod_duration_brightness_level_3";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_4 = "aod_duration_brightness_level_4";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_5 = "aod_duration_brightness_level_5";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_6 = "aod_duration_brightness_level_6";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_7 = "aod_duration_brightness_level_7";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_8 = "aod_duration_brightness_level_8";
    public static final String KEY_AOD_DURATION_BRIGHTNESS_LEVEL_9 = "aod_duration_brightness_level_9";
    private static final String PANORAMIC_AOD_STAT_PREFERENCE = "panoramic_aod_stat";
    private static final String TAG = "OplusPanoramicAodStatControllerImpl";
    private AodData aodData;
    private AODDisplayUtil aodDisplayUtil;
    public int brightnessChangeTimes;
    private final String[] brightnessUploadKey;
    private final Context context;
    public int currentScreenState;
    private final Map<String, Long> panoramicAodDisplayTimeByBrightnessLevelMap;
    private SmoothTransitionController smoothTransitionController;
    public int currentBrightnessLevel = -1;
    public long lastMarkTime = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusPanoramicAodStatControllerImpl(Context context) {
        this.context = context;
        this.aodDisplayUtil = AODDisplayUtil.getInstance(context);
        this.smoothTransitionController = SmoothTransitionController.Companion.getInstance(context);
        this.aodData = AodData.getInstance(context);
        String[] strArr = {KEY_AOD_DURATION_BRIGHTNESS_LEVEL_0, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_1, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_2, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_3, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_4, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_5, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_6, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_7, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_8, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_9, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_10, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_11, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_12, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_13, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_14, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_15, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_16, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_17, KEY_AOD_DURATION_BRIGHTNESS_LEVEL_18};
        this.brightnessUploadKey = strArr;
        this.panoramicAodDisplayTimeByBrightnessLevelMap = new LinkedHashMap();
        SharedPreferences sharedPreferences = context.getSharedPreferences(PANORAMIC_AOD_STAT_PREFERENCE, 0);
        for (String str : strArr) {
            this.panoramicAodDisplayTimeByBrightnessLevelMap.put(str, Long.valueOf(sharedPreferences.getLong(str, 0L)));
        }
        this.brightnessChangeTimes = sharedPreferences.getInt(KEY_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES, 0);
    }

    public final void addStatTimeForBrightnessLevel(int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.lastMarkTime;
        if (j < 0) {
            this.lastMarkTime = jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->addUploadTime, illegal last mark time return!");
                return;
            }
            return;
        }
        if (i == -1) {
            this.lastMarkTime = jCurrentTimeMillis;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->addUploadTime, illegal level return!");
                return;
            }
            return;
        }
        long j2 = jCurrentTimeMillis - j;
        if (z) {
            jCurrentTimeMillis = -1;
        }
        this.lastMarkTime = jCurrentTimeMillis;
        String[] strArr = this.brightnessUploadKey;
        String str = i >= strArr.length ? strArr[strArr.length - 1] : i < 0 ? strArr[0] : strArr[i];
        Long l = this.panoramicAodDisplayTimeByBrightnessLevelMap.get(str);
        long jLongValue = (l != null ? l.longValue() : 0L) + j2;
        this.panoramicAodDisplayTimeByBrightnessLevelMap.put(str, Long.valueOf(jLongValue));
        this.context.getSharedPreferences(PANORAMIC_AOD_STAT_PREFERENCE, 0).edit().putLong(str, jLongValue).apply();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "addUploadTime,  level: ", ", key: ", str, ", addTime: ");
            sbM.append(j2);
            sbM.append(", recordTime: ");
            sbM.append(jLongValue);
            Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->".concat(sbM.toString()));
        }
    }

    public final boolean isSupportStat() {
        SmoothTransitionController smoothTransitionController = this.smoothTransitionController;
        return smoothTransitionController.isSupportPanoramic && smoothTransitionController.isSupportPanoramicAllDay && this.aodDisplayUtil.isPanoramicProcessType() && this.aodData.mAodOptionsMgr.isCurrentAodEnableImmediateOpen();
    }

    @Override // com.android.systemui.aod.OplusPanoramicAodStatControllerEx
    public final void onBrightnessLevelChanged(int i) {
        if (!isSupportStat()) {
            this.currentBrightnessLevel = i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->onBrightnessLevelChanged, not support return!");
                return;
            }
            return;
        }
        if (this.currentBrightnessLevel == i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.currentBrightnessLevel, "onBrightnessLevelChanged, same level return! currentBrightnessLevel = ", "OplusPanoramicAodStatControllerImpl-->", "SystemUi--Aod");
                return;
            }
            return;
        }
        int i2 = this.currentScreenState;
        if (i2 != 3 && i2 != 4) {
            this.currentBrightnessLevel = i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.currentBrightnessLevel, "onBrightnessLevelChanged, not in doze or suspend return! currentBrightnessLevel = ", "OplusPanoramicAodStatControllerImpl-->", "SystemUi--Aod");
                return;
            }
            return;
        }
        this.brightnessChangeTimes++;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(this.brightnessChangeTimes, "OplusPanoramicAodStatControllerImpl-->", "SystemUi--Aod", FloatList$$ExternalSyntheticOutline0.m("onBrightnessLevelChanged, currentBrightnessLevel = ", this.currentBrightnessLevel, i, ", newBrightness = ", " brightnessChangeTimes = "));
        }
        addStatTimeForBrightnessLevel(this.currentBrightnessLevel, false);
        this.currentBrightnessLevel = i;
    }

    @Override // com.android.systemui.aod.OplusPanoramicAodStatControllerEx
    public final void onScreenStateChanged(int i) {
        if (!isSupportStat()) {
            this.currentScreenState = i;
            return;
        }
        if (this.currentScreenState == i) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->onScreenStateChanged, same state return!");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onScreenStateChanged, currentScreenState = ", this.currentScreenState, i, ", newScreenState = ", "OplusPanoramicAodStatControllerImpl-->"));
        }
        Pair pair = TuplesKt.to(Integer.valueOf(this.currentScreenState), Integer.valueOf(i));
        if (Intrinsics.areEqual(pair, TuplesKt.to(0, 3)) || Intrinsics.areEqual(pair, TuplesKt.to(2, 3)) || Intrinsics.areEqual(pair, TuplesKt.to(1, 3))) {
            this.lastMarkTime = System.currentTimeMillis();
        } else if (Intrinsics.areEqual(pair, TuplesKt.to(3, 1)) || Intrinsics.areEqual(pair, TuplesKt.to(4, 1)) || Intrinsics.areEqual(pair, TuplesKt.to(3, 2)) || Intrinsics.areEqual(pair, TuplesKt.to(4, 2))) {
            addStatTimeForBrightnessLevel(this.currentBrightnessLevel, true);
        }
        if (i == 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->onScreenStateChanged, the number of changes is reduced by one.");
            }
            this.context.getSharedPreferences(PANORAMIC_AOD_STAT_PREFERENCE, 0).edit().putInt(KEY_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES, this.brightnessChangeTimes).apply();
        }
        this.currentScreenState = i;
    }

    @Override // com.android.systemui.aod.OplusPanoramicAodStatControllerEx
    public final void uploadState() {
        SmoothTransitionController smoothTransitionController = this.smoothTransitionController;
        if (!smoothTransitionController.isSupportPanoramic || !smoothTransitionController.isSupportPanoramicAllDay) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusPanoramicAodStatControllerImpl-->uploadState, not support panoramic all day.");
                return;
            }
            return;
        }
        Map<String, Long> map = this.panoramicAodDisplayTimeByBrightnessLevelMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!linkedHashMap.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf((int) (((Number) entry2.getValue()).longValue() / 1000)));
            }
            Map map2 = MapsKt__MapsKt.toMap(linkedHashMap2);
            KeyguardStatistic.sendEventData(this.context, EVENT_PANORAMIC_AOD_SHOW_DURATION_BY_BRIGHTNESS_LEVEL, map2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("uploadState, durationDataMap  = ", new Gson().toJson(map2), "OplusPanoramicAodStatControllerImpl-->", "SystemUi--Aod");
            }
        }
        int i = this.brightnessChangeTimes;
        if (i > 0) {
            KeyguardStatistic.sendEventData(this.context, EVENT_PANORAMIC_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(KEY_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES, String.valueOf(i))));
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                KeyguardService$$ExternalSyntheticOutline0.m(this.brightnessChangeTimes, "uploadState, brightnessChangeTimes = ", "OplusPanoramicAodStatControllerImpl-->", "SystemUi--Aod");
            }
        }
        SharedPreferences.Editor editorEdit = this.context.getSharedPreferences(PANORAMIC_AOD_STAT_PREFERENCE, 0).edit();
        for (String str : this.panoramicAodDisplayTimeByBrightnessLevelMap.keySet()) {
            this.panoramicAodDisplayTimeByBrightnessLevelMap.put(str, 0L);
            editorEdit.putLong(str, 0L);
        }
        this.brightnessChangeTimes = 0;
        editorEdit.putInt(KEY_AOD_BRIGHTNESS_LEVEL_CHANGE_TIMES, 0);
        editorEdit.apply();
    }
}
