package com.android.wm.shell.splitscreen.animation;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ChangeAnimationSpec implements AnimationSpec {
    private static final int ANIMATION_DURATION = 336;
    private Animation mAnimation;
    private final Rect mEndBounds;
    private final boolean mIsSnapshot;
    private final Rect mStartBounds;
    private final float[] mFloats = new float[9];
    private final float[] mVecs = new float[4];
    private final Transformation mTransformation = new Transformation();
    private final Rect mTmpRect = new Rect();

    public ChangeAnimationSpec(Rect rect, Rect rect2, Rect rect3, boolean z) {
        this.mStartBounds = new Rect(rect);
        this.mEndBounds = new Rect(rect2);
        this.mIsSnapshot = z;
        loadAnimation(336L, rect3);
    }

    private void loadAnimation(long j, Rect rect) {
        boolean z = (this.mEndBounds.height() + (this.mEndBounds.width() - this.mStartBounds.width())) - this.mStartBounds.height() >= 0;
        long j2 = (long) (j * 0.7f);
        float fWidth = ((this.mStartBounds.width() * 0.7f) / this.mEndBounds.width()) + 0.3f;
        float fHeight = ((this.mStartBounds.height() * 0.7f) / this.mEndBounds.height()) + 0.3f;
        AnimationSet animationSet = new AnimationSet(true);
        if (this.mIsSnapshot) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(j2);
            if (!z) {
                alphaAnimation.setStartOffset(j - j2);
            }
            animationSet.addAnimation(alphaAnimation);
            float f = 1.0f / fWidth;
            float f2 = 1.0f / fHeight;
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, f, f2, f2);
            scaleAnimation.setDuration(j);
            animationSet.addAnimation(scaleAnimation);
            animationSet.initialize(this.mStartBounds.width(), this.mStartBounds.height(), this.mEndBounds.width(), this.mEndBounds.height());
        } else {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(fWidth, 1.0f, fHeight, 1.0f);
            scaleAnimation2.setDuration(j2);
            if (!z) {
                scaleAnimation2.setStartOffset(j - j2);
            }
            animationSet.addAnimation(scaleAnimation2);
            float f3 = this.mStartBounds.left;
            Rect rect2 = this.mEndBounds;
            TranslateAnimation translateAnimation = new TranslateAnimation(f3, rect2.left, r1.top, rect2.top);
            translateAnimation.setDuration(j);
            animationSet.addAnimation(translateAnimation);
            Rect rect3 = new Rect(this.mStartBounds);
            Rect rect4 = new Rect(this.mEndBounds);
            rect3.offsetTo(0, 0);
            rect4.offsetTo(0, 0);
            ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect3, rect4);
            clipRectAnimation.setDuration(j);
            animationSet.addAnimation(clipRectAnimation);
            animationSet.initialize(this.mStartBounds.width(), this.mStartBounds.height(), rect.width(), rect.height());
        }
        this.mAnimation = animationSet;
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
        Animation animation = this.mAnimation;
        animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
        boolean z = this.mIsSnapshot;
        Transformation transformation = this.mTransformation;
        if (z) {
            transaction.setMatrix(surfaceControl, transformation.getMatrix(), this.mFloats);
            transaction.setAlpha(surfaceControl, this.mTransformation.getAlpha());
            return;
        }
        Matrix matrix = transformation.getMatrix();
        transaction.setMatrix(surfaceControl, matrix, this.mFloats);
        float[] fArr = this.mVecs;
        fArr[2] = 0.0f;
        fArr[1] = 0.0f;
        fArr[3] = 1.0f;
        fArr[0] = 1.0f;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.mVecs;
        fArr2[0] = 1.0f / fArr2[0];
        fArr2[3] = 1.0f / fArr2[3];
        Rect clipRect = this.mTransformation.getClipRect();
        Rect rect = this.mTmpRect;
        float f = clipRect.left;
        float[] fArr3 = this.mVecs;
        float f2 = fArr3[0];
        rect.left = (int) ((f * f2) + 0.5f);
        rect.right = (int) ((clipRect.right * f2) + 0.5f);
        float f3 = clipRect.top;
        float f4 = fArr3[3];
        rect.top = (int) ((f3 * f4) + 0.5f);
        rect.bottom = (int) ((clipRect.bottom * f4) + 0.5f);
        transaction.setWindowCrop(surfaceControl, rect);
    }

    @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
    public long getDuration() {
        return 336L;
    }
}
