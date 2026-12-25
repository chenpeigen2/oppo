package com.android.systemui.statusbar.notification;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsPropertyAnimator$startAnimation$startRunnable$1 implements Runnable {
    public /* synthetic */ COUISpringAnimation $animator;
    public /* synthetic */ OplusPropertyData $propertyData;

    @Override // java.lang.Runnable
    public final void run() {
        COUISpringAnimation cOUISpringAnimation = this.$animator;
        boolean z = cOUISpringAnimation.mRunning;
        cOUISpringAnimation.animateToFinalPosition(0.0f);
        this.$propertyData.setDelayRunnable(null);
        if (z) {
            return;
        }
        this.$animator.getSpring().setFinalPosition(0.0f);
        this.$animator.doAnimationFrame(OplusPhysicsPropertyAnimatorKt.getFrameTime());
    }
}
