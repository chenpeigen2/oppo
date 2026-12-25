package com.android.wm.shell.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.RotationUtils;
import android.util.Slog;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.ScreenCaptureInternal;
import android.window.TransitionInfo;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.TransitionAnimation;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.refreshrate.AdfrV32FrameRateUtils;
import com.oplus.splitscreen.SplitToggleHelper;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class ScreenRotationSpringAnimation {
    static final int ANIMATION_DURATION = 1200;
    static final int DEFAULT_CHANGE_DURATION = 800;
    static final int DISPLAY_LAYER = 10;
    static final int FLAG_HAS_WALLPAPER = 1;
    static final float ROTATION_DEGREES_180 = 180.0f;
    static final float ROTATION_DEGREES_270 = 270.0f;
    static final float ROTATION_DEGREES_90 = 90.0f;
    static final int SCREENSHOT_LAYER = 50;
    static final String TAG = "ScreenRotation";
    private AnimationVelocityCalculator mAnimationVelocityCalculator;
    private SurfaceControl mBackColorSurface;
    private TransitionInfo.Change mChange;
    private SurfaceControl mDisplayAnimLeash;
    private final int mEndHeight;
    private float mEndLuma;
    private final int mEndRotation;
    private final int mEndWidth;
    private TransitionInfo mInfo;
    private boolean mKeyguardLocked;
    private SurfaceControl mScreenshotLayer;
    private final SurfaceControl mShotAnimLeash;
    private final int mStartHeight;
    private float mStartLuma;
    private final int mStartRotation;
    private final int mStartWidth;
    private final SurfaceControl mSurfaceControl;
    private final SurfaceControl.Transaction mTransaction;
    private final TransactionPool mTransactionPool;
    private final int mCaptureIdentificationForSurfaceFlinger = -222;
    private final float[] mTmpFloats = new float[9];
    private SpringRotateScaleAnim mWallpaperSpringAnim = null;
    private Bundle mExtraBundle = new Bundle();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class SpringRotateScaleAnim {
        static final float ALPHA_MIN_VIS_CHANGE = 0.1f;
        static final float ALPHA_SPRING_FINISH_POSITION = 40.0f;
        static final float ALPHA_STIFFNESS = 3948.0f;
        static final float ALPHA_STIFFNESS_LOCKED = 439.0f;
        static final float ALPHA_STIFFNESS_SHOT = 987.0f;
        static final float DAMPING_RATIO = 1.0f;
        static final int FLAG_WALLPAPER_SCALE_ENABLE = 32;
        static final float LOWEST_ALPHA = 0.002f;
        static final float MIN_VIS_CHANGE = 0.01f;
        static final float SPRING_FINISH_POSITION = 90.0f;
        static final float STIFFNESS = 195.0f;
        private SpringAnimation mAlphaSpringAnimation;
        private ValueAnimator mFakeAnimator;
        private final float mPivotX;
        private final float mPivotY;
        private SpringAnimation mShotAlphaAnimation;
        private SpringAnimation mSpringAnimation;
        private final Transformation mTransformation = new Transformation();
        private final float[] mMatrix = new float[9];
        private final FloatValueHolder mRotationValueHolder = new FloatValueHolder(0.0f);
        private final FloatValueHolder mAlphaValueHolder = new FloatValueHolder(0.0f);
        private final FloatValueHolder mShotAlphaValueHolder = new FloatValueHolder(0.0f);
        private float mRotateEnterFromDegrees = 0.0f;
        private float mRotateEnterToDegrees = 0.0f;
        private float mRotateExitFromDegrees = 0.0f;
        private float mRotateExitToDegrees = 0.0f;
        private float mEnterDegreesSection = 1.0f;
        private float mExitDegreesSection = 1.0f;
        private float mEnterAlphaSection = 0.1f;
        private float mExitAlphaSection = 0.1f;
        private float mLastEnterDegrees = 0.0f;
        private boolean mScreenshotHide = false;
        private long mLastFrameTime = 0;
        private boolean mAnimationStarted = false;
        private boolean mAnimationFinished = false;
        private boolean mDebugEnable = false;

        public SpringRotateScaleAnim() {
            this.mPivotX = ScreenRotationSpringAnimation.this.mEndWidth / 2.0f;
            this.mPivotY = ScreenRotationSpringAnimation.this.mEndHeight / 2.0f;
            initRotationStatus();
            loadTestStatus();
        }

        private boolean applyTransformForDisplay(SurfaceControl.Transaction transaction, float f, float f2) {
            if (ScreenRotationSpringAnimation.this.mDisplayAnimLeash == null || f == this.mLastEnterDegrees) {
                return false;
            }
            this.mTransformation.clear();
            this.mTransformation.getMatrix().setRotate(f, this.mPivotX, this.mPivotY);
            transaction.setAlpha(ScreenRotationSpringAnimation.this.mDisplayAnimLeash, f2);
            transaction.setMatrix(ScreenRotationSpringAnimation.this.mDisplayAnimLeash, this.mTransformation.getMatrix(), this.mMatrix);
            try {
                AdfrV32FrameRateUtils.animationVelocityCalculatorIfNeed(ScreenRotationSpringAnimation.this.mExtraBundle, this.mTransformation, ScreenRotationSpringAnimation.this.mAnimationVelocityCalculator);
                return true;
            } catch (Exception e) {
                TransitionLog.e(e, "onAnimationStart error");
                return true;
            }
        }

        private boolean applyTransformForDisplayScreeShot(SurfaceControl.Transaction transaction, float f, float f2) {
            if (this.mScreenshotHide || ScreenRotationSpringAnimation.this.mShotAnimLeash == null) {
                return false;
            }
            this.mTransformation.clear();
            this.mTransformation.getMatrix().setRotate(f, this.mPivotX, this.mPivotY);
            transaction.setMatrix(ScreenRotationSpringAnimation.this.mShotAnimLeash, this.mTransformation.getMatrix(), this.mMatrix);
            transaction.setAlpha(ScreenRotationSpringAnimation.this.mShotAnimLeash, f2);
            if (f2 == 0.0f || f2 < LOWEST_ALPHA) {
                transaction.hide(ScreenRotationSpringAnimation.this.mShotAnimLeash);
                this.mScreenshotHide = true;
                TransitionLog.debug(" applyTransformForDisplayScreeShot hide mShotAnimLeash ");
            }
            return true;
        }

        private void applyTransformForTarget() {
            if (this.mAnimationFinished) {
                return;
            }
            SurfaceControl.Transaction transaction = ScreenRotationSpringAnimation.this.mTransaction;
            float value = this.mRotationValueHolder.getValue();
            float f = (this.mEnterDegreesSection * value) + this.mRotateEnterFromDegrees;
            float f2 = (this.mExitDegreesSection * value) + this.mRotateExitFromDegrees;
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
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("ScreenRotation applyTransformForTarget  degreesValue=", value, ", alphaValue=", value3, ", enterDegrees=");
                VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f, ",exitDegrees =", f2, ",enterAlpha =");
                sbM.append(f3);
                sbM.append(",exitAlpha =");
                sbM.append(f4);
                TransitionLog.debug(sbM.toString());
            }
            boolean zApplyTransformForDisplay = applyTransformForDisplay(transaction, f, f3) | applyTransformForDisplayScreeShot(transaction, f2, f4) | OplusPanoramaWorkBranchAnimController.getInstance().applyFlexibleMatrix4x4ForRotation(transaction);
            this.mLastEnterDegrees = f;
            if (zApplyTransformForDisplay) {
                transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                transaction.apply();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public WindowAnimation buildSpringAnim(@NonNull Consumer<WindowAnimation> consumer, @NonNull final ShellExecutor shellExecutor) {
            initAnimatingStatus();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mFakeAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(1200L);
            WindowAnimation windowAnimation = new WindowAnimation(ScreenRotationSpringAnimation.this.mChange, 0.0f, null, this.mFakeAnimator);
            final ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0 screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0 = new ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0();
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0.f$0 = consumer;
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0.f$1 = windowAnimation;
            VarHandle.storeStoreFence();
            buildSpringAnimInner(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0, shellExecutor);
            final ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1 screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1 = new ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1();
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            this.mFakeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.transition.ScreenRotationSpringAnimation.SpringRotateScaleAnim.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TransitionLog.debug("ScreenRotation forceEndAnimation --" + animator);
                    if (SpringRotateScaleAnim.this.mFakeAnimator != animator || SpringRotateScaleAnim.this.mAnimationFinished) {
                        return;
                    }
                    SpringRotateScaleAnim.this.mAnimationFinished = true;
                    SpringRotateScaleAnim.this.mFakeAnimator.removeUpdateListener(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1);
                    SpringRotateScaleAnim.this.forceEndAnimation();
                    shellExecutor.execute(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    SpringRotateScaleAnim.this.startSpringAnimation();
                }
            });
            this.mFakeAnimator.addUpdateListener(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda1);
            ScreenRotationSpringAnimation.this.mAnimationVelocityCalculator = AdfrV32FrameRateUtils.getAnimationVelocityCalculator(new Animation(this) { // from class: com.android.wm.shell.transition.ScreenRotationSpringAnimation.SpringRotateScaleAnim.2
            }, ScreenRotationSpringAnimation.this.mDisplayAnimLeash, ScreenRotationSpringAnimation.this.mTransaction, ScreenRotationSpringAnimation.this.mExtraBundle);
            return windowAnimation;
        }

        private void buildSpringAnimInner(@NonNull Runnable runnable, @NonNull ShellExecutor shellExecutor) {
            ArrayList arrayList = new ArrayList(4);
            ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2 screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2 = new ScreenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2();
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$0 = this;
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$1 = arrayList;
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$2 = shellExecutor;
            screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2.f$3 = runnable;
            VarHandle.storeStoreFence();
            createRotationSpringAnimation(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            createAlphaSpringAnimation(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            arrayList.add(this.mSpringAnimation);
            arrayList.add(this.mAlphaSpringAnimation);
            createShotAlphaSpringAnimation(screenRotationSpringAnimation$SpringRotateScaleAnim$$ExternalSyntheticLambda2);
            arrayList.add(this.mShotAlphaAnimation);
        }

        private void createAlphaSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.alpha", 40.0f, ALPHA_STIFFNESS, 0.1f);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(springStateLoadSpringState.getDampingRatio());
            SpringAnimation springAnimation = new SpringAnimation(this.mAlphaValueHolder);
            this.mAlphaSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mAlphaSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mAlphaSpringAnimation.setStartVelocity(springStateLoadSpringState.getVelocity());
            this.mAlphaSpringAnimation.setStartValue(0.0f);
            this.mAlphaSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("ScreenRotation createAlphaSpringAnimation -- mAlphaSpringAnimation =" + this.mAlphaSpringAnimation + ",springState=" + springStateLoadSpringState);
        }

        private void createRotationSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.rotation", SPRING_FINISH_POSITION, STIFFNESS, MIN_VIS_CHANGE);
            SpringForce springForce = new SpringForce();
            springForce.setStiffness(springStateLoadSpringState.getStiffness()).setFinalPosition(springStateLoadSpringState.getFinishPosition()).setDampingRatio(1.0f);
            SpringAnimation springAnimation = new SpringAnimation(this.mRotationValueHolder);
            this.mSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mSpringAnimation.setMinimumVisibleChange(springStateLoadSpringState.getMinVisible());
            this.mSpringAnimation.setStartVelocity(0.0f);
            this.mSpringAnimation.setStartValue(0.0f);
            this.mSpringAnimation.addEndListener(onAnimationEndListener);
            TransitionLog.debug("ScreenRotation createRotationSpringAnimation -- mSpringAnimation =" + this.mSpringAnimation + ",springState=" + springStateLoadSpringState);
        }

        private void createShotAlphaSpringAnimation(DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
            SpringState springStateLoadSpringState = loadSpringState("debug.wallpaper.shot_alpha", 40.0f, ScreenRotationSpringAnimation.this.mKeyguardLocked ? ALPHA_STIFFNESS_LOCKED : ALPHA_STIFFNESS_SHOT, 0.1f);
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
            TransitionLog.debug("ScreenRotation createShotAlphaSpringAnimation -- mAlphaSpringAnimation =" + this.mShotAlphaAnimation + ",springState=" + springStateLoadSpringState);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void forceEndAnimation() {
            TransitionLog.debug("ScreenRotation forceEndAnimation --");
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
            SurfaceControl.Transaction transaction = ScreenRotationSpringAnimation.this.mTransaction;
            float f = this.mRotateEnterToDegrees;
            float f2 = this.mRotateExitToDegrees;
            boolean zApplyTransformForDisplayScreeShot = applyTransformForDisplayScreeShot(transaction, f2, 0.0f) | applyTransformForDisplay(transaction, f, 1.0f) | OplusPanoramaWorkBranchAnimController.getInstance().applyFlexibleMatrix4x4ForRotation(transaction);
            this.mLastEnterDegrees = f;
            if (zApplyTransformForDisplayScreeShot) {
                transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
                transaction.apply();
            }
        }

        private void initAnimatingStatus() {
            this.mEnterDegreesSection = (this.mRotateEnterToDegrees - this.mRotateEnterFromDegrees) / SPRING_FINISH_POSITION;
            this.mExitDegreesSection = (this.mRotateExitToDegrees - this.mRotateExitFromDegrees) / SPRING_FINISH_POSITION;
            this.mLastEnterDegrees = (int) r1;
            this.mEnterAlphaSection = 0.025f;
            this.mExitAlphaSection = -0.025f;
            TransitionLog.debug("ScreenRotation initAnimatingStatus --mEnterDegreesSection =" + this.mEnterDegreesSection + ",mExitDegreesSection=" + this.mExitDegreesSection + ",mEnterAlphaSection=" + this.mEnterAlphaSection + ",mExitAlphaSection=" + this.mExitAlphaSection + ",mPivotX=" + this.mPivotX + ",mPivotY=" + this.mPivotY);
        }

        private void initRotationStatus() {
            int iDeltaRotation = RotationUtils.deltaRotation(ScreenRotationSpringAnimation.this.mEndRotation, ScreenRotationSpringAnimation.this.mStartRotation);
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
                this.mRotateEnterFromDegrees = ScreenRotationSpringAnimation.ROTATION_DEGREES_180;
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
            TransitionLog.debug("ScreenRotation buildSpringAnim --finishCallback ");
            consumer.accept(windowAnimation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$buildSpringAnim$1(ValueAnimator valueAnimator) {
            applyTransformForTarget();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$buildSpringAnimInner$2(ArrayList arrayList, ShellExecutor shellExecutor, Runnable runnable, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            TransitionLog.debug("ScreenRotation buildSpringAnimInner --endListener canceled " + z + ",animation " + dynamicAnimation + "," + arrayList.size());
            arrayList.remove(dynamicAnimation);
            if (!arrayList.isEmpty() || this.mAnimationFinished) {
                return;
            }
            try {
                AdfrV32FrameRateUtils.setFrameRateEnd(ScreenRotationSpringAnimation.this.mDisplayAnimLeash, ScreenRotationSpringAnimation.this.mAnimationVelocityCalculator, ScreenRotationSpringAnimation.this.mExtraBundle);
            } catch (Exception e) {
                TransitionLog.e(e, "onAnimationFinish error");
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
                TransitionLog.debug("ScreenRotation loadSpringState exception " + e);
            }
            TransitionLog.debug("ScreenRotation loadSpringState animStr=" + str2 + ",springStatus = " + springState);
            return springState;
        }

        private void loadTestStatus() {
            this.mDebugEnable = SystemProperties.getBoolean("debug.spring.debug.enable", false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startSpringAnimation() {
            TransitionLog.debug("ScreenRotation startSpringAnimation mAnimationStarted =" + this.mAnimationStarted + ",mAnimationFinished =" + this.mAnimationFinished);
            if (this.mAnimationStarted || this.mAnimationFinished) {
                return;
            }
            this.mAnimationStarted = true;
            SpringAnimation springAnimation = this.mAlphaSpringAnimation;
            if (springAnimation != null) {
                springAnimation.start();
            }
            if (this.mSpringAnimation != null) {
                try {
                    AdfrV32FrameRateUtils.setRateLowPrecisionIfNeed(ScreenRotationSpringAnimation.this.mDisplayAnimLeash, ScreenRotationSpringAnimation.this.mExtraBundle);
                } catch (Exception e) {
                    TransitionLog.e(e, "onAnimationStart error");
                }
                this.mSpringAnimation.start();
            }
            SpringAnimation springAnimation2 = this.mShotAlphaAnimation;
            if (springAnimation2 != null) {
                springAnimation2.start();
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

    public ScreenRotationSpringAnimation(TransactionPool transactionPool, SurfaceControl.Transaction transaction, TransitionInfo.Change change, int i, TransitionInfo transitionInfo, boolean z) {
        String str;
        SurfaceControl surfaceControl;
        this.mKeyguardLocked = false;
        this.mChange = null;
        this.mTransactionPool = transactionPool;
        this.mTransaction = transactionPool.acquire();
        this.mChange = change;
        SurfaceControl leash = change.getLeash();
        this.mSurfaceControl = leash;
        int iWidth = change.getStartAbsBounds().width();
        this.mStartWidth = iWidth;
        int iHeight = change.getStartAbsBounds().height();
        this.mStartHeight = iHeight;
        int iWidth2 = change.getEndAbsBounds().width();
        this.mEndWidth = iWidth2;
        int iHeight2 = change.getEndAbsBounds().height();
        this.mEndHeight = iHeight2;
        this.mStartRotation = change.getStartRotation();
        this.mEndRotation = change.getEndRotation();
        this.mExtraBundle.putString(AdfrV32FrameRateUtils.REFRESH_RATE_RECT, change.getStartAbsBounds().flattenToString());
        this.mExtraBundle.putInt(AdfrV32FrameRateUtils.KEY_ANIMATION_TYPE, TransitionAnimationUtil.isFoldDevice() && !TransitionAnimationUtil.isFlipDevice() && AdaptiveSmoothShellAnimManager.getInstance().isFoldChangeOpen(this.mInfo) ? AdfrV32FrameRateUtils.TYPE_FOLD_CHANGE_ANIMATION : AdfrV32FrameRateUtils.TYPE_ROTATION_ANIMATION);
        this.mKeyguardLocked = change.hasFlags(1) && (transitionInfo.getFlags() & 64) == 64;
        this.mInfo = transitionInfo;
        SurfaceControl leash2 = transitionInfo.getRoot(TransitionUtil.rootIndexFor(change, transitionInfo)).getLeash();
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setParent(leash2).setEffectLayer().setCallsite("ShellRotationAnimation").setName("Animation leash of screenshot rotation").build();
        this.mShotAnimLeash = surfaceControlBuild;
        try {
            if (change.getSnapshot() != null) {
                SurfaceControl snapshot = change.getSnapshot();
                this.mScreenshotLayer = snapshot;
                transaction.reparent(snapshot, surfaceControlBuild);
                this.mStartLuma = change.getSnapshotLuma();
                str = "ShellRotationAnimation";
                surfaceControl = surfaceControlBuild;
            } else if (AdaptiveSmoothShellAnimManager.getInstance().isFoldChangeOpen(this.mInfo)) {
                surfaceControl = surfaceControlBuild;
                AdaptiveSmoothShellAnimManager.getInstance().initAnimLayerWhenFolding(transaction, surfaceControl, this.mInfo, iWidth, iHeight);
                str = "ShellRotationAnimation";
                SurfaceControl surfaceControlBuild2 = new SurfaceControl.Builder().setParent(surfaceControl).setBLASTLayer().setSecure(false).setOpaque(true).setCallsite(str).setName("RotationLayer").build();
                this.mScreenshotLayer = surfaceControlBuild2;
                transaction.setColor(surfaceControlBuild2, new float[]{0.0f, 0.0f, 0.0f});
                transaction.show(this.mScreenshotLayer);
            } else {
                str = "ShellRotationAnimation";
                surfaceControl = surfaceControlBuild;
                ScreenCaptureInternal.ScreenshotHardwareBuffer screenshotHardwareBufferCaptureLayers = ScreenCaptureInternal.captureLayers(new ScreenCaptureInternal.LayerCaptureArgs.Builder(leash).setSecureContentPolicy(1).setProtectedContentPolicy(1).setSourceCrop(new Rect(0, 0, iWidth, iHeight)).setUid(-222L).build());
                if (screenshotHardwareBufferCaptureLayers == null) {
                    Slog.w(TAG, "Unable to take screenshot of display");
                    return;
                }
                SurfaceControl surfaceControlBuild3 = new SurfaceControl.Builder().setParent(surfaceControl).setBLASTLayer().setSecure(screenshotHardwareBufferCaptureLayers.containsSecureLayers()).setOpaque(true).setCallsite(str).setName("RotationLayer").build();
                this.mScreenshotLayer = surfaceControlBuild3;
                TransitionAnimation.configureScreenshotLayer(transaction, surfaceControlBuild3, screenshotHardwareBufferCaptureLayers);
                HardwareBuffer hardwareBuffer = screenshotHardwareBufferCaptureLayers.getHardwareBuffer();
                transaction.show(this.mScreenshotLayer);
                this.mStartLuma = TransitionAnimation.getBorderLuma(hardwareBuffer, screenshotHardwareBufferCaptureLayers.getColorSpace(), leash);
                hardwareBuffer.close();
            }
            if ((i & 1) != 0) {
                SurfaceControl surfaceControlBuild4 = new SurfaceControl.Builder().setCallsite(str).setParent(leash2).setEffectLayer().setOpaque(true).setName("BackEffect").build();
                this.mDisplayAnimLeash = surfaceControlBuild4;
                transaction.setColor(surfaceControlBuild4, new float[]{0.0f, 0.0f, 0.0f});
                transaction.reparent(leash, this.mDisplayAnimLeash).show(this.mDisplayAnimLeash);
            } else {
                SurfaceControl surfaceControlBuild5 = new SurfaceControl.Builder().setCallsite(str).setParent(leash2).setContainerLayer().setName("BackEffect_Animation_Leash").build();
                this.mDisplayAnimLeash = surfaceControlBuild5;
                transaction.reparent(leash, surfaceControlBuild5).show(this.mDisplayAnimLeash);
            }
            transaction.setLayer(surfaceControl, 50);
            transaction.show(surfaceControl);
            transaction.setCrop(this.mDisplayAnimLeash, new Rect(0, 0, iWidth2, iHeight2));
            transaction.setLayer(this.mDisplayAnimLeash, 10);
            transaction.setAlpha(this.mDisplayAnimLeash, 0.0f);
            if (AdaptiveSmoothShellAnimManager.getInstance().hookScreenRotateBackColor(transitionInfo, change)) {
                SurfaceControl surfaceControlBuild6 = new SurfaceControl.Builder().setParent(leash2).setColorLayer().setOpaque(true).setCallsite(str).setName("BackColorSurface").build();
                this.mBackColorSurface = surfaceControlBuild6;
                transaction.setLayer(surfaceControlBuild6, -1);
                if (!SplitToggleHelper.getInstance().hookPocketStudioRotateBgColor(transaction, this.mBackColorSurface)) {
                    SurfaceControl surfaceControl2 = this.mBackColorSurface;
                    float f = this.mStartLuma;
                    transaction.setColor(surfaceControl2, new float[]{f, f, f});
                }
                transaction.show(this.mBackColorSurface);
            }
        } catch (Surface.OutOfResourcesException e) {
            Slog.w(TAG, "Unable to allocate freeze surface", e);
        }
        setScreenshotTransform(transaction);
        if (z) {
            return;
        }
        transaction.apply();
    }

    private void setScreenshotTransform(SurfaceControl.Transaction transaction) {
        if (this.mScreenshotLayer == null) {
            return;
        }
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
        transaction.setPosition(this.mScreenshotLayer, fArr[2], fArr[5]);
        SurfaceControl surfaceControl = this.mScreenshotLayer;
        float[] fArr2 = this.mTmpFloats;
        transaction.setMatrix(surfaceControl, fArr2[0], fArr2[3], fArr2[1], fArr2[4]);
    }

    public WindowAnimation buildAnimation(@NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        if (this.mScreenshotLayer == null) {
            return null;
        }
        SpringRotateScaleAnim springRotateScaleAnim = new SpringRotateScaleAnim();
        this.mWallpaperSpringAnim = springRotateScaleAnim;
        WindowAnimation windowAnimationBuildSpringAnim = springRotateScaleAnim.buildSpringAnim(consumer, shellExecutor);
        TransitionJankTracker.getInstance().taskAnimationBegin(6, 800L);
        return windowAnimationBuildSpringAnim;
    }

    public void kill(SurfaceControl.Transaction transaction) {
        TransitionLog.always("ScreenRotation kill---, remove " + this.mShotAnimLeash);
        OplusPanoramaWorkBranchAnimController.getInstance().onRotationAnimationKilled();
        SurfaceControl.Transaction transaction2 = transaction != null ? transaction : this.mTransaction;
        if (this.mShotAnimLeash.isValid()) {
            transaction2.remove(this.mShotAnimLeash);
        }
        SurfaceControl surfaceControl = this.mScreenshotLayer;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction2.remove(this.mScreenshotLayer);
        }
        SurfaceControl surfaceControl2 = this.mBackColorSurface;
        if (surfaceControl2 != null && surfaceControl2.isValid()) {
            transaction2.remove(this.mBackColorSurface);
        }
        SurfaceControl surfaceControl3 = this.mDisplayAnimLeash;
        if (surfaceControl3 != null && surfaceControl3.isValid()) {
            transaction2.remove(this.mDisplayAnimLeash);
        }
        if (transaction == null) {
            transaction2.apply();
            this.mTransactionPool.release(transaction2);
        }
    }
}
