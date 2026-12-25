package com.oplus.systemui.aod.display;

import android.os.Handler;
import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.OplusKeyguardViewMediatorEx;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$mWakefullnessLifeLifecycle$1 implements WakefulnessLifecycle.Observer {
    public /* synthetic */ SmoothTransitionController this$0;

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedGoingToSleep() {
        SmoothTransitionController smoothTransitionController = this.this$0;
        AODDisplayUtil aodDisplayUtil = smoothTransitionController.getAodDisplayUtil();
        aodDisplayUtil.getClass();
        AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(4);
        aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aodDisplayUtil;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aODDisplayUtil$$ExternalSyntheticLambda0);
        if (smoothTransitionController.getAodDisplayUtil().isClassicProcessType() && OplusSubDisplayUtils.Companion.getInstance(smoothTransitionController.getMContext()).getSubDisplayShow()) {
            DreamHelper.getInstance().shouldHideRootLayoutOrNot(false);
        }
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onFinishedWakingUp() {
        OplusKeyguardDependencyEx oplusKeyguardDependencyEx;
        OplusKeyguardViewMediatorEx oplusKeyguardViewMediatorEx;
        KeyguardViewMediator keyguardViewMediator;
        SmoothTransitionController smoothTransitionController = this.this$0;
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        smoothTransitionController.fixOrphanAodShowStateIfNeed("onFinishedWakingUp");
        if (!this.this$0.getAodDisplayUtil().mUserUnlocked) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isFactoryMode() && SmoothTransitionController.currentUserId == 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                    Log.d("SystemUi--Aod", "SmoothTransitionController-->onFinishedWakingUp, current user haven't unlock screen, return.");
                    return;
                }
                return;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onFinishedWakingUp");
        }
        AODDisplayUtil aodDisplayUtil = this.this$0.getAodDisplayUtil();
        SmoothTransitionController.Companion.getClass();
        boolean z = SmoothTransitionController.isScreenON;
        if (aodDisplayUtil.mFirstGSByTimeout && ((oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)) == null || (oplusKeyguardViewMediatorEx = oplusKeyguardDependencyEx.getOplusKeyguardViewMediatorEx()) == null || (keyguardViewMediator = oplusKeyguardViewMediatorEx.getKeyguardViewMediator()) == null || !keyguardViewMediator.mDeviceInteractive)) {
            LogUtil.w(LogUtil.TAG_AOD, "AODDisplayUtil", "onFinishedWakingUp first GS timeout, not interactive, skip hide, pmWakeReason=" + aodDisplayUtil.mPmWakeReason);
            return;
        }
        if ((aodDisplayUtil.isOffWhileDreaming() || aodDisplayUtil.isPanoramicProcessType()) && z && !aodDisplayUtil.isDreaming()) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onFinishedWakingUp hideAodBlackView");
            }
            if (aodDisplayUtil.mOplusAODMaskAnimController.checkMaskShow()) {
                aodDisplayUtil.hideAodBlackView("onFinishedWakingUp");
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "AODDisplayUtil", "onFinishedWakingUp, post hideAodBlackView");
            }
            Handler handler = aodDisplayUtil.mMainHandler;
            AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(27);
            aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aodDisplayUtil;
            VarHandle.storeStoreFence();
            handler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStartedGoingToSleep() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController$mWakefullnessLifeLifecycle$1.onStartedGoingToSleep():void");
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedWakingUp() {
        SmoothTransitionController.Companion.setGoingToSleep(false);
        SmoothTransitionController smoothTransitionController = this.this$0;
        smoothTransitionController.hasSwitchDarkModeInSleep = false;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onStartedWakingUp");
        }
        SmoothTransitionController.access$notifyPanoramicAodStateToVRR(smoothTransitionController, false, false);
        SmoothTransitionController.access$updateCurrentAODType(smoothTransitionController);
        NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) Dependency.sDependency.getDependencyInner(NotificationShadeWindowController.class);
        if (notificationShadeWindowController != null) {
            notificationShadeWindowController.setShadeFadingIn(false);
        }
        smoothTransitionController.notifyStartedWakingUpUiStateOfSmoothTransition(false);
    }
}
