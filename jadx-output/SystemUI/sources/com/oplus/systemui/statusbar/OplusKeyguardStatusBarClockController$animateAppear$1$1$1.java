package com.oplus.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardStatusBarClockController$animateAppear$1$1$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ OplusKeyguardStatusBarClockController this$0;

    public /* synthetic */ OplusKeyguardStatusBarClockController$animateAppear$1$1$1(OplusKeyguardStatusBarClockController oplusKeyguardStatusBarClockController, int i) {
        this.$r8$classId = i;
        this.this$0 = oplusKeyguardStatusBarClockController;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.showClockInternal();
                break;
            default:
                this.this$0.hideClockInternal();
                break;
        }
    }
}
