package com.oplus.systemui.aod.sensor.backlight;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.display.OplusDisplayManager;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.row.RowInflaterTask$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWorkShopAODLightController extends OplusAODLightController {
    public static final Companion Companion = new Companion();
    public static int levelOfDark = 32;
    public static int levelOfLight = 71;
    public volatile int currentDozeBrightness;
    public volatile boolean isDarkEnv;
    private Runnable updateMultiBrightnessTask;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
        public final int getLevelOfDark() {
            return OplusWorkShopAODLightController.levelOfDark;
        }

        public final int getLevelOfLight() {
            return OplusWorkShopAODLightController.levelOfLight;
        }

        public final void setLevelOfDark(int i) {
            OplusWorkShopAODLightController.levelOfDark = i;
        }

        public final void setLevelOfLight(int i) {
            OplusWorkShopAODLightController.levelOfLight = i;
        }
    }

    static {
        try {
            boolean z = false;
            int backlightFromNit = OplusDisplayManager.getInstance().getBacklightFromNit(0, 50.0f);
            int backlightFromNit2 = OplusDisplayManager.getInstance().getBacklightFromNit(0, 10.0f);
            if (backlightFromNit >= 1 && backlightFromNit <= 255) {
                if (backlightFromNit2 >= 1 && backlightFromNit2 <= 255) {
                    z = true;
                }
                if (z) {
                    levelOfLight = backlightFromNit;
                    levelOfDark = backlightFromNit2;
                }
            }
            LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "initBrightnessLevelOfDarkAndLightEnv,levelOfDark:" + levelOfDark + "levelOfLight:" + levelOfLight, null, 8);
        } catch (Exception e) {
            LogUtil.e$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, RowInflaterTask$$ExternalSyntheticOutline0.m("initBrightnessLevelOfDarkAndLightEnv:", e), null, 8);
        }
    }

    public OplusWorkShopAODLightController(Context context) {
        super(context);
        this.updateMultiBrightnessTask = OplusWorkShopAODLightController$updateMultiBrightnessTask$1.INSTANCE;
        this.currentDozeBrightness = -1;
    }

    private final void setAodBrightness(int i) {
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().setDozeScreenBrightness(i / 255.0f);
        this.currentDozeBrightness = i;
        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setAodBrightness:"), null, 8);
    }

    public final int getAODEnvBrightnessLevel() {
        return this.isDarkEnv ? levelOfDark : levelOfLight;
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public int getDozeBrightness() {
        return this.currentDozeBrightness;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAodLightSensorChanged(android.hardware.SensorEvent r13) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.sensor.backlight.OplusWorkShopAODLightController.onAodLightSensorChanged(android.hardware.SensorEvent):void");
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public final void registerLuxAodSensorImpl(boolean z) {
        SensorManager sensorManager;
        WeakReference<SensorManager> sensorManager2;
        SensorManager sensorManager3;
        Sensor luxAodSensor = getLuxAodSensor(z);
        if (luxAodSensor == null) {
            return;
        }
        if (this.isRegistered && (sensorManager2 = getSensorManager()) != null && (sensorManager3 = sensorManager2.get()) != null) {
            sensorManager3.unregisterListener(getAodLuxSensorEventListener());
        }
        WeakReference<SensorManager> sensorManager4 = getSensorManager();
        if (sensorManager4 != null && (sensorManager = sensorManager4.get()) != null) {
            sensorManager.registerListener(getAodLuxSensorEventListener(), luxAodSensor, 3);
        }
        setRegistered(z);
        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "registerLuxAodSensorImpl, register:" + z + ", rate:3, sensor:" + luxAodSensor, null, 8);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public final void setDozeBrightnessFromEnv() throws NumberFormatException {
        if (AODDisplayUtil.getInstance(getContext()).isWorkshopProcessType()) {
            OplusOSAodManager oplusOSAodManager = OplusOSAodManager.getInstance();
            Context context = getContext();
            oplusOSAodManager.getClass();
            String systemStringValue = AbsSettingsValueProxy.getSystemStringValue(context, "screen_brightness");
            KgdLogUtil.i("OplusOSAodManager", "getCurrentScreenBrightness: " + systemStringValue);
            if (!TextUtils.isEmpty(systemStringValue)) {
                try {
                    Float.valueOf(systemStringValue);
                } catch (NumberFormatException unused) {
                }
            }
            setAodBrightness(this.isDarkEnv ? levelOfDark : levelOfLight);
        }
    }
}
