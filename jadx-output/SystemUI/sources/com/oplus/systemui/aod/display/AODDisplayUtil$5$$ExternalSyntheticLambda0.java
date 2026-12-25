package com.oplus.systemui.aod.display;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.sensor.AodSensorManager;
import com.oplus.systemui.aod.sensor.backlight.OplusAODLightController;
import com.oplusos.systemui.common.util.ScrimUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AODDisplayUtil$5$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AODDisplayUtil.AnonymousClass5 f$0;

    public /* synthetic */ AODDisplayUtil$5$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AODDisplayUtil.AnonymousClass5 anonymousClass5 = this.f$0;
        switch (i) {
            case 0:
                anonymousClass5.this$0.mFPDelayAuth = false;
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).updateFingerprintListeningState(2);
                break;
            case 1:
                if (ScrimUtil.isLowGaussianLevel(anonymousClass5.this$0.mContext, false)) {
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardBottomAreaController().hideOplusKgdTips("lowAnimLevel dozeStartShow");
                    break;
                }
                break;
            default:
                AODDisplayUtil aODDisplayUtil = anonymousClass5.this$0;
                if (aODDisplayUtil.isDreaming()) {
                    OplusAODLightController oplusAODLightController = AodSensorManager.getInstance(aODDisplayUtil.mContext).mAodLightController;
                    if (oplusAODLightController != null) {
                        oplusAODLightController.setDozeBrightnessFromEnv();
                    }
                    aODDisplayUtil.mSmoothTransitionController.enterTransitionScreenStateControl();
                    break;
                }
                break;
        }
    }
}
