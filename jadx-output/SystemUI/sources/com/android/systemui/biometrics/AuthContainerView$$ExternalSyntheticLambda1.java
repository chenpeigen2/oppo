package com.android.systemui.biometrics;

import android.content.res.Resources;
import android.view.ViewPropertyAnimator;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ AuthContainerView f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ AuthContainerView$$ExternalSyntheticLambda0 f$3;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        AuthContainerView authContainerView = this.f$0;
        long j = this.f$1;
        boolean z = this.f$2;
        Runnable runnable = this.f$3;
        OplusSysUiSchedMgr.getInstance().requestSysResource(OplusSysUiSchedMgr.UafSceneEvent.SYSTEMUI_SHOW_BIOMETRIC_PROMPT);
        ViewPropertyAnimator viewPropertyAnimatorWithLayer = authContainerView.animate().alpha(0.0f).setDuration(j).setInterpolator(authContainerView.mLinearOutSlowIn).setListener(authContainerView.getJankListener(authContainerView, "dismiss", j)).withLayer();
        if (j > 0) {
            AuthContainerView$$ExternalSyntheticLambda7 authContainerView$$ExternalSyntheticLambda7 = new AuthContainerView$$ExternalSyntheticLambda7();
            authContainerView$$ExternalSyntheticLambda7.f$0 = authContainerView;
            authContainerView$$ExternalSyntheticLambda7.f$1 = z;
            VarHandle.storeStoreFence();
            viewPropertyAnimatorWithLayer.setUpdateListener(authContainerView$$ExternalSyntheticLambda7);
            viewPropertyAnimatorWithLayer.withEndAction(runnable);
        }
        viewPropertyAnimatorWithLayer.start();
        if (j == 0) {
            runnable.run();
        }
    }
}
