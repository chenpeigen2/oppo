package com.android.wm.shell.bubbles.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.view.ViewConfiguration;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.android.wm.shell.bubbles.BubbleExpandedView;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExpandedViewAnimationControllerImpl implements ExpandedViewAnimationController {
    private static final int BACKGROUND_OPACITY_ANIM_DELAY_MS = 172;
    private static final int BACKGROUND_OPACITY_ANIM_DURATION_MS = 78;
    private static final int COLLAPSE_DURATION_MS = 250;
    private static final FloatPropertyCompat COLLAPSE_HEIGHT_PROPERTY = new FloatPropertyCompat("CollapseSpring") { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl, float f) {
            expandedViewAnimationControllerImpl.setCollapsedAmount(f);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(ExpandedViewAnimationControllerImpl expandedViewAnimationControllerImpl) {
            return expandedViewAnimationControllerImpl.getCollapsedAmount();
        }
    };
    private static final float COLLAPSE_THRESHOLD = 0.02f;
    private static final int CONTENT_OPACITY_ANIM_DELAY_MS = 93;
    private static final int CONTENT_OPACITY_ANIM_DURATION_MS = 78;
    private static final int MANAGE_BUTTON_ANIM_DURATION_MS = 78;
    private static final float STACK_COLLAPSE_THRESHOLD = 0.5f;
    private SpringAnimation mBackToExpandedAnimation;
    private ObjectAnimator mBottomClipAnim;
    private AnimatorSet mCollapseAnimation;
    private float mCollapsedAmount;
    private int mDraggedAmount;
    private BubbleExpandedView mExpandedView;
    private final FlingAnimationUtils mFlingAnimationUtils;
    private final int mMinFlingVelocity;
    private boolean mNotifiedAboutThreshold;
    private final BubblePositioner mPositioner;
    private float mSwipeDownVelocity;
    private float mSwipeUpVelocity;

    public ExpandedViewAnimationControllerImpl(Context context, BubblePositioner bubblePositioner) {
        this.mFlingAnimationUtils = new FlingAnimationUtils(context.getResources().getDisplayMetrics(), 0.25f);
        this.mMinFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        this.mPositioner = bubblePositioner;
    }

    private static void adjustAnimatorSetDuration(AnimatorSet animatorSet, float f) {
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        int size = childAnimations.size();
        int i = 0;
        while (i < size) {
            Animator animator = childAnimations.get(i);
            i++;
            Animator animator2 = animator;
            animator2.setStartDelay((long) (animator2.getStartDelay() * f));
            animator2.setDuration((long) (animator2.getDuration() * f));
        }
    }

    private ObjectAnimator createBackgroundAlphaAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.BACKGROUND_ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(78L);
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        objectAnimatorOfFloat.setStartDelay(172L);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator createContentAlphaAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.CONTENT_ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(78L);
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        objectAnimatorOfFloat.setStartDelay(93L);
        return objectAnimatorOfFloat;
    }

    private ValueAnimator createHeightAnimation(BubbleExpandedView bubbleExpandedView) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) this.mCollapsedAmount, bubbleExpandedView.getContentHeight());
        valueAnimatorOfInt.setInterpolator(Interpolators.EMPHASIZED_ACCELERATE);
        valueAnimatorOfInt.setDuration(250L);
        ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda0 expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0 = new ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda0();
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(expandedViewAnimationControllerImpl$$ExternalSyntheticLambda0);
        return valueAnimatorOfInt;
    }

    private ObjectAnimator createManageButtonAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mExpandedView, BubbleExpandedView.MANAGE_BUTTON_ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(78L);
        objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCollapsedAmount() {
        return this.mCollapsedAmount;
    }

    private boolean isPastCollapseThreshold() {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        return bubbleExpandedView != null && ((float) this.mDraggedAmount) > ((float) bubbleExpandedView.getContentHeight()) * COLLAPSE_THRESHOLD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createCollapseAnimation$0(boolean[] zArr, Runnable runnable, ValueAnimator valueAnimator) {
        if (zArr[0] || valueAnimator.getAnimatedFraction() <= 0.5f) {
            return;
        }
        zArr[0] = true;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createHeightAnimation$1(ValueAnimator valueAnimator) {
        setCollapsedAmount(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollapsedAmount(float f) {
        float f2 = this.mCollapsedAmount;
        if (f2 != f) {
            this.mCollapsedAmount = f;
            BubbleExpandedView bubbleExpandedView = this.mExpandedView;
            if (bubbleExpandedView != null) {
                if (f2 == 0.0f) {
                    bubbleExpandedView.setSurfaceZOrderedOnTop(true);
                    this.mExpandedView.setAnimating(true);
                }
                this.mExpandedView.setTopClip((int) this.mCollapsedAmount);
                this.mExpandedView.setContentTranslationY(-this.mCollapsedAmount);
                this.mExpandedView.setManageButtonTranslationY(-this.mCollapsedAmount);
                if (this.mCollapsedAmount == 0.0f) {
                    this.mExpandedView.setSurfaceZOrderedOnTop(false);
                    this.mExpandedView.setAnimating(false);
                }
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void vibrateIfEnabled() {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.performHapticFeedback(11);
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void animateBackToExpanded() {
        BubbleLog.d("ExpandedViewAnimationControllerImpl.animateBackToExpanded()");
        final BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView == null) {
            return;
        }
        bubbleExpandedView.setAnimating(true);
        SpringAnimation springAnimation = new SpringAnimation(COLLAPSE_HEIGHT_PROPERTY, this);
        this.mBackToExpandedAnimation = springAnimation;
        springAnimation.setSpring(new SpringForce().setStiffness(200.0f).setDampingRatio(0.75f));
        this.mBackToExpandedAnimation.addEndListener(new OneTimeEndListener() { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.2
            @Override // com.android.wm.shell.bubbles.animation.OneTimeEndListener, androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                super.onAnimationEnd(dynamicAnimation, z, f, f2);
                ExpandedViewAnimationControllerImpl.this.mNotifiedAboutThreshold = false;
                ExpandedViewAnimationControllerImpl.this.mBackToExpandedAnimation = null;
                bubbleExpandedView.setAnimating(false);
            }
        });
        this.mBackToExpandedAnimation.setStartValue(this.mCollapsedAmount);
        this.mBackToExpandedAnimation.animateToFinalPosition(0.0f);
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void animateCollapse(Runnable runnable, Runnable runnable2, PointF pointF) {
        BubbleLog.d("ExpandedViewAnimationControllerImpl.animateCollapse() swipeVel=%f minFlingVel=%d collapsePosition=%f,%f", Float.valueOf(this.mSwipeUpVelocity), Integer.valueOf(this.mMinFlingVelocity), Float.valueOf(pointF.x), Float.valueOf(pointF.y));
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.setAnimating(true);
            AnimatorSet animatorSet = this.mCollapseAnimation;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.mCollapseAnimation = createCollapseAnimation(this.mExpandedView, runnable, runnable2);
            if (this.mSwipeUpVelocity >= this.mMinFlingVelocity) {
                int contentHeight = this.mExpandedView.getContentHeight();
                ValueAnimator valueAnimator = new ValueAnimator();
                FlingAnimationUtils flingAnimationUtils = this.mFlingAnimationUtils;
                float f = this.mCollapsedAmount;
                float f2 = contentHeight;
                flingAnimationUtils.applyDismissing(valueAnimator, f, f2, this.mSwipeUpVelocity, f2 - f);
                adjustAnimatorSetDuration(this.mCollapseAnimation, valueAnimator.getDuration() / 250.0f);
                this.mCollapseAnimation.setInterpolator(valueAnimator.getInterpolator());
            }
            this.mCollapseAnimation.start();
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void animateExpansion(long j, Runnable runnable, PointF pointF, PointF pointF2) {
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void animateForImeVisibilityChange(boolean z) {
        if (this.mExpandedView != null) {
            cancelClipAnimation();
            if (!z || this.mPositioner.isImeVisible()) {
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.mExpandedView, BubbleExpandedView.BOTTOM_CLIP_PROPERTY, z ? Math.max(this.mExpandedView.getContentBottomOnScreen() - this.mPositioner.getImeTop(), 0) : 0);
                this.mBottomClipAnim = objectAnimatorOfInt;
                objectAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ExpandedViewAnimationControllerImpl.this.mBottomClipAnim = null;
                        ExpandedViewAnimationControllerImpl.this.mExpandedView.setSurfaceZOrderedOnTop(false);
                    }
                });
                this.mExpandedView.setSurfaceZOrderedOnTop(true);
                this.mBottomClipAnim.start();
            }
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void cancelClipAnimation() {
        ObjectAnimator objectAnimator = this.mBottomClipAnim;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            BubbleExpandedView bubbleExpandedView = this.mExpandedView;
            if (bubbleExpandedView != null) {
                bubbleExpandedView.setSurfaceZOrderedOnTop(false);
            }
        }
    }

    @VisibleForTesting
    public AnimatorSet createCollapseAnimation(BubbleExpandedView bubbleExpandedView, final Runnable runnable, final Runnable runnable2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(createHeightAnimation(bubbleExpandedView));
        arrayList.add(createManageButtonAnimation());
        ObjectAnimator objectAnimatorCreateContentAlphaAnimation = createContentAlphaAnimation();
        final boolean[] zArr = {false};
        ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 = new ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1();
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1.f$0 = zArr;
        expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1.f$1 = runnable;
        VarHandle.storeStoreFence();
        objectAnimatorCreateContentAlphaAnimation.addUpdateListener(expandedViewAnimationControllerImpl$$ExternalSyntheticLambda1);
        arrayList.add(objectAnimatorCreateContentAlphaAnimation);
        arrayList.add(createBackgroundAlphaAnimation());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.animation.ExpandedViewAnimationControllerImpl.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                runnable.run();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                runnable2.run();
            }
        });
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void dump(@NonNull PrintWriter printWriter) {
        printWriter.println("ExpandedViewAnimationController:");
        printWriter.print("  expandedView: ");
        printWriter.println(this.mExpandedView);
        printWriter.print("  collapsedAmount: ");
        printWriter.println(this.mCollapsedAmount);
        printWriter.print("  notifiedAboutThreshold: ");
        printWriter.println(this.mNotifiedAboutThreshold);
        if (this.mCollapseAnimation != null) {
            printWriter.print("  collapseAnimation running: ");
            printWriter.println(this.mCollapseAnimation.isRunning());
        } else {
            printWriter.println("  collapseAnimation=null");
        }
        if (this.mBackToExpandedAnimation != null) {
            printWriter.print("  backToExpandedAnimation running: ");
            printWriter.println(this.mBackToExpandedAnimation.mRunning);
        } else {
            printWriter.println("  backToExpandedAnimation=null");
        }
        if (this.mBottomClipAnim == null) {
            printWriter.println("  bottomClipAnim=null");
        } else {
            printWriter.print("  bottomClipAnim running: ");
            printWriter.println(this.mBottomClipAnim.isRunning());
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void reset() {
        BubbleLog.d("ExpandedViewAnimationControllerImpl.reset()");
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView == null) {
            return;
        }
        bubbleExpandedView.setAnimating(false);
        AnimatorSet animatorSet = this.mCollapseAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SpringAnimation springAnimation = this.mBackToExpandedAnimation;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        if (!this.mExpandedView.isCleanupDeferred()) {
            this.mExpandedView.setContentAlpha(1.0f);
            this.mExpandedView.setBackgroundAlpha(1.0f);
        }
        this.mExpandedView.setManageButtonAlpha(1.0f);
        setCollapsedAmount(0.0f);
        this.mExpandedView.setBottomClip(0);
        this.mExpandedView.movePointerBy(0.0f, 0.0f);
        this.mCollapsedAmount = 0.0f;
        this.mDraggedAmount = 0;
        this.mSwipeUpVelocity = 0.0f;
        this.mSwipeDownVelocity = 0.0f;
        this.mNotifiedAboutThreshold = false;
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void setExpandedView(BubbleExpandedView bubbleExpandedView) {
        if (this.mExpandedView != null) {
            AnimatorSet animatorSet = this.mCollapseAnimation;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            SpringAnimation springAnimation = this.mBackToExpandedAnimation;
            if (springAnimation != null) {
                springAnimation.cancel();
            }
            reset();
        }
        this.mExpandedView = bubbleExpandedView;
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void setSwipeVelocity(float f) {
        if (f < 0.0f) {
            this.mSwipeUpVelocity = Math.abs(f);
            this.mSwipeDownVelocity = 0.0f;
        } else {
            this.mSwipeUpVelocity = 0.0f;
            this.mSwipeDownVelocity = f;
        }
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public boolean shouldAnimateExpansion() {
        return false;
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public boolean shouldCollapse() {
        float f = this.mSwipeDownVelocity;
        int i = this.mMinFlingVelocity;
        if (f > i) {
            BubbleLog.d("ExpandedViewAnimationControllerImpl.shouldCollapse() not collapsing swipe down velocity=%f minV=%d", Float.valueOf(f), Integer.valueOf(this.mMinFlingVelocity));
            return false;
        }
        float f2 = this.mSwipeUpVelocity;
        if (f2 > i) {
            BubbleLog.d("ExpandedViewAnimationControllerImpl.shouldCollapse() collapse, swipe up velocity=%f minV=%d", Float.valueOf(f2), Integer.valueOf(this.mMinFlingVelocity));
            return true;
        }
        if (isPastCollapseThreshold()) {
            BubbleLog.d("ExpandedViewAnimationControllerImpl.shouldCollapse() collapse  past threshold, dragged=%d", Integer.valueOf(this.mDraggedAmount));
            return true;
        }
        BubbleLog.d("ExpandedViewAnimationControllerImpl.shouldCollapse() not collapsing");
        return false;
    }

    @Override // com.android.wm.shell.bubbles.animation.ExpandedViewAnimationController
    public void updateDrag(float f) {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            int iDampedScroll = OverScroll.dampedScroll(f, bubbleExpandedView.getContentHeight());
            this.mDraggedAmount = iDampedScroll;
            setCollapsedAmount(iDampedScroll);
            if (this.mNotifiedAboutThreshold || !isPastCollapseThreshold()) {
                return;
            }
            this.mNotifiedAboutThreshold = true;
            vibrateIfEnabled();
        }
    }
}
