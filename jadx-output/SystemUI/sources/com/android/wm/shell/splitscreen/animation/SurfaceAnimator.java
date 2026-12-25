package com.android.wm.shell.splitscreen.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Point;
import android.view.SurfaceControl;
import android.view.SurfaceSession;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.common.split.SplitLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SurfaceAnimator {
    private final Animatable mAnimatable;
    private final SurfaceSession mSession = new SurfaceSession();
    private SurfaceControl mAnimLeash = null;
    private SurfaceControl mSnapshotSurface = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SurfaceAnimationFinishedListener {
        void onAnimationFinished();
    }

    public SurfaceAnimator(Animatable animatable) {
        this.mAnimatable = animatable;
    }

    private void cleanUpAnimation() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        this.mAnimatable.attachToOriginalParentSurface(transaction);
        this.mAnimatable.onAnimationLeashLost(transaction);
        cleanUpSurface(transaction);
        transaction.apply();
    }

    private void cleanUpSurface(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mAnimLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mAnimLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mSnapshotSurface;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mSnapshotSurface = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAnimationFinished() {
        cleanUpAnimation();
    }

    public void startAnimation(SurfaceControl.Transaction transaction, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer, Point point, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationRunner animationRunner, final SurfaceAnimationFinishedListener surfaceAnimationFinishedListener) {
        SurfaceControl surfaceControl = this.mAnimatable.getSurfaceControl();
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSession).setContainerLayer().setName("SplitSurfaceAnimLeash#" + surfaceControl).setHidden(false).setCallsite("SplitScreenSurfaceAnimator#startAnimation").build();
        this.mAnimLeash = surfaceControlBuild;
        transaction.setLayer(surfaceControlBuild, SplitLayout.RESTING_DIM_LAYER);
        this.mAnimatable.attachAnimLeashToParentSurface(this.mAnimLeash, transaction);
        if (point != null) {
            transaction.setPosition(this.mAnimLeash, point.x, point.y);
        }
        if (screenshotHardwareBuffer != null && screenshotHardwareBuffer.getHardwareBuffer() != null) {
            SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder(this.mSession).setName("SplitSurfaceSnapshot#" + surfaceControl).setFormat(-3).setParent(this.mAnimLeash).setSecure(screenshotHardwareBuffer.containsSecureLayers()).setCallsite("SplitScreenSurfaceAnimator#startAnimation").setBLASTLayer().build();
            this.mSnapshotSurface = surfaceControlBuild2;
            transaction.setBuffer(surfaceControlBuild2, screenshotHardwareBuffer.getHardwareBuffer());
            transaction.setColorSpace(this.mSnapshotSurface, screenshotHardwareBuffer.getColorSpace());
            transaction.setLayer(this.mSnapshotSurface, Integer.MAX_VALUE);
            transaction.show(this.mSnapshotSurface);
        }
        transaction.reparent(surfaceControl, this.mAnimLeash);
        this.mAnimatable.onAnimationLeashCreated(transaction, this.mAnimLeash);
        animationRunner.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.splitscreen.animation.SurfaceAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceAnimationFinishedListener surfaceAnimationFinishedListener2 = surfaceAnimationFinishedListener;
                if (surfaceAnimationFinishedListener2 != null) {
                    surfaceAnimationFinishedListener2.onAnimationFinished();
                }
                SurfaceAnimator.this.onAnimationFinished();
            }
        });
        SurfaceControl surfaceControl2 = this.mAnimLeash;
        if (surfaceControl2 != null && animationSpec != null) {
            animationRunner.addAnimation(new AnimationAdapter(surfaceControl2, animationSpec));
            animationSpec.apply(transaction, this.mAnimLeash, 0L);
        }
        SurfaceControl surfaceControl3 = this.mSnapshotSurface;
        if (surfaceControl3 == null || animationSpec2 == null) {
            return;
        }
        animationRunner.addAnimation(new AnimationAdapter(surfaceControl3, animationSpec2));
        animationSpec2.apply(transaction, this.mSnapshotSurface, 0L);
    }

    public void startAnimation(SurfaceControl.Transaction transaction, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationRunner animationRunner) {
        startAnimation(transaction, screenshotHardwareBuffer, null, animationSpec, animationSpec2, animationRunner, null);
    }

    public void startAnimation(SurfaceControl.Transaction transaction, ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBuffer, Point point, AnimationSpec animationSpec, AnimationSpec animationSpec2, AnimationRunner animationRunner) {
        startAnimation(transaction, screenshotHardwareBuffer, point, animationSpec, animationSpec2, animationRunner, null);
    }

    public void startAnimation(SurfaceControl.Transaction transaction, Point point, AnimationSpec animationSpec, AnimationRunner animationRunner) {
        startAnimation(transaction, null, point, animationSpec, null, animationRunner, null);
    }
}
