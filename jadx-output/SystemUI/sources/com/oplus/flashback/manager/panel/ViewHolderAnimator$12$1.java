package com.oplus.flashback.manager.panel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ViewHolderAnimator$12$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId = 0;
    public final /* synthetic */ Object this$1;

    public ViewHolderAnimator$12$1(ViewHolderAnimator.AnonymousClass6 anonymousClass6) {
        this.this$1 = anonymousClass6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                super.onAnimationEnd(animator);
                ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda0 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(2);
                viewHolderAnimator$6$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda0);
                break;
            default:
                super.onAnimationEnd(animator);
                ViewHolderAnimator$6$$ExternalSyntheticLambda0 viewHolderAnimator$6$$ExternalSyntheticLambda02 = new ViewHolderAnimator$6$$ExternalSyntheticLambda0(3);
                viewHolderAnimator$6$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                ViewHolderAnimator.postFrameCallback(viewHolderAnimator$6$$ExternalSyntheticLambda02);
                break;
        }
    }

    public ViewHolderAnimator$12$1(ViewHolderAnimator.AnonymousClass6 anonymousClass6, byte b) {
        this.this$1 = anonymousClass6;
    }
}
