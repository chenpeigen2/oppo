package com.oplus.keyguard;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPowerBlockController$mScreenLifeCycleObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        SystemUIThreadUtil.getMainHandler().removeCallbacks(this.this$0.mBlockTimeOut);
        this.this$0.mScreenTurnedOff = true;
        this.this$0.fpUnlockingInScreenOff = false;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() && !this.this$0.getScreenRealSleep()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusPowerBlockController-->onScreenTurnedOff is not real sleep, do not update powerBlock");
                return;
            }
            return;
        }
        if (!AodData.getInstance(this.this$0.context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportSidefps() && !this.this$0.mScreenTurningOff) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusPowerBlockController-->onScreenTurnedOff event that triggers after onScreenTurningOn, do not update powerBlock");
                    return;
                }
                return;
            }
        }
        this.this$0.updatePowerBlock("ScreenTurnedOff");
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup windowRootView = ((NotificationShadeWindowController) this.this$0.notificationShadeWindowController.get()).getWindowRootView();
        if (windowRootView == null || windowRootView.getVisibility() != 0) {
            this.this$0.mFpAuthInScreenOff = false;
            this.this$0.mInOccluding = false;
        } else if (this.this$0.mFpAuthInScreenOff || this.this$0.mInOccluding) {
            SystemUIThreadUtil.getMainHandler().postDelayed(this.this$0.mBlockTimeOut, 1000L);
        }
        this.this$0.mScreenTurnedOff = false;
        OplusPowerBlockController oplusPowerBlockController = this.this$0;
        if (!oplusPowerBlockController.mInOccluding) {
            oplusPowerBlockController.mInOccluding = false;
            oplusPowerBlockController.updatePowerBlock(OplusPowerBlockController.REASON_TRUNON);
        } else if (windowRootView != null && (viewTreeObserver = windowRootView.getViewTreeObserver()) != null) {
            OplusPowerBlockController oplusPowerBlockController2 = this.this$0;
            OplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1 oplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1 = new OplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1();
            oplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1.this$0 = oplusPowerBlockController2;
            oplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1.$it = viewTreeObserver;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(oplusPowerBlockController$mScreenLifeCycleObserver$1$onScreenTurnedOn$1$1);
        }
        if (!((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) this.this$0.notificationShadeWindowController.get())).isPowerBlock()) {
            this.this$0.mShowWallpaperBeforeScreenOn = false;
        }
        OplusPowerBlockController.updateAODModeFlag$default(this.this$0, false, 1);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        this.this$0.mScreenTurningOff = true;
        this.this$0.mShowWallpaperBeforeScreenOn = false;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding() && !((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mShowing) {
            SmoothTransitionController.Companion.getClass();
            if (!SmoothTransitionController.isGoingToSleep) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusPowerBlockController-->onScreenTurningOff event that not going to sleep, do not update aod mode");
                    return;
                }
                return;
            }
        }
        OplusPowerBlockController.updateAODModeFlag$default(this.this$0, false, 3);
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        this.this$0.mScreenTurningOff = false;
        OplusPowerBlockController oplusPowerBlockController = this.this$0;
        OplusPowerBlockController.updateAODModeFlag$default(oplusPowerBlockController, ((WakefulnessLifecycle) oplusPowerBlockController.wakefulnessLifecycle.get()).getLastWakeReason() == 98, 2);
    }
}
