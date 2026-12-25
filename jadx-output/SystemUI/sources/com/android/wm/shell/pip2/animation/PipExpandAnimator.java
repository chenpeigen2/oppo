package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.TransitionAnimationUtil;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipExpandAnimator extends PipAnimator {
    private static final String TAG = "PipExpandAnimator";
    private final Rect mAnimatedRect;
    private final Animator.AnimatorListener mAnimatorListener;
    private final ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;
    private final Rect mBaseBounds;
    private final Rect mEndBounds;
    private final SurfaceControl.Transaction mFinishTransaction;
    private float mFlexibleTaskScale;
    private final RectEvaluator mInsetEvaluator;
    private final Boolean mIsPipInDesktopMode;
    private final SurfaceControl mLeash;
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final RectEvaluator mRectEvaluator;
    private final int mRotation;
    private final Rect mSourceRectHint;
    private final Rect mSourceRectHintInsets;
    private final Rect mStartBounds;
    private final SurfaceControl.Transaction mStartTransaction;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private final Rect mZeroInsets;

    public PipExpandAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, Rect rect4, int i, boolean z) {
        Rect rect5 = new Rect();
        this.mBaseBounds = rect5;
        Rect rect6 = new Rect();
        this.mStartBounds = rect6;
        Rect rect7 = new Rect();
        this.mEndBounds = rect7;
        Rect rect8 = new Rect();
        this.mSourceRectHint = rect8;
        Rect rect9 = new Rect();
        this.mSourceRectHintInsets = rect9;
        this.mZeroInsets = new Rect(0, 0, 0, 0);
        Rect rect10 = new Rect();
        this.mAnimatedRect = rect10;
        this.mFlexibleTaskScale = 1.0f;
        Animator.AnimatorListener animatorListener = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipExpandAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PipExpandAnimator.this.mFinishTransaction != null) {
                    PipExpandAnimator pipExpandAnimator = PipExpandAnimator.this;
                    pipExpandAnimator.onExpandAnimationUpdate(pipExpandAnimator.mFinishTransaction, 1.0f);
                    if (!PipExpandAnimator.this.mIsPipInDesktopMode.booleanValue()) {
                        PipExpandAnimator.this.mPipSurfaceTransactionHelper.round(PipExpandAnimator.this.mFinishTransaction, PipExpandAnimator.this.mLeash, false);
                    }
                    if (TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isFlipDevice() && PipExpandAnimator.isTaskNamedLeash(PipExpandAnimator.this.mLeash)) {
                        LogUtil.debugD(PipExpandAnimator.TAG, "Pip expand animation end, reset task crop and matrix for folded devices!");
                        PipExpandAnimator.this.mFinishTransaction.setCrop(PipExpandAnimator.this.mLeash, null).setMatrix(PipExpandAnimator.this.mLeash, 1.0f, 0.0f, 0.0f, 1.0f).setPosition(PipExpandAnimator.this.mLeash, 0.0f, 0.0f).setWindowCrop(PipExpandAnimator.this.mLeash, -1, -1);
                    }
                }
                Runnable runnable = PipExpandAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
                FlexibleUtils.setFrameRateIfNeed(PipExpandAnimator.this.mLeash, false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Runnable runnable = PipExpandAnimator.this.mAnimationStartCallback;
                if (runnable != null) {
                    runnable.run();
                }
                if (PipExpandAnimator.this.mStartTransaction != null) {
                    PipExpandAnimator pipExpandAnimator = PipExpandAnimator.this;
                    pipExpandAnimator.onExpandAnimationUpdate(pipExpandAnimator.mStartTransaction, 0.0f);
                    PipExpandAnimator.this.mStartTransaction.apply();
                }
                FlexibleUtils.setFrameRateIfNeed(PipExpandAnimator.this.mLeash, true);
            }
        };
        this.mAnimatorListener = animatorListener;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pip2.animation.PipExpandAnimator.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SurfaceControl.Transaction transaction3 = PipExpandAnimator.this.mSurfaceControlTransactionFactory.getTransaction();
                PipExpandAnimator.this.onExpandAnimationUpdate(transaction3, PipExpandAnimator.this.getAnimatedFraction());
                transaction3.apply();
            }
        };
        this.mAnimatorUpdateListener = animatorUpdateListener;
        this.mLeash = surfaceControl;
        this.mStartTransaction = transaction;
        this.mFinishTransaction = transaction2;
        rect5.set(rect);
        rect6.set(rect2);
        rect10.set(rect2);
        rect7.set(rect3);
        RectEvaluator rectEvaluator = new RectEvaluator(rect10);
        this.mRectEvaluator = rectEvaluator;
        this.mInsetEvaluator = new RectEvaluator(new Rect());
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mRotation = i;
        this.mIsPipInDesktopMode = Boolean.valueOf(z);
        if (rect4 == null || rect4.isEmpty()) {
            rect8.set(PipUtils.getPseudoSourceRectHint(rect5, rect6.width() / rect6.height()));
            rect8.offsetTo(rect5.left, rect5.top);
        } else {
            rect8.set(rect4);
        }
        rect9.set(rect8.left - rect5.left, rect8.top - rect5.top, rect5.right - rect8.right, rect5.bottom - rect8.bottom);
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        setObjectValues(rect2, rect3);
        setEvaluator(rectEvaluator);
        setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        addListener(animatorListener);
        addUpdateListener(animatorUpdateListener);
        LogUtil.logWithCaller(TAG, "create PipExpandAnimator startBounds=" + rect2 + " endBounds=" + rect3 + " mRotation=" + i);
    }

    private Rect getInsets(float f) {
        return this.mInsetEvaluator.evaluate(f, this.mSourceRectHintInsets, this.mZeroInsets);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTaskNamedLeash(SurfaceControl surfaceControl) {
        return surfaceControl != null && surfaceControl.isValid() && surfaceControl.toString().matches(".*name=Task=\\d+.*");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onExpandAnimationUpdate(SurfaceControl.Transaction transaction, float f) {
        SurfaceControl.Transaction transaction2;
        Rect insets = getInsets(f);
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(this.mFlexibleTaskScale, 1.0f, f, 1.0f);
        int i = this.mRotation;
        if (i == 0) {
            transaction2 = transaction;
            this.mPipSurfaceTransactionHelper.scaleAndCrop(transaction2, this.mLeash, this.mSourceRectHint, this.mBaseBounds, this.mAnimatedRect, insets, false, f, fM);
        } else {
            transaction2 = transaction;
            Rect rect = this.mStartBounds;
            Rect rect2 = this.mEndBounds;
            int i2 = rect2.left;
            float f2 = ((i2 - r3) * f) + rect.left;
            int i3 = rect2.top;
            this.mPipSurfaceTransactionHelper.rotateAndScaleWithCrop(transaction2, this.mLeash, this.mBaseBounds, this.mAnimatedRect, insets, (i == 1 ? 90.0f : -90.0f) * f, f2, ((i3 - r14) * f) + rect.top, true, i == 1);
        }
        this.mPipSurfaceTransactionHelper.round(transaction2, this.mLeash, true).shadow(transaction2, this.mLeash, false);
    }

    public void setFlexibleTaskScale(float f) {
        this.mFlexibleTaskScale = f;
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
