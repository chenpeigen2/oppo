package com.oplus.keyguard;

import android.content.Context;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardUnlockAnimationControllerEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.BaseDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.display.SmoothTransitionController$powerBlockListener$1;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusPowerBlockController {
    public static final Companion Companion = new Companion();
    public static final String REASON_BLOCK_TIMEOUT = "BlockTimeOut";
    public static final String REASON_TRUNON = "ScreenTurnedOn";
    private static final String TAG = "OplusPowerBlockController";
    private final Context context;
    public volatile boolean fpUnlockingInScreenOff;
    private final Lazy keyguardStateController;
    private final Lazy keyguardUnlockAnimationController;
    private final Lazy keyguardUpdateMonitor;
    private final Runnable mBlockTimeOut;
    public int mDeviceDisplayState;
    public volatile boolean mFpAuthInScreenOff;
    public boolean mInOccluding;
    private final KeyguardUnlockAnimationController.KeyguardUnlockAnimationListener mKeyguardUnlockAnimationListener;
    private final List<WeakReference<PowerBlockListener>> mPowerBlockListeners;
    private final ScreenLifecycle.Observer mScreenLifeCycleObserver;
    public volatile boolean mScreenTurnedOff;
    public volatile boolean mScreenTurningOff;
    public volatile boolean mShowWallpaperBeforeScreenOn;
    private final KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    private final OplusPowerBlockController$mWakefulnessObserver$1 mWakefulnessObserver;
    private final Lazy notificationShadeWindowController;
    private final Lazy oplusKeyguardUnlockAnimationController;
    private final Lazy oplusPanoramicAodController;
    private final OplusPowerBlockController$resumeActivityListener$1 resumeActivityListener;
    public volatile boolean screenFinishedSleep;
    private final Lazy screenLifecycle;
    public boolean temporaryCovering;
    private final Lazy wakefulnessLifecycle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PowerBlockListener {
        void onPowerBlockCallback(boolean z, String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusPowerBlockController$onStart$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements BaseDisplayUtil.OplusDisplayStateListener {
        public /* synthetic */ OplusPowerBlockController this$0;

        @Override // com.oplus.systemui.aod.display.BaseDisplayUtil.OplusDisplayStateListener
        public final void onDisplayChanged(int i) {
            OplusPowerBlockController oplusPowerBlockController = this.this$0;
            oplusPowerBlockController.mDeviceDisplayState = i;
            oplusPowerBlockController.updateTemporaryCovering();
            if (CommonUtils.getAodMode() == 0) {
                OplusPowerBlockController.updateAODModeFlag$default(oplusPowerBlockController, false, 3);
            }
        }
    }

    public OplusPowerBlockController(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8) {
        this.context = context;
        this.keyguardUpdateMonitor = lazy;
        this.notificationShadeWindowController = lazy2;
        this.keyguardUnlockAnimationController = lazy3;
        this.screenLifecycle = lazy4;
        this.wakefulnessLifecycle = lazy5;
        this.keyguardStateController = lazy6;
        this.oplusPanoramicAodController = lazy7;
        this.oplusKeyguardUnlockAnimationController = lazy8;
        OplusPowerBlockController$mBlockTimeOut$1 oplusPowerBlockController$mBlockTimeOut$1 = new OplusPowerBlockController$mBlockTimeOut$1(0);
        oplusPowerBlockController$mBlockTimeOut$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBlockTimeOut = oplusPowerBlockController$mBlockTimeOut$1;
        this.mPowerBlockListeners = new ArrayList();
        OplusPowerBlockController$mUpdateMonitorCallback$1 oplusPowerBlockController$mUpdateMonitorCallback$1 = new OplusPowerBlockController$mUpdateMonitorCallback$1();
        oplusPowerBlockController$mUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateMonitorCallback = oplusPowerBlockController$mUpdateMonitorCallback$1;
        OplusPowerBlockController$mWakefulnessObserver$1 oplusPowerBlockController$mWakefulnessObserver$1 = new OplusPowerBlockController$mWakefulnessObserver$1();
        oplusPowerBlockController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = oplusPowerBlockController$mWakefulnessObserver$1;
        OplusPowerBlockController$mScreenLifeCycleObserver$1 oplusPowerBlockController$mScreenLifeCycleObserver$1 = new OplusPowerBlockController$mScreenLifeCycleObserver$1();
        oplusPowerBlockController$mScreenLifeCycleObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenLifeCycleObserver = oplusPowerBlockController$mScreenLifeCycleObserver$1;
        OplusPowerBlockController$mKeyguardUnlockAnimationListener$1 oplusPowerBlockController$mKeyguardUnlockAnimationListener$1 = new OplusPowerBlockController$mKeyguardUnlockAnimationListener$1();
        oplusPowerBlockController$mKeyguardUnlockAnimationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUnlockAnimationListener = oplusPowerBlockController$mKeyguardUnlockAnimationListener$1;
        OplusPowerBlockController$resumeActivityListener$1 oplusPowerBlockController$resumeActivityListener$1 = new OplusPowerBlockController$resumeActivityListener$1();
        oplusPowerBlockController$resumeActivityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.resumeActivityListener = oplusPowerBlockController$resumeActivityListener$1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getScreenRealSleep() {
        return this.screenFinishedSleep && this.mScreenTurnedOff;
    }

    public static void updateAODModeFlag$default(OplusPowerBlockController oplusPowerBlockController, boolean z, int i) {
        int i2 = 0;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) == 0;
        if (oplusPowerBlockController.mScreenTurningOff && !z2 && AodManager.getInstance(oplusPowerBlockController.context).isInCall() && ((((WakefulnessLifecycle) oplusPowerBlockController.wakefulnessLifecycle.get()).getWakefulness() == 3 || ((WakefulnessLifecycle) oplusPowerBlockController.wakefulnessLifecycle.get()).getWakefulness() == 0) && ((WakefulnessLifecycle) oplusPowerBlockController.wakefulnessLifecycle.get()).getLastSleepReason() == 100)) {
            KgdLogUtil.i(TAG, "updateAODModeFlag, return, sleep by prox with in call");
            return;
        }
        if (!SmoothTransitionController.Companion.getInstance(oplusPowerBlockController.context).isBiometricAuthenticated && (oplusPowerBlockController.mScreenTurningOff || ((z || oplusPowerBlockController.mFpAuthInScreenOff) && oplusPowerBlockController.mScreenTurnedOff))) {
            i2 = 1;
        }
        CommonUtils.notifyAodMode(oplusPowerBlockController.context, i2, z2);
    }

    public final void addPowerBlockListener(PowerBlockListener powerBlockListener) {
        Iterator<T> it = this.mPowerBlockListeners.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == powerBlockListener) {
                return;
            }
        }
        this.mPowerBlockListeners.add(new WeakReference<>(powerBlockListener));
        removePowerBlockListener(null);
    }

    public final boolean getTemporaryCovering() {
        return this.temporaryCovering;
    }

    public final boolean isTouchFPInScreenOff() {
        return (this.mFpAuthInScreenOff && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mIsDreaming) || this.fpUnlockingInScreenOff;
    }

    public final boolean onPowerKeyWakeUpBeforeScreenOn() {
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportSidefps() || !((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) this.notificationShadeWindowController.get())).isPowerBlock() || ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).getLastWakeReason() != 98) {
            return false;
        }
        this.mShowWallpaperBeforeScreenOn = true;
        KgdLogUtil.i(TAG, "onPowerKeyWakeUpBeforeScreenOn, show wallpaper before screen on");
        return true;
    }

    public final void onStart() {
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.mUpdateMonitorCallback);
        ((ScreenLifecycle) this.screenLifecycle.get()).addObserver(this.mScreenLifeCycleObserver);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).addObserver(this.mWakefulnessObserver);
        ((KeyguardUnlockAnimationController) this.keyguardUnlockAnimationController.get()).addKeyguardUnlockAnimationListener(this.mKeyguardUnlockAnimationListener);
        SmoothTransitionController.Companion.getInstance(this.context).setOplusPowerBlockReference(this);
        AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(this.context);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        aODDisplayUtil.registerOplusDisplayStateListener(anonymousClass1);
        KeyguardRapidUnlockUtils.Companion.getInstance().addResumeActivityListener(this.resumeActivityListener);
        ((PanoramicAODUIDeBurnInControllerImpl) this.oplusPanoramicAodController.get()).initUIForUIDeBurnIn();
    }

    public final void removePowerBlockListener(final PowerBlockListener powerBlockListener) {
        this.mPowerBlockListeners.removeIf(new Predicate() { // from class: com.oplus.keyguard.OplusPowerBlockController.removePowerBlockListener.1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((WeakReference) obj).get() == powerBlockListener;
            }
        });
    }

    public final void resetBiometricPowerBlock(String str) {
        if (!this.mScreenTurnedOff) {
            SystemUIThreadUtil.getMainHandler().removeCallbacks(this.mBlockTimeOut);
        }
        boolean z = this.mFpAuthInScreenOff;
        this.mFpAuthInScreenOff = false;
        if (this.fpUnlockingInScreenOff && str.equals("UnlockAnimationStarted") && !((OplusKeyguardUnlockAnimationControllerEx) this.oplusKeyguardUnlockAnimationController.get()).isUnlockToLauncher()) {
            this.fpUnlockingInScreenOff = false;
            this.mScreenTurnedOff = false;
        }
        if (z && !this.fpUnlockingInScreenOff) {
            KeyguardRapidUnlockUtils.Companion.getInstance().clearPanoramicAodFpUnlockIfAuthAbandoned(str);
        }
        updatePowerBlock(str);
    }

    public final void setTemporaryCovering(boolean z) {
        this.temporaryCovering = z;
    }

    public final boolean shouldRealBlock() {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        return (companion.getInstance(this.context).isWorkShopAod() || companion.getInstance(this.context).isPanoramicAod()) ? false : true;
    }

    public final void updatePowerBlock(String str) {
        boolean z = ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mIsDreaming;
        boolean z2 = this.mFpAuthInScreenOff;
        boolean z3 = this.mScreenTurnedOff;
        boolean z4 = this.fpUnlockingInScreenOff;
        boolean z5 = this.screenFinishedSleep;
        boolean screenRealSleep = getScreenRealSleep();
        boolean z6 = this.mInOccluding;
        boolean z7 = this.mShowWallpaperBeforeScreenOn;
        boolean z8 = KeyguardRapidUnlockUtils.Companion.getInstance().hasResume;
        boolean z9 = ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardGoingAway;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("updatePowerBlock mFpAuthInScreenOff:", ", mScreenTurnedOff:", ", dreaming=", z2, z3);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", fpUnlockingInScreenOff:", ", screenFinishedSleep:", sbM, z, z4);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", screenRealSleep:", ", mInOccluding:", sbM, z5, screenRealSleep);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", showWallpaperBeforeScreenOn:", ", hasResumeActivity:", sbM, z6, z7);
        KeyguardLogger$$ExternalSyntheticOutline0.m(", isKeyguardGoingAway:", ", reason:", sbM, z8, z9);
        KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, str, TAG);
        boolean z10 = true;
        boolean z11 = (this.mFpAuthInScreenOff && z) || this.mScreenTurnedOff || this.mInOccluding || this.fpUnlockingInScreenOff;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            z11 = z11 || getScreenRealSleep();
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportSidefps()) {
            if (!z11 && !this.mFpAuthInScreenOff) {
                z10 = false;
            }
            z11 = z10;
        }
        KeyguardVFXController.Companion.getInstance(this.context).setPowerBlock(z11, str);
        if (z11 != ((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) this.notificationShadeWindowController.get())).isPowerBlock()) {
            ((NotificationShadeWindowController) this.notificationShadeWindowController.get()).setPowerBlock(z11);
            if (!z11) {
                this.mShowWallpaperBeforeScreenOn = false;
            }
            updateTemporaryCovering();
            updateAODModeFlag$default(this, false, 3);
            Iterator<T> it = this.mPowerBlockListeners.iterator();
            while (it.hasNext()) {
                PowerBlockListener powerBlockListener = (PowerBlockListener) ((WeakReference) it.next()).get();
                if (powerBlockListener != null) {
                    ((SmoothTransitionController$powerBlockListener$1) powerBlockListener).onPowerBlockCallback(((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) this.notificationShadeWindowController.get())).isPowerBlock(), str);
                }
            }
        }
        if (!this.mFpAuthInScreenOff) {
            SmoothTransitionController.Companion.getInstance(this.context).onScreenOffFingerprintAuthFinished(str);
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isNonLocalHbmSupportOpticalFp()) {
            AODDisplayUtil.getInstance(this.context).refreshRealPowerBlock(Boolean.valueOf(isTouchFPInScreenOff()), "updateRealPowerBlockWhenNonLocalHbm");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateTemporaryCovering() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusPowerBlockController.updateTemporaryCovering():void");
    }
}
