package com.android.wm.shell.splitscreen.animation;

import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class CustomAnimationSpec implements AnimationSpec {
    private static final int ANIMATION_DURATION = 336;
    private final Animation mAnimation;
    private final float[] mFloats = new float[9];
    private final Transformation mTransformation = new Transformation();

    public CustomAnimationSpec() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.mAnimation = alphaAnimation;
        alphaAnimation.initialize(0, 0, 0, 0);
        alphaAnimation.setDuration(336L);
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
        Animation animation = this.mAnimation;
        animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
        onApply(transaction, surfaceControl, this.mTransformation.getAlpha());
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public long getDuration() {
        return this.mAnimation.getDuration();
    }

    public abstract void onApply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f);

    public void setDuration(long j) {
        this.mAnimation.setDuration(j);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.mAnimation.setInterpolator(interpolator);
    }
}
