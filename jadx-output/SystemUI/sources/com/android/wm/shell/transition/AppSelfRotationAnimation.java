package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.RotationUtils;
import android.util.Slog;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.animation.Transformation;
import android.window.TransitionInfo;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class AppSelfRotationAnimation {
    static final int ANIMATION_DURATION = 1200;
    static final int DEFAULT_CHANGE_DURATION = 800;
    static final int DISPLAY_LAYER = 50;
    static final float ROTATION_DEGREES_180 = 180.0f;
    static final float ROTATION_DEGREES_270 = 270.0f;
    static final float ROTATION_DEGREES_90 = 90.0f;
    static final String TAG = "AppSelfRotation";
    static final int WALLPAPER_LAYER = 20;
    static final int WALLPAPER_SHOT_LAYER = 10;
    private TransitionInfo.Change mDisplayChange;
    private SurfaceControl mDisplayLeash;
    private final int mEndHeight;
    private final int mEndRotation;
    private final int mEndWidth;
    private TransitionInfo mInfo;
    private final Rect mStartAbsBounds;
    private final int mStartHeight;
    private final int mStartRotation;
    private final int mStartWidth;
    private final SurfaceControl mSurfaceControl;
    private final float[] mTmpFloats = new float[9];
    private final SurfaceControl.Transaction mTransaction;
    private final TransactionPool mTransactionPool;
    private SurfaceControl mWallpaperAnimLeash;
    private SurfaceControl mWallpaperLeash;
    private SurfaceControl mWallpaperScreenshotLayer;
    private SpringRotateScaleAnim mWallpaperSpringAnim;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SpringRotateScaleAnim {
        static final float ALPHA_MIN_VIS_CHANGE = 0.01f;
        static final float ALPHA_SPRING_FINISH_POSITION = 40.0f;
        static final float ALPHA_STIFFNESS = 3948.0f;
        static final float ALPHA_STIFFNESS_SHOT = 439.0f;
        static final float DAMPING_RATIO = 1.0f;
        static final int FLAG_WALLPAPER_SCALE_ENABLE = 32;
        static final float LOWEST_ALPHA = 0.002f;
        static final float MAX_SCALE = 1.1f;
        static final float MIN_VIS_CHANGE = 0.01f;
        static final float SPRING_FINISH_POSITION = 90.0f;
        static final float STIFFNESS = 158.0f;
        static final float ZOOMIN_FINISH_POSITION = 20.0f;
        static final float ZOOMIN_MIN_VIS_CHANGE = 0.1f;
        static final float ZOOMIN_STIFFNESS = 1755.0f;
        static final float ZOOMOUT_FINISH_POSITION = 60.0f;
        static final float ZOOMOUT_MIN_VIS_CHANGE = 0.1f;
        static final float ZOOMOUT_STIFFNESS = 158.0f;
        private SpringAnimation mAlphaSpringAnimation;
        private ValueAnimator mFakeAnimator;
        private final float mPivotX;
        private final float mPivotY;
        private SpringAnimation mShotAlphaAnimation;
        private SpringAnimation mSpringAnimation;
        private SpringAnimation mZoomInSpringAnimation;
        private SpringAnimation mZoomOutSpringAnimation;
        private final Transformation mTransformation = new Transformation();
        private final float[] mMatrix = new float[9];
        private final FloatValueHolder mRotationValueHolder = new FloatValueHolder(0.0f);
        private final FloatValueHolder mAlphaValueHolder = new FloatValueHolder(0.0f);
        private final FloatValueHolder mShotAlphaValueHolder = new FloatValueHolder(0.0f);
        private final FloatValueHolder mZoomInValueHolder = new FloatValueHolder(1.0f);
        private final FloatValueHolder mZoomOutValueHolder = new FloatValueHolder(MAX_SCALE);
        private float mRotateEnterFromDegrees = 0.0f;
        private float mRotateEnterToDegrees = 0.0f;
        private float mRotateExitFromDegrees = 0.0f;
        private float mRotateExitToDegrees = 0.0f;
        private float mEnterDegreesSection = 1.0f;
        private float mExitDegreesSection = 1.0f;
        private float mZoomInSection = 0.1f;
        private float mZoomOutSection = 0.1f;
        private float mEnterAlphaSection = 0.1f;
        private float mExitAlphaSection = 0.1f;
        private float mLastEnterDegrees = 0.0f;
        private float mLastEnterScale = 0.0f;
        private boolean mScreenshotHide = false;
        private boolean mZoomInAnimating = false;
        private long mLastFrameTime = 0;
        private boolean mAnimationStarted = false;
        private boolean mAnimationFinished = false;
        private boolean mScaleEnable = false;
        private boolean mDebugEnable = false;
        private float mMaxScale = 0.0f;

        public SpringRotateScaleAnim() {
            this.mPivotX = AppSelfRotationAnimation.this.mEndWidth / 2.0f;
            this.mPivotY = AppSelfRotationAnimation.this.mEndHeight / 2.0f;
            initRotationStatus();
            loadTestStatus();
        }

        private void applyTransformForTarget() {
            if (this.mAnimationFinished) {
                return;
            }
            SurfaceControl.Transaction transaction = AppSelfRotationAnimation.this.mTransaction;
            float value = this.mRotationValueHolder.getValue();
            float f = (this.mEnterDegreesSection * value) + this.mRotateEnterFromDegrees;
            float f2 = (this.mExitDegreesSection * value) + this.mRotateExitFromDegrees;
            float fCalculateScale = calculateScale();
            float value2 = this.mAlphaValueHolder.getValue();
            float f3 = this.mEnterAlphaSection * value2;
            if (value2 >= 40.0f) {
                f3 = 1.0f;
            }
            float value3 = this.mShotAlphaValueHolder.getValue();
            float f4 = (this.mExitAlphaSection * value3) + 1.0f;
            if (value3 >= 40.0f) {
                f4 = 0.0f;
            }
            if (this.mDebugEnable) {
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("AppSelfRotation applyTransformForTarget degreesValue=", value, ", alphaValue=", value3, ", enterDegrees=");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ",exitDegrees =", f2, ",enterAlpha =");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ",exitAlpha =", f4, ",currentScale =");
                sbM.append(fCalculateScale);
                TransitionLog.debug(sbM.toString());
            }
            boolean zApplyTransformForWallpaper = applyTransformForWallpaper(transaction, f, fCalculateScale, f3) | applyTransformForWallpaperScreenShot(transaction, f2, fCalculateScale, f4);
            this.mLastEnterDegrees = f;
            this.mLastEnterScale = fCalculateScale;
            if (zApplyTransformForWallpaper) {
                transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                transaction.apply();
            }
        }

        private boolean applyTransformForWallpaper(SurfaceControl.Transaction transaction, float f, float f2, float f3) {
            if (AppSelfRotationAnimation.this.mWallpaperLeash == null) {
                return false;
            }
            if (f == this.mLastEnterDegrees && f2 == this.mLastEnterScale) {
                return false;
            }
            this.mTransformation.clear();
            Transformation transformation = new Transformation();
            transformation.getMatrix().setRotate(f, this.mPivotX, this.mPivotY);
            this.mTransformation.compose(transformation);
            if (this.mScaleEnable) {
                transformation.clear();
                transformation.getMatrix().setScale(f2, f2, this.mPivotX, this.mPivotY);
                this.mTransformation.compose(transformation);
            }
            transaction.setAlpha(AppSelfRotationAnimation.this.mWallpaperLeash, f3);
            transaction.setMatrix(AppSelfRotationAnimation.this.mWallpaperLeash, this.mTransformation.getMatrix(), this.mMatrix);
            return true;
        }

        private boolean applyTransformForWallpaperScreenShot(SurfaceControl.Transaction transaction, float f, float f2, float f3) {
            if (this.mScreenshotHide || AppSelfRotationAnimation.this.mWallpaperAnimLeash == null) {
                return false;
            }
            this.mTransformation.clear();
            this.mTransformation.getMatrix().setRotate(f, this.mPivotX, this.mPivotY);
            Transformation transformation = new Transformation();
            if (this.mScaleEnable) {
                transformation.clear();
                transformation.getMatrix().setScale(f2, f2, this.mPivotX, this.mPivotY);
                this.mTransformation.compose(transformation);
            }
            transaction.setMatrix(AppSelfRotationAnimation.this.mWallpaperAnimLeash, this.mTransformation.getMatrix(), this.mMatrix);
            transaction.setAlpha(AppSelfRotationAnimation.this.mWallpaperAnimLeash, f3);
            if (f3 == 0.0f || f3 < LOWEST_ALPHA) {
                transaction.hide(AppSelfRotationAnimation.this.mWallpaperAnimLeash);
                this.mScreenshotHide = true;
                TransitionLog.debug("AppSelfRotation applyTransformForWallpaperScreenShot hide mWallpaperAnimLeash ");
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public WindowAnimation buildSpringAnim(@NonNull Consumer<WindowAnimation> consumer, @NonNull final ShellExecutor shellExecutor) {
            initAnimatingStatus();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mFakeAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1200L);
            WindowAnimation windowAnimation = new WindowAnimation(AppSelfRotationAnimation.this.mDisplayChange, 0.0f, null, this.mFakeAnimator);
            final AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0 appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0 = new AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0();
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0.f$0 = consumer;
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0.f$1 = windowAnimation;
            VarHandle.storeStoreFence();
            buildSpringAnimInner(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0, shellExecutor);
            final AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1 appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1 = new AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1();
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mFakeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.transition.AppSelfRotationAnimation.SpringRotateScaleAnim.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TransitionLog.debug("AppSelfRotation forceEndAnimation --" + animator);
                    if (SpringRotateScaleAnim.this.mFakeAnimator != animator || SpringRotateScaleAnim.this.mAnimationFinished) {
                        return;
                    }
                    SpringRotateScaleAnim.this.mAnimationFinished = true;
                    SpringRotateScaleAnim.this.mFakeAnimator.removeUpdateListener(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1);
                    SpringRotateScaleAnim.this.forceEndAnimation();
                    shellExecutor.execute(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    SpringRotateScaleAnim.this.startSpringAnimation();
                }
            });
            this.mFakeAnimator.addUpdateListener(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1);
            return windowAnimation;
        }

        private void buildSpringAnimInner(@NonNull Runnable runnable, @NonNull ShellExecutor shellExecutor) {
            ArrayList arrayList = new ArrayList(4);
            AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2 appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2 = new AppSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2();
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$0 = this;
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$1 = arrayList;
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$2 = shellExecutor;
            appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$3 = runnable;
            VarHandle.storeStoreFence();
            createRotationSpringAnimation(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            createAlphaSpringAnimation(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            arrayList.add(this.mSpringAnimation);
            arrayList.add(this.mAlphaSpringAnimation);
            if (this.mScaleEnable) {
                createZoomInSpringAnimation(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
                createZoomOutSpringAnimation(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            }
            if (this.mScaleEnable) {
                arrayList.add(this.mZoomInSpringAnimation);
            }
            createShotAlphaSpringAnimation(appSelfRotationAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            arrayList.add(this.mShotAlphaAnimation);
        }

        private float calculateScale() {
            if (!this.mScaleEnable) {
                return 1.0f;
            }
            if (this.mZoomInAnimating) {
                return (this.mZoomInValueHolder.getValue() * this.mZoomInSection) + 1.0f;
            }
            return (this.mZoomOutValueHolder.getValue() * this.mZoomOutSection) + this.mMaxScale;
        }

        private void createAlphaSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.alpha", 40.0f, ALPHA_STIFFNESS, 0.01f);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(springStateLoadSpringState.getDampingRatio());
            SpringAnimation springAnimation = new SpringAnimation(this.mAlphaValueHolder);
            this.mAlphaSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mAlphaSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mAlphaSpringAnimation.setStartVelocity(springStateLoadSpringState.getVelocity());
            this.mAlphaSpringAnimation.setStartValue(0.0f);
            this.mAlphaSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("AppSelfRotation createAlphaSpringAnimation -- mAlphaSpringAnimation =" + this.mAlphaSpringAnimation + ",springState=" + springStateLoadSpringState);
        }

        private void createRotationSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.rotation", SPRING_FINISH_POSITION, 158.0f, 0.01f);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(1.0f);
            SpringAnimation springAnimation = new SpringAnimation(this.mRotationValueHolder);
            this.mSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mSpringAnimation.setStartVelocity(0.0f);
            this.mSpringAnimation.setStartValue(0.0f);
            this.mSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("AppSelfRotation createRotationSpringAnimation -- mSpringAnimation =" + this.mSpringAnimation + ",springState=" + springStateLoadSpringState);
        }

        private void createShotAlphaSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.shot_alpha", 40.0f, ALPHA_STIFFNESS_SHOT, 0.01f);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(springStateLoadSpringState.getDampingRatio());
            this.mExitAlphaSection = (-1.0f) / springStateLoadSpringState.getFinishPosition();
            SpringAnimation springAnimation = new SpringAnimation(this.mShotAlphaValueHolder);
            this.mShotAlphaAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mShotAlphaAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mShotAlphaAnimation.setStartVelocity(springStateLoadSpringState.getVelocity());
            this.mShotAlphaAnimation.setStartValue(0.0f);
            this.mShotAlphaAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("AppSelfRotation createShotAlphaSpringAnimation -- mAlphaSpringAnimation =" + this.mShotAlphaAnimation + ",springState=" + springStateLoadSpringState);
        }

        private void createZoomInSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.zoomin", ZOOMIN_FINISH_POSITION, ZOOMIN_STIFFNESS, 0.1f);
            this.mZoomInSection = (this.mMaxScale - 1.0f) / springStateLoadSpringState.getFinishPosition();
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(springStateLoadSpringState.getDampingRatio());
            SpringAnimation springAnimation = new SpringAnimation(this.mZoomInValueHolder);
            this.mZoomInSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mZoomInSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mZoomInSpringAnimation.setStartVelocity(springStateLoadSpringState.getVelocity());
            this.mZoomInSpringAnimation.setStartValue(0.0f);
            this.mZoomInSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("AppSelfRotation createZoomInSpringAnimation -- mZoomInSpringAnimation =" + this.mZoomInSpringAnimation);
        }

        private void createZoomOutSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.zoomout", ZOOMOUT_FINISH_POSITION, 158.0f, 0.1f);
            this.mZoomOutSection = (1.0f - this.mMaxScale) / springStateLoadSpringState.getFinishPosition();
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(springStateLoadSpringState.getDampingRatio());
            this.mZoomOutValueHolder.setValue(this.mMaxScale);
            SpringAnimation springAnimation = new SpringAnimation(this.mZoomOutValueHolder);
            this.mZoomOutSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mZoomOutSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mZoomOutSpringAnimation.setStartVelocity(springStateLoadSpringState.getVelocity());
            this.mZoomOutSpringAnimation.setStartValue(0.0f);
            this.mZoomOutSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("AppSelfRotation createZoomOutSpringAnimation -- mZoomOutSpringAnimation =" + this.mZoomOutSpringAnimation + ",springState=" + springStateLoadSpringState);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void forceEndAnimation() {
            TransitionLog.debug("AppSelfRotation forceEndAnimation --");
            SpringAnimation springAnimation = this.mAlphaSpringAnimation;
            if (springAnimation != null && springAnimation.isRunning()) {
                this.mAlphaSpringAnimation.cancel();
            }
            SpringAnimation springAnimation2 = this.mSpringAnimation;
            if (springAnimation2 != null && springAnimation2.isRunning()) {
                this.mSpringAnimation.cancel();
            }
            SpringAnimation springAnimation3 = this.mShotAlphaAnimation;
            if (springAnimation3 != null && springAnimation3.isRunning()) {
                this.mShotAlphaAnimation.cancel();
            }
            SpringAnimation springAnimation4 = this.mZoomInSpringAnimation;
            if (springAnimation4 != null && springAnimation4.isRunning()) {
                this.mZoomInSpringAnimation.cancel();
            }
            SpringAnimation springAnimation5 = this.mZoomOutSpringAnimation;
            if (springAnimation5 != null && springAnimation5.isRunning()) {
                this.mZoomOutSpringAnimation.cancel();
            }
            SurfaceControl.Transaction transaction = AppSelfRotationAnimation.this.mTransaction;
            float f = this.mRotateEnterToDegrees;
            float f2 = this.mRotateExitToDegrees;
            boolean zApplyTransformForWallpaperScreenShot = applyTransformForWallpaperScreenShot(transaction, f2, 1.0f, 0.0f) | applyTransformForWallpaper(transaction, f, 1.0f, 1.0f);
            this.mLastEnterDegrees = f;
            if (zApplyTransformForWallpaperScreenShot) {
                transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                transaction.apply();
            }
        }

        private float getScaleValue(float f) throws NumberFormatException {
            String str = SystemProperties.get("debug.wallpaper.scalevalue", "");
            try {
                TransitionLog.debug("AppSelfRotation getScaleValue scaleStr " + str);
                if (TextUtils.isEmpty(str)) {
                    return f;
                }
                float f2 = Float.parseFloat(str);
                TransitionLog.debug("AppSelfRotation getScaleValue maxScale " + f2);
                return f2;
            } catch (Exception e) {
                TransitionLog.debug("AppSelfRotation getScaleValue exception " + e);
                return f;
            }
        }

        private float getScaleValueFromHolder(DynamicAnimation dynamicAnimation) {
            return (this.mZoomInAnimating ? this.mZoomInValueHolder : this.mZoomOutValueHolder).getValue();
        }

        private void initAnimatingStatus() {
            this.mEnterDegreesSection = (this.mRotateEnterToDegrees - this.mRotateEnterFromDegrees) / SPRING_FINISH_POSITION;
            this.mExitDegreesSection = (this.mRotateExitToDegrees - this.mRotateExitFromDegrees) / SPRING_FINISH_POSITION;
            this.mLastEnterDegrees = (int) r1;
            float f = this.mMaxScale;
            this.mZoomInSection = (f - 1.0f) / ZOOMIN_FINISH_POSITION;
            this.mZoomOutSection = (1.0f - f) / ZOOMOUT_FINISH_POSITION;
            this.mLastEnterScale = f;
            this.mEnterAlphaSection = 0.025f;
            this.mExitAlphaSection = -0.025f;
            TransitionLog.debug("AppSelfRotation initAnimatingStatus --mEnterDegreesSection =" + this.mEnterDegreesSection + ",mExitDegreesSection=" + this.mExitDegreesSection + ",mZoomOutSection=" + this.mZoomOutSection + ",mZoomInSection=" + this.mZoomInSection + ",mEnterAlphaSection=" + this.mEnterAlphaSection + ",mExitAlphaSection=" + this.mExitAlphaSection + ",mScaleEnable =" + this.mScaleEnable + ",mPivotX=" + this.mPivotX + ",mPivotY=" + this.mPivotY);
        }

        private void initRotationStatus() {
            int iDeltaRotation = RotationUtils.deltaRotation(AppSelfRotationAnimation.this.mEndRotation, AppSelfRotationAnimation.this.mStartRotation);
            if (iDeltaRotation == 0) {
                this.mRotateEnterFromDegrees = 0.0f;
                this.mRotateEnterToDegrees = 0.0f;
                this.mRotateExitFromDegrees = 0.0f;
                this.mRotateExitToDegrees = 0.0f;
                return;
            }
            if (iDeltaRotation == 1) {
                this.mRotateEnterFromDegrees = SPRING_FINISH_POSITION;
                this.mRotateEnterToDegrees = 0.0f;
                this.mRotateExitFromDegrees = 0.0f;
                this.mRotateExitToDegrees = -90.0f;
                return;
            }
            if (iDeltaRotation == 2) {
                this.mRotateEnterFromDegrees = AppSelfRotationAnimation.ROTATION_DEGREES_180;
                this.mRotateEnterToDegrees = 0.0f;
                this.mRotateExitFromDegrees = 0.0f;
                this.mRotateExitToDegrees = -180.0f;
                return;
            }
            if (iDeltaRotation != 3) {
                return;
            }
            this.mRotateEnterFromDegrees = -90.0f;
            this.mRotateEnterToDegrees = 0.0f;
            this.mRotateExitFromDegrees = 0.0f;
            this.mRotateExitToDegrees = SPRING_FINISH_POSITION;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$buildSpringAnim$0(Consumer consumer, WindowAnimation windowAnimation) {
            TransitionLog.debug("AppSelfRotation buildSpringAnim --finishCallback ");
            consumer.accept(windowAnimation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$buildSpringAnim$1(ValueAnimator valueAnimator) {
            applyTransformForTarget();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$buildSpringAnimInner$2(ArrayList arrayList, ShellExecutor shellExecutor, Runnable runnable, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            TransitionLog.debug("AppSelfRotation buildSpringAnimInner --endListener canceled " + z + ",animation " + dynamicAnimation + "," + arrayList.size());
            arrayList.remove(dynamicAnimation);
            if (dynamicAnimation == this.mZoomInSpringAnimation && !z && this.mZoomInAnimating) {
                this.mZoomInAnimating = false;
                SpringAnimation springAnimation = this.mZoomOutSpringAnimation;
                if (springAnimation != null) {
                    arrayList.add(springAnimation);
                    this.mZoomOutSpringAnimation.start();
                }
            }
            if (!arrayList.isEmpty() || this.mAnimationFinished) {
                return;
            }
            this.mAnimationFinished = true;
            this.mFakeAnimator.end();
            shellExecutor.execute(runnable);
        }

        private SpringState loadSpringState(String str, float f, float f2, float f3) {
            String str2 = SystemProperties.get(str, "");
            SpringState springState = new SpringState(f, f2, f3);
            if (TextUtils.isEmpty(str2)) {
                return springState;
            }
            try {
                String[] strArrSplit = str2.split(",");
                for (int i = 0; i < strArrSplit.length; i++) {
                    if (strArrSplit[i].startsWith("finalPosition:")) {
                        String[] strArrSplit2 = strArrSplit[i].split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                        if (strArrSplit2.length == 2) {
                            springState.setFinishPosition(Float.parseFloat(strArrSplit2[1]));
                        }
                    } else if (strArrSplit[i].startsWith("stiffness:")) {
                        String[] strArrSplit3 = strArrSplit[i].split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                        if (strArrSplit3.length == 2) {
                            springState.setStiffness(Float.parseFloat(strArrSplit3[1]));
                        }
                    } else if (strArrSplit[i].startsWith("minVisible:")) {
                        String[] strArrSplit4 = strArrSplit[i].split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                        if (strArrSplit4.length == 2) {
                            springState.setMinVisible(Float.parseFloat(strArrSplit4[1]));
                        }
                    } else if (strArrSplit[i].startsWith("velocity:")) {
                        String[] strArrSplit5 = strArrSplit[i].split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                        if (strArrSplit5.length == 2) {
                            springState.setVelocity(Float.parseFloat(strArrSplit5[1]));
                        }
                    } else if (strArrSplit[i].startsWith("dampingRatio:")) {
                        String[] strArrSplit6 = strArrSplit[i].split(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                        if (strArrSplit6.length == 2) {
                            springState.setDampingRatio(Float.parseFloat(strArrSplit6[1]));
                        }
                    }
                }
            } catch (Exception e) {
                TransitionLog.debug("AppSelfRotation loadSpringState exception " + e);
            }
            TransitionLog.debug("AppSelfRotation loadSpringState animStr=" + str2 + ",springStatus = " + springState);
            return springState;
        }

        private void loadTestStatus() {
            this.mScaleEnable = (SystemProperties.getInt("debug.launcher.displayrotationstatus", 32) & 32) != 0;
            this.mMaxScale = getScaleValue(MAX_SCALE);
            this.mDebugEnable = SystemProperties.getBoolean("debug.spring.debug.enable", false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startSpringAnimation() {
            TransitionLog.debug("AppSelfRotation startSpringAnimation mAnimationStarted =" + this.mAnimationStarted + ",mAnimationFinished =" + this.mAnimationFinished);
            if (this.mAnimationStarted || this.mAnimationFinished) {
                return;
            }
            this.mAnimationStarted = true;
            SpringAnimation springAnimation = this.mAlphaSpringAnimation;
            if (springAnimation != null) {
                springAnimation.start();
            }
            SpringAnimation springAnimation2 = this.mZoomInSpringAnimation;
            if (springAnimation2 != null) {
                this.mZoomInAnimating = true;
                springAnimation2.start();
            }
            SpringAnimation springAnimation3 = this.mSpringAnimation;
            if (springAnimation3 != null) {
                springAnimation3.start();
            }
            SpringAnimation springAnimation4 = this.mShotAlphaAnimation;
            if (springAnimation4 != null) {
                springAnimation4.start();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SpringState {
        private float mFinishPosition;
        private float mMinVisible;
        private float mStiffness;
        private float mVelocity = 0.0f;
        private float mDampingRatio = 1.0f;

        public SpringState(float f, float f2, float f3) {
            this.mFinishPosition = f;
            this.mStiffness = f2;
            this.mMinVisible = f3;
        }

        public float getDampingRatio() {
            return this.mDampingRatio;
        }

        public float getFinishPosition() {
            return this.mFinishPosition;
        }

        public float getMinVisible() {
            return this.mMinVisible;
        }

        public float getStiffness() {
            return this.mStiffness;
        }

        public float getVelocity() {
            return this.mVelocity;
        }

        public void setDampingRatio(float f) {
            this.mDampingRatio = f;
        }

        public void setFinishPosition(float f) {
            this.mFinishPosition = f;
        }

        public void setMinVisible(float f) {
            this.mMinVisible = f;
        }

        public void setStiffness(float f) {
            this.mStiffness = f;
        }

        public void setVelocity(float f) {
            this.mVelocity = f;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("(finishPosition:");
            sb.append(this.mFinishPosition);
            sb.append(",stiffness:");
            sb.append(this.mStiffness);
            sb.append(",minVisible:");
            sb.append(this.mMinVisible);
            sb.append(",,velocity:");
            sb.append(this.mVelocity);
            sb.append(",dampingRatio=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.mDampingRatio, ")", sb);
        }
    }

    public AppSelfRotationAnimation(TransactionPool transactionPool, SurfaceControl.Transaction transaction, TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl surfaceControl, TransitionInfo transitionInfo) {
        Rect rect = new Rect();
        this.mStartAbsBounds = rect;
        this.mWallpaperSpringAnim = null;
        this.mDisplayChange = null;
        this.mTransactionPool = transactionPool;
        this.mTransaction = transactionPool.acquire();
        this.mDisplayChange = change;
        SurfaceControl leash = change.getLeash();
        this.mSurfaceControl = leash;
        this.mStartWidth = change.getStartAbsBounds().width();
        this.mStartHeight = change.getStartAbsBounds().height();
        int iWidth = change.getEndAbsBounds().width();
        this.mEndWidth = iWidth;
        int iHeight = change.getEndAbsBounds().height();
        this.mEndHeight = iHeight;
        this.mStartRotation = change.getStartRotation();
        this.mEndRotation = change.getEndRotation();
        rect.set(change.getStartAbsBounds());
        this.mInfo = transitionInfo;
        try {
            SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setCallsite("ShellRotationAnimation").setParent(surfaceControl).setContainerLayer().setName("displayAnimLeash").build();
            this.mDisplayLeash = surfaceControlBuild;
            transaction.reparent(leash, surfaceControlBuild).show(this.mDisplayLeash);
            transaction.setLayer(this.mDisplayLeash, 50);
            transaction.setCrop(this.mDisplayLeash, new Rect(0, 0, iWidth, iHeight));
            if (change2.getSnapshot() != null) {
                this.mWallpaperAnimLeash = new SurfaceControl.Builder().setParent(surfaceControl).setEffectLayer().setOpaque(true).setCallsite("ShellRotationAnimation").setName("Animation leash of wallpaper screenshot rotation").build();
                SurfaceControl snapshot = change2.getSnapshot();
                this.mWallpaperScreenshotLayer = snapshot;
                transaction.reparent(snapshot, this.mWallpaperAnimLeash).setColor(this.mWallpaperAnimLeash, new float[]{0.0f, 0.0f, 0.0f});
                transaction.show(this.mWallpaperAnimLeash);
                transaction.setLayer(this.mWallpaperAnimLeash, 10);
            } else {
                this.mWallpaperAnimLeash = null;
                this.mWallpaperScreenshotLayer = null;
            }
            if (change2.getLeash() != null) {
                this.mWallpaperLeash = new SurfaceControl.Builder().setCallsite("ShellRotationAnimation").setParent(surfaceControl).setContainerLayer().setName("BackEffect_wallpaper").build();
                transaction.reparent(change2.getLeash(), this.mWallpaperLeash).show(this.mWallpaperLeash);
                transaction.setAlpha(this.mWallpaperLeash, 0.0f);
                transaction.setLayer(this.mWallpaperLeash, 20);
            } else {
                this.mWallpaperLeash = null;
            }
        } catch (Surface.OutOfResourcesException e) {
            Slog.w(TAG, "Unable to allocate freeze surface", e);
        }
        SurfaceControl surfaceControl2 = this.mWallpaperScreenshotLayer;
        if (surfaceControl2 != null) {
            setScreenshotTransform(transaction, surfaceControl2);
        }
        transaction.apply();
    }

    private void setScreenshotTransform(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        Matrix matrix = new Matrix();
        int iDeltaRotation = RotationUtils.deltaRotation(this.mEndRotation, this.mStartRotation);
        if (iDeltaRotation == 0) {
            int i = this.mEndWidth;
            int i2 = this.mStartWidth;
            boolean z = i > i2;
            int i3 = this.mEndHeight;
            int i4 = this.mStartHeight;
            if (z == (i3 > i4) && (i != i2 || i3 != i4)) {
                float fMax = Math.max(i / i2, i3 / i4);
                matrix.setScale(fMax, fMax);
            }
        } else if (iDeltaRotation == 1) {
            matrix.setRotate(ROTATION_DEGREES_90, 0.0f, 0.0f);
            matrix.postTranslate(this.mStartHeight, 0.0f);
        } else if (iDeltaRotation == 2) {
            matrix.setRotate(ROTATION_DEGREES_180, 0.0f, 0.0f);
            matrix.postTranslate(this.mStartWidth, this.mStartHeight);
        } else if (iDeltaRotation == 3) {
            matrix.setRotate(ROTATION_DEGREES_270, 0.0f, 0.0f);
            matrix.postTranslate(0.0f, this.mStartWidth);
        }
        matrix.getValues(this.mTmpFloats);
        float[] fArr = this.mTmpFloats;
        transaction.setPosition(surfaceControl, fArr[2], fArr[5]);
        float[] fArr2 = this.mTmpFloats;
        transaction.setMatrix(surfaceControl, fArr2[0], fArr2[3], fArr2[1], fArr2[4]);
    }

    public WindowAnimation buildAnimation(@NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        SpringRotateScaleAnim springRotateScaleAnim = new SpringRotateScaleAnim();
        this.mWallpaperSpringAnim = springRotateScaleAnim;
        WindowAnimation windowAnimationBuildSpringAnim = springRotateScaleAnim.buildSpringAnim(consumer, shellExecutor);
        TransitionJankTracker.getInstance().taskAnimationBegin(6, 800L);
        return windowAnimationBuildSpringAnim;
    }

    public void kill(SurfaceControl.Transaction transaction) {
        TransitionLog.always("AppSelfRotation kill---, remove " + this.mDisplayLeash);
        SurfaceControl surfaceControl = this.mDisplayLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.remove(this.mDisplayLeash);
        }
        SurfaceControl surfaceControl2 = this.mWallpaperScreenshotLayer;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction.remove(this.mWallpaperScreenshotLayer);
        }
        SurfaceControl surfaceControl3 = this.mWallpaperAnimLeash;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transaction.remove(this.mWallpaperAnimLeash);
        }
        SurfaceControl surfaceControl4 = this.mWallpaperLeash;
        if (surfaceControl4 != null && surfaceControl4.isValid()) {
            transaction.remove(this.mWallpaperLeash);
        }
        this.mTransactionPool.release(this.mTransaction);
    }
}
