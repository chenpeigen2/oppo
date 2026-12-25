package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.util.RotationUtils;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.window.ScreenCaptureInternal;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.policy.TransitionAnimation;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.shared.TransactionPool;
import com.oplus.flexibletask.animation.MultiSpringAnimation;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.animation.OplusSpringHolder;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusFlexibleRotationAnimation {
    private static final float DAMPING_RATIO_DEFAULT = 1.0f;
    private static final float DAMPING_RATIO_FOR_ROTATION = 0.87f;
    private static final String DTA = "DefaultTaskDisplayArea";
    private static final int LAYER_Z_STEP_FOR_ROTATION = 2;
    private static final float MIN_VISIBLE_CHANGE_FOR_ROTATION = 0.1f;
    private static final long PLACEHOLDER_ANIMATOR_DURATION = 2000;
    private static final float SPRING_ANIM_PARAMETER_DAMPING_PROP_ENHANCE = 1.1f;
    private static final float SPRING_ANIM_PARAMETER_DAMPING_PROP_MODERATE = 1.1f;
    private static final float SPRING_ANIM_PARAMETER_STIFFNESS_PROP_ENHANCE = 1.5f;
    private static final float SPRING_ANIM_PARAMETER_STIFFNESS_PROP_MODERATE = 1.2f;
    private static final float STIFFNESS_FOR_ROTATION_ALPHA = 200.0f;
    private static final float STIFFNESS_FOR_ROTATION_CORP = 180.0f;
    private static final float STIFFNESS_FOR_ROTATION_RADIUS = 400.0f;
    private static final float STIFFNESS_FOR_ROTATION_XY = 200.0f;
    private static final String TAG = "OplusFlexibleRotationAnimation";
    private SurfaceControl mAnimParentLeash;
    private boolean mAttachedToTaskDisplayArea;
    private TransitionInfo.Change mChange;
    private float mCornerRadius;
    private int mDeltaRotation;
    private int mEndHeight;
    private int mEndRotation;
    private float mEndScale;
    private final Rect mEndVisibleBounds;
    private int mEndWidth;
    private boolean mHasValidSnapshotLayer;
    private TransitionInfo mInfo;
    private boolean mInitialized;
    private ShellExecutor mMainExecutor;
    private MultiSpringAnimation mMultiSpringAnimation;
    private SurfaceControl mSnapshotLayer;
    private boolean mSpringAnimationFinished;
    private boolean mSpringAnimationStarted;
    private int mStartHeight;
    private int mStartRotation;
    private float mStartRotationDeg;
    private float mStartScale;
    private float mStartTransX;
    private float mStartTransY;
    private final Rect mStartVisibleBounds;
    private int mStartWidth;
    private final SurfaceControl mSurfaceControl;
    private float mTaskAlpha;
    private Matrix mTmpCalculateMatrix;
    private RectF mTmpCalculateRect;
    private float[] mTmpRotationChangeFloats;
    private Matrix mTmpRotationChangeMatrix;
    private Rect mTmpTargetVisibleBounds;
    private float[] mTmpTranslation;
    private TransactionPool mTransactionPool;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.OplusFlexibleRotationAnimation$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        boolean isFinished = false;
        final /* synthetic */ ValueAnimator val$fakeAnimator;
        final /* synthetic */ Consumer val$onAnimFinish;
        final /* synthetic */ SurfaceControl.Transaction val$transaction;
        final /* synthetic */ WindowAnimation val$windowAnimation;

        public AnonymousClass1(ValueAnimator valueAnimator, SurfaceControl.Transaction transaction, Consumer consumer, WindowAnimation windowAnimation) {
            this.val$fakeAnimator = valueAnimator;
            this.val$transaction = transaction;
            this.val$onAnimFinish = consumer;
            this.val$windowAnimation = windowAnimation;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.isFinished) {
                return;
            }
            this.isFinished = true;
            try {
                this.val$fakeAnimator.removeAllListeners();
                this.val$fakeAnimator.removeAllUpdateListeners();
                if (this.val$fakeAnimator.isRunning()) {
                    this.val$fakeAnimator.cancel();
                }
                OplusFlexibleRotationAnimation oplusFlexibleRotationAnimation = OplusFlexibleRotationAnimation.this;
                if (oplusFlexibleRotationAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationAnimation.mSnapshotLayer)) {
                    this.val$transaction.remove(OplusFlexibleRotationAnimation.this.mSnapshotLayer);
                }
                this.val$transaction.apply();
                if (OplusFlexibleRotationAnimation.this.mTransactionPool != null) {
                    OplusFlexibleRotationAnimation.this.mTransactionPool.release(this.val$transaction);
                } else {
                    this.val$transaction.close();
                }
            } catch (Exception e) {
                LogUtils.e(OplusFlexibleRotationAnimation.TAG, " some error for release transaction." + e);
            }
            ShellExecutor shellExecutor = OplusFlexibleRotationAnimation.this.mMainExecutor;
            Consumer consumer = this.val$onAnimFinish;
            WindowAnimation windowAnimation = this.val$windowAnimation;
            OplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0 oplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0 = new OplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0();
            oplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0.f$0 = consumer;
            oplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0.f$1 = windowAnimation;
            VarHandle.storeStoreFence();
            shellExecutor.execute(oplusFlexibleRotationAnimation$1$$ExternalSyntheticLambda0);
        }
    }

    public OplusFlexibleRotationAnimation(TransactionPool transactionPool, SurfaceControl.Transaction transaction, TransitionInfo.Change change, SurfaceControl surfaceControl, TransitionInfo transitionInfo, @NonNull ShellExecutor shellExecutor, @NonNull Bundle bundle, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        this.mTaskAlpha = 1.0f;
        Rect rect = new Rect();
        this.mStartVisibleBounds = rect;
        Rect rect2 = new Rect();
        this.mEndVisibleBounds = rect2;
        this.mInitialized = false;
        this.mSpringAnimationStarted = false;
        this.mSpringAnimationFinished = false;
        SurfaceControl leash = change.getLeash();
        this.mSurfaceControl = leash;
        if (!isFlexibleSurfacesValid(leash) || !isFlexibleSurfacesValid(surfaceControl)) {
            LogUtils.w(TAG, "layer or rootLeash invalid, layer:" + leash + " rootLeash:" + surfaceControl);
            return;
        }
        Bundle bundle2 = bundle.getBundle(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_PARAMS);
        if (bundle2 == null) {
            LogUtils.w(TAG, " has no set start anim params." + bundle + " ,change:" + change);
            return;
        }
        Rect startAbsBounds = (Rect) bundle2.getParcelable(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_BOUNDS, Rect.class);
        if (startAbsBounds == null || startAbsBounds.isEmpty()) {
            startAbsBounds = change.getStartAbsBounds();
            LogUtils.w(TAG, " may startAbsBounds not correct cause by physical drag anim not stop.");
        }
        this.mTransactionPool = transactionPool;
        this.mStartWidth = startAbsBounds.width();
        this.mStartHeight = startAbsBounds.height();
        this.mEndWidth = change.getEndAbsBounds().width();
        this.mEndHeight = change.getEndAbsBounds().height();
        this.mStartRotation = change.getStartRotation();
        this.mEndRotation = change.getEndRotation();
        this.mInfo = transitionInfo;
        this.mChange = change;
        this.mMainExecutor = shellExecutor;
        this.mStartScale = bundle2.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_SCALE);
        float flexibleTaskScale = FlexibleTaskTransitionUtils.getFlexibleTaskScale(bundle);
        this.mEndScale = flexibleTaskScale;
        float f = this.mStartScale;
        if (f <= 0.0f || flexibleTaskScale <= 0.0f || this.mEndWidth <= 0 || this.mEndHeight <= 0) {
            LogUtils.w(TAG, " no valid scale for animation, startScale:" + this.mStartScale + " ,endScale:" + this.mEndScale);
            return;
        }
        rect.set(getFlexibleTaskVisibleBounds(f, startAbsBounds));
        rect2.set(getFlexibleTaskVisibleBounds(this.mEndScale, change.getEndAbsBounds()));
        if (rect.isEmpty() || rect2.isEmpty()) {
            LogUtils.w(TAG, " no valid visible bounds, startVisBounds:" + rect + " ,endVisBounds:" + rect2);
            return;
        }
        this.mCornerRadius = bundle2.getFloat(FlexibleTaskTransitionUtils.FLEXIBLE_TASK_TRANSITION_START_CORNERRADIUS, 200.0f);
        this.mDeltaRotation = RotationUtils.deltaRotation(this.mStartRotation, this.mEndRotation);
        TransitionInfo.Change tDAChange = getTDAChange(change);
        if (tDAChange == null) {
            tDAChange = getDisplayRotationChange(change);
            if (tDAChange == null) {
                return;
            }
            LogUtils.d(TAG, " tda change not found, fallback to display rotation change:" + tDAChange);
        }
        Rect startAbsBounds2 = tDAChange.getStartAbsBounds();
        if (startAbsBounds2.isEmpty()) {
            LogUtils.w(TAG, " not valid parent:" + startAbsBounds2);
            return;
        }
        this.mAnimParentLeash = resolveAnimParentLeash(change, tDAChange, surfaceControl, rootTaskDisplayAreaOrganizer);
        LogUtils.d(TAG, " before rotate startVisBounds:" + rect + " ,startRotation:" + this.mStartRotation + " ,endRotation:" + this.mEndRotation);
        RotationUtils.rotateBounds(rect, startAbsBounds2, this.mDeltaRotation);
        LogUtils.d(TAG, " after rotate startVisBounds:" + rect + " ,endVisBounds:" + rect2 + " ,mStartScale=" + this.mStartScale + " ,mEndScale=" + this.mEndScale);
        this.mTaskAlpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
        try {
            if (change.getSnapshot() != null) {
                this.mSnapshotLayer = change.getSnapshot();
            } else {
                ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers = ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(leash).setSecureContentPolicy(1).setProtectedContentPolicy(1).setSourceCrop(new Rect(0, 0, this.mEndWidth, this.mEndHeight)).setPreserveDisplayColors(true).build());
                if (screenshotHardwareBufferCaptureLayers == null) {
                    LogUtils.w(TAG, " Unable to take screenshot of display.");
                    return;
                }
                SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setParent(leash).setBLASTLayer().setSecure(screenshotHardwareBufferCaptureLayers.containsSecureLayers()).setOpaque(true).setCallsite(TAG).setName("FlexibleRotationLayer").build();
                this.mSnapshotLayer = surfaceControlBuild;
                TransitionAnimation.configureScreenshotLayer(transaction, surfaceControlBuild, screenshotHardwareBufferCaptureLayers);
                HardwareBuffer hardwareBuffer = screenshotHardwareBufferCaptureLayers.getHardwareBuffer();
                transaction.show(this.mSnapshotLayer);
                hardwareBuffer.close();
            }
            transaction.reparent(leash, this.mAnimParentLeash);
            transaction.hide(leash);
            transaction.setLayer(leash, SplitLayout.RESTING_DIM_LAYER);
            boolean zIsFlexibleSurfacesValid = isFlexibleSurfacesValid(this.mSnapshotLayer);
            this.mHasValidSnapshotLayer = zIsFlexibleSurfacesValid;
            if (zIsFlexibleSurfacesValid) {
                transaction.reparent(this.mSnapshotLayer, this.mAnimParentLeash);
                transaction.setLayer(this.mSnapshotLayer, Integer.MAX_VALUE);
            }
            this.mInitialized = true;
            LogUtils.d(TAG, " attach anim surfaces to parent:" + this.mAnimParentLeash + " ,isTDA:" + this.mAttachedToTaskDisplayArea);
        } catch (Surface.OutOfResourcesException e) {
            this.mInitialized = false;
            LogUtils.e(TAG, "Unable to allocate freeze surface:" + e);
        }
    }

    private Optional<WindowAnimation> buildFlexibleRotationSpringAnimation(Consumer<WindowAnimation> consumer, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        SurfaceControl.Transaction transactionAcquire;
        this.mTmpRotationChangeMatrix = new Matrix();
        this.mTmpRotationChangeFloats = new float[9];
        this.mTmpCalculateMatrix = new Matrix();
        this.mTmpCalculateRect = new RectF();
        this.mTmpTranslation = new float[2];
        this.mTmpTargetVisibleBounds = new Rect();
        int iWidth = this.mStartVisibleBounds.width();
        int iHeight = this.mStartVisibleBounds.height();
        int iWidth2 = this.mEndVisibleBounds.width();
        int iHeight2 = this.mEndVisibleBounds.height();
        if (iWidth == 0 || iHeight == 0 || iWidth2 == 0 || iHeight2 == 0) {
            LogUtils.w(TAG, "buildFlexibleRotationSpringAnimation error, startVisBounds or endVisBounds is 0");
            return Optional.empty();
        }
        this.mMultiSpringAnimation = new MultiSpringAnimation();
        SurfaceAnimValueHolder surfaceAnimValueHolder = new SurfaceAnimValueHolder();
        setMultiSpringHolder(surfaceAnimValueHolder);
        if (surfaceAnimValueHolder.getPropertys() == null || surfaceAnimValueHolder.getPropertys().isEmpty()) {
            LogUtils.w(TAG, "buildFlexibleRotationSpringAnimation error, holder.getPropertys() is empty");
            return Optional.empty();
        }
        HashSet<SurfaceAnimValueHolder.SurfaceProperty> propertys = surfaceAnimValueHolder.getPropertys();
        OplusFlexibleRotationAnimation$$ExternalSyntheticLambda2 oplusFlexibleRotationAnimation$$ExternalSyntheticLambda2 = new OplusFlexibleRotationAnimation$$ExternalSyntheticLambda2();
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda2.f$0 = this;
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda2.f$1 = surfaceAnimValueHolder;
        VarHandle.storeStoreFence();
        propertys.forEach(oplusFlexibleRotationAnimation$$ExternalSyntheticLambda2);
        if (this.mHasValidSnapshotLayer) {
            computeRotateAnimationMatrix(this.mTmpRotationChangeMatrix, this.mStartRotationDeg, (int) this.mStartTransX, (int) this.mStartTransY, this.mStartScale);
            this.mTmpRotationChangeMatrix.getValues(this.mTmpRotationChangeFloats);
            int iIndexOf = this.mInfo.getChanges().indexOf(this.mChange);
            int i = iIndexOf >= 0 ? Integer.MAX_VALUE - (iIndexOf * 2) : Integer.MAX_VALUE;
            transaction.show(this.mSnapshotLayer).setMatrix(this.mSnapshotLayer, this.mTmpRotationChangeMatrix, this.mTmpRotationChangeFloats).setWindowCrop(this.mSnapshotLayer, this.mStartWidth, this.mStartHeight).setAlpha(this.mSnapshotLayer, this.mTaskAlpha).setAlpha(this.mSurfaceControl, 0.0f).setLayer(this.mSnapshotLayer, i).setLayer(this.mSurfaceControl, i - 1);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, this.mSnapshotLayer, surfaceAnimValueHolder.getCornerRadius());
            transaction2.setAlpha(this.mSurfaceControl, this.mTaskAlpha);
        } else {
            LogUtils.d(TAG, "screenshotLayer error while screenshotLayer = " + this.mSnapshotLayer);
        }
        TransactionPool transactionPool = this.mTransactionPool;
        if (transactionPool == null) {
            transactionAcquire = new SurfaceControl.Transaction();
            transactionAcquire.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        } else {
            transactionAcquire = transactionPool.acquire();
        }
        SurfaceControl.Transaction transaction3 = transactionAcquire;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(PLACEHOLDER_ANIMATOR_DURATION);
        WindowAnimation windowAnimation = new WindowAnimation(this.mChange, this.mCornerRadius, null, valueAnimatorOfFloat);
        startFlexibleRotationMultiSpringAnimation(windowAnimation, surfaceAnimValueHolder, valueAnimatorOfFloat, consumer, transaction3);
        LogUtils.d(TAG, "buildFlexibleRotationSpringAnimation.");
        return Optional.of(windowAnimation);
    }

    private void calculateTranslationForBounds(Rect rect, int i, int i2, float f, float f2, float[] fArr) {
        this.mTmpCalculateMatrix.reset();
        this.mTmpCalculateMatrix.postScale(f, f);
        this.mTmpCalculateMatrix.postRotate(f2);
        this.mTmpCalculateRect.set(0.0f, 0.0f, i, i2);
        this.mTmpCalculateMatrix.mapRect(this.mTmpCalculateRect);
        float f3 = rect.left;
        RectF rectF = this.mTmpCalculateRect;
        fArr[0] = f3 - rectF.left;
        fArr[1] = rect.top - rectF.top;
    }

    private float clamp(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f3, f));
    }

    private void computeRotateAnimationMatrix(Matrix matrix, float f, int i, int i2, float f2) {
        matrix.reset();
        matrix.postScale(f2, f2);
        matrix.postRotate(f);
        matrix.postTranslate(i, i2);
    }

    private void computeVisibleBounds(float f, int i, int i2, float f2, int i3, int i4) {
        if (this.mTmpTargetVisibleBounds == null) {
            this.mTmpTargetVisibleBounds = new Rect();
        }
        this.mTmpCalculateMatrix.reset();
        this.mTmpCalculateMatrix.postScale(f2, f2);
        this.mTmpCalculateMatrix.postRotate(f);
        this.mTmpCalculateMatrix.postTranslate(i, i2);
        this.mTmpCalculateRect.set(0.0f, 0.0f, i3, i4);
        this.mTmpCalculateMatrix.mapRect(this.mTmpCalculateRect);
        this.mTmpTargetVisibleBounds.set(Math.round(this.mTmpCalculateRect.left), Math.round(this.mTmpCalculateRect.top), Math.round(this.mTmpCalculateRect.right), Math.round(this.mTmpCalculateRect.bottom));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void forceEndSpringAnimation() {
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        if (multiSpringAnimation == null || !multiSpringAnimation.isRunning()) {
            return;
        }
        this.mMultiSpringAnimation.skipToEnd();
    }

    private AnimatorListenerAdapter getAnimatorListenerAdapter(final ValueAnimator valueAnimator, final SurfaceControl.Transaction transaction) {
        return new AnimatorListenerAdapter() { // from class: com.android.wm.shell.transition.OplusFlexibleRotationAnimation.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                LogUtils.i(OplusFlexibleRotationAnimation.TAG, " placeholder onAnimationCancel.");
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LogUtils.i(OplusFlexibleRotationAnimation.TAG, " placeholder onAnimationEnd mSpringAnimationFinished=" + OplusFlexibleRotationAnimation.this.mSpringAnimationFinished);
                super.onAnimationEnd(animator);
                if (animator != valueAnimator || OplusFlexibleRotationAnimation.this.mSpringAnimationFinished) {
                    return;
                }
                OplusFlexibleRotationAnimation.this.forceEndSpringAnimation();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                LogUtils.i(OplusFlexibleRotationAnimation.TAG, " placeholder onAnimationStart.");
                super.onAnimationStart(animator);
                OplusFlexibleRotationAnimation oplusFlexibleRotationAnimation = OplusFlexibleRotationAnimation.this;
                if (oplusFlexibleRotationAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationAnimation.mSurfaceControl)) {
                    transaction.show(OplusFlexibleRotationAnimation.this.mSurfaceControl);
                }
                OplusFlexibleRotationAnimation.this.startSpringAnimation();
            }
        };
    }

    private TransitionInfo.Change getDisplayRotationChange(TransitionInfo.Change change) {
        TransitionInfo transitionInfo = this.mInfo;
        if (transitionInfo == null || transitionInfo.getChanges() == null || !FlexibleTaskTransitionUtils.isForceFlexibleSeamlessTransition(this.mInfo)) {
            return null;
        }
        int endDisplayId = change.getEndDisplayId();
        for (TransitionInfo.Change change2 : this.mInfo.getChanges()) {
            if (change2.hasFlags(32) && change2.getStartRotation() != change2.getEndRotation() && change2.getEndDisplayId() == endDisplayId) {
                return change2;
            }
        }
        return null;
    }

    private MultiSpringAnimation.OnMultiAnimationUpdateListener getOnMultiAnimationUpdateListener(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceControl.Transaction transaction) {
        OplusFlexibleRotationAnimation$$ExternalSyntheticLambda1 oplusFlexibleRotationAnimation$$ExternalSyntheticLambda1 = new OplusFlexibleRotationAnimation$$ExternalSyntheticLambda1();
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda1.f$0 = this;
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda1.f$1 = surfaceAnimValueHolder;
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda1.f$2 = transaction;
        VarHandle.storeStoreFence();
        return oplusFlexibleRotationAnimation$$ExternalSyntheticLambda1;
    }

    private float getStartRotationForDelta() {
        int i = this.mDeltaRotation;
        if (i != 1) {
            return i != 2 ? i != 3 ? 0.0f : 90.0f : STIFFNESS_FOR_ROTATION_CORP;
        }
        return -90.0f;
    }

    private TransitionInfo.Change getTDAChange(TransitionInfo.Change change) {
        WindowContainerToken parent = change.getParent();
        if (parent == null) {
            LogUtils.w(TAG, " not found tda by this change:" + change);
            return null;
        }
        TransitionInfo.Change change2 = this.mInfo.getChange(parent);
        if (change2 != null && (change2.hasFlags(32) || isDefaultTaskDisplayArea(change2))) {
            return change2;
        }
        LogUtils.w(TAG, " not valid parentChange:" + change2);
        return null;
    }

    private boolean isDefaultTaskDisplayArea(TransitionInfo.Change change) {
        SurfaceControl leash = change.getLeash();
        return leash != null && leash.toString().contains(DTA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFlexibleSurfacesValid(SurfaceControl surfaceControl) {
        return surfaceControl != null && surfaceControl.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildFlexibleRotationSpringAnimation$0(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceAnimValueHolder.SurfaceProperty surfaceProperty) {
        this.mMultiSpringAnimation.addSpringHolder(new OplusSpringHolder(surfaceAnimValueHolder, surfaceProperty));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getOnMultiAnimationUpdateListener$2(SurfaceAnimValueHolder surfaceAnimValueHolder, SurfaceControl.Transaction transaction, MultiSpringAnimation multiSpringAnimation) {
        float fMax;
        float f;
        int i;
        int i2;
        OplusFlexibleRotationAnimation oplusFlexibleRotationAnimation = this;
        if ((!oplusFlexibleRotationAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationAnimation.mSurfaceControl) || (oplusFlexibleRotationAnimation.mHasValidSnapshotLayer && !oplusFlexibleRotationAnimation.isFlexibleSurfacesValid(oplusFlexibleRotationAnimation.mSnapshotLayer))) && oplusFlexibleRotationAnimation.mMultiSpringAnimation.isRunning()) {
            LogUtils.w(TAG, "startFlexibleRotationMultiSpringAnimation need force end anim because surface has release.");
            oplusFlexibleRotationAnimation.mMultiSpringAnimation.cancel();
            return;
        }
        int crop = (int) surfaceAnimValueHolder.getCrop();
        int cropH = (int) surfaceAnimValueHolder.getCropH();
        float scale = surfaceAnimValueHolder.getScale();
        if (crop <= 0 || cropH <= 0 || scale <= 0.0f) {
            return;
        }
        int x = (int) surfaceAnimValueHolder.getX();
        int y = (int) surfaceAnimValueHolder.getY();
        float rotation = surfaceAnimValueHolder.getRotation();
        float cornerRadius = surfaceAnimValueHolder.getCornerRadius();
        float fClamp = oplusFlexibleRotationAnimation.clamp(surfaceAnimValueHolder.getAlpha(), 0.0f, 1.0f);
        float f2 = oplusFlexibleRotationAnimation.mTaskAlpha;
        if (oplusFlexibleRotationAnimation.mHasValidSnapshotLayer) {
            float f3 = 1.0f - fClamp;
            if (f3 > 0.00390625f) {
                f2 = (f2 - fClamp) / f3;
            }
            fMax = Math.max(0.0f, Math.min(1.0f, f2));
            oplusFlexibleRotationAnimation.computeRotateAnimationMatrix(oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix, rotation, x, y, scale);
            rotation = rotation;
            x = x;
            y = y;
            scale = scale;
            oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix.getValues(oplusFlexibleRotationAnimation.mTmpRotationChangeFloats);
            transaction.setMatrix(oplusFlexibleRotationAnimation.mSnapshotLayer, oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix, oplusFlexibleRotationAnimation.mTmpRotationChangeFloats).setWindowCrop(oplusFlexibleRotationAnimation.mSnapshotLayer, crop, cropH).setAlpha(oplusFlexibleRotationAnimation.mSnapshotLayer, fClamp);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, oplusFlexibleRotationAnimation.mSnapshotLayer, cornerRadius);
        } else {
            fMax = f2;
        }
        float f4 = crop * scale;
        float f5 = cropH * scale;
        float fMax2 = Math.max(f4 / oplusFlexibleRotationAnimation.mEndWidth, f5 / oplusFlexibleRotationAnimation.mEndHeight);
        if (fMax2 > 0.0f) {
            int iMin = Math.min(oplusFlexibleRotationAnimation.mEndWidth, Math.max(1, Math.round(f4 / fMax2)));
            int iMin2 = Math.min(oplusFlexibleRotationAnimation.mEndHeight, Math.max(1, Math.round(f5 / fMax2)));
            if (oplusFlexibleRotationAnimation.mHasValidSnapshotLayer) {
                oplusFlexibleRotationAnimation.computeVisibleBounds(rotation, x, y, scale, crop, cropH);
                oplusFlexibleRotationAnimation = this;
                i = iMin;
                i2 = iMin2;
                f = fMax2;
            } else {
                f = fMax2;
                oplusFlexibleRotationAnimation.computeVisibleBounds(rotation, x, y, f, iMin, iMin2);
                i = iMin;
                i2 = iMin2;
            }
            float f6 = rotation;
            oplusFlexibleRotationAnimation.calculateTranslationForBounds(oplusFlexibleRotationAnimation.mTmpTargetVisibleBounds, i, i2, f, f6, oplusFlexibleRotationAnimation.mTmpTranslation);
            int i3 = i;
            int i4 = i2;
            Matrix matrix = oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix;
            float[] fArr = oplusFlexibleRotationAnimation.mTmpTranslation;
            oplusFlexibleRotationAnimation.computeRotateAnimationMatrix(matrix, f6, (int) fArr[0], (int) fArr[1], f);
            oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix.getValues(oplusFlexibleRotationAnimation.mTmpRotationChangeFloats);
            transaction.show(oplusFlexibleRotationAnimation.mSurfaceControl).setAlpha(oplusFlexibleRotationAnimation.mSurfaceControl, fMax).setMatrix(oplusFlexibleRotationAnimation.mSurfaceControl, oplusFlexibleRotationAnimation.mTmpRotationChangeMatrix, oplusFlexibleRotationAnimation.mTmpRotationChangeFloats).setWindowCrop(oplusFlexibleRotationAnimation.mSurfaceControl, i3, i4);
            FlexibleTaskTransitionUtils.setSmoothCornerRadius(transaction, oplusFlexibleRotationAnimation.mSurfaceControl, cornerRadius);
        }
        transaction.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFlexibleRotationMultiSpringAnimation$1(MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener, Runnable runnable, MultiSpringAnimation multiSpringAnimation, boolean z) {
        StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m(" mMultiSpringAnimation end, canceled=", " ,mSpringAnimationFinished=", z);
        sbM.append(this.mSpringAnimationFinished);
        LogUtils.i(TAG, sbM.toString());
        if (this.mSpringAnimationFinished) {
            return;
        }
        this.mSpringAnimationFinished = true;
        this.mMultiSpringAnimation.removeUpdateListener(onMultiAnimationUpdateListener);
        runnable.run();
    }

    private SurfaceControl resolveAnimParentLeash(TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl surfaceControl, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        if (isDefaultTaskDisplayArea(change2) && isFlexibleSurfacesValid(change2.getLeash())) {
            this.mAttachedToTaskDisplayArea = true;
            return change2.getLeash();
        }
        if (rootTaskDisplayAreaOrganizer != null && change.getTaskInfo() != null) {
            SurfaceControl displayAreaLeash = rootTaskDisplayAreaOrganizer.getDisplayAreaLeash(change.getTaskInfo().displayId);
            if (isFlexibleSurfacesValid(displayAreaLeash)) {
                this.mAttachedToTaskDisplayArea = true;
                return displayAreaLeash;
            }
        }
        this.mAttachedToTaskDisplayArea = false;
        LogUtils.w(TAG, " no valid tda leash, fallback to rootLeash:" + surfaceControl + " ,parentChange:" + change2);
        return surfaceControl;
    }

    private void scaleBoundsWithFixLeftTop(float f, Rect rect) {
        int i = rect.left;
        int i2 = rect.top;
        rect.scale(f);
        rect.offsetTo(i, i2);
    }

    private void setMultiSpringHolder(SurfaceAnimValueHolder surfaceAnimValueHolder) {
        float startRotationForDelta = getStartRotationForDelta();
        calculateTranslationForBounds(this.mStartVisibleBounds, this.mStartWidth, this.mStartHeight, this.mStartScale, startRotationForDelta, this.mTmpTranslation);
        float[] fArr = this.mTmpTranslation;
        float f = fArr[0];
        float f2 = fArr[1];
        calculateTranslationForBounds(this.mEndVisibleBounds, this.mEndWidth, this.mEndHeight, this.mEndScale, 0.0f, fArr);
        float[] fArr2 = this.mTmpTranslation;
        float f3 = fArr2[0];
        float f4 = fArr2[1];
        this.mStartRotationDeg = startRotationForDelta;
        this.mStartTransX = f;
        this.mStartTransY = f2;
        float f5 = OplusFlexibleTaskRotationController.getInstance().getAnimSpeed() == 0 ? SPRING_ANIM_PARAMETER_STIFFNESS_PROP_ENHANCE : SPRING_ANIM_PARAMETER_STIFFNESS_PROP_MODERATE;
        float f6 = f5 * 200.0f;
        float f7 = STIFFNESS_FOR_ROTATION_CORP * f5;
        float f8 = f5 * STIFFNESS_FOR_ROTATION_RADIUS;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("dampingRatioForRotation=", 0.957f, ", stiffnessForRotationXY=", f6, ", stiffnessForRotationCorp=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f7, ", stiffnessForRotationRadius=", f8, ", startRotation=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, startRotationForDelta, ", startX=", f, ", startY=");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f2, ", endX=", f3, ", endY=");
        sbM.append(f4);
        LogUtils.d(TAG, sbM.toString());
        surfaceAnimValueHolder.setX(f, f3).setXSpringForce(0.957f, f6, 0.0f).setXMinimumVisibleChange(0.1f);
        surfaceAnimValueHolder.setY(f2, f4).setYSpringForce(0.957f, f6, 0.0f).setYMinimumVisibleChange(0.1f);
        surfaceAnimValueHolder.setCrop(this.mStartWidth, this.mEndWidth).setCropSpringForce(0.957f, f7, 0.0f, 0.1f);
        surfaceAnimValueHolder.setCropH(this.mStartHeight, this.mEndHeight).setCropHSpringForce(0.957f, f7, 0.0f, 0.1f);
        surfaceAnimValueHolder.setScale(this.mStartScale, this.mEndScale).setScaleSpringForce(0.957f, f7, 0.0f).setScaleMinimumVisibleChange(0.002f);
        surfaceAnimValueHolder.setRotation(startRotationForDelta, 0.0f).setRotationSpringForce(0.957f, f6, 0.0f).setRotationMinimumVisibleChange(0.1f);
        float f9 = this.mCornerRadius;
        surfaceAnimValueHolder.setCornerRadius(f9, f9).setCornerRadiusSpringForce(1.0f, f8, 0.0f).setCornerRadiusMinimumVisibleChange(0.002f);
        surfaceAnimValueHolder.setAlpha(this.mTaskAlpha, 0.0f).setAlphaSpringForce(1.0f, 200.0f, 0.0f).setAlphaMinimumVisibleChange(0.00390625f);
        surfaceAnimValueHolder.initialize();
    }

    private void startFlexibleRotationMultiSpringAnimation(WindowAnimation windowAnimation, SurfaceAnimValueHolder surfaceAnimValueHolder, ValueAnimator valueAnimator, Consumer<WindowAnimation> consumer, SurfaceControl.Transaction transaction) {
        MultiSpringAnimation.OnMultiAnimationUpdateListener onMultiAnimationUpdateListener = getOnMultiAnimationUpdateListener(surfaceAnimValueHolder, transaction);
        this.mMultiSpringAnimation.addUpdateListener(onMultiAnimationUpdateListener);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(valueAnimator, transaction, consumer, windowAnimation);
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        OplusFlexibleRotationAnimation$$ExternalSyntheticLambda0 oplusFlexibleRotationAnimation$$ExternalSyntheticLambda0 = new OplusFlexibleRotationAnimation$$ExternalSyntheticLambda0();
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda0.f$0 = this;
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda0.f$1 = onMultiAnimationUpdateListener;
        oplusFlexibleRotationAnimation$$ExternalSyntheticLambda0.f$2 = anonymousClass1;
        VarHandle.storeStoreFence();
        multiSpringAnimation.addEndListener(oplusFlexibleRotationAnimation$$ExternalSyntheticLambda0);
        valueAnimator.addListener(getAnimatorListenerAdapter(valueAnimator, transaction));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSpringAnimation() {
        if (this.mSpringAnimationStarted || this.mSpringAnimationFinished) {
            LogUtils.d(TAG, "startSpringAnimation has started or has finished.");
            return;
        }
        this.mSpringAnimationStarted = true;
        MultiSpringAnimation multiSpringAnimation = this.mMultiSpringAnimation;
        if (multiSpringAnimation == null || multiSpringAnimation.isRunning()) {
            return;
        }
        this.mMultiSpringAnimation.start();
    }

    public Optional<WindowAnimation> buildAnimation(@NonNull Consumer<WindowAnimation> consumer, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!this.mInitialized) {
            LogUtils.w(TAG, " buildAnimation not init.");
            return Optional.empty();
        }
        if (this.mSnapshotLayer == null) {
            LogUtils.w(TAG, " buildAnimation no snapshot layer.");
        }
        return buildFlexibleRotationSpringAnimation(consumer, transaction, transaction2);
    }

    public Rect getFlexibleTaskVisibleBounds(float f, Rect rect) {
        Rect rect2 = new Rect(rect);
        scaleBoundsWithFixLeftTop(f, rect2);
        return rect2;
    }
}
