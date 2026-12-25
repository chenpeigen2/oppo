package com.android.wm.shell.back;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.BackEvent;
import android.window.BackMotionEvent;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class CrossBackAnimationExt {
    public static final String BACKGROUND_COLOR = "#FFFFFFFF";
    public static final String BACKGROUND_COLOR_NIGHT = "#FF000000";
    private static final float CANCEL_CORNER_RADIUS_OFFSET = 30.0f;
    private static final float DEFAULT_ALPHA_VALUE = 0.5f;
    private static final float DEFAULT_FLING_VELOCITY = 120.0f;
    private static final float DRAG_CANCEL_STIFFNESS_VALUE = 450.0f;
    private static final float DRAG_STIFFNESS_VALUE = 5000.0f;
    private static final float DROP_STIFFNESS_VALUE = 400.0f;
    private static final float FLING_SPRING_RATION = 1.0f;
    private static final float MAX_FLING_VELOCITY = 10000.0f;
    public static final int MAX_NOTIFY_SF_ANIMATION = 1000;
    public static final boolean NEED_OPEN_PREDICTIVE_BACK = true;
    public static final String PKG_CAMERA = "com.oplus.camera";
    private static final float PROGRESS_MIN_SCRIM_ALPHA = 0.075f;
    public static final String TAG = "CrossBackAnimationExt";
    private String mClosingPackageName;
    private Context mContext;
    private float mCornerRadius;
    private Runnable mFinishAnimation;
    private SpringAnimation mFlingCancelProgressAnimation;
    private SpringAnimation mFlingCommitAnimation;
    private SpringAnimation mFlingProgressAnimation;
    private Handler mHandler;
    private SurfaceControl mScrimLayer;
    private SurfaceControl.Transaction mTransaction;
    public static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final Set<String> SPECIAL_CORNER_RADIUS_PACKAGES = new HashSet(Arrays.asList("com.oplus.ota", "com.oplus.gesture"));
    private static final CopyOnWriteArrayList<WeakReference<CrossBackAnimationExt>> sExtInstances = new CopyOnWriteArrayList<>();
    private final ProgressVelocityTracker mVelocityTracker = new ProgressVelocityTracker();
    private boolean mIsCancel = false;
    private boolean mRealInvoked = false;
    private boolean mIsRightEdge = false;
    private float mCurrentTouchPos = 0.0f;
    private float mCurrentOpeningPos = 0.0f;
    private float mCurrentClosingSpringPos = 0.0f;
    private float mFlingProgressAnimClosingStartPos = 0.0f;
    private float mFlingCancelAnimClosingStartPos = 0.0f;
    private float mCurrentOpenSpringPos = 0.0f;
    private float mCurrentOpenAlpha = 1.0f;
    private float mLastOpenScrimAlpha = 0.0f;
    private RectF mCurrentClosingRect = new RectF();
    private Rect mStartTaskRect = new Rect();
    private PointF mTempPoint = new PointF();
    private float mOpeningContinuePosition = 0.0f;
    private float mClosingContinuePosition = 0.0f;
    private float mOpeningContinueAlpha = 0.0f;
    private float mClosingContinueAlpha = 0.0f;
    private SurfaceControl mOpeningContinueLeash = null;
    private SurfaceControl mClosingContinueLeash = null;
    private float mBackStartTouchX = 0.0f;

    public CrossBackAnimationExt(Context context, SurfaceControl.Transaction transaction, Handler handler, Runnable runnable) {
        this.mCornerRadius = 0.0f;
        this.mTransaction = transaction;
        this.mContext = context;
        this.mHandler = handler;
        this.mFinishAnimation = runnable;
        sExtInstances.add(new WeakReference<>(this));
        this.mCornerRadius = AdaptiveSmoothShellAnimManager.getInstance().getWindowCornerRadiusForPredictBack();
    }

    private void applyTransaction() {
        this.mTransaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        this.mTransaction.apply();
    }

    private void applyTransformClosingTarget(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        Rect rect = this.mStartTaskRect;
        float fWidth = this.mTempPoint.x;
        if (!this.mIsCancel) {
            float f = this.mClosingContinuePosition;
            if (f > 0.0f) {
                fWidth += f - this.mBackStartTouchX;
                if (fWidth > rect.width()) {
                    fWidth = this.mStartTaskRect.width();
                }
            }
        }
        this.mCurrentClosingSpringPos = fWidth;
        this.mCurrentClosingRect.set(fWidth, 0.0f, rect.right + fWidth, rect.bottom);
        float fMax = this.mCornerRadius;
        if (this.mIsCancel) {
            if (SPECIAL_CORNER_RADIUS_PACKAGES.contains(this.mClosingPackageName)) {
                fMax = Math.max(0.0f, fMax - CANCEL_CORNER_RADIUS_OFFSET);
            }
            if (DEBUG) {
                Log.d(TAG, "applyTransformClosingTarget: adjust cornerRadius for cancel, cornerRadius=" + fMax);
            }
        }
        this.mTransaction.setCrop(surfaceControl, rect).setPosition(surfaceControl, fWidth, 0.0f).setCornerRadius(surfaceControl, fMax);
    }

    private void applyTransformForCommitClosingTarget(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f = this.mTempPoint.x;
        float fMax = this.mCornerRadius;
        if (this.mIsCancel) {
            if (SPECIAL_CORNER_RADIUS_PACKAGES.contains(this.mClosingPackageName)) {
                fMax = Math.max(0.0f, fMax - CANCEL_CORNER_RADIUS_OFFSET);
            }
            if (DEBUG) {
                Log.d(TAG, "applyTransformForCommitClosingTarget: adjust cornerRadius for cancel, cornerRadius=" + fMax);
            }
        }
        this.mTransaction.setPosition(surfaceControl, f, 0.0f).setCornerRadius(surfaceControl, fMax);
    }

    private void applyTransformForCommitOpeningTarget(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f = (-(this.mStartTaskRect.width() - this.mTempPoint.x)) / 4.0f;
        int i = this.mStartTaskRect.left;
        if (f > i) {
            f = i;
        }
        this.mCurrentOpenSpringPos = f;
        this.mTransaction.setPosition(surfaceControl, f, 0.0f);
    }

    private void applyTransformForCommitOpeningTargetScrimAlpha(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f = this.mTempPoint.x;
        float fWidth = 0.5f - ((f / this.mStartTaskRect.width()) * 0.5f);
        float f2 = this.mCurrentOpenAlpha;
        if (fWidth > f2) {
            fWidth = f2;
        }
        if (this.mLastOpenScrimAlpha > 0.0f) {
            float fWidth2 = (f - this.mCurrentClosingSpringPos) / (this.mStartTaskRect.width() - this.mCurrentClosingSpringPos);
            fWidth = this.mLastOpenScrimAlpha;
            float f3 = fWidth - (fWidth2 * fWidth);
            if (f3 <= fWidth) {
                fWidth = f3;
            }
        }
        this.mTransaction.setAlpha(surfaceControl, fWidth);
    }

    private void applyTransformForOpeningTarget(SurfaceControl surfaceControl) {
        float f;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f2 = this.mCurrentTouchPos;
        float f3 = this.mCurrentClosingSpringPos;
        if (MathUtils.abs(this.mOpeningContinuePosition) > 0.0f) {
            f = -(MathUtils.abs(this.mOpeningContinuePosition) - ((f2 - this.mBackStartTouchX) / 4.0f));
        } else {
            f = (-(this.mStartTaskRect.width() - f3)) / 4.0f;
        }
        int i = this.mStartTaskRect.left;
        if (f > i) {
            f = i;
        }
        this.mCurrentOpenSpringPos = f;
        this.mTransaction.setPosition(surfaceControl, f, 0.0f);
        this.mTransaction.setAlpha(surfaceControl, 1.0f);
    }

    private void applyTransformForOpeningTargetCancelScrim(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mTransaction.setAlpha(surfaceControl, DrawerArrowDrawable$$ExternalSyntheticOutline0.m(0.5f, this.mCurrentOpenAlpha, (0.0f - this.mTempPoint.x) / (this.mFlingCancelAnimClosingStartPos - 0.0f), 0.5f));
    }

    private void applyTransformForOpeningTargetScrim(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float f = this.mCurrentTouchPos;
        if (MathUtils.abs(this.mClosingContinuePosition) > 0.0f) {
            float f2 = this.mCurrentClosingSpringPos;
            float f3 = this.mFlingProgressAnimClosingStartPos;
            float f4 = this.mOpeningContinueAlpha;
            if (f2 >= f3) {
                this.mCurrentOpenAlpha = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, this.mOpeningContinueAlpha, (f3 - f2) / (this.mStartTaskRect.width() - this.mFlingProgressAnimClosingStartPos), 1.0f - f4);
            } else {
                this.mCurrentOpenAlpha = ((0.5f - (1.0f - f4)) * ((f3 - f2) / (f3 - 0.0f))) + (1.0f - f4);
            }
        } else {
            this.mCurrentOpenAlpha = 0.5f - ((f / this.mStartTaskRect.width()) * 0.5f);
        }
        if (this.mClosingContinueLeash != null || this.mCurrentOpenAlpha >= PROGRESS_MIN_SCRIM_ALPHA) {
            this.mTransaction.setAlpha(surfaceControl, this.mCurrentOpenAlpha);
        } else {
            this.mLastOpenScrimAlpha = PROGRESS_MIN_SCRIM_ALPHA;
        }
    }

    private void cancelAllCommitAnimations() {
        Iterator<WeakReference<CrossBackAnimationExt>> it = sExtInstances.iterator();
        while (it.hasNext()) {
            CrossBackAnimationExt crossBackAnimationExt = it.next().get();
            if (crossBackAnimationExt != null) {
                crossBackAnimationExt.cancelCommitAnimationIfRunning();
            }
            if (crossBackAnimationExt != null && !crossBackAnimationExt.equals(this)) {
                crossBackAnimationExt.finishAnimation();
            }
        }
    }

    private void cancelCommitAnimationIfRunning() {
        SpringAnimation springAnimation = this.mFlingCommitAnimation;
        if (springAnimation == null || !springAnimation.isRunning()) {
            return;
        }
        this.mFlingCommitAnimation.cancel();
        this.mFlingCommitAnimation = null;
        Log.d(TAG, "cancelCommitAnimationIfRunning, end previous mFlingCommitAnimation");
    }

    private void finishAnimation() {
        Log.d(TAG, " cross back animation finish! ");
        Handler handler = this.mHandler;
        if (handler != null) {
            if (handler.hasCallbacks(this.mFinishAnimation)) {
                this.mHandler.removeCallbacks(this.mFinishAnimation);
            }
            this.mHandler.post(this.mFinishAnimation);
        }
        this.mVelocityTracker.resetTracking();
        this.mTempPoint.set(0.0f, 0.0f);
        this.mIsCancel = false;
        this.mRealInvoked = false;
        this.mCurrentTouchPos = 0.0f;
        this.mCurrentOpeningPos = 0.0f;
        this.mCurrentOpenSpringPos = 0.0f;
        this.mCurrentClosingSpringPos = 0.0f;
        this.mLastOpenScrimAlpha = 0.0f;
        this.mFlingCancelAnimClosingStartPos = 0.0f;
        this.mFlingProgressAnimClosingStartPos = 0.0f;
        this.mClosingContinuePosition = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnCancelProgress$2(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, DynamicAnimation dynamicAnimation, float f, float f2) {
        if (this.mIsCancel) {
            PointF pointF = this.mTempPoint;
            pointF.set((int) f, pointF.y);
            applyTransformClosingTarget(surfaceControl);
            applyTransformForOpeningTarget(surfaceControl2);
            applyTransformForOpeningTargetCancelScrim(surfaceControl3);
            applyTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnCancelProgress$3(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        if (this.mIsCancel) {
            PointF pointF = this.mTempPoint;
            pointF.set((int) f, pointF.y);
            finishAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnCommit$4(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, DynamicAnimation dynamicAnimation, float f, float f2) {
        if (this.mRealInvoked) {
            PointF pointF = this.mTempPoint;
            pointF.set((int) f, pointF.y);
            applyTransformForCommitClosingTarget(surfaceControl);
            applyTransformForCommitOpeningTarget(surfaceControl2);
            applyTransformForCommitOpeningTargetScrimAlpha(this.mScrimLayer);
            applyTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnCommit$5(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        if (this.mRealInvoked) {
            PointF pointF = this.mTempPoint;
            pointF.set((int) f, pointF.y);
            finishAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnProgress$0(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, DynamicAnimation dynamicAnimation, float f, float f2) {
        PointF pointF = this.mTempPoint;
        pointF.set((int) f, pointF.y);
        if (this.mIsCancel) {
            return;
        }
        applyTransformClosingTarget(surfaceControl);
        applyTransformForOpeningTarget(surfaceControl2);
        applyTransformForOpeningTargetScrim(surfaceControl3);
        applyTransaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initSpringAnimationOnProgress$1(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        PointF pointF = this.mTempPoint;
        pointF.set((int) f, pointF.y);
    }

    public float ensureScrimLayerForContinue(RemoteAnimationTarget remoteAnimationTarget, float f, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl;
        if (remoteAnimationTarget != null && transaction != null) {
            float fFloatValue = ((Float) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinueAlpha", null, new Object[0])).floatValue();
            if (fFloatValue > 0.0f && fFloatValue <= 1.0f && (surfaceControl = remoteAnimationTarget.leash) != null && surfaceControl.isValid()) {
                Log.d(TAG, "ensureScrimLayerForContinue: openingContinueAlpha=" + fFloatValue);
                transaction.setAlpha(remoteAnimationTarget.leash, 1.0f);
                return 1.0f - fFloatValue;
            }
        }
        return f;
    }

    public void initBackAnimContinueStates(RemoteAnimationTarget remoteAnimationTarget) {
        ComponentName componentName;
        int i = remoteAnimationTarget.mode;
        if (i == 0) {
            this.mOpeningContinuePosition = ((Float) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinuePosition", null, new Object[0])).floatValue();
            this.mOpeningContinueAlpha = ((Float) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinueAlpha", null, new Object[0])).floatValue();
            this.mOpeningContinueLeash = (SurfaceControl) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinueLeash", null, new Object[0]);
        } else if (i == 1) {
            this.mClosingContinuePosition = ((Float) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinuePosition", null, new Object[0])).floatValue();
            this.mClosingContinueAlpha = ((Float) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinueAlpha", null, new Object[0])).floatValue();
            this.mClosingContinueLeash = (SurfaceControl) OplusTransitionReflectionHelper.methodInvokeOnExt(remoteAnimationTarget, "getBackAnimContinueLeash", null, new Object[0]);
            ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
            if (runningTaskInfo != null && (componentName = runningTaskInfo.baseActivity) != null) {
                this.mClosingPackageName = componentName.getPackageName();
            }
        }
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("initBackAnimContinueStates: openingContinuePosition=");
            sb.append(this.mOpeningContinuePosition);
            sb.append(", closingContinuePosition=");
            sb.append(this.mClosingContinuePosition);
            sb.append(", openingContinueAlpha=");
            sb.append(this.mOpeningContinueAlpha);
            sb.append(", closingContinueAlpha=");
            sb.append(this.mClosingContinueAlpha);
            sb.append(", openingContinueLeash=");
            sb.append(this.mOpeningContinueLeash);
            sb.append(", closingContinueLeash=");
            sb.append(this.mClosingContinueLeash);
            sb.append(", closingPackageName=");
            ExifInterface$$ExternalSyntheticOutline1.m(sb, this.mClosingPackageName, TAG);
        }
    }

    public void initBackStartTouchX(float f) {
        if (this.mIsRightEdge) {
            this.mBackStartTouchX = this.mStartTaskRect.width() - f;
        } else {
            this.mBackStartTouchX = f;
        }
    }

    public void initSpringAnimationOnCancelProgress(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3) {
        SpringAnimation springAnimation = this.mFlingCancelProgressAnimation;
        if (springAnimation == null || !springAnimation.isRunning()) {
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(DRAG_CANCEL_STIFFNESS_VALUE).setDampingRatio(1.0f);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mTempPoint.x));
            this.mFlingCancelProgressAnimation = springAnimation2;
            springAnimation2.setSpring(springForce);
            CrossBackAnimationExt$$ExternalSyntheticLambda0 crossBackAnimationExt$$ExternalSyntheticLambda0 = new CrossBackAnimationExt$$ExternalSyntheticLambda0(1);
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$0 = this;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$1 = surfaceControl;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$2 = surfaceControl2;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$3 = surfaceControl3;
            VarHandle.storeStoreFence();
            CrossBackAnimationExt$$ExternalSyntheticLambda1 crossBackAnimationExt$$ExternalSyntheticLambda1 = new CrossBackAnimationExt$$ExternalSyntheticLambda1(2);
            crossBackAnimationExt$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mFlingCancelProgressAnimation.addUpdateListener(crossBackAnimationExt$$ExternalSyntheticLambda0);
            this.mFlingCancelProgressAnimation.addEndListener(crossBackAnimationExt$$ExternalSyntheticLambda1);
        }
    }

    public void initSpringAnimationOnCommit(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, float f) {
        SpringAnimation springAnimation = this.mFlingCommitAnimation;
        if (springAnimation == null || !springAnimation.isRunning()) {
            float fMax = Math.max(DEFAULT_FLING_VELOCITY, Math.min(10000.0f, -this.mVelocityTracker.calculateVelocity()));
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(DROP_STIFFNESS_VALUE).setDampingRatio(1.0f);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mTempPoint.x));
            this.mFlingCommitAnimation = springAnimation2;
            springAnimation2.setStartVelocity(fMax);
            this.mFlingCommitAnimation.setSpring(springForce);
            CrossBackAnimationExt$$ExternalSyntheticLambda2 crossBackAnimationExt$$ExternalSyntheticLambda2 = new CrossBackAnimationExt$$ExternalSyntheticLambda2();
            crossBackAnimationExt$$ExternalSyntheticLambda2.f$0 = this;
            crossBackAnimationExt$$ExternalSyntheticLambda2.f$1 = surfaceControl;
            crossBackAnimationExt$$ExternalSyntheticLambda2.f$2 = surfaceControl2;
            VarHandle.storeStoreFence();
            CrossBackAnimationExt$$ExternalSyntheticLambda1 crossBackAnimationExt$$ExternalSyntheticLambda1 = new CrossBackAnimationExt$$ExternalSyntheticLambda1(1);
            crossBackAnimationExt$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mFlingCommitAnimation.addUpdateListener(crossBackAnimationExt$$ExternalSyntheticLambda2);
            this.mFlingCommitAnimation.addEndListener(crossBackAnimationExt$$ExternalSyntheticLambda1);
            this.mFlingCommitAnimation.setStartValue(this.mCurrentClosingSpringPos);
            this.mFlingCommitAnimation.animateToFinalPosition(this.mStartTaskRect.right);
            this.mFlingCommitAnimation.start();
        }
    }

    public void initSpringAnimationOnProgress(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3) {
        SpringAnimation springAnimation = this.mFlingProgressAnimation;
        if ((springAnimation == null || !springAnimation.isRunning()) && !this.mIsCancel) {
            cancelAllCommitAnimations();
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(DRAG_STIFFNESS_VALUE).setDampingRatio(1.0f);
            SpringAnimation springAnimation2 = new SpringAnimation(new FloatValueHolder(this.mTempPoint.x));
            this.mFlingProgressAnimation = springAnimation2;
            springAnimation2.setSpring(springForce);
            int i = 0;
            CrossBackAnimationExt$$ExternalSyntheticLambda0 crossBackAnimationExt$$ExternalSyntheticLambda0 = new CrossBackAnimationExt$$ExternalSyntheticLambda0(i);
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$0 = this;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$1 = surfaceControl;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$2 = surfaceControl2;
            crossBackAnimationExt$$ExternalSyntheticLambda0.f$3 = surfaceControl3;
            VarHandle.storeStoreFence();
            CrossBackAnimationExt$$ExternalSyntheticLambda1 crossBackAnimationExt$$ExternalSyntheticLambda1 = new CrossBackAnimationExt$$ExternalSyntheticLambda1(i);
            crossBackAnimationExt$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mFlingProgressAnimation.addUpdateListener(crossBackAnimationExt$$ExternalSyntheticLambda0);
            this.mFlingProgressAnimation.addEndListener(crossBackAnimationExt$$ExternalSyntheticLambda1);
            this.mFlingProgressAnimation.setStartValue(this.mCurrentTouchPos);
            this.mFlingProgressAnimation.animateToFinalPosition(this.mCurrentTouchPos);
            applyTransformClosingTarget(surfaceControl);
            applyTransformForOpeningTarget(surfaceControl2);
            if (this.mFlingProgressAnimClosingStartPos == 0.0f) {
                ChildHelper$$ExternalSyntheticOutline0.m(this.mCurrentClosingSpringPos, TAG, new StringBuilder("initSpringAnimationOnProgress: mFlingProgressAnimClosingStartPos = "));
                this.mFlingProgressAnimClosingStartPos = this.mCurrentClosingSpringPos;
            }
            applyTransformForOpeningTargetScrim(surfaceControl3);
            this.mFlingProgressAnimation.start();
        }
    }

    public boolean isDarkMode() {
        Context context = this.mContext;
        return context != null && (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public void onBackCancelled() {
        ChildHelper$$ExternalSyntheticOutline0.m(this.mCurrentClosingSpringPos, TAG, new StringBuilder("onBackCancelled, currentClosingSpringPos="));
        this.mIsCancel = true;
        SpringAnimation springAnimation = this.mFlingCancelProgressAnimation;
        if (springAnimation != null) {
            float f = this.mCurrentClosingSpringPos;
            this.mFlingCancelAnimClosingStartPos = f;
            springAnimation.setStartValue(f);
            this.mFlingCancelProgressAnimation.animateToFinalPosition(0.0f);
        }
    }

    public void onBackInvoked() {
        Log.d(TAG, " onBackInvoked ");
        this.mRealInvoked = true;
        SpringAnimation springAnimation = this.mFlingProgressAnimation;
        if (springAnimation != null) {
            boolean zCanSkipToEnd = springAnimation.canSkipToEnd();
            SpringAnimation springAnimation2 = this.mFlingProgressAnimation;
            if (zCanSkipToEnd) {
                springAnimation2.skipToEnd();
            } else {
                springAnimation2.cancel();
            }
        }
    }

    public void onBackProgressed(BackMotionEvent backMotionEvent) {
    }

    public void onBackStarted(BackMotionEvent backMotionEvent) {
        Context context = this.mContext;
        if (context != null) {
            this.mStartTaskRect.set(context.getResources().getConfiguration().windowConfiguration.getBounds());
        }
        this.mIsCancel = false;
        this.mRealInvoked = false;
        boolean z = backMotionEvent.getSwipeEdge() == 1;
        this.mIsRightEdge = z;
        this.mTempPoint.set(!z ? backMotionEvent.getTouchX() : this.mStartTaskRect.width() - backMotionEvent.getTouchX(), 0.0f);
        this.mLastOpenScrimAlpha = 0.0f;
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mFinishAnimation);
        }
        Log.d(TAG, "back start, StartTaskRect" + this.mStartTaskRect + ", is right edge :" + this.mIsRightEdge + "  DEFAULT_ALPHA_VALUE: 0.5");
    }

    public void onGestureCommitted(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, float f) {
        initSpringAnimationOnCommit(surfaceControl, surfaceControl2, f);
    }

    public boolean shouldHookGetBackGroundColor(RemoteAnimationTarget remoteAnimationTarget) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        Intent intent;
        return remoteAnimationTarget == null || (runningTaskInfo = remoteAnimationTarget.taskInfo) == null || (intent = runningTaskInfo.baseIntent) == null || intent.getComponent() == null || !PKG_CAMERA.equals(remoteAnimationTarget.taskInfo.baseIntent.getComponent().getPackageName());
    }

    public void updateGestureBackProgress(BackEvent backEvent, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3) {
        this.mVelocityTracker.addPosition(backEvent.getFrameTimeMillis(), backEvent.getTouchX());
        this.mScrimLayer = surfaceControl3;
        this.mCurrentTouchPos = !this.mIsRightEdge ? backEvent.getTouchX() : this.mStartTaskRect.width() - backEvent.getTouchX();
        initSpringAnimationOnProgress(surfaceControl, surfaceControl2, surfaceControl3);
        initSpringAnimationOnCancelProgress(surfaceControl, surfaceControl2, surfaceControl3);
        if (this.mIsCancel) {
            return;
        }
        this.mFlingProgressAnimation.animateToFinalPosition(this.mCurrentTouchPos);
    }
}
