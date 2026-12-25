package com.android.systemui.screenshot;

import android.animation.Animator;
import com.android.systemui.screenshot.ScreenshotController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotController$startAnimation$lambda$5$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ ScreenshotController.RunnableC15643.AnonymousClass1 $onAnimationComplete$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$onAnimationComplete$inlined.run();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
