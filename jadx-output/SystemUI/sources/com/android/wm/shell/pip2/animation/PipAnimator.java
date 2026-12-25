package com.android.wm.shell.pip2.animation;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PipAnimator extends ValueAnimator {
    protected Runnable mAnimationEndCallback;
    protected Runnable mAnimationStartCallback;

    public void setAnimationEndCallback(Runnable runnable) {
        this.mAnimationEndCallback = runnable;
    }

    public void setAnimationStartCallback(Runnable runnable) {
        this.mAnimationStartCallback = runnable;
    }
}
