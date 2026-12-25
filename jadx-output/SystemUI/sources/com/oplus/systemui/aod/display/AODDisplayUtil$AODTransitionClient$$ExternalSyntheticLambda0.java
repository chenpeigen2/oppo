package com.oplus.systemui.aod.display;

import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.display.AODDisplayUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AODDisplayUtil.AODTransitionClient f$0;

    public /* synthetic */ AODDisplayUtil$AODTransitionClient$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        AODDisplayUtil.AODTransitionClient aODTransitionClient = this.f$0;
        switch (i) {
            case 0:
                AODDisplayUtil.this.startOffForAODAnim();
                break;
            case 1:
                OplusAODMaskAnimController oplusAODMaskAnimController = AODDisplayUtil.this.mOplusAODMaskAnimController;
                if (oplusAODMaskAnimController.isAnimatorPaused()) {
                    oplusAODMaskAnimController.resumeAodMaskAnim();
                    break;
                }
                break;
            default:
                AODDisplayUtil.this.mOplusAODMaskAnimController.setAodMaskVisibleWhileNotInDuration();
                break;
        }
    }
}
