package com.android.wm.shell.splitscreen.animation;

import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TranslateAnimationSpec implements AnimationSpec {
    private static final int ANIMATION_DURATION = 336;
    private final Animation mAnimation;
    private final float[] mFloats = new float[9];
    private final Transformation mTransformation = new Transformation();

    public TranslateAnimationSpec(int i, int i2, int i3, int i4) {
        TranslateAnimation translateAnimation = new TranslateAnimation(i, i2, i3, i4);
        this.mAnimation = translateAnimation;
        translateAnimation.initialize(0, 0, 0, 0);
        translateAnimation.setDuration(336L);
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
        Animation animation = this.mAnimation;
        animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
        transaction.setMatrix(surfaceControl, this.mTransformation.getMatrix(), this.mFloats);
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public long getDuration() {
        return this.mAnimation.getDuration();
    }

    public void setDuration(long j) {
        this.mAnimation.setDuration(j);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.mAnimation.setInterpolator(interpolator);
    }
}
