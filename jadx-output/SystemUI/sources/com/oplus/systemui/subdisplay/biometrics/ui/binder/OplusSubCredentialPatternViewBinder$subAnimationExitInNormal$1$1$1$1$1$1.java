package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialPatternViewBinder$subAnimationExitInNormal$1$1$1$1$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ Runnable $runnable;

    public OplusSubCredentialPatternViewBinder$subAnimationExitInNormal$1$1$1$1$1$1(Runnable runnable) {
        this.$runnable = runnable;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable = this.$runnable;
        if (runnable != null) {
            runnable.run();
        }
    }
}
