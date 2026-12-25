package com.android.wm.shell.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.Nullable;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.DefaultSurfaceAnimator;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SizeChangeAnimation {
    private static final int ANIMATION_RESOLUTION = 1000;
    private static final float DEFAULT_SCALE_FACTOR = 0.7f;
    private final Animation mAnimation;
    private final ValueAnimator mAnimator;
    private final boolean mIsCollapsing;

    @Nullable
    private final Animation mSnapshotAnim;
    final float[] mTmpFloats;
    final Matrix mTmpMatrix;
    private final Rect mTmpRect;
    final Transformation mTmpTransform;
    final float[] mTmpVecs;

    public SizeChangeAnimation(Rect rect, Rect rect2, float f, float f2) {
        this.mTmpRect = new Rect();
        this.mTmpTransform = new Transformation();
        this.mTmpMatrix = new Matrix();
        this.mTmpFloats = new float[9];
        this.mTmpVecs = new float[4];
        this.mAnimator = ValueAnimator.ofFloat(0.0f, 1.0f);
        boolean zIsCollapsing = isCollapsing(rect2);
        this.mIsCollapsing = zIsCollapsing;
        if (zIsCollapsing) {
            this.mAnimation = buildCollapsingAnimation(rect, rect2);
            this.mSnapshotAnim = null;
        } else {
            this.mAnimation = buildContainerAnimation(rect, rect2, f, f2);
            this.mSnapshotAnim = buildSnapshotAnimation(rect, rect2, f2);
        }
    }

    private void apply(View view, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, float f) {
        Animation animation;
        long j = (long) (f * 1000.0f);
        if (surfaceControl2 != null && (animation = this.mSnapshotAnim) != null) {
            animation.getTransformation(j, this.mTmpTransform);
            transaction.setMatrix(surfaceControl2, this.mTmpTransform.getMatrix(), this.mTmpFloats);
            transaction.setAlpha(surfaceControl2, this.mTmpTransform.getAlpha());
        }
        this.mAnimation.getTransformation(j, this.mTmpTransform);
        this.mTmpMatrix.set(this.mTmpTransform.getMatrix());
        this.mTmpMatrix.preTranslate(-view.getTranslationX(), -view.getTranslationY());
        this.mTmpMatrix.postTranslate(view.getTranslationX(), view.getTranslationY());
        view.setAnimationMatrix(this.mTmpMatrix);
        calcCurrentClipBounds(this.mTmpRect, this.mTmpTransform);
        transaction.setCrop(surfaceControl, this.mTmpRect);
        view.setClipBounds(this.mTmpRect);
        if (view.getViewRootImpl() != null) {
            view.getViewRootImpl().applyTransactionOnDraw(transaction);
        } else {
            transaction.apply();
        }
    }

    private ValueAnimator buildAnimatorInner(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, Consumer<Animator> consumer, SurfaceControl.Transaction transaction, @Nullable View view) {
        ValueAnimator valueAnimator = this.mAnimator;
        SizeChangeAnimation$$ExternalSyntheticLambda0 sizeChangeAnimation$$ExternalSyntheticLambda0 = new SizeChangeAnimation$$ExternalSyntheticLambda0();
        sizeChangeAnimation$$ExternalSyntheticLambda0.f$0 = surfaceControl2;
        sizeChangeAnimation$$ExternalSyntheticLambda0.f$1 = transaction;
        sizeChangeAnimation$$ExternalSyntheticLambda0.f$2 = view;
        sizeChangeAnimation$$ExternalSyntheticLambda0.f$3 = surfaceControl;
        sizeChangeAnimation$$ExternalSyntheticLambda0.f$4 = consumer;
        VarHandle.storeStoreFence();
        return DefaultSurfaceAnimator.setupValueAnimator(valueAnimator, animatorUpdateListener, sizeChangeAnimation$$ExternalSyntheticLambda0);
    }

    private static AnimationSet buildCollapsingAnimation(Rect rect, Rect rect2) {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(Interpolators.LINEAR);
        TranslateAnimation translateAnimation = new TranslateAnimation(rect.left, rect2.left - ((rect.width() - rect2.width()) / 2.0f), rect.top, rect2.top - ((rect.height() - rect2.height()) / 2.0f));
        translateAnimation.setDuration(1000L);
        animationSet.addAnimation(translateAnimation);
        Rect rect3 = new Rect(rect);
        Rect rect4 = new Rect(rect2.left, rect2.top, rect2.right + 1, rect2.bottom + 1);
        rect3.offsetTo(0, 0);
        rect4.offsetTo((rect.width() - rect2.width()) / 2, (rect.height() - rect2.height()) / 2);
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect3, rect4);
        clipRectAnimation.setDuration(1000L);
        animationSet.addAnimation(clipRectAnimation);
        animationSet.initialize(rect.width(), rect.height(), rect2.width(), rect2.height());
        return animationSet;
    }

    private static AnimationSet buildContainerAnimation(Rect rect, Rect rect2, float f, float f2) {
        boolean z = (rect2.height() + (rect2.width() - rect.width())) - rect.height() >= 0;
        long j = (long) (1000.0f * f2);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(Interpolators.LINEAR);
        PointF startScale = getStartScale(rect, rect2, f2);
        ScaleAnimation scaleAnimation = new ScaleAnimation(startScale.x, 1.0f, startScale.y, 1.0f);
        scaleAnimation.setDuration(j);
        long j2 = !z ? 1000 - j : 0L;
        scaleAnimation.setStartOffset(j2);
        animationSet.addAnimation(scaleAnimation);
        if (f != 1.0f) {
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(f, 1.0f, f, 1.0f);
            scaleAnimation2.setDuration(j);
            scaleAnimation2.setStartOffset(j2);
            animationSet.addAnimation(scaleAnimation2);
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(rect.left, rect2.left, rect.top, rect2.top);
        translateAnimation.setDuration(1000L);
        animationSet.addAnimation(translateAnimation);
        Rect rect3 = new Rect(rect);
        rect3.scale(f);
        Rect rect4 = new Rect(rect2);
        rect3.offsetTo(0, 0);
        rect4.offsetTo(0, 0);
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect3, rect4);
        clipRectAnimation.setDuration(1000L);
        animationSet.addAnimation(clipRectAnimation);
        animationSet.initialize(rect.width(), rect.height(), rect2.width(), rect2.height());
        return animationSet;
    }

    private static AnimationSet buildSnapshotAnimation(Rect rect, Rect rect2, float f) {
        boolean z = (rect2.height() + (rect2.width() - rect.width())) - rect.height() >= 0;
        long j = (long) (1000.0f * f);
        PointF startScale = getStartScale(rect, rect2, f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(Interpolators.LINEAR);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j);
        if (!z) {
            alphaAnimation.setStartOffset(1000 - j);
        }
        animationSet.addAnimation(alphaAnimation);
        float f2 = startScale.x;
        float f3 = startScale.y;
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f / f2, 1.0f / f2, 1.0f / f3, 1.0f / f3);
        scaleAnimation.setDuration(1000L);
        animationSet.addAnimation(scaleAnimation);
        animationSet.initialize(rect.width(), rect.height(), rect2.width(), rect2.height());
        return animationSet;
    }

    private void calcCurrentClipBounds(Rect rect, Transformation transformation) {
        float[] fArr = this.mTmpVecs;
        fArr[2] = 0.0f;
        fArr[1] = 0.0f;
        fArr[3] = 1.0f;
        fArr[0] = 1.0f;
        transformation.getMatrix().mapVectors(this.mTmpVecs);
        float[] fArr2 = this.mTmpVecs;
        fArr2[0] = 1.0f / fArr2[0];
        fArr2[3] = 1.0f / fArr2[3];
        Rect clipRect = transformation.getClipRect();
        float f = clipRect.left;
        float[] fArr3 = this.mTmpVecs;
        float f2 = fArr3[0];
        rect.left = (int) ((f * f2) + 0.5f);
        rect.right = (int) ((clipRect.right * f2) + 0.5f);
        float f3 = clipRect.top;
        float f4 = fArr3[3];
        rect.top = (int) ((f3 * f4) + 0.5f);
        rect.bottom = (int) ((clipRect.bottom * f4) + 0.5f);
    }

    private static PointF getStartScale(Rect rect, Rect rect2, float f) {
        return new PointF(getStartScale(rect.width(), rect2.width(), f), getStartScale(rect.height(), rect2.height(), f));
    }

    private static boolean isCollapsing(Rect rect) {
        return rect.width() == 0 || rect.height() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAnimator$1(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, Choreographer choreographer, ValueAnimator valueAnimator) {
        apply(transaction, surfaceControl, surfaceControl2, Math.clamp(valueAnimator.getAnimatedFraction(), 0.0f, 1.0f));
        transaction.setFrameTimelineVsync(choreographer.getVsyncId());
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$buildAnimatorInner$0(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, View view, SurfaceControl surfaceControl2, Consumer consumer, ValueAnimator valueAnimator) {
        if (surfaceControl != null) {
            transaction.reparent(surfaceControl, null);
        }
        if (view != null) {
            view.setClipBounds(null);
            view.setAnimationMatrix(null);
            transaction.setCrop(surfaceControl2, null);
        }
        transaction.apply();
        transaction.close();
        consumer.accept(valueAnimator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildViewAnimator$2(View view, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, ValueAnimator valueAnimator) {
        apply(view, transaction, surfaceControl, surfaceControl2, Math.clamp(valueAnimator.getAnimatedFraction(), 0.0f, 1.0f));
    }

    public ValueAnimator buildAnimator(SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, Consumer<Animator> consumer) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        Choreographer choreographer = Choreographer.getInstance();
        SizeChangeAnimation$$ExternalSyntheticLambda1 sizeChangeAnimation$$ExternalSyntheticLambda1 = new SizeChangeAnimation$$ExternalSyntheticLambda1(0);
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$0 = this;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$1 = transaction;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$2 = surfaceControl;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$3 = surfaceControl2;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$4 = choreographer;
        VarHandle.storeStoreFence();
        return buildAnimatorInner(sizeChangeAnimation$$ExternalSyntheticLambda1, surfaceControl, surfaceControl2, consumer, transaction, null);
    }

    public ValueAnimator buildViewAnimator(View view, SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, Consumer<Animator> consumer) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        SizeChangeAnimation$$ExternalSyntheticLambda1 sizeChangeAnimation$$ExternalSyntheticLambda1 = new SizeChangeAnimation$$ExternalSyntheticLambda1(1);
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$0 = this;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$4 = view;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$1 = transaction;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$2 = surfaceControl;
        sizeChangeAnimation$$ExternalSyntheticLambda1.f$3 = surfaceControl2;
        VarHandle.storeStoreFence();
        return buildAnimatorInner(sizeChangeAnimation$$ExternalSyntheticLambda1, surfaceControl, surfaceControl2, consumer, transaction, view);
    }

    public Animation getAnimation() {
        return this.mAnimation;
    }

    public void initialize(SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction) {
        if (surfaceControl2 != null) {
            transaction.reparent(surfaceControl2, surfaceControl);
            transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
            if (this.mIsCollapsing) {
                transaction.hide(surfaceControl2);
            } else {
                transaction.show(surfaceControl2);
            }
        }
        transaction.show(surfaceControl);
        apply(transaction, surfaceControl, surfaceControl2, 0.0f);
    }

    public void initialize(View view, SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction) {
        if (surfaceControl2 != null) {
            transaction.reparent(surfaceControl2, surfaceControl);
            transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
            transaction.show(surfaceControl2);
        }
        transaction.show(surfaceControl);
        apply(view, transaction, surfaceControl, surfaceControl2, 0.0f);
    }

    private static float getStartScale(int i, int i2, float f) {
        if (i2 == 0) {
            return 1.0f;
        }
        return (((i / i2) - 1.0f) * f) + 1.0f;
    }

    public SizeChangeAnimation(Rect rect, Rect rect2) {
        this(rect, rect2, 1.0f, DEFAULT_SCALE_FACTOR);
    }

    private void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, @Nullable SurfaceControl surfaceControl2, float f) {
        Animation animation;
        long j = (long) (f * 1000.0f);
        if (surfaceControl2 != null && (animation = this.mSnapshotAnim) != null) {
            animation.getTransformation(j, this.mTmpTransform);
            transaction.setMatrix(surfaceControl2, this.mTmpTransform.getMatrix(), this.mTmpFloats);
            transaction.setAlpha(surfaceControl2, this.mTmpTransform.getAlpha());
        }
        this.mAnimation.getTransformation(j, this.mTmpTransform);
        transaction.setMatrix(surfaceControl, this.mTmpTransform.getMatrix(), this.mTmpFloats);
        calcCurrentClipBounds(this.mTmpRect, this.mTmpTransform);
        transaction.setCrop(surfaceControl, this.mTmpRect);
    }
}
