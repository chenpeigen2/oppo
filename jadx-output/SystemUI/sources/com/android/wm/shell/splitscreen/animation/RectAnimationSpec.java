package com.android.wm.shell.splitscreen.animation;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.ClipRectAnimation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class RectAnimationSpec implements AnimationSpec {
    private static final int ANIMATION_DURATION = 336;
    private OnAnimationUpdateListener listener;
    private final Animation mAnimation;
    private final RectF mTmpDestinationRectF;
    private final RectF mTmpSourceRectF;
    private final float[] mFloats = new float[9];
    private final Transformation mTransformation = new Transformation();
    private final Matrix mTmpTransform = new Matrix();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(Rect rect);
    }

    public RectAnimationSpec(Rect rect, Rect rect2) {
        RectF rectF = new RectF();
        this.mTmpSourceRectF = rectF;
        this.mTmpDestinationRectF = new RectF();
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect, rect2);
        clipRectAnimation.setDuration(336L);
        this.mAnimation = clipRectAnimation;
        clipRectAnimation.initialize(0, 0, 0, 0);
        rectF.set(rect2);
        rectF.offsetTo(0.0f, 0.0f);
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
        Animation animation = this.mAnimation;
        animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
        Rect clipRect = this.mTransformation.getClipRect();
        OnAnimationUpdateListener onAnimationUpdateListener = this.listener;
        if (onAnimationUpdateListener != null) {
            onAnimationUpdateListener.onAnimationUpdate(clipRect);
        }
        this.mTmpDestinationRectF.set(clipRect);
        this.mTmpDestinationRectF.offsetTo(0.0f, 0.0f);
        this.mTmpTransform.setRectToRect(this.mTmpSourceRectF, this.mTmpDestinationRectF, Matrix.ScaleToFit.FILL);
        this.mTmpTransform.postTranslate(clipRect.left, clipRect.top);
        transaction.setMatrix(surfaceControl, this.mTmpTransform, this.mFloats);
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

    public void setOnAnimationUpdateListener(OnAnimationUpdateListener onAnimationUpdateListener) {
        this.listener = onAnimationUpdateListener;
    }
}
