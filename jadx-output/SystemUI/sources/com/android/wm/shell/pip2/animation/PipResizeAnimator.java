package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.shared.animation.Interpolators;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipResizeAnimator extends PipAnimator {
    private static final String TAG = "PipResizeAnimator";
    private final Rect mAnimatedRect;
    private final Animator.AnimatorListener mAnimatorListener;
    private final ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;
    private final Rect mBaseBounds;
    private final Context mContext;
    private final float mDelta;
    private final Rect mEndBounds;
    private SurfaceControl.Transaction mFinishTx;
    private final SurfaceControl mLeash;
    private RectEvaluator mRectEvaluator;
    private final Rect mStartBounds;
    private SurfaceControl.Transaction mStartTx;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    private SyncMenuListener mSyncMenuListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SyncMenuListener {
        void onSync(SurfaceControl.Transaction transaction, Rect rect);
    }

    public PipResizeAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f) {
        Rect rect4 = new Rect();
        this.mBaseBounds = rect4;
        Rect rect5 = new Rect();
        this.mStartBounds = rect5;
        Rect rect6 = new Rect();
        this.mEndBounds = rect6;
        Rect rect7 = new Rect();
        this.mAnimatedRect = rect7;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipResizeAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PipResizeAnimator.this.mFinishTx != null) {
                    PipResizeAnimator.setBoundsAndRotation(PipResizeAnimator.this.mFinishTx, PipResizeAnimator.this.mLeash, PipResizeAnimator.this.mBaseBounds, PipResizeAnimator.this.mEndBounds, 0.0f, PipResizeAnimator.this.mSurfaceTransactionHelper);
                }
                Runnable runnable = PipResizeAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
                FlexibleUtils.setFrameRateIfNeed(PipResizeAnimator.this.mLeash, false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Runnable runnable = PipResizeAnimator.this.mAnimationStartCallback;
                if (runnable != null) {
                    runnable.run();
                }
                if (PipResizeAnimator.this.mStartTx != null) {
                    PipResizeAnimator.setBoundsAndRotation(PipResizeAnimator.this.mStartTx, PipResizeAnimator.this.mLeash, PipResizeAnimator.this.mBaseBounds, PipResizeAnimator.this.mStartBounds, PipResizeAnimator.this.mDelta, PipResizeAnimator.this.mSurfaceTransactionHelper);
                    PipResizeAnimator.this.mStartTx.apply();
                }
                FlexibleUtils.setFrameRateIfNeed(PipResizeAnimator.this.mLeash, true);
            }
        };
        this.mAnimatorListener = animatorListenerAdapter;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pip2.animation.PipResizeAnimator.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SurfaceControl.Transaction transaction3 = PipResizeAnimator.this.mSurfaceControlTransactionFactory.getTransaction();
                PipResizeAnimator.setBoundsAndRotation(transaction3, PipResizeAnimator.this.mLeash, PipResizeAnimator.this.mBaseBounds, PipResizeAnimator.this.mAnimatedRect, PipResizeAnimator.this.mDelta * (1.0f - PipResizeAnimator.this.getAnimatedFraction()), PipResizeAnimator.this.mSurfaceTransactionHelper);
                if (PipResizeAnimator.this.mSyncMenuListener != null) {
                    PipResizeAnimator.this.mSyncMenuListener.onSync(transaction3, PipResizeAnimator.this.mAnimatedRect);
                }
                transaction3.apply();
            }
        };
        this.mAnimatorUpdateListener = animatorUpdateListener;
        this.mContext = context;
        this.mLeash = surfaceControl;
        this.mStartTx = transaction;
        this.mFinishTx = transaction2;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        rect4.set(rect);
        rect5.set(rect2);
        rect7.set(rect2);
        rect6.set(rect3);
        this.mDelta = f;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mRectEvaluator = new RectEvaluator(rect7);
        setObjectValues(rect2, rect3);
        setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        addListener(animatorListenerAdapter);
        addUpdateListener(animatorUpdateListener);
        setEvaluator(this.mRectEvaluator);
        setDuration(i);
        LogUtil.logWithCaller(TAG, "create PipResizeAnimator startBounds=" + rect2 + " endBounds=" + rect3 + " mDelta=" + f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setBoundsAndRotation(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, Rect rect2, float f, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        Matrix matrix = new Matrix();
        float fWidth = rect2.width() / rect.width();
        matrix.setScale(fWidth, rect2.height() / rect.height());
        matrix.postTranslate(rect2.left, rect2.top);
        matrix.postRotate(f, rect2.centerX(), rect2.centerY());
        transaction.setMatrix(surfaceControl, matrix, new float[9]);
        pipSurfaceTransactionHelper.setSmoothCornerRadius(transaction, surfaceControl, pipSurfaceTransactionHelper.getCornerRadius() / fWidth);
        pipSurfaceTransactionHelper.shadow(transaction, surfaceControl, true);
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void setSyncMenuListener(SyncMenuListener syncMenuListener) {
        this.mSyncMenuListener = syncMenuListener;
    }
}
