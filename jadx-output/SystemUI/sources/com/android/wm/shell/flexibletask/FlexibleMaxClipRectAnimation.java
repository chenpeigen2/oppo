package com.android.wm.shell.flexibletask;

import android.graphics.Rect;
import android.view.animation.ClipRectAnimation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FlexibleMaxClipRectAnimation extends ClipRectAnimation {
    private static final String TAG = "FlexibleMaxClipRectAnimation";
    private static final float VALUE0_0 = 0.0f;
    private static final float VALUE1_0 = 1.0f;
    private Interpolator mLRTranslateInterpolator;
    private float mNormalizedTime;
    private Interpolator mTBTranslateInterpolator;

    public FlexibleMaxClipRectAnimation(Rect rect, Rect rect2, Interpolator interpolator, Interpolator interpolator2) {
        super(rect, rect2);
        this.mLRTranslateInterpolator = interpolator;
        this.mTBTranslateInterpolator = interpolator2;
    }

    public void applyTransformation(float f, Transformation transformation) {
        Interpolator interpolator = this.mLRTranslateInterpolator;
        if (interpolator == null || this.mTBTranslateInterpolator == null) {
            return;
        }
        float interpolation = interpolator.getInterpolation(this.mNormalizedTime);
        float interpolation2 = this.mTBTranslateInterpolator.getInterpolation(this.mNormalizedTime);
        Rect rect = ((ClipRectAnimation) this).mFromRect;
        int i = rect.left;
        Rect rect2 = ((ClipRectAnimation) this).mToRect;
        transformation.setClipRect(i + ((int) ((rect2.left - i) * interpolation)), rect.top + ((int) ((rect2.top - r3) * interpolation2)), rect.right + ((int) ((rect2.right - r4) * interpolation)), rect.bottom + ((int) ((rect2.bottom - r7) * interpolation2)));
    }

    public boolean getTransformation(long j, Transformation transformation) {
        long startOffset = getStartOffset();
        long duration = getDuration();
        this.mNormalizedTime = duration != 0 ? (j - (getStartTime() + startOffset)) / duration : j < getStartTime() ? 0.0f : 1.0f;
        return super.getTransformation(j, transformation);
    }

    public void getTransformationAt(float f, Transformation transformation) {
        super.getTransformationAt(f, transformation);
    }
}
