package com.android.wm.shell.back;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.RemoteException;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.window.BackEvent;
import android.window.BackMotionEvent;
import android.window.BackProgressAnimator;
import android.window.IOnBackInvokedCallback;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.util.ShellPerformanceUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CrossTaskBackAnimation extends ShellBackAnimation {
    private static final int BACKGROUNDCOLOR = 4408122;
    private static final float DEFAULT_FLING_VELOCITY = 320.0f;
    private static final float FLING_SPRING_STIFFNESS = 320.0f;
    private static final float MAX_FLING_VELOCITY = 1000.0f;
    private static final float MAX_SCRIM_ALPHA_DARK = 0.8f;
    private static final float MAX_SCRIM_ALPHA_LIGHT = 0.2f;
    private static final float MIN_WINDOW_SCALE = 0.8f;
    private static final int POST_ANIMATION_DURATION_MS = 500;
    private static final float SPRING_SCALE = 100.0f;
    private CrossBackAnimationExt mBackAnimationExt;
    private final BackAnimationRunner mBackAnimationRunner;
    private boolean mBackInProgress;
    private final BackAnimationBackground mBackground;
    private RemoteAnimationTarget mClosingTarget;
    private final Context mContext;
    private float mCornerRadius;
    private RemoteAnimationTarget mEnteringTarget;
    private IRemoteAnimationFinishedCallback mFinishCallback;
    private float mGestureProgress;
    private float mInterWindowMargin;
    private boolean mIsRightEdge;
    private float mMaxScrimAlpha;
    private final FloatValueHolder mPostCommitFlingScale;
    private final SpringForce mPostCommitFlingSpring;
    private final BackProgressAnimator mProgressAnimator;
    private SurfaceControl mScrimLayer;
    private int mStatusbarHeight;
    private final PointF mTouchPos;
    private final SurfaceControl.Transaction mTransaction;
    private final ProgressVelocityTracker mVelocityTracker;
    private float mVerticalMargin;
    private final Rect mStartTaskRect = new Rect();
    private final Rect mClosingStartRect = new Rect();
    private final RectF mClosingCurrentRect = new RectF();
    private final Rect mEnteringStartRect = new Rect();
    private final RectF mEnteringCurrentRect = new RectF();
    private final PointF mInitialTouchPos = new PointF();
    private final Interpolator mPostAnimationInterpolator = Interpolators.EMPHASIZED;
    private final Interpolator mProgressInterpolator = Interpolators.BACK_GESTURE;
    private final Interpolator mVerticalMoveInterpolator = new DecelerateInterpolator();
    private final Matrix mTransformMatrix = new Matrix();
    private final float[] mTmpFloat9 = new float[9];

    public CrossTaskBackAnimation(Context context, BackAnimationBackground backAnimationBackground, @ShellMainThread Handler handler) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        this.mTransaction = transaction;
        int i = 0;
        this.mBackInProgress = false;
        this.mTouchPos = new PointF();
        this.mProgressAnimator = new BackProgressAnimator();
        this.mPostCommitFlingScale = new FloatValueHolder(SPRING_SCALE);
        this.mPostCommitFlingSpring = new SpringForce(SPRING_SCALE).setStiffness(320.0f).setDampingRatio(1.0f);
        this.mVelocityTracker = new ProgressVelocityTracker();
        this.mGestureProgress = 0.0f;
        this.mScrimLayer = null;
        this.mMaxScrimAlpha = 0.0f;
        this.mBackAnimationRunner = new BackAnimationRunner(new Callback(this, i), new Runner(this, i), context, 85, handler);
        this.mBackground = backAnimationBackground;
        this.mContext = context;
        loadResources();
        CrossTaskBackAnimation$$ExternalSyntheticLambda1 crossTaskBackAnimation$$ExternalSyntheticLambda1 = new CrossTaskBackAnimation$$ExternalSyntheticLambda1();
        crossTaskBackAnimation$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBackAnimationExt = new CrossBackAnimationExt(context, transaction, handler, crossTaskBackAnimation$$ExternalSyntheticLambda1);
    }

    private void applyFlingScale(RectF rectF) {
        float fMin = Math.min(this.mPostCommitFlingScale.getValue() / SPRING_SCALE, 1.0f);
        if (fMin >= 1.0f) {
            return;
        }
        CrossActivityBackAnimationKt.scaleCentered(rectF, fMin, rectF.right, (rectF.height() / 2.0f) + rectF.top);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyTransaction() {
        this.mTransaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        this.mTransaction.apply();
    }

    private void applyTransform(SurfaceControl surfaceControl, RectF rectF, float f) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        float fWidth = rectF.width() / this.mStartTaskRect.width();
        this.mTransformMatrix.reset();
        this.mTransformMatrix.setScale(fWidth, fWidth);
        this.mTransformMatrix.postTranslate(rectF.left, rectF.top);
        this.mTransaction.setMatrix(surfaceControl, this.mTransformMatrix, this.mTmpFloat9).setWindowCrop(surfaceControl, this.mStartTaskRect).setCornerRadius(surfaceControl, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAnimation() {
        RemoteAnimationTarget remoteAnimationTarget = this.mEnteringTarget;
        if (remoteAnimationTarget != null) {
            remoteAnimationTarget.leash.release();
            this.mEnteringTarget = null;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = this.mClosingTarget;
        if (remoteAnimationTarget2 != null) {
            remoteAnimationTarget2.leash.release();
            this.mClosingTarget = null;
        }
        BackAnimationBackground backAnimationBackground = this.mBackground;
        if (backAnimationBackground != null) {
            backAnimationBackground.removeBackground(this.mTransaction);
        }
        removeScrimLayer();
        applyTransaction();
        this.mBackInProgress = false;
        this.mTransformMatrix.reset();
        this.mClosingCurrentRect.setEmpty();
        this.mInitialTouchPos.set(0.0f, 0.0f);
        this.mGestureProgress = 0.0f;
        this.mVelocityTracker.resetTracking();
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mFinishCallback;
        if (iRemoteAnimationFinishedCallback != null) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException unused) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -4706434252374524577L, 0L, null);
                }
            }
            this.mFinishCallback = null;
        }
    }

    private float getInterpolatedProgress(float f) {
        return this.mProgressInterpolator.getInterpolation(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGestureCommitted$0(ValueAnimator valueAnimator) {
        RemoteAnimationTarget remoteAnimationTarget;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        RemoteAnimationTarget remoteAnimationTarget2 = this.mClosingTarget;
        if (remoteAnimationTarget2 == null || (remoteAnimationTarget = this.mEnteringTarget) == null) {
            return;
        }
        this.mBackAnimationExt.onGestureCommitted(remoteAnimationTarget2.leash, remoteAnimationTarget.leash, animatedFraction);
    }

    private void loadResources() {
        this.mCornerRadius = AdaptiveSmoothShellAnimManager.getInstance().getWindowCornerRadiusForPredictBack();
        this.mStatusbarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    private static float mapRange(float f, float f2, float f3) {
        return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f3, f2, f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGestureCommitted() {
        if (this.mEnteringTarget == null || this.mClosingTarget == null) {
            finishAnimation();
            return;
        }
        SpringAnimation spring = new SpringAnimation(this.mPostCommitFlingScale, SPRING_SCALE).setStartVelocity(Math.max(-1000.0f, Math.min(0.0f, this.mGestureProgress < 0.1f ? -320.0f : -this.mVelocityTracker.calculateVelocity()))).setStartValue(SPRING_SCALE).setMinimumVisibleChange(0.1f).setSpring(this.mPostCommitFlingSpring);
        spring.start();
        spring.doAnimationFrame(Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
        this.mEnteringCurrentRect.round(this.mEnteringStartRect);
        this.mClosingCurrentRect.round(this.mClosingStartRect);
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(500L);
        duration.setInterpolator(this.mPostAnimationInterpolator);
        CrossTaskBackAnimation$$ExternalSyntheticLambda0 crossTaskBackAnimation$$ExternalSyntheticLambda0 = new CrossTaskBackAnimation$$ExternalSyntheticLambda0();
        crossTaskBackAnimation$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        duration.addUpdateListener(crossTaskBackAnimation$$ExternalSyntheticLambda0);
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.back.CrossTaskBackAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onGestureProgress(@NonNull BackEvent backEvent) {
        if (!this.mBackInProgress) {
            this.mBackInProgress = true;
        }
        float progress = backEvent.getProgress();
        this.mTouchPos.set(backEvent.getTouchX(), backEvent.getTouchY());
        float interpolatedProgress = getInterpolatedProgress(progress);
        this.mVelocityTracker.addPosition(backEvent.getFrameTimeMillis(), SPRING_SCALE * interpolatedProgress);
        updateGestureBackProgress(interpolatedProgress, backEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startBackAnimation() throws Resources.NotFoundException {
        RemoteAnimationTarget remoteAnimationTarget;
        if (this.mEnteringTarget == null || (remoteAnimationTarget = this.mClosingTarget) == null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, 2843564892737714090L, 0L, null);
                return;
            }
            return;
        }
        this.mStartTaskRect.set(remoteAnimationTarget.windowConfiguration.getBounds());
        this.mStartTaskRect.offsetTo(0, 0);
        this.mContext.getResources().getInteger(R.integer.config_satellite_modem_image_switching_duration_millis);
        SplitScreenUtils.isLargeScreen(this.mContext.getResources());
        this.mStartTaskRect.inset(0, 0, 0, this.mClosingTarget.contentInsets.bottom);
        ensureScrimLayer();
        this.mBackground.ensureBackground(this.mClosingTarget.windowConfiguration.getBounds(), Color.parseColor(this.mBackAnimationExt.isDarkMode() ? CrossBackAnimationExt.BACKGROUND_COLOR_NIGHT : "#FFFFFFFF"), this.mTransaction, this.mStatusbarHeight, this.mClosingTarget.taskInfo.getDisplayId());
        this.mInterWindowMargin = this.mContext.getResources().getDimension(com.android.wm.shell.R.dimen.cross_task_back_inter_window_margin);
        this.mVerticalMargin = this.mContext.getResources().getDimension(com.android.wm.shell.R.dimen.cross_task_back_vertical_margin);
    }

    private void updateGestureBackProgress(float f, BackEvent backEvent) {
        if (this.mEnteringTarget == null || this.mClosingTarget == null) {
            return;
        }
        this.mGestureProgress = f;
        float touchY = backEvent.getTouchY();
        int iWidth = this.mStartTaskRect.width();
        int iHeight = this.mStartTaskRect.height();
        float fMapRange = mapRange(f, 1.0f, 0.8f);
        float f2 = iWidth;
        float f3 = fMapRange * f2;
        float f4 = iHeight;
        float f5 = fMapRange * f4;
        float f6 = touchY - this.mInitialTouchPos.y;
        float f7 = f4 / 2.0f;
        float f8 = f4 - f5;
        float fMax = (f8 * 0.5f) + (Math.max(0.0f, (f8 / 2.0f) - this.mVerticalMargin) * this.mVerticalMoveInterpolator.getInterpolation(Math.min(f7, Math.abs(f6)) / f7) * (f6 < 0.0f ? -1.0f : 1.0f));
        float fM = this.mIsRightEdge ? DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f3, 0.5f, f3) : f2 - (f * this.mVerticalMargin);
        float f9 = fM - f3;
        float f10 = f5 + fMax;
        this.mClosingCurrentRect.set(f9, fMax, fM, f10);
        RectF rectF = this.mEnteringCurrentRect;
        float f11 = this.mInterWindowMargin;
        rectF.set((f9 - f3) - f11, fMax, f9 - f11, f10);
        this.mBackAnimationExt.updateGestureBackProgress(backEvent, this.mClosingTarget.leash, this.mEnteringTarget.leash, this.mScrimLayer);
    }

    private void updatePostCommitClosingAnimation(float f) {
        Rect rect = this.mStartTaskRect;
        float fM$1 = Cam$$ExternalSyntheticOutline0.m$1(rect.width(), 0.19999999f, 2.0f, rect.left);
        Rect rect2 = this.mStartTaskRect;
        float fM$12 = Cam$$ExternalSyntheticOutline0.m$1(rect2.height(), 0.19999999f, 2.0f, rect2.top);
        float fMapRange = mapRange(f, this.mClosingStartRect.left, fM$1);
        float fMapRange2 = mapRange(f, this.mClosingStartRect.top, fM$12);
        float fMapRange3 = mapRange(f, this.mClosingStartRect.width(), this.mStartTaskRect.width() * 0.8f);
        float fMapRange4 = mapRange(f, this.mClosingStartRect.height(), this.mStartTaskRect.height() * 0.8f);
        SurfaceControl surfaceControl = this.mClosingTarget.leash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            this.mTransaction.setLayer(this.mClosingTarget.leash, 0);
        }
        this.mClosingCurrentRect.set(fMapRange, fMapRange2, fMapRange3 + fMapRange, fMapRange4 + fMapRange2);
        applyFlingScale(this.mClosingCurrentRect);
        applyTransform(this.mClosingTarget.leash, this.mClosingCurrentRect, this.mCornerRadius);
    }

    private void updatePostCommitEnteringAnimation(float f) {
        float fMapRange = mapRange(f, this.mEnteringStartRect.left, this.mStartTaskRect.left);
        float fMapRange2 = mapRange(f, this.mEnteringStartRect.top, this.mStartTaskRect.top);
        this.mEnteringCurrentRect.set(fMapRange, fMapRange2, mapRange(f, this.mEnteringStartRect.width(), this.mStartTaskRect.width()) + fMapRange, mapRange(f, this.mEnteringStartRect.height(), this.mStartTaskRect.height()) + fMapRange2);
        applyFlingScale(this.mEnteringCurrentRect);
        applyTransform(this.mEnteringTarget.leash, this.mEnteringCurrentRect, this.mCornerRadius);
    }

    public void ensureScrimLayer() {
        if (this.mScrimLayer != null) {
            return;
        }
        boolean zIsDarkMode = this.mBackAnimationExt.isDarkMode();
        SurfaceControl.Builder hidden = new SurfaceControl.Builder().setName("Cross-Task back animation scrim").setCallsite("CrossTaskBackAnimation").setColorLayer().setOpaque(false).setHidden(false);
        this.mBackground.getTDAOrganizer().attachToDisplayArea(0, hidden);
        this.mScrimLayer = hidden.build();
        float[] fArr = {0.0f, 0.0f, 0.0f};
        float f = zIsDarkMode ? 0.8f : 0.2f;
        this.mMaxScrimAlpha = f;
        this.mMaxScrimAlpha = this.mBackAnimationExt.ensureScrimLayerForContinue(this.mEnteringTarget, f, this.mTransaction);
        this.mTransaction.setColor(this.mScrimLayer, fArr).setAlpha(this.mScrimLayer, this.mMaxScrimAlpha).setCrop(this.mScrimLayer, this.mStartTaskRect).setRelativeLayer(this.mScrimLayer, this.mClosingTarget.leash, -1).show(this.mScrimLayer);
    }

    @Override // com.android.wm.shell.back.ShellBackAnimation
    public BackAnimationRunner getRunner() {
        return this.mBackAnimationRunner;
    }

    @Override // com.android.wm.shell.back.ShellBackAnimation
    public void onConfigurationChanged(Configuration configuration) {
        loadResources();
    }

    public void removeScrimLayer() {
        SurfaceControl surfaceControl = this.mScrimLayer;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.mTransaction.remove(this.mScrimLayer);
        this.mScrimLayer = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Callback extends IOnBackInvokedCallback.Default {
        public static final /* synthetic */ int $r8$clinit = 0;

        private Callback() {
        }

        public void onBackCancelled() {
            CrossTaskBackAnimation.this.mBackAnimationExt.onBackCancelled();
        }

        public void onBackInvoked() {
            CrossTaskBackAnimation.this.mBackAnimationExt.onBackInvoked();
            CrossTaskBackAnimation.this.mProgressAnimator.reset();
            CrossTaskBackAnimation.this.onGestureCommitted();
        }

        public void onBackProgressed(@NonNull BackMotionEvent backMotionEvent) {
            CrossTaskBackAnimation.this.mBackAnimationExt.onBackProgressed(backMotionEvent);
            CrossTaskBackAnimation.this.mProgressAnimator.onBackProgressed(backMotionEvent);
        }

        public void onBackStarted(BackMotionEvent backMotionEvent) {
            CrossTaskBackAnimation.this.mProgressAnimator.removeOnBackCancelledFinishCallback();
            CrossTaskBackAnimation.this.mBackAnimationExt.onBackStarted(backMotionEvent);
            CrossTaskBackAnimation.this.mBackAnimationExt.initBackStartTouchX(backMotionEvent.getTouchX());
            CrossTaskBackAnimation.this.mIsRightEdge = backMotionEvent.getSwipeEdge() == 1;
            CrossTaskBackAnimation.this.mInitialTouchPos.set(backMotionEvent.getTouchX(), backMotionEvent.getTouchY());
            BackProgressAnimator backProgressAnimator = CrossTaskBackAnimation.this.mProgressAnimator;
            CrossTaskBackAnimation crossTaskBackAnimation = CrossTaskBackAnimation.this;
            CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0 = new CrossTaskBackAnimation$Callback$$ExternalSyntheticLambda0();
            crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0.f$0 = crossTaskBackAnimation;
            VarHandle.storeStoreFence();
            backProgressAnimator.onBackStarted(backMotionEvent, crossTaskBackAnimation$Callback$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ Callback(CrossTaskBackAnimation crossTaskBackAnimation, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Runner extends IRemoteAnimationRunner.Default {
        private Runner() {
        }

        public void onAnimationCancelled() {
            CrossTaskBackAnimation.this.finishAnimation();
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) throws Resources.NotFoundException {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BACK_PREVIEW_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, -8349216159198398073L, 0L, null);
            }
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                if (remoteAnimationTarget.mode == 1) {
                    CrossTaskBackAnimation.this.mClosingTarget = remoteAnimationTarget;
                }
                if (remoteAnimationTarget.mode == 0) {
                    CrossTaskBackAnimation.this.mEnteringTarget = remoteAnimationTarget;
                }
                CrossTaskBackAnimation.this.mBackAnimationExt.initBackAnimContinueStates(remoteAnimationTarget);
            }
            if (CrossTaskBackAnimation.this.mBackground != null) {
                CrossTaskBackAnimation.this.mBackground.removeBackground(CrossTaskBackAnimation.this.mTransaction);
            }
            CrossTaskBackAnimation.this.removeScrimLayer();
            CrossTaskBackAnimation.this.applyTransaction();
            ShellPerformanceUtils.notifySfAnimating(1000);
            CrossTaskBackAnimation.this.startBackAnimation();
            CrossTaskBackAnimation.this.mFinishCallback = iRemoteAnimationFinishedCallback;
        }

        public /* synthetic */ Runner(CrossTaskBackAnimation crossTaskBackAnimation, int i) {
            this();
        }
    }
}
