package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.transition.TransitionAnimationHelper;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.refreshrate.AdfrV32FrameRateUtils;
import com.oplus.transition.FlexibleTransitionUtils;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionUtils;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class DefaultSurfaceAnimator implements Runnable {
    private static final ThreadLocal<DefaultSurfaceAnimator> sSurfaceAnimator = ThreadLocal.withInitial(new DefaultSurfaceAnimator$$ExternalSyntheticLambda2());
    private final Choreographer mChoreographer = Choreographer.getInstance();
    private long mLastAppliedVsyncId;
    private int mNumRunningAnimations;
    private boolean mScheduled;
    private SurfaceControl.Transaction mTransaction;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class AnimationAdapter implements ValueAnimator.AnimatorUpdateListener {

        @Nullable
        Animation mAnimation;

        @Nullable
        AnimationVelocityCalculator mAnimationVelocityCalculator;

        @Nullable
        Bundle mExtraBundle;

        @NonNull
        final SurfaceControl mLeash;
        private DefaultSurfaceAnimator mSurfaceAnimator;

        @NonNull
        SurfaceControl.Transaction mTransaction;
        private TransactionPool mTransactionPool;

        @NonNull
        final Transformation mTransformation = new Transformation();
        boolean mCallbackAnimUpdate = false;

        public AnimationAdapter(@NonNull SurfaceControl surfaceControl) {
            Objects.requireNonNull(surfaceControl, "leash is null in AnimationAdapter constructor");
            this.mLeash = surfaceControl;
        }

        public abstract void applyTransformation(@NonNull ValueAnimator valueAnimator, long j);

        public void enableCallbackAnimUpdate() {
            this.mCallbackAnimUpdate = true;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            applyTransformation(valueAnimator, valueAnimator.getAnimatedFraction() >= 1.0f ? valueAnimator.getDuration() : Math.min(valueAnimator.getDuration(), valueAnimator.getCurrentPlayTime()));
            this.mSurfaceAnimator.schedule();
            if (!this.mCallbackAnimUpdate || this.mSurfaceAnimator == null) {
                return;
            }
            TransitionJankTracker.getInstance().handleDoFrame(this.mSurfaceAnimator.mChoreographer.getFrameIntervalNanos());
        }

        public void setAnimation(@Nullable Animation animation) {
            this.mAnimation = animation;
        }

        public void setAnimationVelocityCalculator(@Nullable AnimationVelocityCalculator animationVelocityCalculator) {
            this.mAnimationVelocityCalculator = animationVelocityCalculator;
        }

        public void setExtraBundle(@Nullable Bundle bundle) {
            this.mExtraBundle = bundle;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class DefaultAnimationAdapter extends AnimationAdapter {

        @NonNull
        final Animation mAnim;

        @Nullable
        private final Rect mAnimClipRect;

        @Nullable
        final Rect mClipRect;
        final float mCornerRadius;
        final float[] mMatrix;

        @Nullable
        final Point mPosition;

        @Nullable
        final TransitionAnimationHelper.RoundedContentPerDisplay mRoundedContentBounds;
        final int mWindowBottom;

        public DefaultAnimationAdapter(@NonNull Animation animation, @NonNull SurfaceControl surfaceControl, @Nullable Point point, @Nullable Rect rect, float f, TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay) {
            super(surfaceControl);
            this.mMatrix = new float[9];
            this.mAnim = animation;
            if (point == null || (point.x == 0 && point.y == 0)) {
                point = null;
            }
            this.mPosition = point;
            Rect rect2 = (rect == null || rect.isEmpty()) ? null : rect;
            this.mClipRect = rect2;
            this.mAnimClipRect = rect2 != null ? new Rect() : null;
            this.mCornerRadius = f;
            this.mWindowBottom = rect != null ? rect.bottom : 0;
            this.mRoundedContentBounds = roundedContentPerDisplay;
        }

        @Override // com.android.wm.shell.transition.DefaultSurfaceAnimator.AnimationAdapter
        public void applyTransformation(@NonNull ValueAnimator valueAnimator, long j) {
            boolean z;
            Transformation transformation = this.mTransformation;
            SurfaceControl.Transaction transaction = this.mTransaction;
            SurfaceControl surfaceControl = this.mLeash;
            transformation.clear();
            this.mAnim.getTransformation(j, transformation);
            if (this.mPosition != null) {
                Matrix matrix = transformation.getMatrix();
                Point point = this.mPosition;
                matrix.postTranslate(point.x, point.y);
            }
            float flexibleScale = FlexibleTransitionUtils.getFlexibleScale(this.mExtraBundle);
            if (flexibleScale > 0.0f) {
                transformation.getMatrix().preScale(flexibleScale, flexibleScale, 0.0f, 0.0f);
            }
            if (!AdaptiveSmoothShellAnimManager.getInstance().getIgnoreUpdateToAnimator(valueAnimator)) {
                transaction.setMatrix(surfaceControl, transformation.getMatrix(), this.mMatrix);
                transaction.setAlpha(surfaceControl, transformation.getAlpha());
            }
            if (!AdaptiveSmoothShellAnimManager.getInstance().getSpringSlideAnimationController().shouldUseSpringSlideAnim(this.mExtraBundle)) {
                AdaptiveSmoothShellAnimManager.getInstance().applyDefaultContinueTransformation(transaction, surfaceControl, valueAnimator, this.mAnim, this.mExtraBundle);
            }
            if (this.mClipRect != null) {
                if (this.mRoundedContentBounds != null && !FlexibleTransitionUtils.isActivityInSubscenario(this.mExtraBundle) && FlexibleTransitionUtils.getFlexibleScenario(this.mExtraBundle) != 3 && !FlexibleTransitionUtils.isFlexibleActivityTransition(this.mExtraBundle) && !FlexibleTransitionUtils.isPsEmbeddedActivityTransition(this.mExtraBundle)) {
                    this.mClipRect.bottom = Math.min(this.mRoundedContentBounds.mBounds.bottom, this.mWindowBottom);
                }
                this.mAnimClipRect.set(this.mClipRect);
                boolean z2 = true;
                if (transformation.hasClipRect()) {
                    this.mAnimClipRect.intersectUnchecked(transformation.getClipRect());
                    z = true;
                } else {
                    z = false;
                }
                Insets insets = transformation.getInsets();
                Insets insets2 = Insets.NONE;
                Insets insetsMin = Insets.min(insets, insets2);
                if (!insetsMin.equals(insets2)) {
                    this.mAnimClipRect.inset(insetsMin);
                    z = true;
                }
                if (this.mCornerRadius <= 0.0f || !this.mAnim.hasRoundedCorners()) {
                    z2 = z;
                } else {
                    OplusTransitionReflectionHelper.setCornerRadiusExt(transaction, surfaceControl, this.mCornerRadius, 2.5f, 1);
                }
                if (z2) {
                    transaction.setWindowCrop(surfaceControl, this.mAnimClipRect);
                }
            }
            AdfrV32FrameRateUtils.animationVelocityCalculatorIfNeed(this.mExtraBundle, transformation, this.mAnimationVelocityCalculator);
        }
    }

    /* renamed from: $r8$lambda$8dwQuYi-rezaRGoKj82i43j2GwU, reason: not valid java name */
    public static /* synthetic */ DefaultSurfaceAnimator m8561$r8$lambda$8dwQuYirezaRGoKj82i43j2GwU() {
        return new DefaultSurfaceAnimator();
    }

    private DefaultSurfaceAnimator() {
    }

    public static ValueAnimator buildSurfaceAnimation(@NonNull Animation animation, Runnable runnable, @NonNull TransactionPool transactionPool, ShellExecutor shellExecutor, @NonNull AnimationAdapter animationAdapter, Bundle bundle) {
        if (ShellContinuousTransitionUtils.LOG_DEBUG) {
            TransitionLog.debug("buildSurfaceAnimation,caller: " + Debug.getCallers(5));
        }
        if (bundle != null) {
            animationAdapter.setExtraBundle(bundle);
            animationAdapter.setAnimation(animation);
        }
        animationAdapter.mTransactionPool = transactionPool;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.overrideDurationScale(1.0f);
        valueAnimatorOfFloat.setDuration(animation.computeDurationHint());
        DefaultSurfaceAnimator$$ExternalSyntheticLambda1 defaultSurfaceAnimator$$ExternalSyntheticLambda1 = new DefaultSurfaceAnimator$$ExternalSyntheticLambda1();
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$0 = animationAdapter;
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$1 = shellExecutor;
        defaultSurfaceAnimator$$ExternalSyntheticLambda1.f$2 = runnable;
        VarHandle.storeStoreFence();
        setupValueAnimator(valueAnimatorOfFloat, animationAdapter, defaultSurfaceAnimator$$ExternalSyntheticLambda1);
        return valueAnimatorOfFloat;
    }

    public static WindowAnimation buildWindowAnimation(@NonNull Animation animation, @NonNull TransitionInfo.Change change, @NonNull AnimationAdapter animationAdapter, Consumer<WindowAnimation> consumer, @NonNull TransactionPool transactionPool, ShellExecutor shellExecutor, float f, Bundle bundle) {
        ValueAnimator valueAnimatorBuildSurfaceAnimation = buildSurfaceAnimation(animation, null, transactionPool, null, animationAdapter, bundle);
        WindowAnimation windowAnimation = new WindowAnimation(change, f, animation, valueAnimatorBuildSurfaceAnimation);
        if (consumer != null && shellExecutor != null) {
            windowAnimation.addFinishCallback(consumer, shellExecutor);
        }
        if (!AdaptiveSmoothShellAnimManager.getInstance().getSpringSlideAnimationController().shouldUseSpringSlideAnim(animationAdapter.mExtraBundle) || consumer == null) {
            AdaptiveSmoothShellAnimManager.getInstance().saveAnimationToAnimator(valueAnimatorBuildSurfaceAnimation, animation);
            if (bundle != null && bundle.getBoolean("alpha-animation-for-background", false)) {
                AdaptiveSmoothShellAnimManager.getInstance().saveModeToAnimator(valueAnimatorBuildSurfaceAnimation, 1000);
            }
            return windowAnimation;
        }
        DefaultSurfaceAnimator$$ExternalSyntheticLambda0 defaultSurfaceAnimator$$ExternalSyntheticLambda0 = new DefaultSurfaceAnimator$$ExternalSyntheticLambda0();
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$0 = consumer;
        defaultSurfaceAnimator$$ExternalSyntheticLambda0.f$1 = windowAnimation;
        VarHandle.storeStoreFence();
        AdaptiveSmoothShellAnimManager.getInstance().getSpringSlideAnimationController().buildSpringSlideAnim(valueAnimatorBuildSurfaceAnimation, defaultSurfaceAnimator$$ExternalSyntheticLambda0, animationAdapter.mExtraBundle);
        return windowAnimation;
    }

    public static ValueAnimator createAnimator(@NonNull Animation animation, @NonNull SurfaceControl surfaceControl, @NonNull TransactionPool transactionPool, @Nullable Point point, float f, @Nullable Rect rect, Bundle bundle) {
        return buildSurfaceAnimation(animation, null, transactionPool, null, new DefaultAnimationAdapter(animation, surfaceControl, point, rect, f, null), bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$buildSurfaceAnimation$1(AnimationAdapter animationAdapter, ShellExecutor shellExecutor, Runnable runnable, ValueAnimator valueAnimator) {
        onAnimationEnd(animationAdapter);
        if (shellExecutor == null || runnable == null) {
            return;
        }
        shellExecutor.execute(runnable);
    }

    private static void onAnimationEnd(@NonNull AnimationAdapter animationAdapter) {
        DefaultSurfaceAnimator defaultSurfaceAnimator = animationAdapter.mSurfaceAnimator;
        int i = defaultSurfaceAnimator.mNumRunningAnimations - 1;
        defaultSurfaceAnimator.mNumRunningAnimations = i;
        if (!defaultSurfaceAnimator.mScheduled && i <= 0) {
            TransitionLog.debug("release transaction = " + defaultSurfaceAnimator.mTransaction);
            animationAdapter.mTransactionPool.release(defaultSurfaceAnimator.mTransaction);
            defaultSurfaceAnimator.mTransaction = null;
            return;
        }
        if (defaultSurfaceAnimator.mLastAppliedVsyncId == defaultSurfaceAnimator.mChoreographer.getVsyncId()) {
            defaultSurfaceAnimator.mTransaction.apply();
            return;
        }
        if (defaultSurfaceAnimator.mScheduled) {
            defaultSurfaceAnimator.mTransaction.apply();
            if (defaultSurfaceAnimator.mNumRunningAnimations == 0) {
                defaultSurfaceAnimator.mScheduled = false;
                defaultSurfaceAnimator.mChoreographer.removeCallbacks(3, defaultSurfaceAnimator, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onAnimationStart(@NonNull AnimationAdapter animationAdapter) {
        DefaultSurfaceAnimator defaultSurfaceAnimator = sSurfaceAnimator.get();
        animationAdapter.mSurfaceAnimator = defaultSurfaceAnimator;
        SurfaceControl.Transaction transaction = defaultSurfaceAnimator.mTransaction;
        if (transaction != null) {
            animationAdapter.mTransaction = transaction;
        } else {
            SurfaceControl.Transaction transactionAcquire = animationAdapter.mTransactionPool.acquire();
            defaultSurfaceAnimator.mTransaction = transactionAcquire;
            animationAdapter.mTransaction = transactionAcquire;
        }
        defaultSurfaceAnimator.mNumRunningAnimations++;
    }

    public static ValueAnimator setupValueAnimator(final ValueAnimator valueAnimator, final ValueAnimator.AnimatorUpdateListener animatorUpdateListener, final Consumer<ValueAnimator> consumer) {
        valueAnimator.addUpdateListener(animatorUpdateListener);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.transition.DefaultSurfaceAnimator.1
            private boolean mFinished;

            private void onFinish() {
                if (this.mFinished) {
                    return;
                }
                this.mFinished = true;
                if (valueAnimator.getAnimatedFraction() < 1.0f) {
                    valueAnimator.setCurrentFraction(1.0f);
                }
                try {
                    ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                    if (animatorUpdateListener2 instanceof AnimationAdapter) {
                        AnimationAdapter animationAdapter = (AnimationAdapter) animatorUpdateListener2;
                        AdfrV32FrameRateUtils.setFrameRateEnd(animationAdapter.mLeash, animationAdapter.mAnimationVelocityCalculator, animationAdapter.mExtraBundle);
                    }
                } catch (Exception e) {
                    TransitionLog.e(e, "applyTransformation error");
                }
                consumer.accept(valueAnimator);
                valueAnimator.removeUpdateListener(animatorUpdateListener);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                onFinish();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                onFinish();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                try {
                    if (!this.mFinished) {
                        ValueAnimator.AnimatorUpdateListener animatorUpdateListener2 = animatorUpdateListener;
                        if (animatorUpdateListener2 instanceof AnimationAdapter) {
                            AnimationAdapter animationAdapter = (AnimationAdapter) animatorUpdateListener2;
                            AdfrV32FrameRateUtils.setRateLowPrecisionIfNeed(animationAdapter.mLeash, animationAdapter.mExtraBundle);
                        }
                    }
                } catch (Exception e) {
                    TransitionLog.e(e, "applyTransformation error");
                }
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener3 = animatorUpdateListener;
                if (animatorUpdateListener3 instanceof AnimationAdapter) {
                    DefaultSurfaceAnimator.onAnimationStart((AnimationAdapter) animatorUpdateListener3);
                    AnimationAdapter animationAdapter2 = (AnimationAdapter) animatorUpdateListener;
                    TransitionLog.debug("setupValueAnimator, onAnimationStart transaction = " + animationAdapter2.mTransaction);
                    Bundle bundle = animationAdapter2.mExtraBundle;
                    if (bundle != null) {
                        animationAdapter2.setAnimationVelocityCalculator(AdfrV32FrameRateUtils.getAnimationVelocityCalculator(animationAdapter2.mAnimation, animationAdapter2.mLeash, animationAdapter2.mTransaction, bundle));
                    }
                }
            }
        });
        return valueAnimator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.mScheduled = false;
        long vsyncId = this.mChoreographer.getVsyncId();
        this.mLastAppliedVsyncId = vsyncId;
        this.mTransaction.setFrameTimelineVsync(vsyncId);
        this.mTransaction.apply();
    }

    public void schedule() {
        if (this.mScheduled) {
            return;
        }
        this.mChoreographer.postCallback(3, this, null);
        this.mScheduled = true;
    }

    public static ValueAnimator createAnimator(@NonNull Animation animation, @NonNull SurfaceControl surfaceControl, @NonNull TransactionPool transactionPool, @Nullable Point point, float f, @Nullable Rect rect) {
        return buildSurfaceAnimation(animation, null, transactionPool, null, new DefaultAnimationAdapter(animation, surfaceControl, point, rect, f, null));
    }

    public static ValueAnimator buildSurfaceAnimation(@NonNull Animation animation, Runnable runnable, @NonNull TransactionPool transactionPool, ShellExecutor shellExecutor, @NonNull AnimationAdapter animationAdapter) {
        return buildSurfaceAnimation(animation, runnable, transactionPool, shellExecutor, animationAdapter, null);
    }

    public static WindowAnimation buildWindowAnimation(@NonNull Animation animation, @NonNull TransitionInfo.Change change, @NonNull SurfaceControl surfaceControl, Consumer<WindowAnimation> consumer, @NonNull TransactionPool transactionPool, ShellExecutor shellExecutor, @Nullable Point point, float f, @Nullable Rect rect, @Nullable TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay) {
        return buildWindowAnimation(animation, change, surfaceControl, consumer, transactionPool, shellExecutor, point, f, rect, roundedContentPerDisplay, null);
    }

    public static WindowAnimation buildWindowAnimation(@NonNull Animation animation, @NonNull TransitionInfo.Change change, @NonNull SurfaceControl surfaceControl, Consumer<WindowAnimation> consumer, @NonNull TransactionPool transactionPool, ShellExecutor shellExecutor, @Nullable Point point, float f, @Nullable Rect rect, @Nullable TransitionAnimationHelper.RoundedContentPerDisplay roundedContentPerDisplay, Bundle bundle) {
        DefaultAnimationAdapter defaultAnimationAdapter = new DefaultAnimationAdapter(animation, surfaceControl, point, rect, f, roundedContentPerDisplay);
        if (bundle != null && bundle.getBoolean(TransitionJankTracker.TASK_OPERATION_ANIMATION_DESC)) {
            defaultAnimationAdapter.enableCallbackAnimUpdate();
        }
        return buildWindowAnimation(animation, change, defaultAnimationAdapter, consumer, transactionPool, shellExecutor, f, bundle);
    }
}
