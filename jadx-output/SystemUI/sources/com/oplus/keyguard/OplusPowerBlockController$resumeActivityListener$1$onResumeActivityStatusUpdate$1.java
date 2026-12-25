package com.oplus.keyguard;

import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1 implements Runnable {
    public /* synthetic */ boolean $resume;
    public /* synthetic */ OplusPowerBlockController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && this.$resume && this.this$0.mFpAuthInScreenOff && !this.this$0.mScreenTurnedOff) {
            this.this$0.fpUnlockingInScreenOff = true;
        } else {
            this.this$0.fpUnlockingInScreenOff = false;
        }
        this.this$0.updatePowerBlock("resumeActivity");
    }
}
