package com.android.wm.shell.bubbles.animation;

import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.PointF;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.google.android.collect.Sets;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExpandedAnimationController extends PhysicsAnimationLayout.PhysicsAnimationController {
    private static final int ANIMATE_TRANSLATION_FACTOR = 4;
    private static final float DAMPING_RATIO_MEDIUM_LOW_BOUNCY = 0.65f;
    private static final float DAMPING_RATIO_OVERFLOW_BOUNCY = 0.9f;
    private static final int EXPAND_COLLAPSE_ANIM_STIFFNESS = 400;
    private static final int EXPAND_COLLAPSE_ANIM_STIFFNESS_WITHOUT_HOME_GESTURE = 1000;
    public static final int EXPAND_COLLAPSE_TARGET_ANIM_DURATION = 175;
    private static final float FLING_TO_DISMISS_MIN_VELOCITY = 6000.0f;
    private Runnable mAfterCollapse;
    private Runnable mAfterExpand;
    private Runnable mAfterExpandAsJumpcutSwitching;
    private float mBubbleSizePx;
    private BubbleStackView mBubbleStackView;
    private PointF mCollapsePoint;
    private Runnable mLeadBubbleEndAction;
    private MagnetizedObject<View> mMagnetizedBubbleDraggingOut;
    private Runnable mOnBubbleAnimatedOutAction;
    private BubblePositioner mPositioner;
    private float mStackOffsetPx;
    private final PhysicsAnimator.SpringConfig mAnimateOutSpringConfig = new PhysicsAnimator.SpringConfig(400.0f, 1.0f);
    private boolean mAnimatingExpand = false;
    private boolean mAnimatingExpandAsJumpcutSwitching = false;
    private boolean mPreparingToCollapse = false;
    private boolean mAnimatingCollapse = false;
    private boolean mFadeBubblesDuringCollapse = false;
    private boolean mSpringingBubbleToTouch = false;
    private boolean mSpringToTouchOnNextMotionEvent = false;
    private boolean mBubbleDraggedOutEnough = false;

    public ExpandedAnimationController(BubblePositioner bubblePositioner, Runnable runnable, BubbleStackView bubbleStackView) {
        this.mPositioner = bubblePositioner;
        updateResources();
        this.mOnBubbleAnimatedOutAction = runnable;
        this.mCollapsePoint = this.mPositioner.getDefaultStartPosition();
        this.mBubbleStackView = bubbleStackView;
    }

    private void executeAfterExpandAsJumpcutSwitchingIfNeeded() {
        Runnable runnable = this.mAfterExpandAsJumpcutSwitching;
        if (runnable != null) {
            runnable.run();
            this.mAfterExpandAsJumpcutSwitching = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onActiveControllerForLayout$4(int i, PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator) {
        physicsPropertyAnimator.scaleX(1.0f, new Runnable[0]).scaleY(1.0f, new Runnable[0]).alpha(1.0f, new Runnable[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChildRemoved$5(Runnable runnable, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        }
        runnable2.run();
        this.mOnBubbleAnimatedOutAction.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOrUpdatePathAnimation$0() {
        this.mAnimatingExpand = false;
        Runnable runnable = this.mAfterExpand;
        if (runnable != null) {
            runnable.run();
            this.mAfterExpand = null;
        }
        executeAfterExpandAsJumpcutSwitchingIfNeeded();
        updateBubblePositions();
        this.mAnimatingExpandAsJumpcutSwitching = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOrUpdatePathAnimation$1() {
        this.mAnimatingCollapse = false;
        Runnable runnable = this.mAfterCollapse;
        if (runnable != null) {
            runnable.run();
        }
        this.mAfterCollapse = null;
        this.mFadeBubblesDuringCollapse = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOrUpdatePathAnimation$2() {
        this.mLeadBubbleEndAction = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOrUpdatePathAnimation$3(boolean z, boolean z2, boolean z3, int i, PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator) {
        View childAt = this.mLayout.getChildAt(i);
        Path path = new Path();
        path.moveTo(childAt.getTranslationX(), childAt.getTranslationY());
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
        if (z) {
            path.lineTo(childAt.getTranslationX(), expandedBubbleXY.y);
            path.lineTo(expandedBubbleXY.x, expandedBubbleXY.y);
        } else {
            float f = this.mCollapsePoint.x;
            path.lineTo(f, expandedBubbleXY.y);
            path.lineTo(f, this.mCollapsePoint.y + (((childAt instanceof BadgedImageView) && BubbleOverflow.KEY.equals(((BadgedImageView) childAt).getKey())) ? 0.0f : Math.min(i, 1) * this.mStackOffsetPx));
        }
        boolean z4 = z2 || !z3 ? !((!z || this.mLayout.isFirstChildXLeftOfCenter(childAt.getTranslationX())) && (z || !this.mLayout.isFirstChildXLeftOfCenter(this.mCollapsePoint.x))) : !(!(z && this.mLayout.isFirstChildXLeftOfCenter(childAt.getTranslationX())) && (z || this.mLayout.isFirstChildXLeftOfCenter(this.mCollapsePoint.x)));
        int childCount = z4 ? i * 10 : (this.mLayout.getChildCount() - i) * 10;
        boolean z5 = (z4 && i == 0) || (!z4 && i == this.mLayout.getChildCount() - 1);
        TimeInterpolator timeInterpolator = z ? Interpolators.EMPHASIZED_ACCELERATE : Interpolators.EMPHASIZED_DECELERATE;
        int i2 = 2;
        Runnable[] runnableArr = new Runnable[2];
        runnableArr[0] = z5 ? this.mLeadBubbleEndAction : null;
        ExpandedAnimationController$$ExternalSyntheticLambda2 expandedAnimationController$$ExternalSyntheticLambda2 = new ExpandedAnimationController$$ExternalSyntheticLambda2(i2);
        expandedAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        runnableArr[1] = expandedAnimationController$$ExternalSyntheticLambda2;
        physicsPropertyAnimator.followAnimatedTargetAlongPath(path, EXPAND_COLLAPSE_TARGET_ANIM_DURATION, timeInterpolator, runnableArr).withStartDelay(childCount).withStiffness(400.0f);
    }

    private void springBubbleTo(View view, float f, float f2) {
        animationForChild(view).translationX(f, new Runnable[0]).translationY(f2, new Runnable[0]).withStiffness(10000.0f).start(new Runnable[0]);
    }

    private void startOrUpdatePathAnimation(boolean z) {
        ExpandedAnimationController$$ExternalSyntheticLambda2 expandedAnimationController$$ExternalSyntheticLambda2;
        int i = 0;
        int i2 = 1;
        if (z) {
            expandedAnimationController$$ExternalSyntheticLambda2 = new ExpandedAnimationController$$ExternalSyntheticLambda2(i);
            expandedAnimationController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            expandedAnimationController$$ExternalSyntheticLambda2 = new ExpandedAnimationController$$ExternalSyntheticLambda2(i2);
            expandedAnimationController$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
        }
        boolean zShowBubblesVertically = this.mPositioner.showBubblesVertically();
        boolean z2 = this.mLayout.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
        boolean z3 = this.mFadeBubblesDuringCollapse;
        ExpandedAnimationController$$ExternalSyntheticLambda4 expandedAnimationController$$ExternalSyntheticLambda4 = new ExpandedAnimationController$$ExternalSyntheticLambda4();
        expandedAnimationController$$ExternalSyntheticLambda4.f$0 = this;
        expandedAnimationController$$ExternalSyntheticLambda4.f$1 = z;
        expandedAnimationController$$ExternalSyntheticLambda4.f$2 = zShowBubblesVertically;
        expandedAnimationController$$ExternalSyntheticLambda4.f$3 = z2;
        VarHandle.storeStoreFence();
        animationsForChildrenFromIndex(0, z3, expandedAnimationController$$ExternalSyntheticLambda4).startAll(expandedAnimationController$$ExternalSyntheticLambda2);
    }

    private void updateBubblePositions() {
        if (this.mAnimatingExpand || this.mAnimatingCollapse) {
            return;
        }
        boolean z = this.mAnimatingExpandAsJumpcutSwitching || this.mBubbleStackView.isJumpcutBubbleSwitching();
        for (int i = 0; i < this.mLayout.getChildCount(); i++) {
            View childAt = this.mLayout.getChildAt(i);
            if (childAt.equals(getDraggedOutBubble())) {
                return;
            }
            childAt.setVisibility(0);
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
            if (z) {
                childAt.setTranslationX(expandedBubbleXY.x);
                childAt.setTranslationY(expandedBubbleXY.y);
            } else {
                animationForChild(childAt).translationX(expandedBubbleXY.x, new Runnable[0]).translationY(expandedBubbleXY.y, new Runnable[0]).start(new Runnable[0]);
            }
        }
    }

    public void collapseBackToStack(PointF pointF, boolean z, Runnable runnable) {
        this.mAnimatingExpand = false;
        this.mAnimatingExpandAsJumpcutSwitching = false;
        if (this.mAfterExpand != null || this.mAfterExpandAsJumpcutSwitching != null) {
            BubbleLog.w("Starting collapseBackToStack before the previous expand has finished.");
        }
        executeAfterExpandAsJumpcutSwitchingIfNeeded();
        this.mPreparingToCollapse = false;
        this.mAnimatingCollapse = true;
        this.mAfterCollapse = runnable;
        this.mCollapsePoint = pointF;
        this.mFadeBubblesDuringCollapse = z;
        startOrUpdatePathAnimation(false);
    }

    public void dismissDraggedOutBubble(View view, float f, Runnable runnable) {
        if (view == null) {
            return;
        }
        animationForChild(view).withStiffness(10000.0f).scaleX(0.0f, new Runnable[0]).scaleY(0.0f, new Runnable[0]).translationY(view.getTranslationY() + f, new Runnable[0]).alpha(0.0f, runnable).start(new Runnable[0]);
        updateBubblePositions();
    }

    public void dragBubbleOut(View view, float f, float f2) {
        MagnetizedObject<View> magnetizedObject = this.mMagnetizedBubbleDraggingOut;
        if (magnetizedObject == null) {
            return;
        }
        boolean z = true;
        if (this.mSpringToTouchOnNextMotionEvent) {
            springBubbleTo(magnetizedObject.getUnderlyingObject(), f, f2);
            this.mSpringToTouchOnNextMotionEvent = false;
            this.mSpringingBubbleToTouch = true;
        } else if (this.mSpringingBubbleToTouch) {
            if (this.mLayout.arePropertiesAnimatingOnView(view, DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y)) {
                springBubbleTo(this.mMagnetizedBubbleDraggingOut.getUnderlyingObject(), f, f2);
            } else {
                this.mSpringingBubbleToTouch = false;
            }
        }
        if (!this.mSpringingBubbleToTouch && !this.mMagnetizedBubbleDraggingOut.getObjectStuckToTarget()) {
            view.setTranslationX(f);
            view.setTranslationY(f2);
        }
        float expandedViewYTopAligned = this.mPositioner.getExpandedViewYTopAligned();
        float f3 = this.mBubbleSizePx;
        if (f2 <= expandedViewYTopAligned + f3 && f2 >= expandedViewYTopAligned - f3) {
            z = false;
        }
        if (z != this.mBubbleDraggedOutEnough) {
            updateBubblePositions();
            this.mBubbleDraggedOutEnough = z;
        }
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("ExpandedAnimationController state:");
        printWriter.print("  isActive:          ");
        printWriter.println(isActiveController());
        printWriter.print("  animatingExpand:   ");
        printWriter.println(this.mAnimatingExpand);
        printWriter.print("  animatingCollapse: ");
        printWriter.println(this.mAnimatingCollapse);
        printWriter.print("  springingBubble:   ");
        printWriter.println(this.mSpringingBubbleToTouch);
    }

    public void expandFromStack(Runnable runnable, Runnable runnable2) {
        this.mPreparingToCollapse = false;
        this.mAnimatingCollapse = false;
        this.mAnimatingExpand = true;
        this.mAnimatingExpandAsJumpcutSwitching = false;
        if (this.mAfterExpand != null || this.mAfterExpandAsJumpcutSwitching != null) {
            BubbleLog.w("Starting a new expandFromStack before the previous one has finished.");
        }
        executeAfterExpandAsJumpcutSwitchingIfNeeded();
        this.mAfterExpand = runnable;
        this.mLeadBubbleEndAction = runnable2;
        startOrUpdatePathAnimation(true);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public Set<DynamicAnimation.ViewProperty> getAnimatedProperties() {
        return Sets.newHashSet(new DynamicAnimation.ViewProperty[]{DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y, DynamicAnimation.TRANSLATION_Z, DynamicAnimation.SCALE_X, DynamicAnimation.SCALE_Y, DynamicAnimation.ALPHA});
    }

    public View getDraggedOutBubble() {
        MagnetizedObject<View> magnetizedObject = this.mMagnetizedBubbleDraggingOut;
        if (magnetizedObject == null) {
            return null;
        }
        return magnetizedObject.getUnderlyingObject();
    }

    public MagnetizedObject<View> getMagnetizedBubbleDraggingOut() {
        return this.mMagnetizedBubbleDraggingOut;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i) {
        return -1;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i) {
        return 0.0f;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public SpringForce getSpringForce(DynamicAnimation.ViewProperty viewProperty, View view) {
        return new SpringForce().setDampingRatio((view instanceof BadgedImageView) && BubbleOverflow.KEY.equals(((BadgedImageView) view).getKey()) ? 0.9f : DAMPING_RATIO_MEDIUM_LOW_BOUNCY).setStiffness(200.0f);
    }

    public boolean isAnimating() {
        return this.mAnimatingCollapse || this.mAnimatingExpand;
    }

    public void notifyPreparingToCollapse() {
        this.mPreparingToCollapse = true;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout) {
        updateResources();
        this.mLayout.setVisibility(0);
        animationsForChildrenFromIndex(0, new ExpandedAnimationController$$ExternalSyntheticLambda1()).startAll(new Runnable[0]);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildAdded(View view, int i) {
        boolean zIsJumpcutBubbleSwitching = this.mBubbleStackView.isJumpcutBubbleSwitching();
        if (this.mAnimatingExpand) {
            if (!zIsJumpcutBubbleSwitching) {
                startOrUpdatePathAnimation(true);
                return;
            } else {
                this.mAnimatingExpandAsJumpcutSwitching = true;
                view.setVisibility(4);
                return;
            }
        }
        if (this.mAnimatingCollapse) {
            startOrUpdatePathAnimation(false);
            return;
        }
        if (zIsJumpcutBubbleSwitching) {
            updateBubblePositions();
            return;
        }
        boolean zIsStackOnLeft = this.mPositioner.isStackOnLeft(this.mCollapsePoint);
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
        if (this.mPositioner.showBubblesVertically()) {
            view.setTranslationY(expandedBubbleXY.y);
        } else {
            view.setTranslationX(expandedBubbleXY.x);
        }
        if (this.mPreparingToCollapse) {
            return;
        }
        if (this.mPositioner.showBubblesVertically()) {
            animationForChild(view).translationX(zIsStackOnLeft ? expandedBubbleXY.x - (this.mBubbleSizePx * 4.0f) : expandedBubbleXY.x + (this.mBubbleSizePx * 4.0f), expandedBubbleXY.x, new Runnable[0]).start(new Runnable[0]);
        } else {
            animationForChild(view).translationY(expandedBubbleXY.y - (this.mBubbleSizePx * 4.0f), expandedBubbleXY.y, new Runnable[0]).start(new Runnable[0]);
        }
        updateBubblePositions();
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildRemoved(View view, int i, Runnable runnable) {
        if (view.equals(getDraggedOutBubble())) {
            this.mMagnetizedBubbleDraggingOut = null;
            runnable.run();
            this.mOnBubbleAnimatedOutAction.run();
        } else if (!this.mBubbleStackView.isJumpcutBubbleSwitching()) {
            PhysicsAnimator.getInstance(view).spring(DynamicAnimation.ALPHA, 0.0f).spring(DynamicAnimation.SCALE_X, 0.0f, this.mAnimateOutSpringConfig).spring(DynamicAnimation.SCALE_Y, 0.0f, this.mAnimateOutSpringConfig).withEndActions(runnable, this.mOnBubbleAnimatedOutAction).start();
        } else if (this.mAnimatingExpand) {
            Runnable runnable2 = this.mAfterExpandAsJumpcutSwitching;
            ExpandedAnimationController$$ExternalSyntheticLambda0 expandedAnimationController$$ExternalSyntheticLambda0 = new ExpandedAnimationController$$ExternalSyntheticLambda0();
            expandedAnimationController$$ExternalSyntheticLambda0.f$0 = this;
            expandedAnimationController$$ExternalSyntheticLambda0.f$1 = runnable2;
            expandedAnimationController$$ExternalSyntheticLambda0.f$2 = runnable;
            VarHandle.storeStoreFence();
            this.mAfterExpandAsJumpcutSwitching = expandedAnimationController$$ExternalSyntheticLambda0;
        } else {
            runnable.run();
            this.mOnBubbleAnimatedOutAction.run();
        }
        updateBubblePositions();
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildReordered(View view, int i, int i2) {
        if (this.mPreparingToCollapse) {
            return;
        }
        if (this.mAnimatingCollapse) {
            startOrUpdatePathAnimation(false);
        } else {
            updateBubblePositions();
        }
    }

    public void onGestureFinished() {
        this.mBubbleDraggedOutEnough = false;
        this.mMagnetizedBubbleDraggingOut = null;
        updateBubblePositions();
    }

    public void onOrientationChanged() {
        if (this.mLayout == null) {
            return;
        }
        updateBubblePositions();
    }

    public void onUnstuckFromTarget() {
        this.mSpringToTouchOnNextMotionEvent = true;
    }

    public void prepareForBubbleDrag(final View view, MagnetizedObject.MagneticTarget magneticTarget, MagnetizedObject.MagnetListener magnetListener) {
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout == null) {
            return;
        }
        physicsAnimationLayout.cancelAnimationsOnView(view);
        MagnetizedObject<View> magnetizedObject = new MagnetizedObject<View>(this.mLayout.getContext(), view, DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y) { // from class: com.android.wm.shell.bubbles.animation.ExpandedAnimationController.1
            @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
            public void getLocationOnScreen(View view2, int[] iArr) {
                iArr[0] = (int) view.getTranslationX();
                iArr[1] = (int) view.getTranslationY();
            }

            @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
            public float getHeight(View view2) {
                return ExpandedAnimationController.this.mBubbleSizePx;
            }

            @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
            public float getWidth(View view2) {
                return ExpandedAnimationController.this.mBubbleSizePx;
            }
        };
        this.mMagnetizedBubbleDraggingOut = magnetizedObject;
        magnetizedObject.addTarget(magneticTarget);
        this.mMagnetizedBubbleDraggingOut.setMagnetListener(magnetListener);
        this.mMagnetizedBubbleDraggingOut.setHapticsEnabled(true);
        this.mMagnetizedBubbleDraggingOut.setFlingToTargetMinVelocity(FLING_TO_DISMISS_MIN_VELOCITY);
        this.mMagnetizedBubbleDraggingOut.setFlingToTargetWidthPercent(FlingToDismissUtils.getFlingToDismissTargetWidth(this.mLayout.getContext().getResources().getDisplayMetrics().widthPixels));
    }

    public void setCollapsePoint(PointF pointF) {
        this.mCollapsePoint = pointF;
    }

    public void snapBubbleBack(View view, float f, float f2) {
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout == null) {
            return;
        }
        int iIndexOfChild = physicsAnimationLayout.indexOfChild(view);
        PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(iIndexOfChild, this.mBubbleStackView.getState());
        animationForChildAtIndex(iIndexOfChild).position(expandedBubbleXY.x, expandedBubbleXY.y, this.mPositioner.getZTranslation(iIndexOfChild, false, true), new Runnable[0]).withPositionStartVelocities(f, f2).start(new Runnable[0]);
        this.mMagnetizedBubbleDraggingOut = null;
        updateBubblePositions();
    }

    public void snapToExpandedState() {
        for (int i = 0; i < this.mLayout.getChildCount(); i++) {
            View childAt = this.mLayout.getChildAt(i);
            PointF expandedBubbleXY = this.mPositioner.getExpandedBubbleXY(i, this.mBubbleStackView.getState());
            childAt.setTranslationX(expandedBubbleXY.x);
            childAt.setTranslationY(expandedBubbleXY.y);
        }
    }

    public void updateResources() {
        if (this.mLayout == null) {
            return;
        }
        this.mStackOffsetPx = r0.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_stack_offset);
        this.mBubbleSizePx = this.mPositioner.getBubbleSize();
    }

    public void expandFromStack(Runnable runnable) {
        expandFromStack(runnable, null);
    }
}
