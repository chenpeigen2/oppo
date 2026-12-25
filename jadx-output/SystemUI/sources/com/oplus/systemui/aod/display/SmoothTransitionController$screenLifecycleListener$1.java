package com.oplus.systemui.aod.display;

import android.util.Log;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SmoothTransitionController$screenLifecycleListener$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ SmoothTransitionController this$0;

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScreenTurnedOff() {
        /*
            r5 = this;
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L15
            java.lang.String r0 = "Aod"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L15
            java.lang.String r0 = "SystemUi--Aod"
            java.lang.String r1 = "SmoothTransitionController-->onScreenTurnedOff"
            android.util.Log.d(r0, r1)
        L15:
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r0 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            r1 = 0
            r0.setScreenON(r1)
            com.oplus.systemui.aod.display.SmoothTransitionController r2 = r5.this$0
            java.lang.String r3 = "onScreenTurnedOff"
            r2.setDuringSmtProcessing(r3, r1)
            r2 = 1
            r0.setHadBeenScreenOffLastGoingSleep(r2)
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.SmoothTransitionController.access$updateCurrentAODType(r0)
            boolean r0 = com.oplus.systemui.aod.display.SmoothTransitionController.isGoingToSleep
            if (r0 == 0) goto L35
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.SmoothTransitionController.notifyPowerOffUiStateOfSmoothTransition$default(r0)
        L35:
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.SmoothTransitionController.access$getAodDisplayUtil(r0)
            boolean r0 = r0.isPanoramicProcessType()
            if (r0 == 0) goto L65
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            android.content.Context r0 = r0.getMContext()
            com.oplus.systemui.aod.sensor.AodSensorManager r0 = com.oplus.systemui.aod.sensor.AodSensorManager.getInstance(r0)
            com.oplus.systemui.aod.display.OplusWakeUpController$Companion r3 = com.oplus.systemui.aod.display.OplusWakeUpController.Companion
            android.content.Context r4 = r0.mContext
            com.oplus.systemui.aod.display.OplusWakeUpController r3 = r3.getInstance(r4)
            com.oplus.systemui.aod.sensor.AodSensorManager$1 r0 = r0.wakeUpCallback
            r3.addWakeUpCallback(r2, r0)
            boolean r0 = com.oplusos.systemui.common.util.ScrimUtil.isClassicAnimLevel()
            if (r0 == 0) goto L65
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.systemui.aod.display.SmoothTransitionController$screenLifecycleListener$1$onScreenTurnedOff$2 r2 = com.oplus.systemui.aod.display.SmoothTransitionController$screenLifecycleListener$1$onScreenTurnedOff$2.INSTANCE
            r0.postOnMainThreadImmediately(r2)
        L65:
            java.lang.Class<com.android.systemui.statusbar.NotificationShadeWindowController> r0 = com.android.systemui.statusbar.NotificationShadeWindowController.class
            com.android.systemui.Dependency r2 = com.android.systemui.Dependency.sDependency
            java.lang.Object r0 = r2.getDependencyInner(r0)
            com.android.systemui.statusbar.NotificationShadeWindowController r0 = (com.android.systemui.statusbar.NotificationShadeWindowController) r0
            if (r0 == 0) goto L74
            r0.setShadeFadingIn(r1)
        L74:
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.SmoothTransitionController.access$getAodDisplayUtil(r0)
            boolean r0 = r0.isClassicProcessType()
            if (r0 == 0) goto L92
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils$Companion r0 = com.oplus.systemui.subdisplay.OplusSubDisplayUtils.Companion
            com.oplus.systemui.aod.display.SmoothTransitionController r2 = r5.this$0
            android.content.Context r2 = r2.getMContext()
            com.oplus.systemui.subdisplay.OplusSubDisplayUtils r0 = r0.getInstance(r2)
            boolean r0 = r0.getSubDisplayShow()
            if (r0 == 0) goto Lab
        L92:
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.SmoothTransitionController.access$getAodDisplayUtil(r0)
            int r0 = r0.getPmWakeReason()
            r2 = 98
            if (r0 != r2) goto Lb2
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()
            if (r0 == 0) goto Lb2
        Lab:
            com.oplus.systemui.aod.common.DreamHelper r0 = com.oplus.systemui.aod.common.DreamHelper.getInstance()
            r0.shouldHideRootLayoutOrNot(r1)
        Lb2:
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.SmoothTransitionController.access$getAodDisplayUtil(r0)
            int r0 = r0.getPerformAodType()
            r1 = 2
            if (r0 != r1) goto Ldf
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r5.this$0
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.SmoothTransitionController.access$getAodDisplayUtil(r0)
            boolean r0 = r0.isDreaming()
            if (r0 == 0) goto Ldf
            com.oplusos.keyguard.utils.KeyguardThreadUtil$Companion r0 = com.oplusos.keyguard.utils.KeyguardThreadUtil.Companion
            com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1 r1 = new com.oplus.systemui.aod.display.SmoothTransitionController$updateCurrentAODType$2$1
            com.oplus.systemui.aod.display.SmoothTransitionController r5 = r5.this$0
            r2 = 3
            r1.<init>(r2)
            r1.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r2 = 100
            r0.runOnWorkThreadDelay(r1, r2)
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.display.SmoothTransitionController$screenLifecycleListener$1.onScreenTurnedOff():void");
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "SmoothTransitionController-->onScreenTurnedOn");
        }
        SmoothTransitionController.Companion.setScreenON(true);
        this.this$0.setDuringSmtProcessing("onScreenTurnedOn", false);
        SmoothTransitionController.access$updateCurrentAODType(this.this$0);
        if (!SmoothTransitionController.isGoingToSleep) {
            this.this$0.getAodDisplayUtil().hideAodBlackView("onScreenTurnedOn");
        }
        AODDisplayUtil aodDisplayUtil = this.this$0.getAodDisplayUtil();
        aodDisplayUtil.getClass();
        AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(4);
        aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aodDisplayUtil;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aODDisplayUtil$$ExternalSyntheticLambda0);
        this.this$0.updatePanoramicAodUiState(true);
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        SmoothTransitionController smoothTransitionController = this.this$0;
        SmoothTransitionController$updateCurrentAODType$2$1 smoothTransitionController$updateCurrentAODType$2$1 = new SmoothTransitionController$updateCurrentAODType$2$1(4);
        smoothTransitionController$updateCurrentAODType$2$1.this$0 = smoothTransitionController;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(smoothTransitionController$updateCurrentAODType$2$1);
    }
}
