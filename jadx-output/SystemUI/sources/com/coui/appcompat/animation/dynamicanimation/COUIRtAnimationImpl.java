package com.coui.appcompat.animation.dynamicanimation;

import com.oplus.view.IRtAnimationTarget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIRtAnimationImpl implements IRtAnimationTarget {
    public final COUISpringAnimation mSpringAnimation;

    public COUIRtAnimationImpl(COUISpringAnimation cOUISpringAnimation) {
        this.mSpringAnimation = cOUISpringAnimation;
    }

    public final void animateToFinalPosition(float f) {
        this.mSpringAnimation.animateToFinalPosition(f);
    }

    public final void cancel() {
        this.mSpringAnimation.cancel();
    }

    public final boolean doFrame(long j) {
        return this.mSpringAnimation.doAnimationFrame(j);
    }

    public final void end() {
        this.mSpringAnimation.skipToEnd();
    }

    public final boolean isRunning() {
        return this.mSpringAnimation.mRunning;
    }

    public final void setAnimationHandler() {
        this.mSpringAnimation.setEnableNonMainThread(true);
        this.mSpringAnimation.setAnimationHandler(COUIRtAnimationHandler.getInstance());
    }

    public final void skipToEnd() {
        this.mSpringAnimation.skipToEnd();
    }

    public final void start() {
        this.mSpringAnimation.start();
    }

    public final boolean doFrame(long j, boolean z) {
        return this.mSpringAnimation.doAnimationFrame(j);
    }
}
