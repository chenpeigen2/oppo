package com.android.wm.shell.bubbles.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.provider.Settings;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FlingAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.R;
import com.android.wm.shell.bubbles.BadgedImageView;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.google.android.collect.Sets;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.function.IntSupplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class StackAnimationController extends PhysicsAnimationLayout.PhysicsAnimationController {
    private static final long BUBBLE_SWAP_DURATION = 300;
    private static final int CHAIN_STIFFNESS = 800;
    public static final float DEFAULT_BOUNCINESS = 0.9f;
    private static final float ESCAPE_VELOCITY = 750.0f;
    private static final float FLING_FRICTION = 1.9f;
    private static final float FLING_TO_DISMISS_MIN_VELOCITY = 4000.0f;
    public static final float IME_ANIMATION_STIFFNESS = 200.0f;
    private static final float NEW_BUBBLE_START_SCALE = 0.5f;
    private static final float NEW_BUBBLE_START_Y = 100.0f;
    private static final float SPRING_AFTER_FLING_DAMPING_RATIO = 0.85f;
    public static final int SPRING_TO_TOUCH_STIFFNESS = 12000;
    private static final float STACK_SPRING_STIFFNESS = 700.0f;
    private static final float UNSET = -1.4E-45f;
    private IntSupplier mBubbleCountSupplier;
    private int mBubblePaddingTop;
    private int mBubbleSize;
    private int mElevation;
    private FloatingContentCoordinator mFloatingContentCoordinator;
    private MagnetizedObject<StackAnimationController> mMagnetizedStack;
    private int mMaxBubbles;
    private Runnable mOnBubbleAnimatedOutAction;
    private Runnable mOnStackAnimationFinished;
    private BubblePositioner mPositioner;
    private float mStackOffset;
    private float mSwapAnimationOffset;
    private final PhysicsAnimator.SpringConfig mAnimateOutSpringConfig = new PhysicsAnimator.SpringConfig(STACK_SPRING_STIFFNESS, 1.0f);
    private PointF mStackPosition = new PointF(-1.0f, -1.0f);
    private Rect mAnimatingToBounds = new Rect();
    private boolean mStackMovedToStartPosition = false;
    private float mPreImeY = UNSET;
    private HashMap<DynamicAnimation.ViewProperty, DynamicAnimation> mStackPositionAnimations = new HashMap<>();
    private boolean mIsMovingFromFlinging = false;
    private boolean mFirstBubbleSpringingToTouch = false;
    private boolean mSpringToTouchOnNextMotionEvent = false;
    private final FloatingContentCoordinator.FloatingContent mStackFloatingContent = new FloatingContentCoordinator.FloatingContent() { // from class: com.android.wm.shell.bubbles.animation.StackAnimationController.1
        private final Rect mFloatingBoundsOnScreen = new Rect();

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public Rect getAllowedFloatingBoundsRegion() {
            Rect floatingBoundsOnScreen = getFloatingBoundsOnScreen();
            Rect rect = new Rect();
            StackAnimationController.this.mPositioner.getAllowableStackPositionRegion(StackAnimationController.this.getBubbleCount()).roundOut(rect);
            rect.right = floatingBoundsOnScreen.width() + rect.right;
            rect.bottom = floatingBoundsOnScreen.height() + rect.bottom;
            return rect;
        }

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public Rect getFloatingBoundsOnScreen() {
            boolean zIsEmpty = StackAnimationController.this.mAnimatingToBounds.isEmpty();
            StackAnimationController stackAnimationController = StackAnimationController.this;
            if (!zIsEmpty) {
                return stackAnimationController.mAnimatingToBounds;
            }
            int childCount = stackAnimationController.mLayout.getChildCount();
            Rect rect = this.mFloatingBoundsOnScreen;
            if (childCount > 0) {
                rect.set((int) StackAnimationController.this.mStackPosition.x, (int) StackAnimationController.this.mStackPosition.y, StackAnimationController.this.mBubbleSize + ((int) StackAnimationController.this.mStackPosition.x), StackAnimationController.this.mBubblePaddingTop + StackAnimationController.this.mBubbleSize + ((int) StackAnimationController.this.mStackPosition.y));
            } else {
                rect.setEmpty();
            }
            return this.mFloatingBoundsOnScreen;
        }

        @Override // com.android.wm.shell.common.FloatingContentCoordinator.FloatingContent
        public void moveToBounds(Rect rect) {
            StackAnimationController.this.springStack(rect.left, rect.top, StackAnimationController.STACK_SPRING_STIFFNESS);
        }
    };

    public StackAnimationController(FloatingContentCoordinator floatingContentCoordinator, IntSupplier intSupplier, Runnable runnable, Runnable runnable2, BubblePositioner bubblePositioner) {
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        this.mBubbleCountSupplier = intSupplier;
        this.mOnBubbleAnimatedOutAction = runnable;
        this.mOnStackAnimationFinished = runnable2;
        this.mPositioner = bubblePositioner;
    }

    private void animateInBubble(final View view, int i) {
        if (isActiveController()) {
            float offsetForChainedPropertyAnimation = getOffsetForChainedPropertyAnimation(DynamicAnimation.TRANSLATION_Y, 0);
            PointF pointF = this.mStackPosition;
            float f = (offsetForChainedPropertyAnimation * i) + pointF.y;
            float f2 = pointF.x;
            if (this.mPositioner.showBubblesVertically()) {
                view.setTranslationY(f);
                view.setTranslationX(isStackOnLeftSide() ? f2 - NEW_BUBBLE_START_Y : f2 + NEW_BUBBLE_START_Y);
            } else {
                view.setTranslationX(this.mStackPosition.x);
                view.setTranslationY(NEW_BUBBLE_START_Y + f);
            }
            view.setScaleX(0.5f);
            view.setScaleY(0.5f);
            view.setAlpha(0.0f);
            ViewPropertyAnimator duration = view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(300L);
            StackAnimationController$$ExternalSyntheticLambda1 stackAnimationController$$ExternalSyntheticLambda1 = new StackAnimationController$$ExternalSyntheticLambda1(1);
            stackAnimationController$$ExternalSyntheticLambda1.f$0 = view;
            VarHandle.storeStoreFence();
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda1);
            viewPropertyAnimatorWithEndAction.setListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.animation.StackAnimationController.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    view.setAlpha(1.0f);
                }
            });
            view.setTag(R.id.reorder_animator_tag, viewPropertyAnimatorWithEndAction);
            if (this.mPositioner.showBubblesVertically()) {
                viewPropertyAnimatorWithEndAction.translationX(f2);
            } else {
                viewPropertyAnimatorWithEndAction.translationY(f);
            }
        }
    }

    private boolean animateSwap(View view, int i, int i2, Runnable runnable, Runnable runnable2) {
        if (i2 == i) {
            moveToFinalIndex(view, i2, runnable2);
            return false;
        }
        if (i2 == 0) {
            animateToFrontThenUpdateIcons(view, runnable, runnable2);
            return true;
        }
        moveToFinalIndex(view, i2, runnable2);
        return true;
    }

    private void animateToFrontThenUpdateIcons(View view, Runnable runnable, Runnable runnable2) {
        ViewPropertyAnimator duration = view.animate().translationY(getStackPosition().y - this.mSwapAnimationOffset).setDuration(300L);
        StackAnimationController$$ExternalSyntheticLambda6 stackAnimationController$$ExternalSyntheticLambda6 = new StackAnimationController$$ExternalSyntheticLambda6();
        stackAnimationController$$ExternalSyntheticLambda6.f$0 = this;
        stackAnimationController$$ExternalSyntheticLambda6.f$1 = runnable;
        stackAnimationController$$ExternalSyntheticLambda6.f$2 = view;
        stackAnimationController$$ExternalSyntheticLambda6.f$3 = runnable2;
        VarHandle.storeStoreFence();
        view.setTag(R.id.reorder_animator_tag, duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda6));
    }

    private void cancelStackPositionAnimation(DynamicAnimation.ViewProperty viewProperty) {
        if (this.mStackPositionAnimations.containsKey(viewProperty)) {
            this.mStackPositionAnimations.get(viewProperty).cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBubbleCount() {
        return this.mBubbleCountSupplier.getAsInt();
    }

    private boolean isStackPositionSet() {
        return this.mStackMovedToStartPosition;
    }

    private boolean isStackStuckToTarget() {
        MagnetizedObject<StackAnimationController> magnetizedObject = this.mMagnetizedStack;
        return magnetizedObject != null && magnetizedObject.getObjectStuckToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateInBubble$7(View view) {
        view.setTag(R.id.reorder_animator_tag, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateReorder$3(List list) {
        for (int i = 0; i < list.size(); i++) {
            View view = (View) list.get(i);
            if (view != null) {
                updateBadgesAndZOrder(view, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateStackDismissal$1(float f, int i, PhysicsAnimationLayout.PhysicsPropertyAnimator physicsPropertyAnimator) {
        physicsPropertyAnimator.scaleX(0.0f, new Runnable[0]).scaleY(0.0f, new Runnable[0]).alpha(0.0f, new Runnable[0]).translationY(this.mLayout.getChildAt(i).getTranslationY() + f, new Runnable[0]).withStiffness(10000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateToFrontThenUpdateIcons$4(Runnable runnable, View view, Runnable runnable2) {
        runnable.run();
        moveToFinalIndex(view, 0, runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$flingThenSpringFirstBubbleWithStackFollowing$0(DynamicAnimation.ViewProperty viewProperty, SpringForce springForce, Float f, float f2, float f3, DynamicAnimation dynamicAnimation, boolean z, float f4, float f5) {
        if (z) {
            return;
        }
        this.mPositioner.setRestingPosition(this.mStackPosition);
        springFirstBubbleWithStackFollowing(viewProperty, springForce, f5, f != null ? f.floatValue() : Math.max(f2, Math.min(f3, f4)), new Runnable[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$moveStackToStartPosition$6() {
        setStackPosition(this.mPositioner.getRestingPosition());
        this.mStackMovedToStartPosition = true;
        this.mLayout.setVisibility(0);
        if (this.mLayout.getChildCount() > 0) {
            this.mFloatingContentCoordinator.onContentAdded(this.mStackFloatingContent);
            animateInBubble(this.mLayout.getChildAt(0), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveToFinalIndex$5(View view, Runnable runnable) {
        view.setTag(R.id.reorder_animator_tag, null);
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$springFirstBubbleWithStackFollowing$2(boolean z, Runnable[] runnableArr, DynamicAnimation dynamicAnimation, boolean z2, float f, float f2) {
        if (!z) {
            this.mPositioner.setRestingPosition(this.mStackPosition);
        }
        Runnable runnable = this.mOnStackAnimationFinished;
        if (runnable != null) {
            runnable.run();
        }
        if (runnableArr != null) {
            for (Runnable runnable2 : runnableArr) {
                runnable2.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, float f) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X)) {
            this.mStackPosition.x = f;
        } else if (viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            this.mStackPosition.y = f;
        }
        if (this.mLayout.getChildCount() > 0) {
            viewProperty.setValue(this.mLayout.getChildAt(0), f);
            if (this.mLayout.getChildCount() > 1) {
                animationForChildAtIndex(1).property(viewProperty, getOffsetForChainedPropertyAnimation(viewProperty, 0) + f, new Runnable[0]).start(new Runnable[0]);
            }
        }
    }

    private void moveStackToStartPosition() {
        this.mLayout.setVisibility(4);
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        StackAnimationController$$ExternalSyntheticLambda1 stackAnimationController$$ExternalSyntheticLambda1 = new StackAnimationController$$ExternalSyntheticLambda1(0);
        stackAnimationController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        physicsAnimationLayout.post(stackAnimationController$$ExternalSyntheticLambda1);
    }

    private void moveToFinalIndex(View view, int i, Runnable runnable) {
        ViewPropertyAnimator duration = view.animate().translationY((Math.min(i, 1) * this.mStackOffset) + getStackPosition().y).setDuration(300L);
        StackAnimationController$$ExternalSyntheticLambda3 stackAnimationController$$ExternalSyntheticLambda3 = new StackAnimationController$$ExternalSyntheticLambda3(1);
        stackAnimationController$$ExternalSyntheticLambda3.f$0 = view;
        stackAnimationController$$ExternalSyntheticLambda3.f$1 = runnable;
        VarHandle.storeStoreFence();
        view.setTag(R.id.reorder_animator_tag, duration.withEndAction(stackAnimationController$$ExternalSyntheticLambda3));
    }

    private void notifyFloatingCoordinatorStackAnimatingTo(float f, float f2) {
        Rect floatingBoundsOnScreen = this.mStackFloatingContent.getFloatingBoundsOnScreen();
        floatingBoundsOnScreen.offsetTo((int) f, (int) f2);
        this.mAnimatingToBounds = floatingBoundsOnScreen;
        this.mFloatingContentCoordinator.onContentMoved(this.mStackFloatingContent);
    }

    private void updateBadgesAndZOrder(View view, int i) {
        if (view == null) {
            return;
        }
        view.setZ(i < 2 ? (this.mMaxBubbles * this.mElevation) - i : 0.0f);
        BadgedImageView badgedImageView = (BadgedImageView) view;
        if (i == 0) {
            badgedImageView.showDotAndBadge(!isStackOnLeftSide());
        } else {
            badgedImageView.hideDotAndBadge(!isStackOnLeftSide());
        }
    }

    private void updateFlingToDismissTargetWidth() {
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout == null || this.mMagnetizedStack == null) {
            return;
        }
        this.mMagnetizedStack.setFlingToTargetWidthPercent(FlingToDismissUtils.getFlingToDismissTargetWidth(physicsAnimationLayout.getResources().getDisplayMetrics().widthPixels));
    }

    public float animateForImeVisibility(boolean z) {
        float f;
        StackAnimationController stackAnimationController;
        float f2 = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount()).bottom;
        if (z) {
            float f3 = this.mStackPosition.y;
            if (f3 > f2 && this.mPreImeY == UNSET) {
                this.mPreImeY = f3;
                f = f2;
            }
            f = -1.4E-45f;
        } else {
            f2 = this.mPreImeY;
            if (f2 != UNSET) {
                this.mPreImeY = UNSET;
                f = f2;
            }
            f = -1.4E-45f;
        }
        if (f != UNSET) {
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_Y;
            stackAnimationController = this;
            stackAnimationController.springFirstBubbleWithStackFollowing(anonymousClass1, getSpringForce(anonymousClass1, null).setStiffness(200.0f), 0.0f, f, new Runnable[0]);
            stackAnimationController.notifyFloatingCoordinatorStackAnimatingTo(stackAnimationController.mStackPosition.x, f);
        } else {
            stackAnimationController = this;
        }
        return f != UNSET ? f : stackAnimationController.mStackPosition.y;
    }

    public void animateReorder(List<View> list, Runnable runnable) {
        StackAnimationController stackAnimationController;
        Runnable runnable2;
        StackAnimationController$$ExternalSyntheticLambda3 stackAnimationController$$ExternalSyntheticLambda3 = new StackAnimationController$$ExternalSyntheticLambda3(0);
        stackAnimationController$$ExternalSyntheticLambda3.f$0 = this;
        stackAnimationController$$ExternalSyntheticLambda3.f$1 = list;
        VarHandle.storeStoreFence();
        int i = 0;
        boolean zAnimateSwap = false;
        while (i < list.size()) {
            View view = list.get(i);
            if (view != null) {
                stackAnimationController = this;
                runnable2 = runnable;
                zAnimateSwap = stackAnimationController.animateSwap(view, this.mLayout.indexOfChild(view), i, stackAnimationController$$ExternalSyntheticLambda3, runnable2) | zAnimateSwap;
            } else {
                stackAnimationController = this;
                runnable2 = runnable;
                BubbleLog.w("bubbleViews[%d] is null", Integer.valueOf(i));
            }
            i++;
            this = stackAnimationController;
            runnable = runnable2;
        }
        if (zAnimateSwap) {
            return;
        }
        stackAnimationController$$ExternalSyntheticLambda3.run();
    }

    public void animateStackDismissal(float f, Runnable runnable) {
        StackAnimationController$$ExternalSyntheticLambda0 stackAnimationController$$ExternalSyntheticLambda0 = new StackAnimationController$$ExternalSyntheticLambda0();
        stackAnimationController$$ExternalSyntheticLambda0.f$0 = this;
        stackAnimationController$$ExternalSyntheticLambda0.f$1 = f;
        VarHandle.storeStoreFence();
        animationsForChildrenFromIndex(0, stackAnimationController$$ExternalSyntheticLambda0).startAll(runnable);
    }

    public void cancelStackPositionAnimations() {
        DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
        cancelStackPositionAnimation(anonymousClass1);
        DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
        cancelStackPositionAnimation(anonymousClass12);
        removeEndActionForProperty(anonymousClass1);
        removeEndActionForProperty(anonymousClass12);
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("StackAnimationController state:");
        printWriter.print("  isActive:             ");
        printWriter.println(isActiveController());
        printWriter.print("  restingStackPos:      ");
        printWriter.println(this.mPositioner.getRestingPosition().toString());
        printWriter.print("  currentStackPos:      ");
        printWriter.println(this.mStackPosition.toString());
        printWriter.print("  isMovingFromFlinging: ");
        printWriter.println(this.mIsMovingFromFlinging);
        printWriter.print("  withinDismiss:        ");
        printWriter.println(isStackStuckToTarget());
        printWriter.print("  firstBubbleSpringing: ");
        printWriter.println(this.mFirstBubbleSpringingToTouch);
    }

    public float flingStackThenSpringToEdge(float f, float f2, float f3) {
        boolean z = f - ((float) (this.mBubbleSize / 2)) >= ((float) (this.mLayout.getWidth() / 2)) ? f2 < -750.0f : f2 < ESCAPE_VELOCITY;
        RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
        float f4 = z ? allowableStackPositionRegion.left : allowableStackPositionRegion.right;
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout != null && physicsAnimationLayout.getChildCount() != 0) {
            ContentResolver contentResolver = this.mLayout.getContext().getContentResolver();
            float f5 = Settings.Secure.getFloat(contentResolver, "bubble_stiffness", STACK_SPRING_STIFFNESS);
            float f6 = Settings.Secure.getFloat(contentResolver, "bubble_damping", 0.85f);
            float f7 = Settings.Secure.getFloat(contentResolver, "bubble_friction", FLING_FRICTION);
            float f8 = 4.2f * f7 * (f4 - f);
            notifyFloatingCoordinatorStackAnimatingTo(f4, PhysicsAnimator.estimateFlingEndValue(this.mStackPosition.y, f3, new PhysicsAnimator.FlingConfig(f7, allowableStackPositionRegion.top, allowableStackPositionRegion.bottom)));
            flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_X, z ? Math.min(f8, f2) : Math.max(f8, f2), f7, new SpringForce().setStiffness(f5).setDampingRatio(f6), Float.valueOf(f4));
            flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_Y, f3, f7, new SpringForce().setStiffness(f5).setDampingRatio(f6), null);
            this.mFirstBubbleSpringingToTouch = false;
            this.mIsMovingFromFlinging = true;
        }
        return f4;
    }

    public void flingThenSpringFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, float f, float f2, SpringForce springForce, Float f3) {
        if (isActiveController()) {
            BubbleLog.d("Flinging %s.", PhysicsAnimationLayout.getReadablePropertyName(viewProperty));
            StackPositionProperty stackPositionProperty = new StackPositionProperty(this, viewProperty, 0);
            float value = stackPositionProperty.getValue(this);
            RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            float f4 = viewProperty.equals(anonymousClass1) ? allowableStackPositionRegion.left : allowableStackPositionRegion.top;
            float f5 = viewProperty.equals(anonymousClass1) ? allowableStackPositionRegion.right : allowableStackPositionRegion.bottom;
            FlingAnimation flingAnimation = new FlingAnimation(stackPositionProperty, this);
            FlingAnimation maxValue = flingAnimation.setFriction(f2).setStartVelocity(f).setMinValue(Math.min(value, f4)).setMaxValue(Math.max(value, f5));
            StackAnimationController$$ExternalSyntheticLambda4 stackAnimationController$$ExternalSyntheticLambda4 = new StackAnimationController$$ExternalSyntheticLambda4();
            stackAnimationController$$ExternalSyntheticLambda4.f$0 = this;
            stackAnimationController$$ExternalSyntheticLambda4.f$1 = viewProperty;
            stackAnimationController$$ExternalSyntheticLambda4.f$2 = springForce;
            stackAnimationController$$ExternalSyntheticLambda4.f$3 = f3;
            stackAnimationController$$ExternalSyntheticLambda4.f$4 = f4;
            stackAnimationController$$ExternalSyntheticLambda4.f$5 = f5;
            VarHandle.storeStoreFence();
            maxValue.addEndListener(stackAnimationController$$ExternalSyntheticLambda4);
            cancelStackPositionAnimation(viewProperty);
            this.mStackPositionAnimations.put(viewProperty, flingAnimation);
            flingAnimation.start();
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public Set<DynamicAnimation.ViewProperty> getAnimatedProperties() {
        return Sets.newHashSet(new DynamicAnimation.ViewProperty[]{DynamicAnimation.TRANSLATION_X, DynamicAnimation.TRANSLATION_Y, DynamicAnimation.ALPHA, DynamicAnimation.SCALE_X, DynamicAnimation.SCALE_Y});
    }

    public MagnetizedObject<StackAnimationController> getMagnetizedStack() {
        StackAnimationController stackAnimationController;
        if (this.mMagnetizedStack == null) {
            Context context = this.mLayout.getContext();
            int i = 0;
            StackPositionProperty stackPositionProperty = new StackPositionProperty(this, DynamicAnimation.TRANSLATION_X, i);
            StackPositionProperty stackPositionProperty2 = new StackPositionProperty(this, DynamicAnimation.TRANSLATION_Y, i);
            stackAnimationController = this;
            MagnetizedObject<StackAnimationController> magnetizedObject = new MagnetizedObject<StackAnimationController>(context, this, stackPositionProperty, stackPositionProperty2) { // from class: com.android.wm.shell.bubbles.animation.StackAnimationController.3
                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getHeight(StackAnimationController stackAnimationController2) {
                    return StackAnimationController.this.mBubbleSize;
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public void getLocationOnScreen(StackAnimationController stackAnimationController2, int[] iArr) {
                    iArr[0] = (int) StackAnimationController.this.mStackPosition.x;
                    iArr[1] = (int) StackAnimationController.this.mStackPosition.y;
                }

                @Override // com.android.wm.shell.shared.magnetictarget.MagnetizedObject
                public float getWidth(StackAnimationController stackAnimationController2) {
                    return StackAnimationController.this.mBubbleSize;
                }
            };
            stackAnimationController.mMagnetizedStack = magnetizedObject;
            magnetizedObject.setHapticsEnabled(true);
            stackAnimationController.mMagnetizedStack.setFlingToTargetMinVelocity(FLING_TO_DISMISS_MIN_VELOCITY);
            stackAnimationController.updateFlingToDismissTargetWidth();
        } else {
            stackAnimationController = this;
        }
        return stackAnimationController.mMagnetizedStack;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public int getNextAnimationInChain(DynamicAnimation.ViewProperty viewProperty, int i) {
        if (viewProperty.equals(DynamicAnimation.TRANSLATION_X) || viewProperty.equals(DynamicAnimation.TRANSLATION_Y)) {
            return i + 1;
        }
        return -1;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public float getOffsetForChainedPropertyAnimation(DynamicAnimation.ViewProperty viewProperty, int i) {
        if (!viewProperty.equals(DynamicAnimation.TRANSLATION_Y) || isStackStuckToTarget() || i > 1) {
            return 0.0f;
        }
        return this.mStackOffset;
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public SpringForce getSpringForce(DynamicAnimation.ViewProperty viewProperty, View view) {
        return new SpringForce().setDampingRatio(Settings.Secure.getFloat(this.mLayout.getContext().getContentResolver(), "bubble_damping", 0.9f)).setStiffness(800.0f);
    }

    public PointF getStackPosition() {
        return this.mStackPosition;
    }

    public PointF getStackPositionAlongNearestHorizontalEdge() {
        PointF stackPosition = getStackPosition();
        boolean zIsFirstChildXLeftOfCenter = this.mLayout.isFirstChildXLeftOfCenter(stackPosition.x);
        RectF allowableStackPositionRegion = this.mPositioner.getAllowableStackPositionRegion(getBubbleCount());
        stackPosition.x = zIsFirstChildXLeftOfCenter ? allowableStackPositionRegion.left : allowableStackPositionRegion.right;
        return stackPosition;
    }

    public boolean isStackOnLeftSide() {
        return this.mPositioner.isStackOnLeft(this.mStackPosition);
    }

    public void moveStackFromTouch(float f, float f2) {
        if (this.mSpringToTouchOnNextMotionEvent) {
            springStack(f, f2, 12000.0f);
            this.mSpringToTouchOnNextMotionEvent = false;
            this.mFirstBubbleSpringingToTouch = true;
        } else if (this.mFirstBubbleSpringingToTouch) {
            SpringAnimation springAnimation = (SpringAnimation) this.mStackPositionAnimations.get(DynamicAnimation.TRANSLATION_X);
            SpringAnimation springAnimation2 = (SpringAnimation) this.mStackPositionAnimations.get(DynamicAnimation.TRANSLATION_Y);
            if (springAnimation.mRunning || springAnimation2.mRunning) {
                springAnimation.animateToFinalPosition(f);
                springAnimation2.animateToFinalPosition(f2);
            } else {
                this.mFirstBubbleSpringingToTouch = false;
            }
        }
        if (this.mFirstBubbleSpringingToTouch || isStackStuckToTarget()) {
            return;
        }
        moveFirstBubbleWithStackFollowing(f, f2);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onActiveControllerForLayout(PhysicsAnimationLayout physicsAnimationLayout) {
        Resources resources = physicsAnimationLayout.getResources();
        this.mStackOffset = this.mPositioner.getStackOffset();
        this.mSwapAnimationOffset = resources.getDimensionPixelSize(R.dimen.bubble_swap_animation_offset);
        this.mMaxBubbles = resources.getInteger(R.integer.bubbles_max_rendered);
        this.mElevation = resources.getDimensionPixelSize(R.dimen.bubble_elevation);
        this.mBubbleSize = this.mPositioner.getBubbleSize();
        this.mBubblePaddingTop = this.mPositioner.getBubblePaddingTop();
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildAdded(View view, int i) {
        if (isStackStuckToTarget()) {
            return;
        }
        if (getBubbleCount() == 1) {
            moveStackToStartPosition();
            return;
        }
        if (isStackPositionSet() && this.mLayout.indexOfChild(view) == 0) {
            animateInBubble(view, i);
            return;
        }
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildRemoved(View view, int i, Runnable runnable) {
        PhysicsAnimator.getInstance(view).spring(DynamicAnimation.ALPHA, 0.0f).spring(DynamicAnimation.SCALE_X, 0.0f, this.mAnimateOutSpringConfig).spring(DynamicAnimation.SCALE_Y, 0.0f, this.mAnimateOutSpringConfig).withEndActions(runnable, this.mOnBubbleAnimatedOutAction).start();
        if (getBubbleCount() > 0) {
            animationForChildAtIndex(0).translationX(this.mStackPosition.x, new Runnable[0]).start(new Runnable[0]);
        } else {
            BubblePositioner bubblePositioner = this.mPositioner;
            bubblePositioner.setRestingPosition(bubblePositioner.getRestingPosition());
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController
    public void onChildReordered(View view, int i, int i2) {
    }

    public void onLastBubbleRemoved() {
        this.mFloatingContentCoordinator.onContentRemoved(this.mStackFloatingContent);
    }

    public void onUnstuckFromTarget() {
        this.mSpringToTouchOnNextMotionEvent = true;
    }

    public void setStackPosition(PointF pointF) {
        float f = pointF.x;
        float f2 = pointF.y;
        if (!Float.isFinite(f) || !Float.isFinite(f2)) {
            PointF defaultStartPosition = this.mPositioner.getDefaultStartPosition();
            if (defaultStartPosition == null || !Float.isFinite(defaultStartPosition.x) || !Float.isFinite(defaultStartPosition.y)) {
                BubbleLog.d("Ignore invalid stack position (%f, %f), default position is also invalid.", Float.valueOf(pointF.x), Float.valueOf(pointF.y));
                return;
            }
            BubbleLog.d("Invalid stack position (%f, %f), fallback to (%f, %f).", Float.valueOf(pointF.x), Float.valueOf(pointF.y), Float.valueOf(defaultStartPosition.x), Float.valueOf(defaultStartPosition.y));
            float f3 = defaultStartPosition.x;
            f2 = defaultStartPosition.y;
            f = f3;
        }
        BubbleLog.d("Setting position to (%f, %f).", Float.valueOf(f), Float.valueOf(f2));
        this.mStackPosition.set(f, f2);
        this.mPositioner.setRestingPosition(this.mStackPosition);
        if (isActiveController()) {
            PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
            DynamicAnimation.AnonymousClass1 anonymousClass1 = DynamicAnimation.TRANSLATION_X;
            DynamicAnimation.AnonymousClass1 anonymousClass12 = DynamicAnimation.TRANSLATION_Y;
            physicsAnimationLayout.cancelAllAnimationsOfProperties(anonymousClass1, anonymousClass12);
            cancelStackPositionAnimations();
            float offsetForChainedPropertyAnimation = getOffsetForChainedPropertyAnimation(anonymousClass1, 0);
            float offsetForChainedPropertyAnimation2 = getOffsetForChainedPropertyAnimation(anonymousClass12, 0);
            for (int i = 0; i < this.mLayout.getChildCount(); i++) {
                float fMin = Math.min(i, 1);
                this.mLayout.getChildAt(i).setTranslationX((fMin * offsetForChainedPropertyAnimation) + f);
                this.mLayout.getChildAt(i).setTranslationY((fMin * offsetForChainedPropertyAnimation2) + f2);
            }
        }
    }

    public void springFirstBubbleWithStackFollowing(DynamicAnimation.ViewProperty viewProperty, SpringForce springForce, float f, float f2, Runnable... runnableArr) {
        if (this.mLayout.getChildCount() == 0 || !isActiveController()) {
            return;
        }
        BubbleLog.d("Springing %s to final position %f.", PhysicsAnimationLayout.getReadablePropertyName(viewProperty), Float.valueOf(f2));
        boolean z = this.mSpringToTouchOnNextMotionEvent;
        SpringAnimation spring = new SpringAnimation(new StackPositionProperty(this, viewProperty, 0), this).setSpring(springForce);
        StackAnimationController$$ExternalSyntheticLambda2 stackAnimationController$$ExternalSyntheticLambda2 = new StackAnimationController$$ExternalSyntheticLambda2();
        stackAnimationController$$ExternalSyntheticLambda2.f$0 = this;
        stackAnimationController$$ExternalSyntheticLambda2.f$1 = z;
        stackAnimationController$$ExternalSyntheticLambda2.f$2 = runnableArr;
        VarHandle.storeStoreFence();
        spring.addEndListener(stackAnimationController$$ExternalSyntheticLambda2);
        SpringAnimation springAnimation = (SpringAnimation) spring.setStartVelocity(f);
        cancelStackPositionAnimation(viewProperty);
        this.mStackPositionAnimations.put(viewProperty, springAnimation);
        springAnimation.animateToFinalPosition(f2);
    }

    public void springStack(float f, float f2, float f3) {
        notifyFloatingCoordinatorStackAnimatingTo(f, f2);
        springFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_X, new SpringForce().setStiffness(f3).setDampingRatio(0.85f), 0.0f, f, new Runnable[0]);
        springFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_Y, new SpringForce().setStiffness(f3).setDampingRatio(0.85f), 0.0f, f2, new Runnable[0]);
    }

    public void springStackAfterFling(float f, float f2) {
        springStack(f, f2, STACK_SPRING_STIFFNESS);
    }

    public void updateResources() {
        PhysicsAnimationLayout physicsAnimationLayout = this.mLayout;
        if (physicsAnimationLayout != null) {
            this.mBubblePaddingTop = physicsAnimationLayout.getContext().getResources().getDimensionPixelSize(R.dimen.bubble_padding_top);
            updateFlingToDismissTargetWidth();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class StackPositionProperty extends FloatPropertyCompat {
        private final DynamicAnimation.ViewProperty mProperty;

        private StackPositionProperty(DynamicAnimation.ViewProperty viewProperty) {
            super(viewProperty.toString());
            this.mProperty = viewProperty;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(StackAnimationController stackAnimationController) {
            if (StackAnimationController.this.mLayout.getChildCount() > 0) {
                return this.mProperty.getValue(StackAnimationController.this.mLayout.getChildAt(0));
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(StackAnimationController stackAnimationController, float f) {
            StackAnimationController.this.moveFirstBubbleWithStackFollowing(this.mProperty, f);
        }

        public /* synthetic */ StackPositionProperty(StackAnimationController stackAnimationController, DynamicAnimation.ViewProperty viewProperty, int i) {
            this(viewProperty);
        }
    }

    public void moveFirstBubbleWithStackFollowing(float f, float f2) {
        this.mAnimatingToBounds.setEmpty();
        this.mPreImeY = UNSET;
        moveFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_X, f);
        moveFirstBubbleWithStackFollowing(DynamicAnimation.TRANSLATION_Y, f2);
        this.mIsMovingFromFlinging = false;
    }

    public void setStackPosition(BubbleStackView.RelativeStackPosition relativeStackPosition) {
        setStackPosition(relativeStackPosition.getAbsolutePositionInRegion(this.mPositioner.getAllowableStackPositionRegion(getBubbleCount())));
    }
}
