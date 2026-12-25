package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.ClipRectAnimation;
import android.view.animation.Transformation;
import com.oplus.splitscreen.DividerUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitMotionTaskPositioner {
    private static final int MOTION_SURFACE_SHADOW_RADIUS = 48;
    private static final String TAG = "SplitMotionTaskPositioner";
    private final int mCornerRadius;
    private SurfaceControl mSurface;
    private final Rect mStartBounds = new Rect();
    private final Point mStartPosition = new Point();
    private final PointF mDelta = new PointF();
    private final Rect mTmpBounds = new Rect();
    private final Rect mLastMotionBounds = new Rect();
    private final Transformation mTransformation = new Transformation();
    private final SurfaceControl.Transaction mMoveTransaction = new SurfaceControl.Transaction();

    public SplitMotionTaskPositioner(Context context) {
        Display display = context.getDisplay();
        int[] iArr = DividerUtils.HOME_AND_RECENTS;
        RoundedCorner roundedCorner = display.getRoundedCorner(0);
        int iMax = roundedCorner != null ? Math.max(0, roundedCorner.getRadius()) : 0;
        RoundedCorner roundedCorner2 = display.getRoundedCorner(1);
        iMax = roundedCorner2 != null ? Math.max(iMax, roundedCorner2.getRadius()) : iMax;
        RoundedCorner roundedCorner3 = display.getRoundedCorner(2);
        iMax = roundedCorner3 != null ? Math.max(iMax, roundedCorner3.getRadius()) : iMax;
        RoundedCorner roundedCorner4 = display.getRoundedCorner(3);
        this.mCornerRadius = roundedCorner4 != null ? Math.max(iMax, roundedCorner4.getRadius()) : iMax;
    }

    private void handleMoveTask(Rect rect, Rect rect2) {
        SurfaceControl surfaceControl = this.mSurface;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mMoveTransaction.setPosition(this.mSurface, rect2.left, rect2.top).setShadowRadius(this.mSurface, 48.0f).setCornerRadius(this.mSurface, this.mCornerRadius).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$springBackMotionTask$0(Animation animation, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        SurfaceControl surfaceControl;
        animation.getTransformation(Math.min(valueAnimator.getCurrentPlayTime(), animation.getDuration()), this.mTransformation);
        if (this.mTransformation.hasClipRect() && (surfaceControl = this.mSurface) != null && surfaceControl.isValid()) {
            Rect clipRect = this.mTransformation.getClipRect();
            this.mMoveTransaction.setPosition(this.mSurface, clipRect.left, clipRect.top).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetSurfaceState() {
        SurfaceControl surfaceControl = this.mSurface;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mMoveTransaction.setShadowRadius(this.mSurface, 0.0f).setCornerRadius(this.mSurface, 0.0f).apply();
    }

    public Rect getLastMotionBounds() {
        return this.mLastMotionBounds;
    }

    public void onDown(SplitControlBarTouchState splitControlBarTouchState, Rect rect, SurfaceControl surfaceControl) {
        this.mSurface = surfaceControl;
        this.mStartBounds.set(rect);
        Rect rect2 = this.mStartBounds;
        this.mDelta.set(0.0f, 0.0f);
        this.mStartPosition.set(rect2.left, rect2.top);
        this.mLastMotionBounds.set(rect2);
    }

    public Rect onMove(SplitControlBarTouchState splitControlBarTouchState) {
        if (!splitControlBarTouchState.isDragging()) {
            return this.mLastMotionBounds;
        }
        PointF lastTouchDelta = splitControlBarTouchState.getLastTouchDelta();
        Point point = this.mStartPosition;
        float f = point.x;
        PointF pointF = this.mDelta;
        float f2 = pointF.x;
        float f3 = f + f2;
        float f4 = point.y;
        float f5 = pointF.y;
        float f6 = f4 + f5;
        float f7 = lastTouchDelta.x + f3;
        float f8 = lastTouchDelta.y + f6;
        pointF.x = (f7 - f3) + f2;
        pointF.y = (f8 - f6) + f5;
        this.mTmpBounds.set(this.mLastMotionBounds);
        this.mTmpBounds.offsetTo((int) f7, (int) f8);
        handleMoveTask(this.mLastMotionBounds, this.mTmpBounds);
        this.mLastMotionBounds.set(this.mTmpBounds);
        return this.mLastMotionBounds;
    }

    public void onUp(SplitControlBarTouchState splitControlBarTouchState) {
    }

    public void springBackMotionTask(Rect rect, AnimatorListenerAdapter animatorListenerAdapter) {
        if (rect == null || rect.isEmpty() || animatorListenerAdapter == null) {
            resetSurfaceState();
            return;
        }
        ClipRectAnimation clipRectAnimation = new ClipRectAnimation(this.mLastMotionBounds, rect);
        clipRectAnimation.setDuration(200L);
        clipRectAnimation.initialize(0, 0, 0, 0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(clipRectAnimation.computeDurationHint());
        SplitMotionTaskPositioner$$ExternalSyntheticLambda0 splitMotionTaskPositioner$$ExternalSyntheticLambda0 = new SplitMotionTaskPositioner$$ExternalSyntheticLambda0();
        splitMotionTaskPositioner$$ExternalSyntheticLambda0.f$0 = this;
        splitMotionTaskPositioner$$ExternalSyntheticLambda0.f$1 = clipRectAnimation;
        splitMotionTaskPositioner$$ExternalSyntheticLambda0.f$2 = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(splitMotionTaskPositioner$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.SplitMotionTaskPositioner.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SplitMotionTaskPositioner.this.resetSurfaceState();
            }
        });
        valueAnimatorOfFloat.addListener(animatorListenerAdapter);
        valueAnimatorOfFloat.start();
    }
}
