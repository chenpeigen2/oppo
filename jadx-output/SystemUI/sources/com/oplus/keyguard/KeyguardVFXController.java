package com.oplus.keyguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.util.Log;
import android.view.SurfaceControl;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardVFXController {
    public static final String ANIMATION_SOA = "SOA";
    public static final String ANIMATION_URA = "URA";
    public static final String BOOT_COMPLETED = "1";
    public static final Companion Companion = new Companion();
    public static final String TAG = "KeyguardVFXController";
    public static long defaultScreenOffDuration = 500;
    private static volatile KeyguardVFXController sInstance;
    public static boolean sIsMiddleOrHighAnimLevel;
    private final BroadcastReceiver mBootCompletedReceiver;
    private final Context mContext;
    public volatile boolean mDoAnimBeforeOnFinishedWakingUp;
    public volatile boolean mDreaming;
    public boolean mFolding;
    public boolean mFullScreenAOD;
    private final Handler mHandler;
    public volatile boolean mIsBetweenStartedAndFinishedWakingUp;
    public final boolean mIsFullScreenEnable;
    public volatile boolean mIsWakingUp;
    public volatile boolean mPowerBlock;
    public boolean mSOAVFXEnable;
    public volatile boolean mSleeping;
    private final DeviceStateController.StateChangedListener mStateChangedListener;
    private final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    private VFXController mVFXController;
    private final KeyguardVFXController$mWakefulnessObserver$1 mWakefulnessObserver;
    private final float[] mDefaultCenter = {0.0f, 0.0f};
    public boolean mVFXEnable = true;
    public int mPrevFoldState = -1;
    public volatile int mWakeUpAnimationType = 2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.KeyguardVFXController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardVFXController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.this$0.mUpdateMonitorCallback);
                    break;
                default:
                    KeyguardVFXController.access$checkIsBootCompleted(this.this$0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long getDefaultScreenOffDuration() {
            return KeyguardVFXController.defaultScreenOffDuration;
        }

        public final KeyguardVFXController getInstance(Context context) {
            if (KeyguardVFXController.sInstance == null) {
                synchronized (KeyguardVFXController.class) {
                    if (KeyguardVFXController.sInstance == null) {
                        context.getClass();
                        KeyguardVFXController.sInstance = new KeyguardVFXController(context);
                    }
                }
            }
            KeyguardVFXController keyguardVFXController = KeyguardVFXController.sInstance;
            keyguardVFXController.getClass();
            return keyguardVFXController;
        }

        public final boolean getSIsMiddleOrHighAnimLevel() {
            return KeyguardVFXController.sIsMiddleOrHighAnimLevel;
        }

        public final void setDefaultScreenOffDuration(long j) {
            KeyguardVFXController.defaultScreenOffDuration = j;
        }

        public final void setSIsMiddleOrHighAnimLevel(boolean z) {
            KeyguardVFXController.sIsMiddleOrHighAnimLevel = z;
        }
    }

    public KeyguardVFXController(Context context) {
        Executor mainExecutor;
        int i = 1;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.keyguard.KeyguardVFXController$mBootCompletedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
                    KeyguardVFXController keyguardVFXController = this.this$0;
                    if (keyguardVFXController.mSOAVFXEnable) {
                        return;
                    }
                    keyguardVFXController.mSOAVFXEnable = true;
                    KgdLogUtil.i("KeyguardVFXController", "onReceive mSOAVFXEnable: true");
                }
            }
        };
        this.mBootCompletedReceiver = broadcastReceiver;
        KeyguardVFXController$mUpdateMonitorCallback$1 keyguardVFXController$mUpdateMonitorCallback$1 = new KeyguardVFXController$mUpdateMonitorCallback$1();
        keyguardVFXController$mUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = keyguardVFXController$mUpdateMonitorCallback$1;
        KeyguardVFXController$mWakefulnessObserver$1 keyguardVFXController$mWakefulnessObserver$1 = new KeyguardVFXController$mWakefulnessObserver$1();
        keyguardVFXController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = keyguardVFXController$mWakefulnessObserver$1;
        KeyguardVFXController$mStateChangedListener$1 keyguardVFXController$mStateChangedListener$1 = new KeyguardVFXController$mStateChangedListener$1();
        keyguardVFXController$mStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateChangedListener = keyguardVFXController$mStateChangedListener$1;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        this.mVFXController = new VFXController(applicationContext);
        DeviceStateController.getInstance().addCallback(keyguardVFXController$mStateChangedListener$1);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(keyguardVFXController$mWakefulnessObserver$1);
        int i2 = 0;
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(keyguardVFXController$mUpdateMonitorCallback$1);
        } else if (applicationContext != null && (mainExecutor = applicationContext.getMainExecutor()) != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(anonymousClass1);
        }
        Handler handler = new Handler(Looper.getMainLooper());
        this.mHandler = handler;
        if ("1".equals(SystemProperties.get("sys.oplus.boot_completed", "0"))) {
            this.mSOAVFXEnable = true;
        } else {
            BroadcastDispatcher.registerReceiver$default((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class), broadcastReceiver, new IntentFilter("android.intent.action.BOOT_COMPLETED"), null, null, 0, 60);
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
            anonymousClass12.this$0 = this;
            VarHandle.storeStoreFence();
            handler.postDelayed(anonymousClass12, 30000L);
        }
        KgdLogUtil.i("KeyguardVFXController", "SOA init mSOAVFXEnable: " + this.mSOAVFXEnable);
        this.mIsFullScreenEnable = AodData.getInstance(applicationContext).isAodFullScreenEnable();
        boolean zIsMiddleOrHighAnimLevel = ScrimUtil.isMiddleOrHighAnimLevel(applicationContext, false);
        sIsMiddleOrHighAnimLevel = zIsMiddleOrHighAnimLevel;
        defaultScreenOffDuration = zIsMiddleOrHighAnimLevel ? 500L : 200L;
    }

    public static final void access$checkIsBootCompleted(KeyguardVFXController keyguardVFXController) {
        if ("1".equals(SystemProperties.get("sys.oplus.boot_completed", "0"))) {
            keyguardVFXController.mSOAVFXEnable = true;
            ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).unregisterReceiver(keyguardVFXController.mBootCompletedReceiver);
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("SOA checkIsBootCompleted mSOAVFXEnable: ", "KeyguardVFXController", keyguardVFXController.mSOAVFXEnable);
    }

    public static final KeyguardVFXController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public static boolean shouldDisableSOAVFX() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isEnableSOAVFXInLightOS) {
            return false;
        }
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isLightOs() && KeyguardUtils.Companion.getANIM_LEVEL() >= 4;
    }

    public final void dump(PrintWriter printWriter, String[] strArr) {
        if (strArr.length == 2 && "vfx".equals(strArr[0])) {
            String str = strArr[1];
            if ("enable".equals(str)) {
                this.mVFXEnable = true;
                printWriter.println("KeyguardVFXController: Enable VFX Effect;");
            } else if ("disable".equals(str)) {
                this.mVFXEnable = false;
                printWriter.println("KeyguardVFXController: Disable VFX Effect;");
            }
        }
        printWriter.println("KeyguardVFXController:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmVFXEnable=", this.mVFXEnable);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmFolding=", this.mFolding);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmFullScreenAOD=", this.mFullScreenAOD);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmSleeping=", this.mSleeping);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmDreaming=", this.mDreaming);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "\tmPowerBlock=", this.mPowerBlock);
        ActionReceiver$$ExternalSyntheticOutline1.m("\tmWakeUpAnimationType=", Integer.toHexString(this.mWakeUpAnimationType), printWriter);
        printWriter.println("\tmVFXController=" + this.mVFXController);
    }

    public final void hideSOAVFXWhenDoze() {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isFoldDevice() || this.mIsFullScreenEnable) {
            return;
        }
        startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, this.mDefaultCenter, 0.0f, 0.0f, false, false);
    }

    public final boolean isSOAFullyShowOrInterrupt() {
        VFXController vFXController = this.mVFXController;
        return vFXController != null && vFXController.isSOAFullyShowOrInterrupt();
    }

    public final boolean isSOAScreenOffAnimRunningOrInterrupted() {
        VFXController vFXController = this.mVFXController;
        Integer numValueOf = vFXController != null ? Integer.valueOf(vFXController.getSOAState()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return true;
        }
        return numValueOf != null && numValueOf.intValue() == 4;
    }

    public final void onScreenStateChanged(int i, int i2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i2, "onScreenStateChanged currentState ", "KeyguardVFXController-->", "SystemUi--Keyguard");
        }
        if (this.mFullScreenAOD) {
            if (i == i2 || i != 1) {
                return;
            }
            startVFXAnimation(ANIMATION_SOA, 0, 1, null, 2, this.mDefaultCenter, 0.0f, 0.0f, false, true);
            return;
        }
        if (i2 == 1) {
            VFXController vFXController = this.mVFXController;
            if (vFXController == null || vFXController.getSOAState() != 0) {
                startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, this.mDefaultCenter, 0.0f, 0.0f, true, false);
                return;
            } else {
                KgdLogUtil.i("KeyguardVFXController", "skip OFF");
                return;
            }
        }
        if (i2 == 2) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardVFXController-->".concat(IconProvider$$ExternalSyntheticOutline0.m("Display_STATE_ON mDreaming: ", " mSleeping: ", " return", this.mDreaming, this.mSleeping)));
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (this.mIsBetweenStartedAndFinishedWakingUp) {
                KgdLogUtil.i("KeyguardVFXController", "skip DOZE");
                return;
            } else {
                startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, this.mDefaultCenter, 0.0f, 0.0f, false, false);
                return;
            }
        }
        float[] fArr = this.mDefaultCenter;
        if (i2 != 4) {
            startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, fArr, 0.0f, 0.0f, false, false);
        } else {
            startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, fArr, 0.0f, 0.0f, false, false);
        }
    }

    public final void onStartedGoingToSleep() {
        this.mSleeping = true;
        this.mIsWakingUp = false;
        this.mIsBetweenStartedAndFinishedWakingUp = false;
        this.mDoAnimBeforeOnFinishedWakingUp = false;
        updateStates();
        this.mWakeUpAnimationType = 2;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("SOA onStartedGoingToSleep mDreaming: ", "KeyguardVFXController-->", "SystemUi--Keyguard", this.mDreaming);
        }
        if (this.mDreaming) {
            return;
        }
        startVFXAnimation(ANIMATION_SOA, 0, 1, null, 2, this.mDefaultCenter, 0.0f, 0.0f, true, true);
    }

    public final void onStartedWakingUp() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("SOA onStartedWakingUp mDreaming: ", " mPowerBlock: ", "KeyguardVFXController-->", this.mDreaming, this.mPowerBlock));
        }
        this.mIsWakingUp = true;
        this.mIsBetweenStartedAndFinishedWakingUp = true;
        this.mDoAnimBeforeOnFinishedWakingUp = false;
        if (!skipUnnecessaryWakingUpAnim(this.mSleeping)) {
            if (this.mFullScreenAOD) {
                return;
            }
            startVFXAnimation(ANIMATION_SOA, 0, 1, null, -1, this.mDefaultCenter, 0.0f, 0.0f, true, false);
            VFXController vFXController = this.mVFXController;
            if (vFXController != null) {
                KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                VFXController$closeSOAVFX$1 vFXController$closeSOAVFX$1 = new VFXController$closeSOAVFX$1(3);
                vFXController$closeSOAVFX$1.this$0 = vFXController;
                VarHandle.storeStoreFence();
                companion.runOnAnimThread(vFXController$closeSOAVFX$1);
                return;
            }
            return;
        }
        boolean z = this.mDreaming;
        VFXController vFXController2 = this.mVFXController;
        Integer numValueOf = vFXController2 != null ? Integer.valueOf(vFXController2.getSOAState()) : null;
        SmoothTransitionController.Companion.getClass();
        KgdLogUtil.w("KeyguardVFXController", "onStartedWakingUp, illegal status: dreaming=" + z + ", SOAState=" + numValueOf + ", isScreenON=" + SmoothTransitionController.isScreenON);
    }

    public final int resolveWakeUpAnimationType() {
        boolean zIsSOAScreenOffAnimRunningOrInterrupted = isSOAScreenOffAnimRunningOrInterrupted();
        int i = this.mWakeUpAnimationType;
        if (!zIsSOAScreenOffAnimRunningOrInterrupted) {
            return i;
        }
        if (i != 2) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("force HSL wake anim, keep continuity with interrupted SOA, originType=0x", Integer.toHexString(this.mWakeUpAnimationType), "KeyguardVFXController");
        }
        return 2;
    }

    public final void setPowerBlock(boolean z, String str) throws Throwable {
        if (this.mPowerBlock == z) {
            if (z) {
                return;
            }
            if (!OplusPowerBlockController.REASON_TRUNON.equals(str) && !OplusPowerBlockController.REASON_BLOCK_TIMEOUT.equals(str)) {
                return;
            }
        }
        this.mPowerBlock = z;
        if (!this.mIsWakingUp && OplusKeyguardViewMediatorExImpl.REASON_KEYGUARD_EXIT_FINISHED.equals(str)) {
            KgdLogUtil.i("KeyguardVFXController", "skip updateWakingUpState");
        } else {
            if (z) {
                return;
            }
            updateWakingUpState();
        }
    }

    public final boolean skipUnnecessaryWakingUpAnim(boolean z) {
        VFXController vFXController;
        if (z || (vFXController = this.mVFXController) == null || vFXController.getSOAState() != -1) {
            return false;
        }
        SmoothTransitionController.Companion.getClass();
        if (SmoothTransitionController.isScreenON) {
            return (AodData.getInstance(this.mContext).isPanoramicAod() || AodData.getInstance(this.mContext).isWorkShopAod()) && !((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mSecure;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startVFXAnimation(java.lang.String r12, int r13, int r14, android.view.SurfaceControl r15, int r16, float[] r17, float r18, float r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.KeyguardVFXController.startVFXAnimation(java.lang.String, int, int, android.view.SurfaceControl, int, float[], float, float, boolean, boolean):void");
    }

    public final void stopVFXAnimation(String str) {
        if (!Intrinsics.areEqual(str, ANIMATION_URA)) {
            KgdLogUtil.i("KeyguardVFXController", "please use correct animation in stopVFXAnimation");
            return;
        }
        VFXController vFXController = this.mVFXController;
        if (vFXController != null) {
            vFXController.stopVFX(str);
        }
    }

    public final void updateStates() {
        this.mFolding = DeviceStateController.getInstance().isFolding();
        this.mFullScreenAOD = AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentFullScreen();
    }

    public final synchronized void updateWakingUpState() throws Throwable {
        KeyguardVFXController keyguardVFXController;
        try {
            try {
                if (!this.mFolding) {
                    if (!this.mPowerBlock && !this.mDreaming) {
                        keyguardVFXController = this;
                        keyguardVFXController.startVFXAnimation(ANIMATION_SOA, 0, 1, null, resolveWakeUpAnimationType(), this.mDefaultCenter, 0.0f, 0.0f, false, true);
                    }
                    keyguardVFXController = this;
                } else if (this.mSleeping || this.mDreaming) {
                    keyguardVFXController = this;
                } else {
                    keyguardVFXController = this;
                    keyguardVFXController.startVFXAnimation(ANIMATION_SOA, 0, 1, null, resolveWakeUpAnimationType(), this.mDefaultCenter, 0.0f, 0.0f, false, true);
                }
                return;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public final void startVFXAnimation(String str, int i, int i2, SurfaceControl surfaceControl, int i3, float[] fArr, float f, float f2) {
        if (i < -1 || i2 < -1) {
            KgdLogUtil.i("KeyguardVFXController", "please use correct repeatCount or repeatMode in startVFXAnimation");
            return;
        }
        if (Intrinsics.areEqual(str, ANIMATION_SOA)) {
            if (this.mIsBetweenStartedAndFinishedWakingUp) {
                startVFXAnimation(ANIMATION_SOA, 0, 1, null, resolveWakeUpAnimationType(), this.mDefaultCenter, 0.0f, 0.0f, false, true);
            }
        } else if (!Intrinsics.areEqual(str, ANIMATION_URA)) {
            KgdLogUtil.i("KeyguardVFXController", "please use correct animation in startVFXAnimation");
        } else {
            startVFXAnimation(str, i, i2, surfaceControl, i3, fArr, f, f2, true, true);
        }
    }
}
