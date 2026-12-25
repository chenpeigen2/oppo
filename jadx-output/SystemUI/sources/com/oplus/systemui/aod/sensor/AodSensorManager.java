package com.oplus.systemui.aod.sensor;

import android.content.Context;
import android.database.ContentObserver;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplus.systemui.aod.display.OplusWakeUpCallback;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.aod.receiver.AodHideReceiver;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.aod.mediapanel.AodMediaDataListener;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodSensorManager {
    public static final Uri DEVICE_ORIENTATION_URI = Settings.Global.getUriFor("debug_sysui_device_orientation");
    public static AodSensorManager sInstance;
    public static Handler sWorkerHandler;
    public OplusAODLightController mAodLightController;
    public final Context mContext;
    public final AnonymousClass2 mDisplayStateListener;
    public boolean mHasRegisterHideBroadcast;
    public final AodSensorManager$$ExternalSyntheticLambda0 mHideAodReceiver;
    public boolean mIsLastUpsideDown;
    public boolean mIsMediaPlaying;
    public boolean mIsOrientationDebugOpen;
    public final LightSensorListener mLightSensorListener;
    public final MediaListener mMediaListener;
    public final NotifyAodShowRunnable mNotifyAodClockRunnable;
    public final NotifyAodShowRunnable mNotifyAodShowRunnable;
    public final NotifyBrightnessStateRunnable mNotifyBrightnessRunnable;
    public boolean mProximityNear;
    public boolean mRegistered;
    public final SensorManager mSensorManager;
    public int mUpsideDownTimeOutState;
    public final AnonymousClass1 wakeUpCallback;
    public final OrientationObserver mOrientationObserver = new OrientationObserver();
    public boolean mNeedOrientationListener = false;
    public volatile boolean mLightSensorRegistered = false;
    public volatile boolean mIsLowBrightness = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.sensor.AodSensorManager$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 extends OplusWakeUpCallback {
        public /* synthetic */ AodSensorManager this$0;

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onHide() {
            Handler handler = AodSensorManager.sWorkerHandler;
            AodSensorManager$1$$ExternalSyntheticLambda0 aodSensorManager$1$$ExternalSyntheticLambda0 = new AodSensorManager$1$$ExternalSyntheticLambda0(0);
            aodSensorManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(aodSensorManager$1$$ExternalSyntheticLambda0);
        }

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onOriChanged(boolean z) {
            AodSensorManager aodSensorManager = this.this$0;
            if (!aodSensorManager.mNeedOrientationListener || aodSensorManager.mIsOrientationDebugOpen) {
                return;
            }
            AodSensorManager$1$$ExternalSyntheticLambda3 aodSensorManager$1$$ExternalSyntheticLambda3 = new AodSensorManager$1$$ExternalSyntheticLambda3(1);
            aodSensorManager$1$$ExternalSyntheticLambda3.f$0 = this;
            aodSensorManager$1$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(aodSensorManager$1$$ExternalSyntheticLambda3);
        }

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onProx(boolean z) {
            Handler handler = AodSensorManager.sWorkerHandler;
            AodSensorManager$1$$ExternalSyntheticLambda3 aodSensorManager$1$$ExternalSyntheticLambda3 = new AodSensorManager$1$$ExternalSyntheticLambda3(0);
            aodSensorManager$1$$ExternalSyntheticLambda3.f$0 = this;
            aodSensorManager$1$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            handler.post(aodSensorManager$1$$ExternalSyntheticLambda3);
        }

        @Override // com.oplus.systemui.aod.display.OplusWakeUpCallback
        public final void onWakeUp(int i) {
            if (!AodData.getInstance(this.this$0.mContext).mAodIsInShow) {
                String str = i != 0 ? i != 1 ? i != 2 ? "" : "key_aod_wake_by_amd_count" : "key_aod_wake_by_tilt_count" : "key_aod_wake_by_tap_count";
                if (!TextUtils.isEmpty(str)) {
                    AodSensorManager$1$$ExternalSyntheticLambda1 aodSensorManager$1$$ExternalSyntheticLambda1 = new AodSensorManager$1$$ExternalSyntheticLambda1();
                    aodSensorManager$1$$ExternalSyntheticLambda1.f$0 = this;
                    aodSensorManager$1$$ExternalSyntheticLambda1.f$1 = str;
                    VarHandle.storeStoreFence();
                    AodThreadUtil.runOnWorkThread(aodSensorManager$1$$ExternalSyntheticLambda1);
                }
            }
            Handler handler = AodSensorManager.sWorkerHandler;
            AodSensorManager$1$$ExternalSyntheticLambda0 aodSensorManager$1$$ExternalSyntheticLambda0 = new AodSensorManager$1$$ExternalSyntheticLambda0(1);
            aodSensorManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(aodSensorManager$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.sensor.AodSensorManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements BaseDisplayUtil.OplusDisplayStateListener {
        public /* synthetic */ AodSensorManager this$0;

        @Override // com.oplus.systemui.aod.display.BaseDisplayUtil.OplusDisplayStateListener
        public final void onDisplayChanged(int i) {
            AodSensorManager aodSensorManager = this.this$0;
            if (i == 1 || i == 2) {
                aodSensorManager.registerAodLuxSensor(false);
            } else if ((i == 3 || i == 4) && AodData.getInstance(aodSensorManager.mContext).isAodEnable()) {
                aodSensorManager.registerAodLuxSensor(true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class LightSensorListener extends SensorManagerWeakReferenceObject implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Optional<AodSensorManager> sensorManager = getSensorManager();
            AodSensorManager$LightSensorListener$$ExternalSyntheticLambda0 aodSensorManager$LightSensorListener$$ExternalSyntheticLambda0 = new AodSensorManager$LightSensorListener$$ExternalSyntheticLambda0();
            aodSensorManager$LightSensorListener$$ExternalSyntheticLambda0.f$0 = sensorEvent;
            VarHandle.storeStoreFence();
            sensorManager.ifPresent(aodSensorManager$LightSensorListener$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MediaListener implements MediaDataManager.Listener {
        public AodSensorManager mAodSensorManager;

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
            super.onCurrentActiveMediaChanged(str, mediaData);
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public final void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
            AodSensorManager.m10159$$Nest$monPlayStateChanged(this.mAodSensorManager, mediaData != null && Boolean.TRUE.equals(mediaData.isPlaying()));
        }

        @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
        public final void onMediaDataRemoved(String str, boolean z) {
            AodSensorManager.m10159$$Nest$monPlayStateChanged(this.mAodSensorManager, false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class NotifyAodShowRunnable implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public AodSensorManager mAodSensorManager;

        public /* synthetic */ NotifyAodShowRunnable(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    AodSensorManager aodSensorManager = this.mAodSensorManager;
                    if (aodSensorManager != null) {
                        AodData aodData = AodData.getInstance(aodSensorManager.mContext);
                        aodData.mMobileDisplayCount++;
                        if (LogUtil.getNormalDebug()) {
                            ClipboardOverlayView$$ExternalSyntheticOutline0.m(aodData.mMobileDisplayCount, LogUtil.TAG_AOD, "AodData", new StringBuilder("updateMobileDisplayCount: "));
                        }
                        aodData.mContext.getSharedPreferences("aod_prevent_burn_settings", 0).edit().putInt("aod_mobile_display_count", aodData.mMobileDisplayCount).apply();
                        AodSensorManager aodSensorManager2 = this.mAodSensorManager;
                        AodSensorManager.m10158$$Nest$mnotifyAODClock(aodSensorManager2, AodData.getInstance(aodSensorManager2.mContext).mIsTriggerByUser ? 4 : 5);
                        AodFeatureOption.INSTANCE.getClass();
                        if (!AodFeatureOption.isLcdScreenAodModeSupport()) {
                            AodManager aodManager = AodManager.getInstance(this.mAodSensorManager.mContext);
                            if (!aodManager.mOnNearState) {
                                AODDisplayUtil.getInstance(aodManager.mContext).releaseWakeLock(1);
                            }
                            StringBuilder sb = new StringBuilder("wakeLock isHeld: ");
                            PowerManager.WakeLock wakeLock = AODDisplayUtil.getInstance(aodManager.mContext).mWakelock;
                            sb.append(wakeLock != null && wakeLock.isHeld());
                            sb.append(",mOnNearState:");
                            ChildHelper$$ExternalSyntheticOutline0.m("AodManager", sb, aodManager.mOnNearState);
                            break;
                        }
                    }
                    break;
                default:
                    AodSensorManager aodSensorManager3 = this.mAodSensorManager;
                    if (aodSensorManager3 != null) {
                        AodSensorManager.m10158$$Nest$mnotifyAODClock(aodSensorManager3, !aodSensorManager3.mProximityNear ? 1 : 0);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class NotifyBrightnessStateRunnable extends SensorManagerWeakReferenceObject implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            getSensorManager().ifPresent(new AodSensorManager$NotifyBrightnessStateRunnable$$ExternalSyntheticLambda0());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class OrientationObserver extends ContentObserver {
        public OrientationObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "OrientationObserver onChange uri:" + uri);
            Uri uri2 = AodSensorManager.DEVICE_ORIENTATION_URI;
            if (uri2 == null || !uri2.equals(uri)) {
                return;
            }
            int i = Settings.Global.getInt(AodSensorManager.this.mContext.getContentResolver(), "debug_sysui_device_orientation", -100);
            AodSensorManager aodSensorManager = AodSensorManager.this;
            boolean z2 = false;
            aodSensorManager.mIsOrientationDebugOpen = i != -100;
            Context context = aodSensorManager.mContext;
            if (i >= 120 && i <= 240) {
                z2 = true;
            }
            AodSensorManager.m10160$$Nest$mupdateAodUpsideDown(aodSensorManager, context, z2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class SensorManagerWeakReferenceObject {
        public final WeakReference mSensorManager;

        public SensorManagerWeakReferenceObject(AodSensorManager aodSensorManager) {
            this.mSensorManager = new WeakReference(aodSensorManager);
        }

        public Optional<AodSensorManager> getSensorManager() {
            return Optional.ofNullable((AodSensorManager) this.mSensorManager.get());
        }
    }

    /* renamed from: -$$Nest$mnotifyAODClock, reason: not valid java name */
    public static void m10158$$Nest$mnotifyAODClock(AodSensorManager aodSensorManager, int i) {
        aodSensorManager.getClass();
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i, "notifyAODClock: state = ", LogUtil.TAG_AOD, "AodSensorManager");
        }
        OplusOSAodManager.getInstance().setAodNearState(i);
    }

    /* renamed from: -$$Nest$monPlayStateChanged, reason: not valid java name */
    public static void m10159$$Nest$monPlayStateChanged(AodSensorManager aodSensorManager, boolean z) {
        if (z != aodSensorManager.mIsMediaPlaying) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "onPlayStateChanged(" + z + ")");
            aodSensorManager.mIsMediaPlaying = z;
            FlavorOneFeatureOption.INSTANCE.getClass();
            if (FlavorOneFeatureOption.isFlavorOneDevice()) {
                AodFeatureOption.INSTANCE.getClass();
                if (AodFeatureOption.isDisableAodAlwaysOnDisplayMode()) {
                    return;
                }
            }
            AodFeatureOption.INSTANCE.getClass();
            if (AodFeatureOption.isVideoModeAodSupport()) {
                return;
            }
            aodSensorManager.notifyChanged(false, false);
        }
    }

    /* renamed from: -$$Nest$mupdateAodUpsideDown, reason: not valid java name */
    public static void m10160$$Nest$mupdateAodUpsideDown(AodSensorManager aodSensorManager, Context context, boolean z) {
        if (context == null) {
            return;
        }
        if (AodManager.getInstance(context).notNeedWakeAod()) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "updateAodUpsideDown: return for not need wake aod");
            return;
        }
        if (aodSensorManager.mUpsideDownTimeOutState == 2 && !z) {
            aodSensorManager.mIsLastUpsideDown = false;
            AodManager.getInstance(aodSensorManager.mContext).setOrientationUpsideDown(false);
            OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange = OplusOSAodManager.getInstance().mAodDisplayStateChange;
            if (iAodDisplayStateChange != null) {
                iAodDisplayStateChange.onOrientationUpsideDown(14);
            }
            aodSensorManager.mUpsideDownTimeOutState = 0;
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "updateAodUpsideDown update upright");
            return;
        }
        if (z == aodSensorManager.mIsLastUpsideDown) {
            return;
        }
        StringBuilder sb = new StringBuilder("updateAodUpsideDown mUpsideDownTimeOutState:");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(aodSensorManager.mUpsideDownTimeOutState, " isUpsideDown:", " mIsLastUpsideDown:", sb, z);
        ExpandHelper$$ExternalSyntheticOutline0.m$1(LogUtil.TAG_AOD, "AodSensorManager", sb, aodSensorManager.mIsLastUpsideDown);
        aodSensorManager.mIsLastUpsideDown = z;
        if (z && aodSensorManager.mUpsideDownTimeOutState == 0) {
            if (!aodSensorManager.mHasRegisterHideBroadcast) {
                aodSensorManager.registerHideBroadcast();
            }
            AodUpdateManager.getInstance(aodSensorManager.mContext).setHideAlarm();
            aodSensorManager.mUpsideDownTimeOutState = 1;
            return;
        }
        if (aodSensorManager.mUpsideDownTimeOutState == 1) {
            AodUpdateManager.getInstance(aodSensorManager.mContext).setHideAlarm();
            AodManager.getInstance(context).setOrientationUpsideDown(false);
            aodSensorManager.mUpsideDownTimeOutState = 0;
            AodData aodData = AodData.getInstance(context);
            aodData.getClass();
            HashMap map = new HashMap();
            map.put("aod_upside_down_screen_off_result", String.valueOf(1));
            KeyguardStatistic.sendEventData(aodData.mContext, "aod_upside_down_screen_off", map);
        }
    }

    public AodSensorManager(Context context) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeUpCallback = anonymousClass1;
        this.mRegistered = false;
        this.mIsMediaPlaying = false;
        this.mAodLightController = null;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayStateListener = anonymousClass2;
        AodSensorManager$$ExternalSyntheticLambda0 aodSensorManager$$ExternalSyntheticLambda0 = new AodSensorManager$$ExternalSyntheticLambda0();
        aodSensorManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideAodReceiver = aodSensorManager$$ExternalSyntheticLambda0;
        sWorkerHandler = new Handler(Looper.getMainLooper());
        this.mContext = context;
        this.mSensorManager = (SensorManager) context.getSystemService("sensor");
        WeakReference weakReference = new WeakReference(this);
        MediaListener mediaListener = new MediaListener();
        mediaListener.mAodSensorManager = (AodSensorManager) weakReference.get();
        this.mMediaListener = mediaListener;
        WeakReference weakReference2 = new WeakReference(this);
        NotifyAodShowRunnable notifyAodShowRunnable = new NotifyAodShowRunnable(0);
        notifyAodShowRunnable.mAodSensorManager = (AodSensorManager) weakReference2.get();
        this.mNotifyAodShowRunnable = notifyAodShowRunnable;
        WeakReference weakReference3 = new WeakReference(this);
        NotifyAodShowRunnable notifyAodShowRunnable2 = new NotifyAodShowRunnable(1);
        notifyAodShowRunnable2.mAodSensorManager = (AodSensorManager) weakReference3.get();
        this.mNotifyAodClockRunnable = notifyAodShowRunnable2;
        this.mLightSensorListener = new LightSensorListener(this);
        registerHideBroadcast();
        this.mNotifyBrightnessRunnable = new NotifyBrightnessStateRunnable(this);
    }

    public static synchronized AodSensorManager getInstance(Context context) {
        try {
            if (sInstance == null) {
                sInstance = new AodSensorManager(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public final void clear() {
        AodThreadUtil.removeCallbacksInWorkThread(this.mNotifyAodClockRunnable);
        AodThreadUtil.removeCallbacksInWorkThread(this.mNotifyAodShowRunnable);
        AodUpdateManager.getInstance(this.mContext).cancelHideAlarm();
        this.mUpsideDownTimeOutState = 0;
        this.mIsLastUpsideDown = false;
        AodManager.getInstance(this.mContext).setOrientationUpsideDown(false);
    }

    public int getDozeBrightness() {
        OplusAODLightController oplusAODLightController = this.mAodLightController;
        if (oplusAODLightController != null) {
            return oplusAODLightController.getDozeBrightness();
        }
        return -1;
    }

    public WeakReference<SensorManager> getSensorManagerReference() {
        return new WeakReference<>(this.mSensorManager);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyChanged(boolean r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.sensor.AodSensorManager.notifyChanged(boolean, boolean):void");
    }

    public final void registerAodLuxSensor(boolean z) {
        if (this.mAodLightController != null && !AODDisplayUtil.getInstance(this.mContext).getDebugAodBrightness()) {
            this.mAodLightController.registerSensor(z);
            return;
        }
        LogUtil.w(LogUtil.TAG_AOD, "AodSensorManager", "registerAodLuxSensor is not need, mAodLightController = " + this.mAodLightController + ", debugAodBrightness = " + AODDisplayUtil.getInstance(this.mContext).getDebugAodBrightness());
    }

    public final void registerHideBroadcast() {
        if (AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentEnergySavingOpen() || AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessTypeInEnergySaveSituation()) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "registerHideBroadcast energy saving not support upside down");
            return;
        }
        AodHideReceiver.getInstance().register(this.mContext);
        AodHideReceiver.getInstance().addListener(this.mHideAodReceiver);
        this.mHasRegisterHideBroadcast = true;
    }

    public final void registerSensor() {
        if (this.mRegistered) {
            return;
        }
        if (!AODDisplayUtil.getInstance(this.mContext).isPanoramicProcessType()) {
            OplusWakeUpController.Companion.getInstance(this.mContext).addWakeUpCallback(1, this.wakeUpCallback);
        }
        if (OplusWakeUpController.Companion.getInstance(this.mContext).getMoving()) {
            AodData.getInstance(this.mContext).setUserTrigger(true);
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "register");
        this.mRegistered = true;
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            return;
        }
        AodClockLayout aodClockLayout = AodClockHelper.getInstance().mAodClockPolicy;
        if (aodClockLayout != null ? aodClockLayout.needMediaPanel() : false) {
            ((AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class)).addListener(this.mMediaListener);
        }
    }

    public void setNeedOrientationListener(boolean z) {
        this.mNeedOrientationListener = z;
    }

    public final void unRegisterOrientationObserver() {
        StringBuilder sb = new StringBuilder("unRegisterOrientationObserver, mOrientationObserver = ");
        OrientationObserver orientationObserver = this.mOrientationObserver;
        sb.append(orientationObserver);
        LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", sb.toString());
        ObserverDispatcher.getInstance().unregisterObserver(orientationObserver);
    }

    public final void unRegisterSensor() {
        if (this.mRegistered) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "unregister");
            OplusWakeUpController.Companion.getInstance(this.mContext).removeWakeUpCallback(1);
            ((AodMediaDataListener) DependencyEx.sDependency.getDependency(AodMediaDataListener.class)).removeListener(this.mMediaListener);
            this.mIsMediaPlaying = false;
            this.mRegistered = false;
            AodData.getInstance(this.mContext).setUserTrigger(false);
        }
        if (this.mLightSensorRegistered) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "unregisterLightSensor");
            this.mLightSensorRegistered = false;
            this.mSensorManager.unregisterListener(this.mLightSensorListener);
        }
        unRegisterOrientationObserver();
    }

    public final void unregisterHideBroadcast() {
        AodUpdateManager.getInstance(this.mContext).cancelHideAlarm();
        if (this.mHasRegisterHideBroadcast) {
            AodHideReceiver.getInstance().removeListener(this.mHideAodReceiver);
            AodHideReceiver.getInstance().unregister(this.mContext);
            this.mHasRegisterHideBroadcast = false;
        }
    }
}
