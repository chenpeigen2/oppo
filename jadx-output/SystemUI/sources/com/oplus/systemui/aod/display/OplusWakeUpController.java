package com.oplus.systemui.aod.display;

import android.content.Context;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.android.systemui.keyguard.OplusCommonSensorEx;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.receiver.AodHideReceiver;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWakeUpController {
    public static final Companion Companion = new Companion();
    public static final String PROP_DEBUG = "debug.aod.wakebyclick";
    public static final String PROP_FIRST_API_LEVEL = "ro.product.first_api_level";
    private static final String TAG = "OplusWakeUpController";
    private static volatile OplusWakeUpController instance;
    public boolean amdMovingChanged;
    private final SensorEventListener amdSensorListener;
    private final Runnable amdWakeTask;
    private AodSingleClickWakeUpCallback aodBlackClickWakeUpGestureCallback;
    private final ConcurrentHashMap<Integer, OplusWakeUpCallback> callbacks = new ConcurrentHashMap<>();
    private Context context;
    private Handler handler;
    public volatile boolean hasAMDRegistered;
    public volatile boolean hasOriRegistered;
    public volatile boolean hasProxRegistered;
    public boolean hasRegistered;
    private final IReceiverListener hideByTimeoutReceiver;
    public boolean isEnableTap;
    public volatile boolean isUpsideDown;
    private volatile Boolean lastReportedUpsideDown;
    private final Runnable mDelayAmdSensorTask;
    public boolean motionMoving;
    private Sensor orientationSensor;
    private final OplusWakeUpController$orientationSensorListener$1 orientationSensorListener;
    private final SensorEventListener proxSensorListener;
    private final ProximityTask proximityChangeTask;
    public volatile boolean proximityNear;
    public boolean proximityNearEvent;
    public volatile long proximityNearWhileTiltTime;
    public long regTime;
    private SensorManager sensorManager;
    private final SensorEventListener tiltSensorListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodSingleClickWakeUpCallback extends OplusBlackScreenGestureCallback {
        public static final Companion Companion = new Companion();
        private static final Rect rect = new Rect(0, 0, 60000, 60000);
        private final Context mContext;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes8.dex */
        public final class Companion {
        }

        public AodSingleClickWakeUpCallback(Context context) {
            this.mContext = context;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public Rect getCallbackRect() {
            return rect;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isEnable() {
            return true;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isSupportGesture(int i) {
            return i == 16 || i == 23;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            Companion companion = OplusWakeUpController.Companion;
            if (!companion.getInstance(this.mContext).isUpsideDown) {
                companion.getInstance(this.mContext).notifyWakeUpCallback(0);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusWakeUpController-->ignore click when upsideDown");
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onGesture(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            if (oplusBlackScreenGestureEvent.getGesture() == 1) {
                onDoubleClick(oplusBlackScreenGestureEvent);
            } else if (oplusBlackScreenGestureEvent.getGesture() == 16) {
                onClick(oplusBlackScreenGestureEvent);
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusWakeUpController getInstance(Context context) {
            OplusWakeUpController oplusWakeUpController;
            OplusWakeUpController oplusWakeUpController2 = OplusWakeUpController.instance;
            if (oplusWakeUpController2 != null) {
                return oplusWakeUpController2;
            }
            synchronized (this) {
                oplusWakeUpController = OplusWakeUpController.instance;
                if (oplusWakeUpController == null) {
                    oplusWakeUpController = new OplusWakeUpController(context);
                    OplusWakeUpController.instance = oplusWakeUpController;
                }
            }
            return oplusWakeUpController;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProximityTask implements Runnable {
        public boolean near;
        public /* synthetic */ OplusWakeUpController this$0;

        public final boolean getNear() {
            return this.near;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BluetoothUtils$$ExternalSyntheticOutline0.m("mProximityChangeTask: mProximityNear= ", OplusWakeUpController.TAG, this.near);
            this.this$0.proximityNear = this.near;
            this.this$0.notifyProxCallback();
        }

        public final void setNear(boolean z) {
            this.near = z;
        }
    }

    public OplusWakeUpController(Context context) {
        Looper looper;
        this.context = context;
        ProximityTask proximityTask = new ProximityTask();
        proximityTask.this$0 = this;
        VarHandle.storeStoreFence();
        this.proximityChangeTask = proximityTask;
        OplusWakeUpController$amdWakeTask$1 oplusWakeUpController$amdWakeTask$1 = new OplusWakeUpController$amdWakeTask$1(0);
        oplusWakeUpController$amdWakeTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.amdWakeTask = oplusWakeUpController$amdWakeTask$1;
        OplusWakeUpController$amdWakeTask$1 oplusWakeUpController$amdWakeTask$12 = new OplusWakeUpController$amdWakeTask$1(1);
        oplusWakeUpController$amdWakeTask$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDelayAmdSensorTask = oplusWakeUpController$amdWakeTask$12;
        this.proximityNearWhileTiltTime = -1L;
        OplusWakeUpController$amdSensorListener$1 oplusWakeUpController$amdSensorListener$1 = new OplusWakeUpController$amdSensorListener$1(1);
        oplusWakeUpController$amdSensorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.proxSensorListener = oplusWakeUpController$amdSensorListener$1;
        this.regTime = -1L;
        OplusWakeUpController$amdSensorListener$1 oplusWakeUpController$amdSensorListener$12 = new OplusWakeUpController$amdSensorListener$1(0);
        oplusWakeUpController$amdSensorListener$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.amdSensorListener = oplusWakeUpController$amdSensorListener$12;
        OplusWakeUpController$amdSensorListener$1 oplusWakeUpController$amdSensorListener$13 = new OplusWakeUpController$amdSensorListener$1(2);
        oplusWakeUpController$amdSensorListener$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.tiltSensorListener = oplusWakeUpController$amdSensorListener$13;
        OplusWakeUpController$hideByTimeoutReceiver$1 oplusWakeUpController$hideByTimeoutReceiver$1 = new OplusWakeUpController$hideByTimeoutReceiver$1();
        oplusWakeUpController$hideByTimeoutReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hideByTimeoutReceiver = oplusWakeUpController$hideByTimeoutReceiver$1;
        OplusWakeUpController$orientationSensorListener$1 oplusWakeUpController$orientationSensorListener$1 = new OplusWakeUpController$orientationSensorListener$1();
        oplusWakeUpController$orientationSensorListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.orientationSensorListener = oplusWakeUpController$orientationSensorListener$1;
        HandlerThread workerThread = KeyguardFingerprintUtils.getWorkerThread();
        this.handler = (workerThread == null || (looper = workerThread.getLooper()) == null) ? null : new Handler(looper);
        this.isEnableTap = true;
        Object systemService = this.context.getSystemService("sensor");
        this.sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
    }

    private final int getMotionSensorType() throws NoSuchFieldException, ClassNotFoundException {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isPlatformMTK()) {
            return 33171026;
        }
        try {
            Class<?> cls = Class.forName("android.hardware.Sensor");
            Field field = cls.getField("TYPE_OPLUS_AMD");
            field.setAccessible(true);
            return field.getInt(cls);
        } catch (ClassNotFoundException e) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getMotionSensorType ", e.getMessage(), TAG);
            return 65612;
        } catch (IllegalAccessException e2) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getMotionSensorType ", e2.getMessage(), TAG);
            return 65612;
        } catch (NoSuchFieldException e3) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("getMotionSensorType ", e3.getMessage(), TAG);
            return 65612;
        }
    }

    public final void addWakeUpCallback(int i, OplusWakeUpCallback oplusWakeUpCallback) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "addWakeUpCallback = "), null, 8);
        this.callbacks.put(Integer.valueOf(i), oplusWakeUpCallback);
        if (this.isEnableTap) {
            setHideAlarm();
        }
        if (this.proximityNear) {
            notifyProxCallback();
        }
        notifyOrientationCallback(Intrinsics.areEqual(this.lastReportedUpsideDown, Boolean.TRUE));
    }

    public final Context getContext() {
        return this.context;
    }

    public final boolean getMoving() {
        return this.motionMoving;
    }

    public final boolean getProxNear() {
        return this.proximityNear;
    }

    public final boolean getProxNearForLuxAod() {
        return this.proximityNearEvent;
    }

    public final long getProximityNearWhileTiltTime() {
        long j = this.proximityNearWhileTiltTime;
        this.proximityNearWhileTiltTime = -1L;
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyAMDCallback() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.OplusWakeUpController.notifyAMDCallback():void");
    }

    public final void notifyHideCallback() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyHideCallback", null, 8);
        Iterator<Map.Entry<Integer, OplusWakeUpCallback>> it = this.callbacks.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onHide();
        }
    }

    public final void notifyOrientationCallback(boolean z) {
        this.isUpsideDown = z;
        OplusWakeUpCallback oplusWakeUpCallback = this.callbacks.get(1);
        if (oplusWakeUpCallback != null) {
            oplusWakeUpCallback.onOriChanged(z);
        }
    }

    public final void notifyProxCallback() {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "notifyProxCallback", null, 8);
        Iterator<Map.Entry<Integer, OplusWakeUpCallback>> it = this.callbacks.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onProx(this.proximityNear);
        }
        if (this.proximityNear) {
            return;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSidefps()) {
            AodData aodData = AodData.getInstance(this.context);
            if (aodData.isAodEnable() && !aodData.mAodIsInShow && aodData.mHideFromReset) {
                return;
            }
        }
        setHideAlarm();
    }

    public final void notifyWakeUpCallback(int i) {
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "notifyWakeUpCallback type "), null, 8);
        if (this.proximityNear) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "OplusWakeUpController-->reject wakeup while near");
            }
            this.proximityNearWhileTiltTime = System.currentTimeMillis();
        }
        Iterator<Map.Entry<Integer, OplusWakeUpCallback>> it = this.callbacks.entrySet().iterator();
        while (it.hasNext()) {
            OplusWakeUpCallback value = it.next().getValue();
            if (value != null) {
                value.onWakeUp(i);
            }
        }
        if (this.isEnableTap) {
            setHideAlarm();
        } else {
            AodUpdateManager.getInstance(this.context).cancelHideAlarm();
        }
        AODDisplayUtil.getInstance(this.context).releaseWakeLock(3);
    }

    public final void registerAMDSensor() {
        if (this.hasAMDRegistered) {
            return;
        }
        this.regTime = System.currentTimeMillis();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            sensorManager.registerListener(this.amdSensorListener, sensorManager.getDefaultSensor(getMotionSensorType(), true), 3, this.handler);
        }
        this.hasAMDRegistered = true;
    }

    public final void registerProximitySensor() {
        if (this.hasProxRegistered) {
            return;
        }
        Sensor gestureProximityTypeSensor = ((OplusCommonSensorEx) DependencyEx.sDependency.getDependency(OplusCommonSensorEx.class)).getGestureProximityTypeSensor();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager != null) {
            SensorEventListener sensorEventListener = this.proxSensorListener;
            if (gestureProximityTypeSensor == null) {
                gestureProximityTypeSensor = sensorManager.getDefaultSensor(8);
            }
            sensorManager.registerListener(sensorEventListener, gestureProximityTypeSensor, 3, this.handler);
        }
        this.hasProxRegistered = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void registerWakeUpMonitor() {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.OplusWakeUpController.registerWakeUpMonitor():void");
    }

    public final void removeWakeUpCallback(int i) {
        this.callbacks.remove(Integer.valueOf(i));
    }

    public final void setContext(Context context) {
        this.context = context;
    }

    public final void setEnableTap(boolean z) {
        this.isEnableTap = z;
    }

    public final void setHideAlarm() {
        AodUpdateManager.getInstance(this.context).setHideAlarm();
    }

    public final void unregisterAMDSensor() {
        Handler handler;
        if (this.hasAMDRegistered) {
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isDisableAodAlwaysOnDisplayMode() && (handler = this.handler) != null) {
                handler.removeCallbacks(this.mDelayAmdSensorTask);
            }
        }
        if (this.hasAMDRegistered) {
            this.regTime = -1L;
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.amdSensorListener);
            }
            Handler handler2 = this.handler;
            if (handler2 != null) {
                handler2.removeCallbacks(this.amdWakeTask);
            }
            this.motionMoving = false;
            this.hasAMDRegistered = false;
        }
    }

    public final void unregisterProximitySensor() {
        if (this.hasProxRegistered) {
            SensorManager sensorManager = this.sensorManager;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this.proxSensorListener);
            }
            Handler handler = this.handler;
            if (handler != null) {
                handler.removeCallbacks(this.proximityChangeTask);
            }
            this.proximityChangeTask.setNear(false);
            this.proximityNear = false;
            this.hasProxRegistered = false;
        }
    }

    public final void unregisterWakeUpMonitor() {
        SensorManager sensorManager;
        SensorManager sensorManager2;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unregisterWakeUpMonitor", null, 8);
        if (!this.hasRegistered) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "no need to unregisterWakeUpMonitor", null, 8);
            return;
        }
        AodHideReceiver.getInstance().removeListener(this.hideByTimeoutReceiver);
        AodHideReceiver.getInstance().unregister(this.context);
        if (this.isEnableTap) {
            AodSingleClickWakeUpCallback aodSingleClickWakeUpCallback = this.aodBlackClickWakeUpGestureCallback;
            if (aodSingleClickWakeUpCallback != null) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll().unregisterBlackScreenGestureCallback(aodSingleClickWakeUpCallback);
                this.aodBlackClickWakeUpGestureCallback = null;
            }
            AodFeatureOption.INSTANCE.getClass();
            if (!AodFeatureOption.isLcdScreenAodModeSupport() && (sensorManager2 = this.sensorManager) != null) {
                sensorManager2.unregisterListener(this.tiltSensorListener);
            }
        } else {
            unregisterAMDSensor();
        }
        unregisterProximitySensor();
        if (this.hasOriRegistered) {
            if (this.orientationSensor != null && (sensorManager = this.sensorManager) != null) {
                sensorManager.unregisterListener(this.orientationSensorListener);
            }
            this.hasOriRegistered = false;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unregisterOrientationListener", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("return unregisterOrientationListener : hasOriRegistered =  ", this.hasOriRegistered), null, 8);
        }
        this.callbacks.clear();
        AodUpdateManager.getInstance(this.context).cancelHideAlarm();
        this.hasRegistered = false;
    }
}
