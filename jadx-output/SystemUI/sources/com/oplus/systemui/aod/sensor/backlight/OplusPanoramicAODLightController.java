package com.oplus.systemui.aod.sensor.backlight;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.display.OplusDisplayManager;
import android.util.Log;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.DeviceLightUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.utils.AodScreenBrightnessObserver;
import com.oplus.systemui.qs.impl.OplusBrightnessControllerExImpl;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusPanoramicAODLightController extends OplusAODLightController {
    private static final String PANORAMIC_AOD_BACKLIGHT_ANIM_SCREEN_STATE_TAG = "PanoramicAodBackLightAnim";
    public static int backLightDuration = 0;
    public static volatile int curBrightnessLevel = -1;
    public static volatile float curBrightnessNit = 0.0f;
    public static volatile float curScreenBrightness = 150.0f;
    public static boolean hasSetPanoramicAodRate = false;
    public static volatile boolean isLightSensorRegistered = false;
    public static float lastQsBrightnessLevel = 0.0f;
    public static float lastSysBrightnessLevel = 0.0f;
    public static volatile float limitNitWhenEnterNonLocalHbmPanoramicAod = 0.0f;
    public static volatile float limitNitWhenLeaveNonLocalHbmPanoramicAod = 0.0f;
    public static volatile float screenBrightnessLevel = 1500.0f;
    public static volatile float screenBrightnessNit;
    private final Lazy aodBrightnessNit$delegate;
    private final SensorEventListener brightnessSensorListenerForPanoramicAOD;
    public int delaySettingBrightnessJob;
    private final CoroutineScope delaySettingBrightnessTask;
    public int dozeBrightnessLuxRank;
    public boolean isFirstDozeBrightness;
    public boolean isLuxAodUpdated;
    public boolean lastProxState;
    public int lightSensorUpdateValue;
    private final Context notificationShadeContext;
    public boolean qsBrightnessUpdated;
    public boolean sysBrightnessUpdated;
    public boolean waitDelayFinish;
    public static final Companion Companion = new Companion();
    public static final float maxScreenBrightness = OplusDisplayManager.getInstance().getNormalMaxDisplayBrightness(0);
    private static final float[] DEFAULT_AOD_BRIGHTNESS_NIT = {6.0f, 42.0f, 53.0f, 61.0f, 64.0f, 68.0f, 76.0f, 82.0f, 90.0f, 97.0f, 104.0f, 112.0f, 119.0f, 127.0f, 131.0f, 140.0f, 144.0f, 152.0f, 158.0f, 166.0f, 171.0f, 209.0f, 249.0f, 294.0f, 305.0f, 323.0f};
    private static final ArrayList<Float> AOD_LUX_LEVEL = new ArrayList<>(CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(25.0f), Float.valueOf(100.0f), Float.valueOf(200.0f), Float.valueOf(300.0f), Float.valueOf(400.0f), Float.valueOf(500.0f), Float.valueOf(600.0f), Float.valueOf(700.0f), Float.valueOf(800.0f), Float.valueOf(900.0f), Float.valueOf(1000.0f), Float.valueOf(1100.0f), Float.valueOf(1200.0f), Float.valueOf(1300.0f), Float.valueOf(1400.0f), Float.valueOf(1500.0f), Float.valueOf(1600.0f), Float.valueOf(1700.0f), Float.valueOf(1800.0f), Float.valueOf(1900.0f), Float.valueOf(2000.0f), Float.valueOf(2500.0f), Float.valueOf(3000.0f), Float.valueOf(3500.0f), Float.valueOf(4000.0f), Float.valueOf(5000.0f)));

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ArrayList<Float> getAOD_LUX_LEVEL() {
            return OplusPanoramicAODLightController.AOD_LUX_LEVEL;
        }

        public final int getBackLightDuration() {
            return OplusPanoramicAODLightController.backLightDuration;
        }

        public final int getCurBrightnessLevel() {
            return OplusPanoramicAODLightController.curBrightnessLevel;
        }

        public final float getCurBrightnessNit() {
            return OplusPanoramicAODLightController.curBrightnessNit;
        }

        public final float getCurScreenBrightness() {
            return OplusPanoramicAODLightController.curScreenBrightness;
        }

        public final float getCurrentBrightnessNit() {
            return getCurBrightnessNit();
        }

        public final float getLimitNitEnterNonLocalHbmPanoramicAod() {
            return getLimitNitWhenEnterNonLocalHbmPanoramicAod();
        }

        public final float getLimitNitLeaveNonLocalHbmPanoramicAod() {
            return getLimitNitWhenLeaveNonLocalHbmPanoramicAod();
        }

        public final float getLimitNitWhenEnterNonLocalHbmPanoramicAod() {
            return OplusPanoramicAODLightController.limitNitWhenEnterNonLocalHbmPanoramicAod;
        }

        public final float getLimitNitWhenLeaveNonLocalHbmPanoramicAod() {
            return OplusPanoramicAODLightController.limitNitWhenLeaveNonLocalHbmPanoramicAod;
        }

        public final float getMaxScreenBrightness() {
            return OplusPanoramicAODLightController.maxScreenBrightness;
        }

        public final float getScreenBrightnessLevel() {
            return OplusPanoramicAODLightController.screenBrightnessLevel;
        }

        public final float getScreenBrightnessNit() {
            return OplusPanoramicAODLightController.screenBrightnessNit;
        }

        public final int getSystemLevel() {
            return (int) systemLevelToAodLevel(getScreenBrightnessLevel());
        }

        public final float getSystemNit() {
            return getScreenBrightnessNit();
        }

        public final void setBackLightDuration(int i) {
            OplusPanoramicAODLightController.backLightDuration = i;
        }

        public final void setCurBrightnessLevel(int i) {
            OplusPanoramicAODLightController.curBrightnessLevel = i;
        }

        public final void setCurBrightnessNit(float f) {
            OplusPanoramicAODLightController.curBrightnessNit = f;
        }

        public final void setCurScreenBrightness(float f) {
            OplusPanoramicAODLightController.curScreenBrightness = f;
        }

        public final void setLimitNitWhenEnterNonLocalHbmPanoramicAod(float f) {
            OplusPanoramicAODLightController.limitNitWhenEnterNonLocalHbmPanoramicAod = f;
        }

        public final void setLimitNitWhenLeaveNonLocalHbmPanoramicAod(float f) {
            OplusPanoramicAODLightController.limitNitWhenLeaveNonLocalHbmPanoramicAod = f;
        }

        public final void setScreenBrightnessLevel(float f) {
            OplusPanoramicAODLightController.screenBrightnessLevel = f;
        }

        public final void setScreenBrightnessNit(float f) {
            OplusPanoramicAODLightController.screenBrightnessNit = f;
        }

        public final void setSystemLevel(float f) {
            setScreenBrightnessLevel(f);
            setCurScreenBrightness(systemLevelToAodLevel(f));
        }

        public final void setSystemNit(float f) {
            setScreenBrightnessNit(f);
        }

        public final float systemLevelToAodLevel(float f) {
            return (f * 255.0f) / getMaxScreenBrightness();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.sensor.backlight.OplusPanoramicAODLightController$onAodLightSensorChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SensorEvent $event;
        public /* synthetic */ OplusPanoramicAODLightController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusPanoramicAODLightController.super.onAodLightSensorChanged(this.$event);
            if (!AodData.getInstance(this.this$0.getContext()).mAodIsInShow) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODLightController-->onAodLightSensorChanged, aod is in show");
                    return;
                }
                return;
            }
            if (!AODDisplayUtil.getInstance(this.this$0.getContext()).isPanoramicProcessType()) {
                LogUtil.w$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "invalid aod backlight status!!!", null, 8);
                return;
            }
            boolean proxNearForLuxAod = OplusWakeUpController.Companion.getInstance(this.this$0.getContext()).getProxNearForLuxAod();
            OplusPanoramicAODLightController oplusPanoramicAODLightController = this.this$0;
            boolean z = oplusPanoramicAODLightController.lastProxState && !proxNearForLuxAod;
            if (z) {
                OplusPanoramicAODLightController.access$setDelayedBrightness(oplusPanoramicAODLightController);
            }
            OplusPanoramicAODLightController oplusPanoramicAODLightController2 = this.this$0;
            if (oplusPanoramicAODLightController2.waitDelayFinish || z || proxNearForLuxAod) {
                SensorEvent sensorEvent = this.$event;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    float f = sensorEvent.values[0];
                    boolean z2 = oplusPanoramicAODLightController2.waitDelayFinish;
                    StringBuilder sb = new StringBuilder("skip setting brightness ");
                    sb.append(f);
                    sb.append(" while waiting latest brightness event. reasons: waitDelayFinish=");
                    sb.append(z2);
                    sb.append(", proxStateChanged=");
                    Log.d("SystemUi--Aod", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", curProxState=", "OplusAODLightController-->", sb, z, proxNearForLuxAod));
                }
            } else {
                oplusPanoramicAODLightController2.setDozeBrightness(this.$event);
            }
            this.this$0.lastProxState = proxNearForLuxAod;
        }
    }

    public static float[] $r8$lambda$Lrtd0ER4hvLOF6ghBlhdpL9CQ5A(OplusPanoramicAODLightController oplusPanoramicAODLightController) throws Resources.NotFoundException {
        try {
            int[] intArray = oplusPanoramicAODLightController.getContext().getResources().getIntArray(R.array.config_panoramic_aod_brightness_nit);
            intArray.getClass();
            if (intArray.length < 26) {
                LogUtil.w$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(intArray.length, "config_panoramic_aod_brightness_nit size=", " < AOD_LEVEL_MAX=26, fallback to default."), null, 8);
                return DEFAULT_AOD_BRIGHTNESS_NIT;
            }
            float[] fArr = new float[26];
            for (int i = 0; i < 26; i++) {
                fArr[i] = intArray[i];
            }
            return fArr;
        } catch (Resources.NotFoundException unused) {
            LogUtil.w$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "loadAodBrightnessNitFromRes failed, fallback to default.", null, 8);
            return DEFAULT_AOD_BRIGHTNESS_NIT;
        }
    }

    public OplusPanoramicAODLightController(Context context) {
        super(context);
        this.delaySettingBrightnessTask = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        this.isFirstDozeBrightness = true;
        NotificationShadeWindowView notificationShadeWindowView = ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView();
        this.notificationShadeContext = notificationShadeWindowView != null ? notificationShadeWindowView.getContext() : null;
        if (!hasSetPanoramicAodRate) {
            AbsSettingsValueProxy.setSecureIntValue(context, "panoramic_aod_rate", 2000);
            hasSetPanoramicAodRate = true;
        }
        AodScreenBrightnessObserver.Companion companion = AodScreenBrightnessObserver.Companion;
        companion.getClass();
        if (AodScreenBrightnessObserver.instance == null) {
            companion.register(context, getHandler());
        }
        OplusPanoramicAODLightController$$ExternalSyntheticLambda0 oplusPanoramicAODLightController$$ExternalSyntheticLambda0 = new OplusPanoramicAODLightController$$ExternalSyntheticLambda0();
        oplusPanoramicAODLightController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodBrightnessNit$delegate = LazyKt__LazyJVMKt.lazy(oplusPanoramicAODLightController$$ExternalSyntheticLambda0);
        OplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1 oplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1 = new OplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1();
        oplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1.$context = context;
        oplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.brightnessSensorListenerForPanoramicAOD = oplusPanoramicAODLightController$brightnessSensorListenerForPanoramicAOD$1;
    }

    public static final void access$calculateBrightness(OplusPanoramicAODLightController oplusPanoramicAODLightController, float f, boolean z) {
        int size;
        ArrayList<Float> arrayList = AOD_LUX_LEVEL;
        int size2 = arrayList.size() - 1;
        boolean z2 = false;
        z2 = false;
        if (f >= ((Number) OpaqueKey$$ExternalSyntheticOutline0.m(arrayList, 1)).floatValue()) {
            size = arrayList.size() - 1;
        } else if (f < arrayList.get(0).floatValue()) {
            size = 0;
        } else {
            for (int i = 0; i < size2; i++) {
                ArrayList<Float> arrayList2 = AOD_LUX_LEVEL;
                if (f >= arrayList2.get(i).floatValue() && f < arrayList2.get(i + 1).floatValue()) {
                    size = i;
                    break;
                }
            }
            size = 0;
        }
        oplusPanoramicAODLightController.dozeBrightnessLuxRank = size;
        if (z) {
            if (size > 18) {
                size = 18;
            }
            oplusPanoramicAODLightController.dozeBrightnessLuxRank = size;
            if (size >= 18 && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODLightController-->setDozeBrightness, limit max level 18.");
            }
        }
        OplusPanoramicAODLightController$calculateBrightness$3 oplusPanoramicAODLightController$calculateBrightness$3 = new OplusPanoramicAODLightController$calculateBrightness$3(z2 ? 1 : 0);
        oplusPanoramicAODLightController$calculateBrightness$3.this$0 = oplusPanoramicAODLightController;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(oplusPanoramicAODLightController$calculateBrightness$3);
        int i2 = oplusPanoramicAODLightController.dozeBrightnessLuxRank;
        curBrightnessNit = (1 > i2 || i2 >= 26) ? i2 >= 26 ? oplusPanoramicAODLightController.getAodBrightnessNit()[25] : oplusPanoramicAODLightController.getAodBrightnessNit()[0] : oplusPanoramicAODLightController.getAodBrightnessNit()[i2];
        curBrightnessNit /= 1.6f;
        curBrightnessLevel = OplusDisplayManager.getInstance().getBacklightFromNit(0, curBrightnessNit);
        SmoothTransitionController.Companion.getClass();
        if (SmoothTransitionController.isScreenON && AODDisplayUtil.getInstance(oplusPanoramicAODLightController.getContext()).getOriginalSleepReason() != 2) {
            z2 = true;
        }
        curScreenBrightness = z2 ? oplusPanoramicAODLightController.getScreenBrightnessLevelAutomatic() : oplusPanoramicAODLightController.getCurrentScreenLevel();
        if (curBrightnessLevel > curScreenBrightness) {
            float f2 = curScreenBrightness;
            int i3 = curBrightnessLevel;
            curBrightnessLevel = (int) curScreenBrightness;
            Companion companion = Companion;
            curBrightnessNit = companion.getSystemNit();
            if (curBrightnessLevel < curBrightnessNit) {
                curBrightnessLevel = companion.getSystemLevel();
            }
            LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("adjustBrightnessLevel, shouldRefCurrentScreenBrightness= ", i3, ", brightness level =", " > ", z2), f2, " (nit = ", curBrightnessNit, ")"), null, 8);
        }
        if (curBrightnessLevel == 0) {
            curBrightnessLevel = 1;
        }
    }

    public static final void access$setDelayedBrightness(OplusPanoramicAODLightController oplusPanoramicAODLightController) {
        if (oplusPanoramicAODLightController.delaySettingBrightnessJob == 0) {
            oplusPanoramicAODLightController.waitDelayFinish = true;
            BuildersKt.launch$default(oplusPanoramicAODLightController.delaySettingBrightnessTask, null, null, new OplusPanoramicAODLightController$setDelayedBrightness$1(oplusPanoramicAODLightController, null), 3);
        }
    }

    public static final void access$setScreenBrightness(OplusPanoramicAODLightController oplusPanoramicAODLightController) {
        if (oplusPanoramicAODLightController.notificationShadeContext != null) {
            OplusPanoramicAODLightController$calculateBrightness$3 oplusPanoramicAODLightController$calculateBrightness$3 = new OplusPanoramicAODLightController$calculateBrightness$3(2);
            oplusPanoramicAODLightController$calculateBrightness$3.this$0 = oplusPanoramicAODLightController;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(oplusPanoramicAODLightController$calculateBrightness$3);
            AODDisplayUtil.getInstance(oplusPanoramicAODLightController.notificationShadeContext).setDozeScreenBrightness(curBrightnessNit, curBrightnessLevel);
        }
    }

    private final float[] getAodBrightnessNit() {
        return (float[]) this.aodBrightnessNit$delegate.getValue();
    }

    public static final float getCurrentBrightnessNit() {
        return Companion.getCurrentBrightnessNit();
    }

    public static final float getLimitNitEnterNonLocalHbmPanoramicAod() {
        return Companion.getLimitNitEnterNonLocalHbmPanoramicAod();
    }

    public static final float getLimitNitLeaveNonLocalHbmPanoramicAod() {
        return Companion.getLimitNitLeaveNonLocalHbmPanoramicAod();
    }

    public static final int getSystemLevel() {
        return Companion.getSystemLevel();
    }

    public static final float getSystemNit() {
        return Companion.getSystemNit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDozeAndHoldWakeLockForPanoramicAodBacklightAnim(int i) {
        AODDisplayUtil.getInstance(getContext()).requestScreenState(1, i, PANORAMIC_AOD_BACKLIGHT_ANIM_SCREEN_STATE_TAG);
    }

    public static final void setSystemLevel(float f) {
        Companion.setSystemLevel(f);
    }

    public static final void setSystemNit(float f) {
        Companion.setSystemNit(f);
    }

    public final int aodLuxToLevel(int i) {
        if (i < 0 || i > 26) {
            return -1;
        }
        return OplusDisplayManager.getInstance().getBacklightFromNit(0, getAodBrightnessNit()[i] / 1.6f);
    }

    public final float aodLuxToNit(int i) {
        return getAodBrightnessNit()[i] / 1.6f;
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public final void cancelBrightnessAnimation() {
        AODDisplayUtil.getInstance(getContext()).removeScreenStateVirtualClient(PANORAMIC_AOD_BACKLIGHT_ANIM_SCREEN_STATE_TAG);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public final void cancelDelayRegisTask() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "OplusAODLightController-->delaySettingBrightnessTask cancel!!");
        }
        CoroutineScope coroutineScope = this.delaySettingBrightnessTask;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel(coroutineScope, null);
        }
    }

    public final float getCurrentScreenLevel() {
        float f;
        Companion companion = Companion;
        float fSystemLevelToAodLevel = companion.systemLevelToAodLevel(screenBrightnessLevel);
        float fSystemLevelToAodLevel2 = companion.systemLevelToAodLevel(OplusBrightnessControllerExImpl.Companion.getLightControllerBrightness());
        if (!Float.isNaN(fSystemLevelToAodLevel2) && lastQsBrightnessLevel != fSystemLevelToAodLevel2) {
            this.qsBrightnessUpdated = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusAODLightController-->".concat("qsBrightnessUpdated：" + this.qsBrightnessUpdated + ", qsBrightness= " + fSystemLevelToAodLevel2));
            }
        }
        if (this.qsBrightnessUpdated) {
            f = fSystemLevelToAodLevel2;
        } else {
            if (!Float.isNaN(fSystemLevelToAodLevel) && lastSysBrightnessLevel != fSystemLevelToAodLevel) {
                this.sysBrightnessUpdated = true;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "OplusAODLightController-->".concat("sysBrightnessUpdated：" + this.sysBrightnessUpdated + ", sysBrightness= " + fSystemLevelToAodLevel));
                }
            }
            f = fSystemLevelToAodLevel;
        }
        lastQsBrightnessLevel = fSystemLevelToAodLevel2;
        lastSysBrightnessLevel = fSystemLevelToAodLevel;
        return f;
    }

    public final float getScreenBrightnessLevelAutomatic() {
        float currentScreenBrightness = OplusDisplayManager.getInstance().getCurrentScreenBrightness(0);
        Companion companion = Companion;
        companion.setSystemLevel(currentScreenBrightness);
        new OplusAODLightController(getContext());
        companion.setSystemNit(OplusDisplayManager.getInstance().getNitFromBrightness(0, currentScreenBrightness));
        return companion.systemLevelToAodLevel(currentScreenBrightness);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public void onAodLightSensorChanged(SensorEvent sensorEvent) {
        OCDHandler handler = getHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$event = sensorEvent;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public void registerLightSensor(String str) {
        if (isLightSensorRegistered) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("registerAodLightSensor by ", str, "OplusAODLightController-->", "SystemUi--Aod");
        }
        DeviceLightUtils.registerLightSensor(getContext(), this.brightnessSensorListenerForPanoramicAOD);
        int i = 1;
        isLightSensorRegistered = true;
        boolean z = false;
        OplusAODLightController.Companion.setLightSensorUpdated(false);
        SmoothTransitionController.Companion.getClass();
        if (SmoothTransitionController.isScreenON && AODDisplayUtil.getInstance(getContext()).getOriginalSleepReason() != 2) {
            z = true;
        }
        if (z) {
            OplusPanoramicAODLightController$calculateBrightness$3 oplusPanoramicAODLightController$calculateBrightness$3 = new OplusPanoramicAODLightController$calculateBrightness$3(i);
            oplusPanoramicAODLightController$calculateBrightness$3.this$0 = this;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(oplusPanoramicAODLightController$calculateBrightness$3);
        }
        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "preloadAutomaticBrightness::shouldRefCurrentScreenBrightness=" + z + ", current screenBrightness = " + curScreenBrightness, null, 8);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public final void registerLuxAodSensorImpl(boolean z) {
        SensorManager sensorManager;
        WeakReference<SensorManager> sensorManager2;
        SensorManager sensorManager3;
        Sensor luxAodSensor = getLuxAodSensor(z);
        if (luxAodSensor == null) {
            LogUtil.w$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "registerLuxAodSensorImpl, get sensor error!", null, 8);
            return;
        }
        if (this.isRegistered && (sensorManager2 = getSensorManager()) != null && (sensorManager3 = sensorManager2.get()) != null) {
            sensorManager3.unregisterListener(getAodLuxSensorEventListener());
        }
        WeakReference<SensorManager> sensorManager4 = getSensorManager();
        if (sensorManager4 != null && (sensorManager = sensorManager4.get()) != null) {
            sensorManager.registerListener(getAodLuxSensorEventListener(), luxAodSensor, 2);
        }
        setRegistered(true);
        LogUtil.i$default(LogUtil.TAG_AOD, OplusAODLightController.TAG, "registerLuxAodSensorImpl, register:" + z + ", rate:2, luxSensor:" + luxAodSensor, null, 8);
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public void setDozeBrightness(SensorEvent sensorEvent) {
        this.isLuxAodUpdated = true;
        registerLightSensor("Lux_Aod");
    }

    @Override // com.oplus.systemui.aod.sensor.backlight.OplusAODLightController
    public void unregisterLightSensor(String str) {
        if (isLightSensorRegistered) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("unregisterAodLightSensor by ", str, "OplusAODLightController-->", "SystemUi--Aod");
            }
            Context context = getContext();
            SensorEventListener sensorEventListener = this.brightnessSensorListenerForPanoramicAOD;
            if (context != null && sensorEventListener != null) {
                if (DeviceLightUtils.sSensorManager == null) {
                    DeviceLightUtils.sSensorManager = (SensorManager) context.getSystemService("sensor");
                }
                DeviceLightUtils.sSensorManager.unregisterListener(sensorEventListener);
            }
            isLightSensorRegistered = false;
        }
    }
}
