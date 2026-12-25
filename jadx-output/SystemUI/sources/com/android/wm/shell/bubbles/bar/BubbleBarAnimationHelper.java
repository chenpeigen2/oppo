package com.android.wm.shell.bubbles.bar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Rect;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Property;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.FrameLayout;
import android.window.WindowAnimationState;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.SizeChangeAnimation;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleOverflow;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.bubbles.animation.AnimatableScaleMatrix;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.magnetictarget.MagnetizedObject;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class BubbleBarAnimationHelper {
    private static final float DISMISS_VIEW_SCALE = 1.25f;
    private static final float EXPANDED_VIEW_ANIMATE_OUT_SCALE_AMOUNT = 0.75f;
    private static final float EXPANDED_VIEW_ANIMATE_SCALE_AMOUNT = 0.1f;
    private static final int EXPANDED_VIEW_ANIMATE_TO_REST_DURATION = 400;
    private static final int EXPANDED_VIEW_DISMISS_DURATION = 250;
    private static final int EXPANDED_VIEW_DRAG_ANIMATION_DURATION = 400;
    private static final float EXPANDED_VIEW_DRAG_SCALE = 0.4f;
    private static final int EXPANDED_VIEW_EXPAND_ALPHA_DURATION = 150;
    private static final float EXPANDED_VIEW_IN_TARGET_SCALE = 0.2f;
    private static final int EXPANDED_VIEW_SNAP_TO_DISMISS_DURATION = 400;
    private static final int HANDLE_ALPHA_ANIMATION_DURATION = 100;
    private static final long SWITCH_IN_ALPHA_DURATION = 50;
    private static final long SWITCH_IN_ANIM_DELAY = 50;
    private static final long SWITCH_IN_HANDLE_ALPHA_DELAY = 150;
    private static final long SWITCH_IN_HANDLE_ALPHA_DURATION = 100;
    private static final long SWITCH_IN_TX_DURATION = 350;
    private static final long SWITCH_OUT_ALPHA_DURATION = 100;
    private static final long SWITCH_OUT_HANDLE_ALPHA_DURATION = 50;
    private static final float SWITCH_OUT_SCALE = 0.97f;
    private static final long SWITCH_OUT_SCALE_DURATION = 200;
    private static final String TAG = "BubbleBarAnimationHelper";
    private BubbleViewProvider mExpandedBubble;
    private BubbleBarExpandedView mExpandedViewWithPendingAnimation;
    private final ShellExecutor mMainExecutor;
    private final BubblePositioner mPositioner;
    private Animator mRunningAnimator;
    private final int mSwitchAnimPositionOffset;
    private final PhysicsAnimator.SpringConfig mScaleInSpringConfig = new PhysicsAnimator.SpringConfig(300.0f, 0.9f);
    private final PhysicsAnimator.SpringConfig mScaleOutSpringConfig = new PhysicsAnimator.SpringConfig(900.0f, 1.0f);
    private final AnimatableScaleMatrix mExpandedViewContainerMatrix = new AnimatableScaleMatrix();
    private final int[] mTmpLocation = new int[2];

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DragAnimatorListenerAdapter extends AnimatorListenerAdapter {
        private final BubbleBarExpandedView mBubbleBarExpandedView;

        public DragAnimatorListenerAdapter(BubbleBarExpandedView bubbleBarExpandedView) {
            this.mBubbleBarExpandedView = bubbleBarExpandedView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.mBubbleBarExpandedView.setAnimating(false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.mBubbleBarExpandedView.setAnimating(true);
        }
    }

    public BubbleBarAnimationHelper(Context context, BubblePositioner bubblePositioner, ShellExecutor shellExecutor) {
        this.mPositioner = bubblePositioner;
        this.mSwitchAnimPositionOffset = context.getResources().getDimensionPixelSize(R.dimen.bubble_bar_expanded_view_switch_offset);
        this.mMainExecutor = shellExecutor;
    }

    private void animateExpansionWhenTaskViewVisible(@NonNull BubbleBarExpandedView bubbleBarExpandedView, @NonNull Runnable runnable, Runnable runnable2) {
        cancelPendingAnimation();
        BubbleBarAnimationHelper$$ExternalSyntheticLambda0 bubbleBarAnimationHelper$$ExternalSyntheticLambda0 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda0(0);
        bubbleBarAnimationHelper$$ExternalSyntheticLambda0.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        if (bubbleBarExpandedView.animateExpansionWhenTaskViewVisible(bubbleBarAnimationHelper$$ExternalSyntheticLambda0, runnable2)) {
            this.mExpandedViewWithPendingAnimation = bubbleBarExpandedView;
        }
    }

    private void cancelPendingAnimation() {
        BubbleBarExpandedView bubbleBarExpandedView = this.mExpandedViewWithPendingAnimation;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.cancelPendingAnimation();
            this.mExpandedViewWithPendingAnimation = null;
        }
    }

    private Animator createAlphaAnimator(final BubbleBarExpandedView bubbleBarExpandedView, final boolean z) {
        float f = z ? 0.0f : 1.0f;
        float f2 = z ? 1.0f : 0.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bubbleBarExpandedView, BubbleBarExpandedView.TASK_VIEW_ALPHA, f2);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.11
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                bubbleBarExpandedView.setContentVisibility(z);
                if (!z) {
                    bubbleBarExpandedView.setVisibility(4);
                }
                bubbleBarExpandedView.setSurfaceZOrderedOnTop(false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                bubbleBarExpandedView.setSurfaceZOrderedOnTop(true);
            }
        });
        bubbleBarExpandedView.getCaptionView().setAlpha(f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bubbleBarExpandedView.getCaptionView(), (Property<BubbleBarCaptionView, Float>) View.ALPHA, f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    private BubbleBarExpandedView getExpandedView() {
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        if (bubbleViewProvider != null) {
            return bubbleViewProvider.getBubbleBarExpandedView();
        }
        return null;
    }

    private float getSwitchAnimationInitialTx(float f) {
        boolean zIsBubbleBarOnLeft = this.mPositioner.isBubbleBarOnLeft();
        int i = this.mSwitchAnimPositionOffset;
        return zIsBubbleBarOnLeft ? f - i : f + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateCollapse$3(BubbleBarExpandedView bubbleBarExpandedView, AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        bubbleBarExpandedView.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateCollapse$4(BubbleBarExpandedView bubbleBarExpandedView, Runnable runnable) {
        bubbleBarExpandedView.setAnimationMatrix(null);
        bubbleBarExpandedView.resetBottomClip();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -9187074015297848314L, 0L, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateConvert$9(BubbleBarExpandedView bubbleBarExpandedView, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, TaskView taskView, Runnable runnable, Animator animator) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1353760503792912307L, 0L, null);
        }
        updateExpandedView(bubbleBarExpandedView);
        surfaceControl.release();
        bubbleBarExpandedView.setSurfaceZOrderedOnTop(false);
        bubbleBarExpandedView.setAnimating(false);
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        try {
            transaction.setWindowCrop(surfaceControl2, taskView.getWidth(), taskView.getHeight());
            transaction.setCornerRadius(surfaceControl2, bubbleBarExpandedView.getCornerRadius());
            transaction.apply();
            transaction.close();
            if (runnable != null) {
                runnable.run();
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateExpansion$0(BubbleBarExpandedView bubbleBarExpandedView, AnimatableScaleMatrix animatableScaleMatrix, ArrayMap arrayMap) {
        bubbleBarExpandedView.setAnimationMatrix(this.mExpandedViewContainerMatrix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateExpansion$1(BubbleBarExpandedView bubbleBarExpandedView, Runnable runnable) {
        bubbleBarExpandedView.setAnimationMatrix(null);
        updateExpandedView(bubbleBarExpandedView);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2111619572348762856L, 0L, null);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateExpansion$2(BubbleBarExpandedView bubbleBarExpandedView, Animator animator, Runnable runnable) {
        bubbleBarExpandedView.getHandleView().setAlpha(1.0f);
        lambda$animateSwitch$7(animator);
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(1.0f), this.mScaleInSpringConfig);
        BubbleBarAnimationHelper$$ExternalSyntheticLambda1 bubbleBarAnimationHelper$$ExternalSyntheticLambda1 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda1(1);
        bubbleBarAnimationHelper$$ExternalSyntheticLambda1.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda1.f$1 = bubbleBarExpandedView;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorAddUpdateListener = physicsAnimatorSpring.addUpdateListener(bubbleBarAnimationHelper$$ExternalSyntheticLambda1);
        BubbleBarAnimationHelper$$ExternalSyntheticLambda9 bubbleBarAnimationHelper$$ExternalSyntheticLambda9 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda9();
        bubbleBarAnimationHelper$$ExternalSyntheticLambda9.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda9.f$1 = bubbleBarExpandedView;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda9.f$2 = runnable;
        VarHandle.storeStoreFence();
        physicsAnimatorAddUpdateListener.withEndOrCancelActions(bubbleBarAnimationHelper$$ExternalSyntheticLambda9).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateExpansionWhenTaskViewVisible$8(Runnable runnable) {
        this.mExpandedViewWithPendingAnimation = null;
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$animateSwitch$5(Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3387249031720258726L, 0L, null);
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$animateSwitch$6(Runnable runnable, BubbleBarExpandedView bubbleBarExpandedView, AnimatorSet animatorSet) {
        if (runnable != null) {
            Executor executor = this.mMainExecutor;
            BubbleBarAnimationHelper$$ExternalSyntheticLambda5 bubbleBarAnimationHelper$$ExternalSyntheticLambda5 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda5();
            bubbleBarAnimationHelper$$ExternalSyntheticLambda5.f$0 = runnable;
            VarHandle.storeStoreFence();
            bubbleBarExpandedView.executeOnTaskViewDraw(executor, bubbleBarAnimationHelper$$ExternalSyntheticLambda5);
        }
        lambda$animateSwitch$7(animatorSet);
        animatorSet.end();
        bubbleBarExpandedView.getCaptionView().setAlpha(1.0f);
        bubbleBarExpandedView.getHandleView().setAlpha(1.0f);
    }

    private void prepareForAnimateIn(BubbleBarExpandedView bubbleBarExpandedView) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5518659195052507087L, 0L, null);
        }
        bubbleBarExpandedView.setAnimating(true);
        updateExpandedView(bubbleBarExpandedView);
        bubbleBarExpandedView.setSurfaceZOrderedOnTop(true);
        bubbleBarExpandedView.setTaskViewAlpha(0.0f);
        bubbleBarExpandedView.setContentVisibility(false);
        bubbleBarExpandedView.setVisibility(0);
    }

    private static void setDragPivot(BubbleBarExpandedView bubbleBarExpandedView) {
        bubbleBarExpandedView.setPivotX(bubbleBarExpandedView.getWidth() / 2.0f);
        bubbleBarExpandedView.setPivotY(0.0f);
    }

    private static void setPivotToCenter(BubbleBarExpandedView bubbleBarExpandedView) {
        bubbleBarExpandedView.setPivotX(bubbleBarExpandedView.getWidth() / 2.0f);
        bubbleBarExpandedView.setPivotY(bubbleBarExpandedView.getHeight() / 2.0f);
    }

    private void setScaleFromBubbleBar(AnimatableScaleMatrix animatableScaleMatrix, float f) {
        Rect availableRect = this.mPositioner.getAvailableRect();
        animatableScaleMatrix.setScale(f, f, this.mPositioner.isBubbleBarOnLeft() ? availableRect.left : availableRect.right, this.mPositioner.getBubbleBarTopOnScreen());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startNewAnimator, reason: merged with bridge method [inline-methods] */
    public void lambda$animateSwitch$7(Animator animator) {
        cancelAnimations();
        this.mRunningAnimator = animator;
        animator.start();
    }

    private Animator switchInAnimator(final BubbleBarExpandedView bubbleBarExpandedView, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bubbleBarExpandedView, (Property<BubbleBarExpandedView, Float>) View.TRANSLATION_X, f, f2);
        objectAnimatorOfFloat.setInterpolator(Interpolators.EMPHASIZED_DECELERATE);
        objectAnimatorOfFloat.setStartDelay(50L);
        objectAnimatorOfFloat.setDuration(SWITCH_IN_TX_DURATION);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bubbleBarExpandedView, BubbleBarExpandedView.TASK_VIEW_ALPHA, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(50L);
        objectAnimatorOfFloat2.setDuration(50L);
        objectAnimatorOfFloat2.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                bubbleBarExpandedView.setContentVisibility(true);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                bubbleBarExpandedView.setSurfaceZOrderedOnTop(true);
                bubbleBarExpandedView.setVisibility(0);
            }
        });
        bubbleBarExpandedView.getCaptionView().setAlpha(0.0f);
        BubbleBarCaptionView captionView = bubbleBarExpandedView.getCaptionView();
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(captionView, (Property<BubbleBarCaptionView, Float>) property, 1.0f);
        objectAnimatorOfFloat3.setStartDelay(50L);
        objectAnimatorOfFloat3.setDuration(50L);
        bubbleBarExpandedView.getHandleView().setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(bubbleBarExpandedView.getHandleView(), (Property<BubbleBarHandleView, Float>) property, 1.0f);
        objectAnimatorOfFloat4.setStartDelay(150L);
        objectAnimatorOfFloat4.setDuration(100L);
        objectAnimatorOfFloat4.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                bubbleBarExpandedView.setSurfaceZOrderedOnTop(false);
                bubbleBarExpandedView.setAnimating(false);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleBarAnimationHelper.this.updateExpandedView(bubbleBarExpandedView);
            }
        });
        return animatorSet;
    }

    private Animator switchOutAnimator(final BubbleBarExpandedView bubbleBarExpandedView) {
        setPivotToCenter(bubbleBarExpandedView);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(bubbleBarExpandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_X, SWITCH_OUT_SCALE), ObjectAnimator.ofFloat(bubbleBarExpandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_Y, SWITCH_OUT_SCALE));
        animatorSet.setInterpolator(Interpolators.ACCELERATE);
        animatorSet.setDuration(200L);
        Animator animatorCreateAlphaAnimator = createAlphaAnimator(bubbleBarExpandedView, false);
        animatorCreateAlphaAnimator.setStartDelay(50L);
        animatorCreateAlphaAnimator.setDuration(100L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(bubbleBarExpandedView.getHandleView(), (Property<BubbleBarHandleView, Float>) View.ALPHA, 0.0f).setDuration(50L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, animatorCreateAlphaAnimator, duration);
        animatorSet2.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                bubbleBarExpandedView.setAnimating(false);
            }
        });
        return animatorSet2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateExpandedView(BubbleBarExpandedView bubbleBarExpandedView) {
        if (bubbleBarExpandedView == null) {
            Log.w(TAG, "Trying to update the expanded view without a bubble");
            return;
        }
        boolean zEquals = this.mExpandedBubble.getKey().equals(BubbleOverflow.KEY);
        Rect rect = new Rect();
        BubblePositioner bubblePositioner = this.mPositioner;
        bubblePositioner.getBubbleBarExpandedViewBounds(bubblePositioner.isBubbleBarOnLeft(), zEquals, rect);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) bubbleBarExpandedView.getLayoutParams();
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        bubbleBarExpandedView.setLayoutParams(layoutParams);
        bubbleBarExpandedView.setX(rect.left);
        bubbleBarExpandedView.setY(rect.top);
        bubbleBarExpandedView.setScaleX(1.0f);
        bubbleBarExpandedView.setScaleY(1.0f);
        bubbleBarExpandedView.maybeShowOverflow();
    }

    public void animateCollapse(Runnable runnable) {
        int i = 1;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8056200584937682848L, 0L, null);
        }
        final BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to animate collapse without a bubble");
            return;
        }
        expandedView.setAnimating(true);
        setScaleFromBubbleBar(this.mExpandedViewContainerMatrix, 1.0f);
        Animator animatorCreateAlphaAnimator = createAlphaAnimator(expandedView, false);
        animatorCreateAlphaAnimator.setDuration(150L);
        animatorCreateAlphaAnimator.setInterpolator(Interpolators.PANEL_CLOSE_ACCELERATED);
        animatorCreateAlphaAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                expandedView.setAnimating(false);
            }
        });
        lambda$animateSwitch$7(animatorCreateAlphaAnimator);
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        PhysicsAnimator physicsAnimatorSpring = PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).spring(AnimatableScaleMatrix.SCALE_X, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(0.75f), this.mScaleOutSpringConfig).spring(AnimatableScaleMatrix.SCALE_Y, AnimatableScaleMatrix.getAnimatableValueForScaleFactor(0.75f), this.mScaleOutSpringConfig);
        BubbleBarAnimationHelper$$ExternalSyntheticLambda1 bubbleBarAnimationHelper$$ExternalSyntheticLambda1 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda1(0);
        bubbleBarAnimationHelper$$ExternalSyntheticLambda1.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda1.f$1 = expandedView;
        VarHandle.storeStoreFence();
        PhysicsAnimator physicsAnimatorAddUpdateListener = physicsAnimatorSpring.addUpdateListener(bubbleBarAnimationHelper$$ExternalSyntheticLambda1);
        BubbleBarAnimationHelper$$ExternalSyntheticLambda0 bubbleBarAnimationHelper$$ExternalSyntheticLambda0 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda0(i);
        bubbleBarAnimationHelper$$ExternalSyntheticLambda0.f$0 = expandedView;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda0.f$1 = runnable;
        VarHandle.storeStoreFence();
        physicsAnimatorAddUpdateListener.withEndOrCancelActions(bubbleBarAnimationHelper$$ExternalSyntheticLambda0).start();
    }

    public void animateConvert(BubbleViewProvider bubbleViewProvider, @NonNull SurfaceControl.Transaction transaction, @NonNull Rect rect, float f, @NonNull SurfaceControl surfaceControl, @NonNull SurfaceControl surfaceControl2, Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7150034098313443504L, 0L, null);
        }
        this.mExpandedBubble = bubbleViewProvider;
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            return;
        }
        expandedView.setTaskViewAlpha(1.0f);
        TaskView taskView = ((Bubble) this.mExpandedBubble).getTaskView();
        SurfaceControl surfaceControl3 = taskView.getSurfaceControl();
        boolean zEquals = this.mExpandedBubble.getKey().equals(BubbleOverflow.KEY);
        Rect rect2 = new Rect();
        BubblePositioner bubblePositioner = this.mPositioner;
        bubblePositioner.getBubbleBarExpandedViewBounds(bubblePositioner.isBubbleBarOnLeft(), zEquals, rect2);
        int i = rect.left;
        int i2 = rect2.left;
        int i3 = rect.top;
        int i4 = rect2.top;
        SizeChangeAnimation sizeChangeAnimation = new SizeChangeAnimation(new Rect(i - i2, i3 - i4, rect.right - i2, rect.bottom - i4), new Rect(0, 0, rect2.width(), rect2.height()), f, 1.0f);
        sizeChangeAnimation.initialize(expandedView, surfaceControl2, surfaceControl, transaction);
        BubbleBarAnimationHelper$$ExternalSyntheticLambda4 bubbleBarAnimationHelper$$ExternalSyntheticLambda4 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda4();
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$1 = expandedView;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$2 = surfaceControl;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$3 = surfaceControl3;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$4 = taskView;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda4.f$5 = runnable;
        VarHandle.storeStoreFence();
        ValueAnimator valueAnimatorBuildViewAnimator = sizeChangeAnimation.buildViewAnimator(expandedView, surfaceControl3, surfaceControl, bubbleBarAnimationHelper$$ExternalSyntheticLambda4);
        expandedView.setSurfaceZOrderedOnTop(true);
        valueAnimatorBuildViewAnimator.setDuration(400L);
        valueAnimatorBuildViewAnimator.setInterpolator(Interpolators.EMPHASIZED);
        valueAnimatorBuildViewAnimator.start();
    }

    public void animateDismiss(final Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5243553412389457898L, 0L, null);
        }
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to animate dismiss without a bubble");
            return;
        }
        int i = this.mPositioner.getScreenRect().bottom - expandedView.getLocationOnScreen()[1];
        BubbleViewProvider bubbleViewProvider = this.mExpandedBubble;
        final String key = bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null";
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.TRANSLATION_Y, expandedView.getTranslationY() + (i * 2));
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                BubbleLog.d("BubbleBarAnimationHelper#animateDismiss(): onAnimationCancel key=%s", key);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BubbleLog.d("BubbleBarAnimationHelper#animateDismiss(): onAnimationEnd key=%s", key);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        lambda$animateSwitch$7(objectAnimatorOfFloat);
    }

    public void animateExpansion(BubbleViewProvider bubbleViewProvider, Runnable runnable) {
        BubbleLog.d("BBAnimationHelper.animateExpansion() key=%s", bubbleViewProvider.getKey());
        this.mExpandedBubble = bubbleViewProvider;
        final BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            return;
        }
        prepareForAnimateIn(expandedView);
        setScaleFromBubbleBar(this.mExpandedViewContainerMatrix, 0.9f);
        Animator animatorCreateAlphaAnimator = createAlphaAnimator(expandedView, true);
        animatorCreateAlphaAnimator.setDuration(150L);
        animatorCreateAlphaAnimator.setInterpolator(Interpolators.PANEL_CLOSE_ACCELERATED);
        animatorCreateAlphaAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                expandedView.setAnimating(false);
            }
        });
        BubbleBarAnimationHelper$$ExternalSyntheticLambda3 bubbleBarAnimationHelper$$ExternalSyntheticLambda3 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda3(0);
        bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$0 = this;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$1 = expandedView;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$2 = animatorCreateAlphaAnimator;
        bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$3 = runnable;
        VarHandle.storeStoreFence();
        animateExpansionWhenTaskViewVisible(expandedView, bubbleBarAnimationHelper$$ExternalSyntheticLambda3, runnable);
    }

    public void animateIntoTarget(MagnetizedObject.MagneticTarget magneticTarget, final Runnable runnable) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4747351738387251531L, 0L, null);
        }
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to snap the expanded view to target without a bubble");
            return;
        }
        setDragPivot(expandedView);
        expandedView.getLocationOnScreen(this.mTmpLocation);
        float scaleX = expandedView.getScaleX() * expandedView.getWidth();
        int[] iArr = this.mTmpLocation;
        iArr[0] = iArr[0] + ((int) (scaleX / 2.0f));
        int[] iArr2 = this.mTmpLocation;
        iArr2[1] = iArr2[1] + ((int) ((expandedView.getHeight() * 0.2f) / 2.0f));
        float f = magneticTarget.getCenterOnScreen().x - this.mTmpLocation[0];
        float f2 = magneticTarget.getCenterOnScreen().y - this.mTmpLocation[1];
        float draggedCornerRadius = expandedView.getDraggedCornerRadius() / 0.2f;
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.TRANSLATION_X;
        float[] fArr = {expandedView.getTranslationX() + f};
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = {expandedView.getTranslationY() + f2};
        Property property3 = View.SCALE_X;
        Property property4 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property, fArr), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property2, fArr2), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property3, 0.2f), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property4, 0.2f), ObjectAnimator.ofFloat(expandedView, BubbleBarExpandedView.CORNER_RADIUS, draggedCornerRadius), ObjectAnimator.ofFloat(magneticTarget.getTargetView(), (Property<View, Float>) property3, DISMISS_VIEW_SCALE), ObjectAnimator.ofFloat(magneticTarget.getTargetView(), (Property<View, Float>) property4, DISMISS_VIEW_SCALE));
        animatorSet.setDuration(400L).setInterpolator(Interpolators.EMPHASIZED_DECELERATE);
        animatorSet.addListener(new DragAnimatorListenerAdapter(this, expandedView) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.10
            @Override // com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.DragAnimatorListenerAdapter, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5365754707031045628L, 0L, null);
                }
                super.onAnimationEnd(animator);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        lambda$animateSwitch$7(animatorSet);
    }

    public void animateStartDrag() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1504913770982028950L, 0L, null);
        }
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to animate start drag without a bubble");
            return;
        }
        setDragPivot(expandedView);
        expandedView.setDragging(true);
        float draggedCornerRadius = expandedView.getDraggedCornerRadius() / 0.4f;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_X, 0.4f), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_Y, 0.4f), ObjectAnimator.ofFloat(expandedView, BubbleBarExpandedView.CORNER_RADIUS, draggedCornerRadius));
        animatorSet.setDuration(400L).setInterpolator(Interpolators.EMPHASIZED);
        ObjectAnimator duration = ObjectAnimator.ofFloat(expandedView.getHandleView(), (Property<BubbleBarHandleView, Float>) View.ALPHA, 0.0f).setDuration(100L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, duration);
        animatorSet2.addListener(new DragAnimatorListenerAdapter(expandedView));
        lambda$animateSwitch$7(animatorSet2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void animateSwitch(BubbleViewProvider bubbleViewProvider, BubbleViewProvider bubbleViewProvider2, boolean z, final Runnable runnable) {
        BubbleBarAnimationHelper$$ExternalSyntheticLambda0 bubbleBarAnimationHelper$$ExternalSyntheticLambda0;
        BubbleLog.d("BBAnimationHelper.animateSwitch(): from=%s to=%s", bubbleViewProvider.getKey(), bubbleViewProvider2.getKey());
        this.mExpandedBubble = bubbleViewProvider2;
        final BubbleBarExpandedView bubbleBarExpandedView = bubbleViewProvider2.getBubbleBarExpandedView();
        BubbleBarExpandedView bubbleBarExpandedView2 = bubbleViewProvider.getBubbleBarExpandedView();
        if (bubbleBarExpandedView == null || bubbleBarExpandedView2 == null) {
            return;
        }
        int i = 1;
        bubbleBarExpandedView2.setAnimating(true);
        prepareForAnimateIn(bubbleBarExpandedView);
        float translationX = bubbleBarExpandedView.getTranslationX();
        float switchAnimationInitialTx = getSwitchAnimationInitialTx(translationX);
        AnimatorSet animatorSet = new AnimatorSet();
        int i2 = 2;
        animatorSet.playTogether(switchOutAnimator(bubbleBarExpandedView2), switchInAnimator(bubbleBarExpandedView, switchAnimationInitialTx, translationX));
        if (z) {
            BubbleBarAnimationHelper$$ExternalSyntheticLambda3 bubbleBarAnimationHelper$$ExternalSyntheticLambda3 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda3(i);
            bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$0 = this;
            bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$3 = runnable;
            bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$1 = bubbleBarExpandedView;
            bubbleBarAnimationHelper$$ExternalSyntheticLambda3.f$2 = animatorSet;
            VarHandle.storeStoreFence();
            bubbleBarAnimationHelper$$ExternalSyntheticLambda0 = bubbleBarAnimationHelper$$ExternalSyntheticLambda3;
        } else {
            if (runnable != null) {
                animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        bubbleBarExpandedView.getCaptionView().setAlpha(1.0f);
                        bubbleBarExpandedView.getHandleView().setAlpha(1.0f);
                        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3387249031720258726L, 0L, null);
                        }
                        runnable.run();
                    }
                });
            }
            BubbleBarAnimationHelper$$ExternalSyntheticLambda0 bubbleBarAnimationHelper$$ExternalSyntheticLambda02 = new BubbleBarAnimationHelper$$ExternalSyntheticLambda0(i2);
            bubbleBarAnimationHelper$$ExternalSyntheticLambda02.f$0 = this;
            bubbleBarAnimationHelper$$ExternalSyntheticLambda02.f$1 = animatorSet;
            VarHandle.storeStoreFence();
            bubbleBarAnimationHelper$$ExternalSyntheticLambda0 = bubbleBarAnimationHelper$$ExternalSyntheticLambda02;
        }
        animateExpansionWhenTaskViewVisible(bubbleBarExpandedView, bubbleBarAnimationHelper$$ExternalSyntheticLambda0, runnable);
    }

    public void animateToRestPosition() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 4519359526560151794L, 0L, null);
        }
        final BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to animate expanded view to rest position without a bubble");
            return;
        }
        boolean zEquals = this.mExpandedBubble.getKey().equals(BubbleOverflow.KEY);
        Rect rect = new Rect();
        BubblePositioner bubblePositioner = this.mPositioner;
        bubblePositioner.getBubbleBarExpandedViewBounds(bubblePositioner.isBubbleBarOnLeft(), zEquals, rect);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.X, rect.left), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.Y, rect.top), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(expandedView, BubbleBarExpandedView.CORNER_RADIUS, expandedView.getRestingCornerRadius()));
        animatorSet.setDuration(400L).setInterpolator(Interpolators.EMPHASIZED);
        ObjectAnimator duration = ObjectAnimator.ofFloat(expandedView.getHandleView(), (Property<BubbleBarHandleView, Float>) View.ALPHA, 1.0f).setDuration(100L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(animatorSet, duration);
        animatorSet2.addListener(new DragAnimatorListenerAdapter(expandedView) { // from class: com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.9
            @Override // com.android.wm.shell.bubbles.bar.BubbleBarAnimationHelper.DragAnimatorListenerAdapter, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                expandedView.resetPivot();
                expandedView.setDragging(false);
                BubbleBarAnimationHelper.this.updateExpandedView(expandedView);
            }
        });
        lambda$animateSwitch$7(animatorSet2);
    }

    public void animateUnstuckFromDismissView(MagnetizedObject.MagneticTarget magneticTarget) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4090083753650733248L, 0L, null);
        }
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Trying to unsnap the expanded view from dismiss without a bubble");
            return;
        }
        setDragPivot(expandedView);
        float draggedCornerRadius = expandedView.getDraggedCornerRadius() / 0.4f;
        AnimatorSet animatorSet = new AnimatorSet();
        Property property = View.SCALE_X;
        Property property2 = View.SCALE_Y;
        animatorSet.playTogether(ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property, 0.4f), ObjectAnimator.ofFloat(expandedView, (Property<BubbleBarExpandedView, Float>) property2, 0.4f), ObjectAnimator.ofFloat(expandedView, BubbleBarExpandedView.CORNER_RADIUS, draggedCornerRadius), ObjectAnimator.ofFloat(magneticTarget.getTargetView(), (Property<View, Float>) property, 1.0f), ObjectAnimator.ofFloat(magneticTarget.getTargetView(), (Property<View, Float>) property2, 1.0f));
        animatorSet.setDuration(400L).setInterpolator(Interpolators.EMPHASIZED_DECELERATE);
        animatorSet.addListener(new DragAnimatorListenerAdapter(expandedView));
        lambda$animateSwitch$7(animatorSet);
    }

    public void cancelAnimations() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            Animator animator = this.mRunningAnimator;
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2899495935938541382L, 3L, Boolean.valueOf(animator != null && animator.isRunning()));
        }
        PhysicsAnimator.getInstance(this.mExpandedViewContainerMatrix).cancel();
        Animator animator2 = this.mRunningAnimator;
        if (animator2 != null) {
            if (animator2.isRunning()) {
                this.mRunningAnimator.cancel();
            }
            this.mRunningAnimator = null;
        }
        cancelPendingAnimation();
    }

    public WindowAnimationState cancelAnimationsAndReturnState() {
        throw new IllegalStateException("cancelAnimationsAndReturnState() should not be called if guarding flag is disabled");
    }

    public BubbleBarExpandedView getExpandedViewWithPendingAnimation() {
        return this.mExpandedViewWithPendingAnimation;
    }

    public void onImeTopChanged(int i) {
        BubbleBarExpandedView expandedView = getExpandedView();
        if (expandedView == null) {
            Log.w(TAG, "Bubble bar expanded view was null when IME top changed");
        } else {
            expandedView.onImeTopChanged(i);
        }
    }
}
