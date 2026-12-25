package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.SurfaceControl;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.R;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipAlphaAnimator extends PipAnimator {
    public static final int FADE_IN = 0;
    public static final int FADE_OUT = 1;
    private static final String TAG = "PipAlphaAnimator";
    private final Animator.AnimatorListener mAnimatorListener;
    private final ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;
    private final int mDirection;
    private final SurfaceControl.Transaction mFinishTransaction;
    private final SurfaceControl mLeash;
    private final SurfaceControl.Transaction mStartTransaction;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Fade {
    }

    public PipAlphaAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipAlphaAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PipAlphaAnimator.this.mFinishTransaction != null) {
                    PipAlphaAnimator pipAlphaAnimator = PipAlphaAnimator.this;
                    pipAlphaAnimator.onAlphaAnimationUpdate(pipAlphaAnimator.getEndAlphaValue(), PipAlphaAnimator.this.mFinishTransaction);
                    PipAlphaAnimator.this.mFinishTransaction.apply();
                }
                Runnable runnable = PipAlphaAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
                FlexibleUtils.setFrameRateIfNeed(PipAlphaAnimator.this.mLeash, false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Runnable runnable = PipAlphaAnimator.this.mAnimationStartCallback;
                if (runnable != null) {
                    runnable.run();
                }
                if (PipAlphaAnimator.this.mStartTransaction != null) {
                    PipAlphaAnimator pipAlphaAnimator = PipAlphaAnimator.this;
                    pipAlphaAnimator.onAlphaAnimationUpdate(pipAlphaAnimator.getStartAlphaValue(), PipAlphaAnimator.this.mStartTransaction);
                    PipAlphaAnimator.this.mStartTransaction.apply();
                }
                FlexibleUtils.setFrameRateIfNeed(PipAlphaAnimator.this.mLeash, true);
            }
        };
        this.mAnimatorListener = animatorListenerAdapter;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pip2.animation.PipAlphaAnimator.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PipAlphaAnimator.this.onAlphaAnimationUpdate(((Float) valueAnimator.getAnimatedValue()).floatValue(), PipAlphaAnimator.this.mSurfaceControlTransactionFactory.getTransaction());
            }
        };
        this.mAnimatorUpdateListener = animatorUpdateListener;
        this.mLeash = surfaceControl;
        this.mStartTransaction = transaction;
        this.mFinishTransaction = transaction2;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mDirection = i;
        setFloatValues(getStartAlphaValue(), getEndAlphaValue());
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        addListener(animatorListenerAdapter);
        addUpdateListener(animatorUpdateListener);
        LogUtil.logWithCaller(TAG, "create PipAlphaAnimator mDirection=" + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getEndAlphaValue() {
        return this.mDirection == 0 ? 1.0f : 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getStartAlphaValue() {
        return this.mDirection == 0 ? 0.0f : 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAlphaAnimationUpdate(float f, SurfaceControl.Transaction transaction) {
        transaction.setAlpha(this.mLeash, f);
        this.mSurfaceTransactionHelper.round(transaction, this.mLeash, true);
        this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, this.mDirection == 0);
        transaction.apply();
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }
}
