package com.android.wm.shell.pip2.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipAppIconOverlay;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.pip.PipContentOverlay;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipEnterAnimator extends PipAnimator {
    private static final String TAG = "PipEnterAnimator";
    private final Rect mAnimatedRect;
    private final Animator.AnimatorListener mAnimatorListener;
    private final ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener;
    private PipContentOverlay mContentOverlay;
    private final Rect mEndBounds;
    private final SurfaceControl.Transaction mFinishTransaction;
    private PipAppIconOverlay.FlexibleIconOverlay mFlexibleOverlay;
    private final Rect mInitCrop;
    private final PointF mInitPos;
    private final PointF mInitScale;
    private final SurfaceControl mLeash;
    final float[] mMatrixTmp;
    private PipAppIconOverlaySupplier mPipAppIconOverlaySupplier;
    private final RectEvaluator mRectEvaluator;
    private final int mRotation;
    private final SurfaceControl.Transaction mStartTransaction;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;
    Matrix mTransformTensor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    interface PipAppIconOverlaySupplier {
        PipAppIconOverlay get(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i);
    }

    public PipEnterAnimator(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, int i) {
        Rect rect2 = new Rect();
        this.mAnimatedRect = rect2;
        Rect rect3 = new Rect();
        this.mEndBounds = rect3;
        this.mTransformTensor = new Matrix();
        this.mMatrixTmp = new float[9];
        this.mInitScale = new PointF();
        this.mInitPos = new PointF();
        this.mInitCrop = new Rect();
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.android.wm.shell.pip2.animation.PipEnterAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (PipEnterAnimator.this.mFinishTransaction != null) {
                    PipEnterAnimator pipEnterAnimator = PipEnterAnimator.this;
                    pipEnterAnimator.onEnterAnimationUpdate(1.0f, pipEnterAnimator.mFinishTransaction);
                    if (PipEnterAnimator.this.mFlexibleOverlay != null) {
                        PipEnterAnimator.this.mFlexibleOverlay.detach(PipEnterAnimator.this.mFinishTransaction);
                    }
                }
                Runnable runnable = PipEnterAnimator.this.mAnimationEndCallback;
                if (runnable != null) {
                    runnable.run();
                }
                FlexibleUtils.setFrameRateIfNeed(PipEnterAnimator.this.mLeash, false);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                Runnable runnable = PipEnterAnimator.this.mAnimationStartCallback;
                if (runnable != null) {
                    runnable.run();
                }
                if (PipEnterAnimator.this.mStartTransaction != null) {
                    PipEnterAnimator pipEnterAnimator = PipEnterAnimator.this;
                    pipEnterAnimator.onEnterAnimationUpdate(0.0f, pipEnterAnimator.mStartTransaction);
                    PipEnterAnimator.this.mStartTransaction.apply();
                }
                FlexibleUtils.setFrameRateIfNeed(PipEnterAnimator.this.mLeash, true);
            }
        };
        this.mAnimatorListener = animatorListenerAdapter;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.pip2.animation.PipEnterAnimator.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SurfaceControl.Transaction transaction3 = PipEnterAnimator.this.mSurfaceControlTransactionFactory.getTransaction();
                PipEnterAnimator.this.onEnterAnimationUpdate(PipEnterAnimator.this.getAnimatedFraction(), transaction3);
                transaction3.apply();
            }
        };
        this.mAnimatorUpdateListener = animatorUpdateListener;
        this.mLeash = surfaceControl;
        this.mStartTransaction = transaction;
        this.mFinishTransaction = transaction2;
        this.mRectEvaluator = new RectEvaluator(rect2);
        rect3.set(rect);
        this.mRotation = i;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        PipEnterAnimator$$ExternalSyntheticLambda0 pipEnterAnimator$$ExternalSyntheticLambda0 = new PipEnterAnimator$$ExternalSyntheticLambda0();
        pipEnterAnimator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPipAppIconOverlaySupplier = pipEnterAnimator$$ExternalSyntheticLambda0;
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        setDuration(context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration));
        setFloatValues(0.0f, 1.0f);
        setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        addListener(animatorListenerAdapter);
        addUpdateListener(animatorUpdateListener);
        LogUtil.logWithCaller(TAG, "create PipEnterAnimator mEndBounds=" + rect3 + " mRotation=" + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PipAppIconOverlay getAppIconOverlay(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i) {
        if (activityInfo != null) {
            return new PipAppIconOverlay(context, rect, rect2, new IconProvider(context).getIcon(activityInfo), i);
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            return null;
        }
        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5753336232429472624L, 0L, String.valueOf(TAG));
        return null;
    }

    private void onEnterAnimationUpdate(PointF pointF, PointF pointF2, Rect rect, float f, SurfaceControl.Transaction transaction) {
        float f2 = 1.0f - f;
        float f3 = ((pointF.x - 1.0f) * f2) + 1.0f;
        float fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(pointF.y, 1.0f, f2, 1.0f);
        float f4 = pointF2.x;
        Rect rect2 = this.mEndBounds;
        float fM2 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.left, f4, f, f4);
        float f5 = pointF2.y;
        float fM3 = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(rect2.top, f5, f, f5);
        int i = this.mRotation;
        if (i == 3) {
            i = -1;
        }
        Rect rect3 = new Rect(this.mEndBounds);
        rect3.offsetTo(0, 0);
        this.mRectEvaluator.evaluate(f, rect, rect3);
        transaction.setCrop(this.mLeash, this.mAnimatedRect);
        this.mTransformTensor.reset();
        this.mTransformTensor.setScale(f3, fM);
        this.mTransformTensor.postTranslate(fM2, fM3);
        this.mTransformTensor.postRotate((-i) * 90.0f * f);
        transaction.setMatrix(this.mLeash, this.mTransformTensor, this.mMatrixTmp);
        this.mSurfaceTransactionHelper.round(transaction, this.mLeash, true);
        this.mSurfaceTransactionHelper.shadow(transaction, this.mLeash, true);
        PipContentOverlay pipContentOverlay = this.mContentOverlay;
        if (pipContentOverlay != null) {
            pipContentOverlay.onAnimationUpdate(transaction, 1.0f / f3, f, this.mEndBounds);
        }
        if (this.mFlexibleOverlay != null) {
            this.mFlexibleOverlay.onAnimationUpdate(transaction, FlexibleUtils.calculateFinalBounds(this.mTransformTensor, new RectF(this.mAnimatedRect)), f);
            this.mSurfaceTransactionHelper.round(transaction, this.mFlexibleOverlay.getLeash(), true).shadow(transaction, this.mFlexibleOverlay.getLeash(), true);
        }
    }

    public void clearAppIconOverlay() {
        if (this.mContentOverlay == null) {
            return;
        }
        this.mContentOverlay.detach(this.mSurfaceControlTransactionFactory.getTransaction());
        this.mContentOverlay = null;
    }

    public SurfaceControl getContentOverlayLeash() {
        PipContentOverlay pipContentOverlay = this.mContentOverlay;
        if (pipContentOverlay == null) {
            return null;
        }
        return pipContentOverlay.getLeash();
    }

    public void setAppIconContentOverlay(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i, SurfaceControl surfaceControl, boolean z) {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        PipContentOverlay pipContentOverlay = this.mContentOverlay;
        if (pipContentOverlay != null) {
            pipContentOverlay.detach(transaction);
        }
        PipAppIconOverlay pipAppIconOverlay = this.mPipAppIconOverlaySupplier.get(context, rect, rect2, activityInfo, i);
        this.mContentOverlay = pipAppIconOverlay;
        if (pipAppIconOverlay != null) {
            pipAppIconOverlay.attach(transaction, this.mLeash);
        }
        if (z && surfaceControl != null && surfaceControl.isValid()) {
            if (activityInfo == null) {
                LogUtil.debugD(TAG, "activityInfo=null when trying to add flexible overlay");
                return;
            }
            PipAppIconOverlay.FlexibleIconOverlay flexibleIconOverlay = new PipAppIconOverlay.FlexibleIconOverlay(context, new IconProvider(context).getIcon(activityInfo), i);
            this.mFlexibleOverlay = flexibleIconOverlay;
            flexibleIconOverlay.attach(transaction, surfaceControl);
        }
    }

    public void setEnterStartState(TransitionInfo.Change change) {
        PipUtils.calcStartTransform(change, this.mInitScale, this.mInitPos, this.mInitCrop);
    }

    @VisibleForTesting
    public void setPipAppIconOverlaySupplier(PipAppIconOverlaySupplier pipAppIconOverlaySupplier) {
        this.mPipAppIconOverlaySupplier = pipAppIconOverlaySupplier;
    }

    @VisibleForTesting
    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void onEnterAnimationUpdate(float f, SurfaceControl.Transaction transaction) {
        onEnterAnimationUpdate(this.mInitScale, this.mInitPos, this.mInitCrop, f, transaction);
    }
}
