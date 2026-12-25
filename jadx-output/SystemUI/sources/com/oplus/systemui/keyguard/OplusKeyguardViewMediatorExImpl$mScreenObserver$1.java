package com.oplus.systemui.keyguard;

import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.OplusAODRefreshRateController;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.keyguard.gaia.OplusKeyguardGaiaManagerExImpl;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardViewMediatorExImpl$mScreenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusKeyguardViewMediatorExImpl this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
        ((StatusBarKeyguardViewManager) oplusKeyguardViewMediatorExImpl.statusBarKeyguardViewManager.get()).mPrimaryBouncerInteractor.cancelAutomaticShowDelay("screenTurnedOff");
        Handler handler = oplusKeyguardViewMediatorExImpl.mHandler;
        Boolean boolValueOf = handler != null ? Boolean.valueOf(handler.hasCallbacks(oplusKeyguardViewMediatorExImpl.detectBlackScreenRunnable)) : null;
        boolValueOf.getClass();
        if (boolValueOf.booleanValue()) {
            KgdLogUtil.i("OplusKeyguardViewMediator", "remove detect black screen runnable");
            Handler handler2 = oplusKeyguardViewMediatorExImpl.mHandler;
            if (handler2 != null) {
                handler2.removeCallbacks(oplusKeyguardViewMediatorExImpl.detectBlackScreenRunnable);
            }
        }
        ((OneShotAnimController) oplusKeyguardViewMediatorExImpl.oneShotAnimController.get()).handleOffWhileDreamingIfNeeded("onScreenTurnedOff");
        oplusKeyguardViewMediatorExImpl.hasScreenTurnedOff = true;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        Handler handler;
        OplusKeyguardViewMediatorExImpl.resetSystemUIDefaultUncaughtExceptionHandlerIfNeed();
        FingerPrintTimeStat.Companion.getInstance(this.this$0.context).getClass();
        FingerPrintTimeStat.onScreenTurnedOnTime = SystemClock.elapsedRealtime();
        KeyguardRapidUnlockUtils.Companion.checkNotificationShadeSurface(((NotificationShadeWindowControllerImpl) this.this$0.notificationShadeWindowController.get()).getWindowRootView(), ((KeyguardViewMediator) this.this$0.keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRunning);
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.this$0.statusBarKeyguardViewManager.get();
        if (statusBarKeyguardViewManager.mFbeBouncerPendingScreenOn) {
            boolean z = statusBarKeyguardViewManager.mIsFbeBouncerModeForCurrentSleep;
            statusBarKeyguardViewManager.mFbeBouncerPendingScreenOn = false;
            statusBarKeyguardViewManager.mIsFbeBouncerModeForCurrentSleep = false;
            if (z && statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) statusBarKeyguardViewManager.mKeyguardStateController;
                if (keyguardStateControllerImpl.mShowing && !keyguardStateControllerImpl.mOccluded && !keyguardStateControllerImpl.mKeyguardGoingAway && !statusBarKeyguardViewManager.mCentralSurfaces.mIsLaunchingActivityOverLockscreen && !statusBarKeyguardViewManager.mDozing && !statusBarKeyguardViewManager.mIsSleeping && !statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing()) {
                    Log.i("StatusBarKeyguardViewManager", "show deferred FBE bouncer after screen turned on");
                    statusBarKeyguardViewManager.showBouncerOrKeyguard("onScreenTurnedOnFbe", false);
                }
            }
        }
        Handler handler2 = this.this$0.mHandler;
        Boolean boolValueOf = handler2 != null ? Boolean.valueOf(handler2.hasCallbacks(this.this$0.detectBlackScreenRunnable)) : null;
        boolValueOf.getClass();
        if (boolValueOf.booleanValue() && (handler = this.this$0.mHandler) != null) {
            handler.removeCallbacks(this.this$0.detectBlackScreenRunnable);
        }
        KgdLogUtil.i("OplusKeyguardViewMediator", "post detect black screen runnable, delay 6000");
        Handler handler3 = this.this$0.mHandler;
        if (handler3 != null) {
            handler3.postDelayed(this.this$0.detectBlackScreenRunnable, 6000L);
        }
        OplusAODRefreshRateController oplusAODRefreshRateController = AODDisplayUtil.getInstance(this.this$0.context).mOplusAODRefreshRateController;
        if (oplusAODRefreshRateController != null) {
            oplusAODRefreshRateController.updateRefreshRateIfNeeded(2, false, "onScreenTurnedOn", false);
        }
        AODDisplayUtil.getInstance(this.this$0.context).dispatchScreenStateChanged(2);
        this.this$0.hasScreenTurnedOff = false;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        FingerPrintTimeStat.Companion companion = FingerPrintTimeStat.Companion;
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = this.this$0;
        companion.getInstance(oplusKeyguardViewMediatorExImpl.context).getClass();
        FingerPrintTimeStat.onScreenTurningOnTime = SystemClock.elapsedRealtime();
        if (((OplusKeyguardVerifyManagerExImpl) oplusKeyguardViewMediatorExImpl.keyguardVerifyManagerLazy.get()).needVerifyPwdWhenSysRebooted()) {
            return;
        }
        ((OplusKeyguardGaiaManagerExImpl) oplusKeyguardViewMediatorExImpl.oplusKeyguardGaiaManagerLazy.get()).onEvent(101316, oplusKeyguardViewMediatorExImpl.mHandler);
    }
}
