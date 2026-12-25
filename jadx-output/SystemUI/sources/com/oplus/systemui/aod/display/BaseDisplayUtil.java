package com.oplus.systemui.aod.display;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.DisplayInfo;
import com.android.internal.display.BrightnessSynchronizer;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDHandler;
import com.oplus.dispatch.QueueAttr;
import com.oplus.dispatch.QueueManager;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.systemui.aod.OplusDozeServiceExImpl;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.utils.AodContinueUsingWhenFoldedObserver;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpSwitchHelper;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BaseDisplayUtil {
    public volatile boolean mAODFpShown;
    public volatile boolean mBlockRequestState;
    public final Context mContext;
    public volatile int mCurrentDeviceState;
    public volatile int mDeviceDisplayState;
    public final AnonymousClass1 mDeviceStateChangeListener;
    public final AnonymousClass2 mDisplayListener;
    public final DisplayManager mDisplayMgr;
    public WeakReference mDozeService;
    public int mLogicalHeight;
    public int mLogicalWidth;
    public final Handler mMainHandler;
    public final OplusAODRefreshRateController mOplusAODRefreshRateController;
    public final PowerManager mPowerMgr;
    public final BaseDisplayUtil$$ExternalSyntheticLambda0 mReleaseWakeLockTask;
    public boolean mScreenTurningOn;
    public final SetDozeScreenStateRunnable mSetDozeScreenStateRunnable;
    public long mStateChangedTimeStamp;
    public final PowerManager.WakeLock mWakelock;
    public final AnonymousClass3 mWorkerHandler;
    public final Object mDozeServiceLock = new Object();
    public volatile boolean mFpBlockRequestState = false;
    public boolean mDebugAodBrightness = false;
    public volatile int mRequestedDisplayState = -1;
    public boolean mDisplayListenerRegistered = false;
    public volatile boolean mHasBeenDreamingFolded = true;
    public BaseDisplayUtil$$ExternalSyntheticLambda0 mResetBlackFrameStateRunnable = null;
    public final ConcurrentHashMap mReleaseTimeByCaller = new ConcurrentHashMap();
    public final ArrayList mOplusDisplayStateListeners = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.BaseDisplayUtil$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements DeviceStateController.StateChangedListener {
        public /* synthetic */ BaseDisplayUtil this$0;

        @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
        public final void onStateChanged(int i) {
            OplusAODRefreshRateController oplusAODRefreshRateController;
            synchronized (this.this$0.mDeviceStateChangeListener) {
                try {
                    LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "fold state changed to " + i);
                    BaseDisplayUtil baseDisplayUtil = this.this$0;
                    int i2 = 1;
                    if (i == 0) {
                        baseDisplayUtil.mHasBeenDreamingFolded = false;
                        BaseDisplayUtil baseDisplayUtil2 = this.this$0;
                        BaseDisplayUtil$$ExternalSyntheticLambda0 baseDisplayUtil$$ExternalSyntheticLambda0 = new BaseDisplayUtil$$ExternalSyntheticLambda0(i2);
                        baseDisplayUtil$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        baseDisplayUtil2.mResetBlackFrameStateRunnable = baseDisplayUtil$$ExternalSyntheticLambda0;
                    } else {
                        baseDisplayUtil.mResetBlackFrameStateRunnable = null;
                        baseDisplayUtil.mHasBeenDreamingFolded = true;
                    }
                    int i3 = 2;
                    if (i == 0 || i == 3) {
                        AnonymousClass3 anonymousClass3 = this.this$0.mWorkerHandler;
                        BaseDisplayUtil$$ExternalSyntheticLambda0 baseDisplayUtil$$ExternalSyntheticLambda02 = new BaseDisplayUtil$$ExternalSyntheticLambda0(i3);
                        baseDisplayUtil$$ExternalSyntheticLambda02.f$0 = this;
                        VarHandle.storeStoreFence();
                        anonymousClass3.postDelayed(baseDisplayUtil$$ExternalSyntheticLambda02, 300L);
                    }
                    if (i == 3 && (oplusAODRefreshRateController = this.this$0.mOplusAODRefreshRateController) != null) {
                        oplusAODRefreshRateController.updateRefreshRateIfNeeded(2, false, "foldStateChangedToOpen", false);
                    }
                    this.this$0.onDeviceStateChanged(i);
                    this.this$0.mCurrentDeviceState = i;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.display.BaseDisplayUtil$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements DisplayManager.DisplayListener {
        public /* synthetic */ BaseDisplayUtil this$0;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            OplusDozeServiceExImpl oplusDozeServiceExImpl;
            if (i != 0 && i != 1) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onDisplayChanged, illegal display return!");
                    return;
                }
                return;
            }
            synchronized (this.this$0.mDisplayListener) {
                try {
                    AodData.getInstance(this.this$0.mContext).updateAodTotalShowingDuration(this.this$0.getDisplayState());
                    int i2 = this.this$0.mDeviceDisplayState;
                    BaseDisplayUtil baseDisplayUtil = this.this$0;
                    baseDisplayUtil.mDeviceDisplayState = baseDisplayUtil.getDisplayState();
                    if (this.this$0.mDeviceDisplayState != i2) {
                        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "onScreenStateChanged, new:" + Display.stateToString(this.this$0.mDeviceDisplayState) + ", old:" + Display.stateToString(i2));
                        BaseDisplayUtil baseDisplayUtil2 = this.this$0;
                        baseDisplayUtil2.onScreenStateChanged(baseDisplayUtil2.mDeviceDisplayState);
                        AodFeatureOption.INSTANCE.getClass();
                        if (AodFeatureOption.isLcdScreenAodModeSupport() && i2 == 2 && this.this$0.mDeviceDisplayState == 3) {
                            AODDisplayUtil.getInstance(this.this$0.mContext).requestScreenState(1, 350, "onErrorFpPress");
                        }
                        BaseDisplayUtil baseDisplayUtil3 = this.this$0;
                        baseDisplayUtil3.dispatchScreenStateChanged(baseDisplayUtil3.mDeviceDisplayState);
                        KeyguardVFXController.getInstance(this.this$0.mContext).onScreenStateChanged(i2, this.this$0.mDeviceDisplayState);
                    }
                    if (AodData.getInstance(this.this$0.mContext).mAodOptionsMgr.isCurrentFullScreen()) {
                        return;
                    }
                    FeatureOption.INSTANCE.getClass();
                    if (FeatureOption.isFoldDevice()) {
                        synchronized (this.this$0.mDozeServiceLock) {
                            try {
                                WeakReference weakReference = this.this$0.mDozeService;
                                oplusDozeServiceExImpl = weakReference != null ? (OplusDozeServiceExImpl) weakReference.get() : null;
                            } finally {
                            }
                        }
                        if (oplusDozeServiceExImpl == null) {
                            return;
                        }
                        Display display = this.this$0.mDisplayMgr.getDisplay(i);
                        if (display == null) {
                            return;
                        }
                        DisplayInfo displayInfo = new DisplayInfo();
                        display.getDisplayInfo(displayInfo);
                        int naturalWidth = displayInfo.getNaturalWidth();
                        int naturalHeight = displayInfo.getNaturalHeight();
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", " bdu w:" + naturalWidth + " mLogicalWidth:" + this.this$0.mLogicalWidth + " h:" + naturalHeight + " mLogicalHeight:" + this.this$0.mLogicalHeight + ", currentDisplayId: " + i);
                        }
                        BaseDisplayUtil baseDisplayUtil4 = this.this$0;
                        if (baseDisplayUtil4.mLogicalWidth != naturalWidth || baseDisplayUtil4.mLogicalHeight != naturalHeight) {
                            baseDisplayUtil4.mLogicalWidth = naturalWidth;
                            baseDisplayUtil4.mLogicalHeight = naturalHeight;
                            if (naturalWidth < naturalHeight) {
                                LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "Reshow Dreaming window");
                                this.this$0.acquireWakeLockInWorkThread(0, 20000L);
                                oplusDozeServiceExImpl.removeDreamWindow();
                                if (this.this$0.mCurrentDeviceState == 0) {
                                    oplusDozeServiceExImpl.reshowDreamForResolutionChanged();
                                } else if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "device not STATE_CLOSED, no need reshow!");
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OplusDisplayStateListener {
        void onDisplayChanged(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SetDozeScreenStateRunnable implements Runnable {
        public int mTargetState;
        public /* synthetic */ BaseDisplayUtil this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.mTargetState == 1) {
                AodSensorManager.getInstance(this.this$0.mContext).registerAodLuxSensor(false);
            }
            synchronized (this.this$0.mDozeServiceLock) {
                try {
                    WeakReference weakReference = this.this$0.mDozeService;
                    if (weakReference == null || weakReference.get() == null) {
                        LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "Error::mDozeService is null !");
                    } else {
                        ((OplusDozeServiceExImpl) this.this$0.mDozeService.get()).setDozeScreenState(this.mTargetState);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.os.Handler, com.oplus.systemui.aod.display.BaseDisplayUtil$3] */
    public BaseDisplayUtil(Context context) {
        BaseDisplayUtil$$ExternalSyntheticLambda0 baseDisplayUtil$$ExternalSyntheticLambda0 = new BaseDisplayUtil$$ExternalSyntheticLambda0(0);
        baseDisplayUtil$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReleaseWakeLockTask = baseDisplayUtil$$ExternalSyntheticLambda0;
        this.mCurrentDeviceState = -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceStateChangeListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayListener = anonymousClass2;
        this.mMainHandler = new Handler(Looper.getMainLooper());
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        SetDozeScreenStateRunnable setDozeScreenStateRunnable = new SetDozeScreenStateRunnable();
        setDozeScreenStateRunnable.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSetDozeScreenStateRunnable = setDozeScreenStateRunnable;
        ?? r5 = new OCDHandler(QueueManager.messageQueueCreate("AodDisplayUtilQueue", QueueAttr.QUEUE_SERIAL_TIME, (DispatchQueue) null)) { // from class: com.oplus.systemui.aod.display.BaseDisplayUtil.3
            public final void handleMessage(Message message) {
                if (message.what == 20240322) {
                    Object obj = message.obj;
                    if (obj instanceof Integer) {
                        BaseDisplayUtil.this.releaseWakeLock(((Integer) obj).intValue(), 0L);
                    }
                }
                super.handleMessage(message);
            }
        };
        this.mWorkerHandler = r5;
        OplusAODRefreshRateController oplusAODRefreshRateController = new OplusAODRefreshRateController(applicationContext);
        this.mOplusAODRefreshRateController = oplusAODRefreshRateController;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        this.mDisplayMgr = displayManager;
        this.mDeviceDisplayState = displayManager.getDisplay(0).getState();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        this.mPowerMgr = powerManager;
        synchronized (this) {
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "AODDisplayUtil");
            this.mWakelock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
        }
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor(OplusAODRefreshRateController.SETTINGS_KEY_1HZ_AOD_ENABLE), false, oplusAODRefreshRateController.getOneHzAODEnableObserver(), 0);
        oplusAODRefreshRateController.handle1HzAODSwitchChange();
        DeviceStateController.getInstance().addCallback(anonymousClass1);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            AodContinueUsingWhenFoldedObserver.Companion.initializeAndRegister(applicationContext, r5);
        }
    }

    public final void acquireWakeLockInWorkThread(int i, long j) {
        AnonymousClass3 anonymousClass3 = this.mWorkerHandler;
        if (KeyguardThreadUtil.canRunOnCurrentThread(anonymousClass3)) {
            acquireWakeLockInner(i, j);
            return;
        }
        BaseDisplayUtil$$ExternalSyntheticLambda1 baseDisplayUtil$$ExternalSyntheticLambda1 = new BaseDisplayUtil$$ExternalSyntheticLambda1();
        baseDisplayUtil$$ExternalSyntheticLambda1.f$0 = this;
        baseDisplayUtil$$ExternalSyntheticLambda1.f$1 = i;
        baseDisplayUtil$$ExternalSyntheticLambda1.f$2 = j;
        VarHandle.storeStoreFence();
        anonymousClass3.post(baseDisplayUtil$$ExternalSyntheticLambda1);
    }

    public final void acquireWakeLockInner(int i, long j) {
        synchronized (this) {
            if (j > 20000) {
                j = 20000;
            }
            try {
                removeCallbacks(this.mReleaseWakeLockTask);
                if (!this.mWakelock.isHeld()) {
                    this.mReleaseTimeByCaller.replaceAll(new BaseDisplayUtil$$ExternalSyntheticLambda4());
                }
                long jCurrentTimeMillis = System.currentTimeMillis() + j;
                long jLongValue = 0;
                long jLongValue2 = !this.mReleaseTimeByCaller.isEmpty() ? ((Long) ((Map.Entry) Collections.max(this.mReleaseTimeByCaller.entrySet(), Map.Entry.comparingByValue())).getValue()).longValue() : 0L;
                if (!this.mWakelock.isHeld() || jCurrentTimeMillis > jLongValue2) {
                    this.mWakelock.acquire(20000L);
                }
                LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "WakeLock Acquire. ReleaseTimeout = " + jLongValue2 + ", caller = " + i);
                if (this.mReleaseTimeByCaller.get(Integer.valueOf(i)) != null) {
                    jLongValue = ((Long) this.mReleaseTimeByCaller.get(Integer.valueOf(i))).longValue();
                }
                if (jCurrentTimeMillis > jLongValue) {
                    removeEqualMessages(20240322, Integer.valueOf(i));
                    sendMessageDelayed(obtainMessage(20240322, Integer.valueOf(i)), j);
                    this.mReleaseTimeByCaller.put(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis));
                }
            } finally {
            }
        }
    }

    public final void dispatchScreenStateChanged(int i) {
        synchronized (this.mOplusDisplayStateListeners) {
            try {
                ArrayList arrayList = this.mOplusDisplayStateListeners;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((OplusDisplayStateListener) obj).onDisplayChanged(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dump(PrintWriter printWriter) {
        try {
            synchronized (this) {
                printWriter.println("DEBUG=false");
                printWriter.println("BaseDisplayUtil:");
                printWriter.println("\tWakeLock=" + this.mWakelock);
                printWriter.println("\tisDreaming=" + isDreaming());
            }
        } catch (Exception unused) {
        }
    }

    public boolean getDebugAodBrightness() {
        return this.mDebugAodBrightness;
    }

    public int getDeviceDisplayState() {
        return this.mDeviceDisplayState;
    }

    public int getDisplayState() {
        Integer secondaryDisplayState;
        synchronized (this.mDisplayListener) {
            try {
                OplusSubDisplayUtils companion = OplusSubDisplayUtils.Companion.getInstance(this.mContext);
                return (!companion.getSubDisplayShow() || (secondaryDisplayState = companion.getSecondaryDisplayState()) == null) ? this.mDisplayMgr.getDisplay(0).getState() : secondaryDisplayState.intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void getDozeServiceWhileTurnToFullScreen() {
        LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "getDozeServiceWhileTrunToFullScreen");
        this.mDozeService = new WeakReference(((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService());
    }

    public final boolean hasBeenDreamingAfterFolded() {
        AodContinueUsingWhenFoldedObserver.Companion companion = AodContinueUsingWhenFoldedObserver.Companion;
        int continueUsingAppsWhenFolded = companion.getContinueUsingAppsWhenFolded();
        int hintState = companion.getHintState();
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding()) {
            this.mHasBeenDreamingFolded = true;
        } else {
            if (continueUsingAppsWhenFolded == 2) {
                return this.mHasBeenDreamingFolded;
            }
            if (continueUsingAppsWhenFolded == 0 && hintState == 1 && !((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isKeyguardVisible$1()) {
                this.mHasBeenDreamingFolded = false;
            } else {
                this.mHasBeenDreamingFolded = true;
            }
        }
        return this.mHasBeenDreamingFolded;
    }

    public final boolean isDreaming() {
        boolean z;
        synchronized (this.mDozeServiceLock) {
            try {
                WeakReference weakReference = this.mDozeService;
                z = (weakReference == null || weakReference.get() == null) ? false : true;
            } finally {
            }
        }
        return z;
    }

    public void onDeviceStateChanged(int i) {
    }

    public void onScreenStateChanged(int i) {
        BaseDisplayUtil$$ExternalSyntheticLambda0 baseDisplayUtil$$ExternalSyntheticLambda0;
        this.mStateChangedTimeStamp = SystemClock.elapsedRealtime();
        boolean zIsFpDelayUntilDozeAodProcessType = AODDisplayUtil.getInstance(this.mContext).isFpDelayUntilDozeAodProcessType();
        OnScreenFpSwitchHelper companion = OnScreenFpSwitchHelper.Companion.getInstance(this.mContext);
        boolean z = false;
        boolean z2 = companion != null && companion.showInScreenOff;
        if (((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).isFingerprintDetectionRunning() && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFingerprintAuthenticated() && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFpClientStop()) {
            z = true;
        }
        if (!this.mAODFpShown && i == 3) {
            this.mAODFpShown = true;
            if (z2 && zIsFpDelayUntilDozeAodProcessType && z && !((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFingerprintIconReallyVisible()) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showUdfpsOverlay(4);
            }
        }
        if (!isDreaming()) {
            this.mOplusAODRefreshRateController.enableLTPOAod(2);
        } else if (i == 4) {
            this.mOplusAODRefreshRateController.enableLTPOAod(i);
        }
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isLargeScreenFolding() || this.mHasBeenDreamingFolded || i == 1 || (baseDisplayUtil$$ExternalSyntheticLambda0 = this.mResetBlackFrameStateRunnable) == null) {
            return;
        }
        post(baseDisplayUtil$$ExternalSyntheticLambda0);
        this.mResetBlackFrameStateRunnable = null;
    }

    public final void registerOplusDisplayStateListener(OplusDisplayStateListener oplusDisplayStateListener) {
        synchronized (this.mOplusDisplayStateListeners) {
            try {
                if (!this.mOplusDisplayStateListeners.contains(oplusDisplayStateListener)) {
                    this.mOplusDisplayStateListeners.add(oplusDisplayStateListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void releaseWakeLock(int i, long j) {
        synchronized (this) {
            try {
                boolean zIsHeld = this.mWakelock.isHeld();
                ConcurrentHashMap concurrentHashMap = this.mReleaseTimeByCaller;
                if (zIsHeld) {
                    concurrentHashMap.put(Integer.valueOf(i), 0L);
                    LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "WakeLock Release. Type =" + i);
                    Iterator it = this.mReleaseTimeByCaller.values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            postDelayed(this.mReleaseWakeLockTask, j);
                            break;
                        } else if (((Long) it.next()).longValue() > 0) {
                        }
                    }
                } else {
                    concurrentHashMap.replaceAll(new BaseDisplayUtil$$ExternalSyntheticLambda4());
                }
            } finally {
            }
        }
    }

    public final void setDozeScreenBrightness(float f, int i) {
        if (isDreaming()) {
            int iMin = Math.min(255, Math.max(0, i));
            acquireWakeLockInWorkThread(0, 500L);
            OplusDozeServiceExImpl oplusDozeServiceExImpl = (OplusDozeServiceExImpl) this.mDozeService.get();
            if (oplusDozeServiceExImpl != null) {
                oplusDozeServiceExImpl.setDozeScreenBrightness(BrightnessSynchronizer.brightnessIntToFloat(iMin));
                Log.i("AODDisplayUtil", "setDozeScreenBrightness to " + i + " (nit= " + f + " )");
            }
        }
    }

    public final void setDozeScreenBrightnessForDebug(float f, int i) {
        if (Build.isDebuggable()) {
            this.mDebugAodBrightness = true;
            AodSensorManager.getInstance(this.mContext).registerAodLuxSensor(false);
            AODDisplayUtil.getInstance(this.mContext).requestScreenState(1, 5000, "DozeBrightnessForDebug");
            Handler mainThreadHandler = this.mContext.getMainThreadHandler();
            BaseDisplayUtil$$ExternalSyntheticLambda5 baseDisplayUtil$$ExternalSyntheticLambda5 = new BaseDisplayUtil$$ExternalSyntheticLambda5();
            baseDisplayUtil$$ExternalSyntheticLambda5.f$0 = this;
            baseDisplayUtil$$ExternalSyntheticLambda5.f$1 = i;
            baseDisplayUtil$$ExternalSyntheticLambda5.f$2 = f;
            VarHandle.storeStoreFence();
            mainThreadHandler.postDelayed(baseDisplayUtil$$ExternalSyntheticLambda5, 300L);
        }
    }

    public void setScreenState(int i) {
        int i2;
        synchronized (this.mDozeServiceLock) {
            try {
                if (isDreaming()) {
                    if (i != 4) {
                        this.mOplusAODRefreshRateController.enableLTPOAod(i);
                    }
                    WeakReference weakReference = this.mDozeService;
                    if (weakReference != null && weakReference.get() != null) {
                        AodFeatureOption.INSTANCE.getClass();
                        if (AodFeatureOption.isVideoModeAodSupport() && i == 4) {
                            LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "setScreenState, ignore doze_suspend request for special project");
                            i2 = 3;
                        } else {
                            i2 = i;
                        }
                        if (this.mScreenTurningOn && i == 4) {
                            LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "setScreenState, set doze while screen turning on");
                            i2 = 3;
                        }
                        removeCallbacks(this.mSetDozeScreenStateRunnable);
                        if (AodFeatureOption.isVideoModeAodSupport()) {
                            SmoothTransitionController.Companion.getClass();
                            if (SmoothTransitionController.isGoingToSleep && this.mSetDozeScreenStateRunnable.mTargetState == 1 && i == 3) {
                                this.mOplusAODRefreshRateController.updateRefreshRateIfNeeded(i, false, "VideoModeAod#STATE_DOZE");
                            }
                        }
                        this.mSetDozeScreenStateRunnable.mTargetState = i2;
                        if (AodFeatureOption.isVideoModeAodSupport() && i == 1 && this.mOplusAODRefreshRateController.updateRefreshRateIfNeeded(i, false, "VideoModeAod#STATE_OFF")) {
                            postDelayed(this.mSetDozeScreenStateRunnable, 68L);
                        } else {
                            this.mSetDozeScreenStateRunnable.run();
                        }
                    }
                    LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "setScreenState doze service null");
                    return;
                }
                LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "setScreenState isDreaming false");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void releaseWakeLock(int i) {
        AnonymousClass3 anonymousClass3 = this.mWorkerHandler;
        if (!KeyguardThreadUtil.canRunOnCurrentThread(anonymousClass3)) {
            BaseDisplayUtil$$ExternalSyntheticLambda3 baseDisplayUtil$$ExternalSyntheticLambda3 = new BaseDisplayUtil$$ExternalSyntheticLambda3();
            baseDisplayUtil$$ExternalSyntheticLambda3.f$0 = (AODDisplayUtil) this;
            baseDisplayUtil$$ExternalSyntheticLambda3.f$1 = i;
            VarHandle.storeStoreFence();
            anonymousClass3.post(baseDisplayUtil$$ExternalSyntheticLambda3);
            return;
        }
        releaseWakeLock(i, 300L);
    }
}
