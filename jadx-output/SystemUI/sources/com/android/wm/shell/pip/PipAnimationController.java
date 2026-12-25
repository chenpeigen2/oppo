package com.android.wm.shell.pip;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.RotationUtils;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TaskSnapshot;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.pip.PipContentOverlay;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.pip.util.LogUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipAnimationController {
    private static final int ANIMATION_TYPE_ID = 20102;
    static final float FRACTION_END = 1.0f;
    static final float FRACTION_START = 0.0f;
    private static final int ONE_SHOT_ALPHA_ANIMATION_TIMEOUT_MS = 800;
    private static final String TAG = "PipAnimationController";
    public static final int TRANSITION_DIRECTION_EXPAND_OR_UNEXPAND = 8;
    public static final int TRANSITION_DIRECTION_LEAVE_PIP = 3;
    public static final int TRANSITION_DIRECTION_LEAVE_PIP_TO_SPLIT_SCREEN = 4;
    public static final int TRANSITION_DIRECTION_NONE = 0;
    public static final int TRANSITION_DIRECTION_REMOVE_STACK = 5;
    public static final int TRANSITION_DIRECTION_SAME = 1;
    public static final int TRANSITION_DIRECTION_SNAP_AFTER_RESIZE = 6;
    public static final int TRANSITION_DIRECTION_TO_PIP = 2;
    public static final int TRANSITION_DIRECTION_USER_RESIZE = 7;
    private static final int mDynamicFrameRateType = DynamicFrameRateManager.getDynamicFrameRateType();
    private PipTransitionAnimator mCurrentAnimator;
    private long mLastOneShotAlphaAnimationTime;
    private int mOneShotAnimationType = 0;
    private final PipSurfaceTransactionHelper mSurfaceTransactionHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PipAnimationCallback {
        public void onPipAnimationCancel(TaskInfo taskInfo, PipTransitionAnimator pipTransitionAnimator) {
        }

        public void onPipAnimationEnd(TaskInfo taskInfo, SurfaceControl.Transaction transaction, PipTransitionAnimator pipTransitionAnimator) {
        }

        public void onPipAnimationStart(TaskInfo taskInfo, PipTransitionAnimator pipTransitionAnimator) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PipTransactionHandler {
        public boolean handlePipTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface TransitionDirection {
    }

    public PipAnimationController(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
    }

    public static boolean isInPipDirection(int i) {
        return i == 2;
    }

    public static boolean isOutPipDirection(int i) {
        return i == 3 || i == 4;
    }

    public static boolean isRemovePipDirection(int i) {
        return i == 5;
    }

    public static void quietCancel(@NonNull ValueAnimator valueAnimator) {
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.removeAllListeners();
        valueAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setFrameRateIfNeed(int i, SurfaceControl surfaceControl, boolean z) {
        if (mDynamicFrameRateType != 0 && DynamicFrameRateManager.isTypeEnable(ANIMATION_TYPE_ID) && surfaceControl != null && surfaceControl.isValid()) {
            if (i == 2 || i == 3 || i == 5 || i == 8) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                boolean frameRate = DynamicFrameRateManager.setFrameRate(surfaceControl, transaction, ANIMATION_TYPE_ID, z ? -1 : -2, (Bundle) null);
                transaction.apply();
                LogUtil.d("PipAnimationController", "setFrameRateIfNeed frResult = " + frameRate + " start = " + z);
            }
        }
    }

    private PipTransitionAnimator setupPipTransitionAnimator(PipTransitionAnimator pipTransitionAnimator) {
        pipTransitionAnimator.setSurfaceTransactionHelper(this.mSurfaceTransactionHelper);
        pipTransitionAnimator.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        pipTransitionAnimator.setFloatValues(0.0f, 1.0f);
        return pipTransitionAnimator;
    }

    @VisibleForTesting
    public PipTransitionAnimator getAnimator(TaskInfo taskInfo, SurfaceControl surfaceControl, Rect rect, Rect rect2, Rect rect3, Rect rect4, int i, float f, int i2, boolean z) {
        PipTransitionAnimator pipTransitionAnimator = this.mCurrentAnimator;
        if (pipTransitionAnimator == null) {
            this.mCurrentAnimator = setupPipTransitionAnimator(PipTransitionAnimator.ofBounds(taskInfo, surfaceControl, rect2, rect2, rect3, rect4, i, 0.0f, i2, z));
            LogUtil.d(TAG, "Animator is null. mCurrentAnimator =" + this.mCurrentAnimator);
        } else if (pipTransitionAnimator.getAnimationType() == 1 && this.mCurrentAnimator.isRunning()) {
            this.mCurrentAnimator.setDestinationBounds(rect3);
            LogUtil.d(TAG, "AnimationType is ALPHA and animator is running. mCurrentAnimator =" + this.mCurrentAnimator);
        } else if (this.mCurrentAnimator.getAnimationType() == 0 && this.mCurrentAnimator.isRunning()) {
            this.mCurrentAnimator.setDestinationBounds(rect3);
            this.mCurrentAnimator.updateEndValue(new Rect(rect3));
            LogUtil.d(TAG, "AnimationType is BOUNDS and animator is running. mCurrentAnimator =" + this.mCurrentAnimator);
        } else {
            this.mCurrentAnimator.cancel();
            this.mCurrentAnimator = setupPipTransitionAnimator(PipTransitionAnimator.ofBounds(taskInfo, surfaceControl, rect, rect2, rect3, rect4, i, f, i2, z));
            LogUtil.d(TAG, "Cancel the current animation. mCurrentAnimator =" + this.mCurrentAnimator);
        }
        return this.mCurrentAnimator;
    }

    public PipTransitionAnimator getCurrentAnimator() {
        return this.mCurrentAnimator;
    }

    public boolean isAnimating() {
        PipTransitionAnimator currentAnimator = getCurrentAnimator();
        return currentAnimator != null && currentAnimator.isRunning();
    }

    public void resetAnimatorState() {
        this.mCurrentAnimator = null;
    }

    public void setOneShotEnterAnimationType(int i) {
        this.mOneShotAnimationType = i;
        if (i == 1) {
            this.mLastOneShotAlphaAnimationTime = SystemClock.uptimeMillis();
        }
    }

    public int takeOneShotEnterAnimationType() {
        int i = this.mOneShotAnimationType;
        if (i == 1) {
            this.mOneShotAnimationType = 0;
            if (SystemClock.uptimeMillis() - this.mLastOneShotAlphaAnimationTime > 800) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4268084010746694349L, 0L, null);
                }
                return 0;
            }
        }
        return i;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class PipTransitionAnimator<T> extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener, Animator.AnimatorListener {
        private final int mAnimationType;
        private T mBaseValue;
        protected PipContentOverlay mContentOverlay;
        protected T mCurrentValue;
        private final Rect mDestinationBounds;
        private T mEndValue;
        private boolean mHasRequestedEnd;
        private final SurfaceControl mLeash;
        private final Point mLeashOffset;
        private PipAnimationCallback mPipAnimationCallback;
        private PipTransactionHandler mPipTransactionHandler;
        protected T mStartValue;
        private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
        private PipSurfaceTransactionHelper mSurfaceTransactionHelper;
        private final TaskInfo mTaskInfo;
        private int mTransitionDirection;

        private PipTransitionAnimator(@NonNull TaskInfo taskInfo, @NonNull SurfaceControl surfaceControl, int i, @NonNull Rect rect, @NonNull Point point, @NonNull T t, @NonNull T t2, @NonNull T t3) {
            Rect rect2 = new Rect();
            this.mDestinationBounds = rect2;
            Point point2 = new Point();
            this.mLeashOffset = point2;
            this.mTaskInfo = taskInfo;
            this.mLeash = surfaceControl;
            this.mAnimationType = i;
            rect2.set(rect);
            point2.set(point);
            this.mBaseValue = t;
            this.mStartValue = t2;
            this.mEndValue = t3;
            addListener(this);
            addUpdateListener(this);
            this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
            this.mTransitionDirection = 0;
        }

        public static PipTransitionAnimator<Float> ofAlpha(TaskInfo taskInfo, SurfaceControl surfaceControl, final Rect rect, float f, float f2) {
            return new PipTransitionAnimator<Float>(taskInfo, surfaceControl, 1, rect, Float.valueOf(f), Float.valueOf(f), Float.valueOf(f2)) { // from class: com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator.1
                {
                    int i = 0;
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void applySurfaceControlTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, float f3) {
                    float fFloatValue = (((Float) getEndValue()).floatValue() * f3) + ((1.0f - f3) * ((Float) getStartValue()).floatValue());
                    setCurrentValue(Float.valueOf(fFloatValue));
                    getSurfaceTransactionHelper().alpha(transaction, surfaceControl2, fFloatValue).round(transaction, surfaceControl2, true).shadow(transaction, surfaceControl2, shouldApplyShadowRadius());
                    if (handlePipTransaction(surfaceControl2, transaction, rect, fFloatValue)) {
                        return;
                    }
                    transaction.apply();
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void onStartTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction) {
                    if (getTransitionDirection() == 5) {
                        return;
                    }
                    getSurfaceTransactionHelper().resetScale(transaction, surfaceControl2, getDestinationBounds()).cropAndPosition(transaction, surfaceControl2, getDestinationBounds()).round(transaction, surfaceControl2, true).shadow(transaction, surfaceControl2, shouldApplyShadowRadius());
                    transaction.show(surfaceControl2);
                    transaction.apply();
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void updateEndValue(Float f3) {
                    super.updateEndValue((AnonymousClass1) f3);
                    this.mStartValue = this.mCurrentValue;
                }
            };
        }

        public static PipTransitionAnimator<Rect> ofBounds(TaskInfo taskInfo, SurfaceControl surfaceControl, Rect rect, Rect rect2, final Rect rect3, Rect rect4, int i, final float f, final int i2, boolean z) {
            Rect rect5;
            boolean z2;
            Point point;
            final Rect rect6;
            final Rect rect7;
            Rect rect8;
            Rect rect9;
            final boolean zIsOutPipDirection = PipAnimationController.isOutPipDirection(i);
            final boolean zIsInPipDirection = PipAnimationController.isInPipDirection(i);
            Rect rect10 = taskInfo.topActivityMainWindowFrame;
            AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
            boolean z3 = true;
            boolean z4 = (rect10 == null || z || (appCompatTaskInfo.isTopActivityInSizeCompat() || appCompatTaskInfo.isTopActivityLetterboxed())) ? false : true;
            if (i2 != 1 && i2 != 3) {
                z3 = false;
            }
            Rect rect11 = new Rect(rect);
            Rect rect12 = new Rect(rect2);
            Rect rect13 = new Rect(rect3);
            if (zIsOutPipDirection) {
                if (z4 && !z3) {
                    rect13.set(rect10);
                }
                rect5 = new Rect(rect13);
            } else {
                if (zIsInPipDirection && z4) {
                    rect11.set(rect10);
                    if (rect2.equals(rect)) {
                        rect12.set(rect10);
                    }
                }
                rect5 = new Rect(rect11);
            }
            if (zIsInPipDirection) {
                z2 = z4;
                point = new Point(rect.left, rect.top);
            } else {
                z2 = z4;
                point = zIsOutPipDirection ? new Point(rect3.left, rect3.top) : new Point(rect.left, rect.top);
            }
            if (z3) {
                Rect rect14 = new Rect(rect13);
                Rect rect15 = new Rect(rect13);
                if (z2 && zIsOutPipDirection) {
                    rect15.set(rect10);
                } else {
                    RotationUtils.rotateBounds(rect15, rect5, i2);
                }
                rect8 = zIsOutPipDirection ? rect15 : rect5;
                rect7 = rect14;
                rect6 = rect15;
            } else {
                rect6 = null;
                rect7 = null;
                rect8 = rect5;
            }
            final Rect rect16 = new Rect();
            if (rect4 != null && !rect4.isEmpty()) {
                rect16.set(rect4);
                if (PipAnimationController.isInPipDirection(i) && i2 == 0 && (rect9 = taskInfo.displayCutoutInsets) != null) {
                    rect16.offset(rect9.left, rect9.top);
                }
            } else if (PipAnimationController.isInPipDirection(i)) {
                rect16.set(PipUtils.getPseudoSourceRectHint(rect2, rect13.width() / rect13.height()));
            }
            final Rect rect17 = new Rect();
            if (!rect16.isEmpty()) {
                rect17.set(rect16.left - rect8.left, rect16.top - rect8.top, rect8.right - rect16.right, rect8.bottom - rect16.bottom);
            }
            final Rect rect18 = new Rect(0, 0, 0, 0);
            final Rect rect19 = rect8;
            Rect rect20 = new Rect(rect11);
            Rect rect21 = new Rect(rect12);
            Rect rect22 = new Rect(rect13);
            final Rect rect23 = rect5;
            final Point point2 = point;
            return new PipTransitionAnimator<Rect>(taskInfo, surfaceControl, 0, rect13, point, rect20, rect21, rect22) { // from class: com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator.2
                private final RectEvaluator mRectEvaluator = new RectEvaluator(new Rect());
                private final RectEvaluator mInsetsEvaluator = new RectEvaluator(new Rect());

                {
                    int i3 = 0;
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x00aa  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x00b2  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
                /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                private void applyRotation(android.view.SurfaceControl.Transaction r15, android.view.SurfaceControl r16, float r17, android.graphics.Rect r18, android.graphics.Rect r19) {
                    /*
                        Method dump skipped, instructions count: 236
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator.AnonymousClass2.applyRotation(android.view.SurfaceControl$Transaction, android.view.SurfaceControl, float, android.graphics.Rect, android.graphics.Rect):void");
                }

                private Rect computeInsets(float f2) {
                    boolean z5 = zIsOutPipDirection;
                    return this.mInsetsEvaluator.evaluate(f2, z5 ? rect17 : rect18, z5 ? rect18 : rect17);
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void applySurfaceControlTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, float f2) {
                    Rect rect24;
                    Rect baseValue = getBaseValue();
                    Rect startValue = getStartValue();
                    Rect endValue = getEndValue();
                    Rect rectEvaluate = this.mRectEvaluator.evaluate(f2, startValue, endValue);
                    transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                    PipContentOverlay pipContentOverlay = this.mContentOverlay;
                    if (pipContentOverlay != null) {
                        pipContentOverlay.onAnimationUpdate(transaction, rectEvaluate, f2);
                    }
                    if (rect6 != null) {
                        applyRotation(transaction, surfaceControl2, f2, startValue, endValue);
                        return;
                    }
                    float f3 = (1.0f - f2) * f;
                    setCurrentValue(rectEvaluate);
                    if (inScaleTransition() || rect16.isEmpty()) {
                        rect24 = rectEvaluate;
                        if (zIsOutPipDirection) {
                            Rect rect25 = new Rect(endValue);
                            Point leashOffset = getLeashOffset();
                            rect25.offset(-leashOffset.x, -leashOffset.y);
                            getSurfaceTransactionHelper().crop(transaction, surfaceControl2, rect25).scale(transaction, surfaceControl2, rect25, rect24, false);
                        } else {
                            getSurfaceTransactionHelper().cropAndPosition(transaction, surfaceControl2, baseValue).scale(transaction, surfaceControl2, baseValue, rect24, f3, inScaleTransition()).round(transaction, surfaceControl2, baseValue, rect24).shadow(transaction, surfaceControl2, shouldApplyShadowRadius());
                        }
                    } else {
                        Rect rectComputeInsets = computeInsets(f2);
                        getSurfaceTransactionHelper().scaleAndCrop(transaction, surfaceControl2, rect16, rect23, rectEvaluate, rectComputeInsets, zIsInPipDirection, f2, point2);
                        rect24 = rectEvaluate;
                        Rect rect26 = new Rect(rect19);
                        rect26.inset(rectComputeInsets);
                        getSurfaceTransactionHelper().round(transaction, surfaceControl2, rect26, rect24).shadow(transaction, surfaceControl2, shouldApplyShadowRadius());
                    }
                    if (handlePipTransaction(surfaceControl2, transaction, rect24, 1.0f)) {
                        return;
                    }
                    transaction.apply();
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void onEndTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction, int i3) {
                    Rect destinationBounds = getDestinationBounds();
                    getSurfaceTransactionHelper().resetScale(transaction, surfaceControl2, destinationBounds);
                    if (PipAnimationController.isOutPipDirection(i3)) {
                        transaction.setMatrix(surfaceControl2, 1.0f, 0.0f, 0.0f, 1.0f);
                        transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
                        transaction.setWindowCrop(surfaceControl2, 0, 0);
                    } else {
                        getSurfaceTransactionHelper().cropAndPosition(transaction, surfaceControl2, destinationBounds);
                    }
                    if (this.mContentOverlay != null) {
                        clearContentOverlay();
                    }
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void onStartTransaction(SurfaceControl surfaceControl2, SurfaceControl.Transaction transaction) {
                    getSurfaceTransactionHelper().alpha(transaction, surfaceControl2, getSurfaceTransactionHelper().getKeyguardShow() ? 0.0f : 1.0f).round(transaction, surfaceControl2, true).shadow(transaction, surfaceControl2, shouldApplyShadowRadius());
                    transaction.show(surfaceControl2);
                    transaction.apply();
                }

                @Override // com.android.wm.shell.pip.PipAnimationController.PipTransitionAnimator
                public void updateEndValue(Rect rect24) {
                    T t;
                    super.updateEndValue((AnonymousClass2) rect24);
                    T t2 = this.mStartValue;
                    if (t2 == null || (t = this.mCurrentValue) == null) {
                        return;
                    }
                    ((Rect) t2).set((Rect) t);
                }
            };
        }

        private void reattachContentOverlay(PipContentOverlay pipContentOverlay) {
            SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
            PipContentOverlay pipContentOverlay2 = this.mContentOverlay;
            if (pipContentOverlay2 != null) {
                pipContentOverlay2.detach(transaction);
            }
            this.mContentOverlay = pipContentOverlay;
            pipContentOverlay.attach(transaction, this.mLeash);
        }

        public abstract void applySurfaceControlTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, float f);

        public void clearContentOverlay() {
            this.mContentOverlay = null;
        }

        @VisibleForTesting
        public int getAnimationType() {
            return this.mAnimationType;
        }

        public T getBaseValue() {
            return this.mBaseValue;
        }

        public SurfaceControl getContentOverlayLeash() {
            PipContentOverlay pipContentOverlay = this.mContentOverlay;
            if (pipContentOverlay == null) {
                return null;
            }
            return pipContentOverlay.getLeash();
        }

        public Rect getDestinationBounds() {
            return this.mDestinationBounds;
        }

        @VisibleForTesting
        public T getEndValue() {
            return this.mEndValue;
        }

        @NonNull
        public Point getLeashOffset() {
            return new Point(this.mLeashOffset);
        }

        public T getStartValue() {
            return this.mStartValue;
        }

        public PipSurfaceTransactionHelper getSurfaceTransactionHelper() {
            return this.mSurfaceTransactionHelper;
        }

        @VisibleForTesting
        public int getTransitionDirection() {
            return this.mTransitionDirection;
        }

        public boolean handlePipTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, Rect rect, float f) {
            PipTransactionHandler pipTransactionHandler = this.mPipTransactionHandler;
            if (pipTransactionHandler != null) {
                return pipTransactionHandler.handlePipTransaction(surfaceControl, transaction, rect, f);
            }
            return false;
        }

        public boolean inScaleTransition() {
            if (this.mAnimationType != 0) {
                return false;
            }
            int transitionDirection = getTransitionDirection();
            return (PipAnimationController.isInPipDirection(transitionDirection) || PipAnimationController.isOutPipDirection(transitionDirection)) ? false : true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            PipAnimationController.setFrameRateIfNeed(this.mTransitionDirection, this.mLeash, false);
            PipAnimationCallback pipAnimationCallback = this.mPipAnimationCallback;
            if (pipAnimationCallback != null) {
                pipAnimationCallback.onPipAnimationCancel(this.mTaskInfo, this);
            }
            this.mTransitionDirection = 0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.mHasRequestedEnd) {
                return;
            }
            this.mHasRequestedEnd = true;
            this.mCurrentValue = this.mEndValue;
            PipAnimationController.setFrameRateIfNeed(this.mTransitionDirection, this.mLeash, false);
            SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
            onEndTransaction(this.mLeash, transaction, this.mTransitionDirection);
            PipAnimationCallback pipAnimationCallback = this.mPipAnimationCallback;
            if (pipAnimationCallback != null) {
                pipAnimationCallback.onPipAnimationEnd(this.mTaskInfo, transaction, this);
            }
            this.mTransitionDirection = 0;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.mCurrentValue = this.mStartValue;
            PipAnimationController.setFrameRateIfNeed(this.mTransitionDirection, this.mLeash, true);
            onStartTransaction(this.mLeash, this.mSurfaceControlTransactionFactory.getTransaction());
            PipAnimationCallback pipAnimationCallback = this.mPipAnimationCallback;
            if (pipAnimationCallback != null) {
                pipAnimationCallback.onPipAnimationStart(this.mTaskInfo, this);
            }
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (this.mHasRequestedEnd) {
                return;
            }
            applySurfaceControlTransaction(this.mLeash, this.mSurfaceControlTransactionFactory.getTransaction(), valueAnimator.getAnimatedFraction());
        }

        public void onEndTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i) {
        }

        public void onStartTransaction(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        public void setAppIconContentOverlay(Context context, Rect rect, Rect rect2, ActivityInfo activityInfo, int i) {
            reattachContentOverlay(new PipContentOverlay.PipAppIconOverlay(context, rect, rect2, new IconProvider(context).getIcon(activityInfo), i));
        }

        public void setColorContentOverlay(Context context) {
            reattachContentOverlay(new PipContentOverlay.PipColorOverlay(context));
        }

        public void setCurrentValue(T t) {
            this.mCurrentValue = t;
        }

        public void setDestinationBounds(Rect rect) {
            this.mDestinationBounds.set(rect);
            if (this.mAnimationType == 1) {
                onStartTransaction(this.mLeash, this.mSurfaceControlTransactionFactory.getTransaction());
            }
        }

        @VisibleForTesting
        public PipTransitionAnimator<T> setPipAnimationCallback(PipAnimationCallback pipAnimationCallback) {
            this.mPipAnimationCallback = pipAnimationCallback;
            return this;
        }

        public PipTransitionAnimator<T> setPipTransactionHandler(PipTransactionHandler pipTransactionHandler) {
            this.mPipTransactionHandler = pipTransactionHandler;
            return this;
        }

        public void setSnapshotContentOverlay(TaskSnapshot taskSnapshot, Rect rect) {
            reattachContentOverlay(new PipContentOverlay.PipSnapshotOverlay(taskSnapshot, rect));
        }

        @VisibleForTesting
        public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
            this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
        }

        public void setSurfaceTransactionHelper(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
            this.mSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        }

        @VisibleForTesting
        public PipTransitionAnimator<T> setTransitionDirection(int i) {
            if (i != 1) {
                this.mTransitionDirection = i;
            }
            return this;
        }

        public boolean shouldApplyShadowRadius() {
            return !PipAnimationController.isRemovePipDirection(this.mTransitionDirection);
        }

        public void updateEndValue(T t) {
            this.mEndValue = t;
        }

        public /* synthetic */ PipTransitionAnimator(TaskInfo taskInfo, SurfaceControl surfaceControl, int i, Rect rect, Object obj, Object obj2, Object obj3, int i2) {
            this(taskInfo, surfaceControl, i, rect, obj, obj2, obj3);
        }

        private PipTransitionAnimator(@NonNull TaskInfo taskInfo, @NonNull SurfaceControl surfaceControl, int i, @NonNull Rect rect, @NonNull T t, @NonNull T t2, @NonNull T t3) {
            this(taskInfo, surfaceControl, i, rect, new Point(), t, t2, t3);
        }

        public /* synthetic */ PipTransitionAnimator(TaskInfo taskInfo, SurfaceControl surfaceControl, int i, Rect rect, Point point, Object obj, Object obj2, Object obj3, int i2) {
            this(taskInfo, surfaceControl, i, rect, point, obj, obj2, obj3);
        }
    }

    @VisibleForTesting
    public PipTransitionAnimator getAnimator(TaskInfo taskInfo, SurfaceControl surfaceControl, Rect rect, float f, float f2) {
        PipTransitionAnimator pipTransitionAnimator = this.mCurrentAnimator;
        if (pipTransitionAnimator == null) {
            this.mCurrentAnimator = setupPipTransitionAnimator(PipTransitionAnimator.ofAlpha(taskInfo, surfaceControl, rect, f, f2));
        } else if (pipTransitionAnimator.getAnimationType() == 1 && Objects.equals(rect, this.mCurrentAnimator.getDestinationBounds()) && this.mCurrentAnimator.isRunning()) {
            this.mCurrentAnimator.updateEndValue(Float.valueOf(f2));
        } else {
            this.mCurrentAnimator.cancel();
            this.mCurrentAnimator = setupPipTransitionAnimator(PipTransitionAnimator.ofAlpha(taskInfo, surfaceControl, rect, f, f2));
        }
        return this.mCurrentAnimator;
    }
}
