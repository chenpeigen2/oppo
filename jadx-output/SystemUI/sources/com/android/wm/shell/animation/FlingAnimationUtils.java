package com.android.wm.shell.animation;

import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.core.animation.Animator;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class FlingAnimationUtils {
    private static final float HIGH_VELOCITY_DP_PER_SECOND = 3000.0f;
    private static final float LINEAR_OUT_FASTER_IN_X2 = 0.5f;
    private static final float LINEAR_OUT_FASTER_IN_Y2_MAX = 0.5f;
    private static final float LINEAR_OUT_FASTER_IN_Y2_MIN = 0.4f;
    private static final float LINEAR_OUT_SLOW_IN_START_GRADIENT = 0.75f;
    private static final float LINEAR_OUT_SLOW_IN_X2 = 0.35f;
    private static final float LINEAR_OUT_SLOW_IN_X2_MAX = 0.68f;
    private static final float MIN_VELOCITY_DP_PER_SECOND = 250.0f;
    private static final String TAG = "FlingAnimationUtils";
    private AnimatorProperties mAnimatorProperties;
    private float mCachedStartGradient;
    private float mCachedVelocityFactor;
    private float mHighVelocityPxPerSecond;
    private PathInterpolator mInterpolator;
    private float mLinearOutSlowInX2;
    private float mMaxLengthSeconds;
    private float mMinVelocityPxPerSecond;
    private final float mSpeedUpFactor;
    private final float mY2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class Builder {
        private final DisplayMetrics mDisplayMetrics;
        float mMaxLengthSeconds;
        float mSpeedUpFactor;
        float mX2;
        float mY2;

        public Builder(DisplayMetrics displayMetrics) {
            this.mDisplayMetrics = displayMetrics;
            reset();
        }

        public FlingAnimationUtils build() {
            return new FlingAnimationUtils(this.mDisplayMetrics, this.mMaxLengthSeconds, this.mSpeedUpFactor, this.mX2, this.mY2);
        }

        public Builder reset() {
            this.mMaxLengthSeconds = 0.0f;
            this.mSpeedUpFactor = 0.0f;
            this.mX2 = -1.0f;
            this.mY2 = 1.0f;
            return this;
        }

        public Builder setMaxLengthSeconds(float f) {
            this.mMaxLengthSeconds = f;
            return this;
        }

        public Builder setSpeedUpFactor(float f) {
            this.mSpeedUpFactor = f;
            return this;
        }

        public Builder setX2(float f) {
            this.mX2 = f;
            return this;
        }

        public Builder setY2(float f) {
            this.mY2 = f;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InterpolatorInterpolator implements Interpolator {
        private Interpolator mCrossfader;
        private Interpolator mInterpolator1;
        private Interpolator mInterpolator2;

        public InterpolatorInterpolator(Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3) {
            this.mInterpolator1 = interpolator;
            this.mInterpolator2 = interpolator2;
            this.mCrossfader = interpolator3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float interpolation = this.mCrossfader.getInterpolation(f);
            float interpolation2 = this.mInterpolator1.getInterpolation(f);
            return (this.mInterpolator2.getInterpolation(f) * interpolation) + (interpolation2 * (1.0f - interpolation));
        }
    }

    public FlingAnimationUtils(DisplayMetrics displayMetrics, float f, float f2, float f3, float f4) {
        this.mAnimatorProperties = new AnimatorProperties(0);
        this.mCachedStartGradient = -1.0f;
        this.mCachedVelocityFactor = -1.0f;
        this.mMaxLengthSeconds = f;
        this.mSpeedUpFactor = f2;
        if (f3 < 0.0f) {
            this.mLinearOutSlowInX2 = interpolate(LINEAR_OUT_SLOW_IN_X2, LINEAR_OUT_SLOW_IN_X2_MAX, f2);
        } else {
            this.mLinearOutSlowInX2 = f3;
        }
        this.mY2 = f4;
        float f5 = displayMetrics.density;
        this.mMinVelocityPxPerSecond = MIN_VELOCITY_DP_PER_SECOND * f5;
        this.mHighVelocityPxPerSecond = f5 * HIGH_VELOCITY_DP_PER_SECOND;
    }

    private float calculateLinearOutFasterInY2(float f) {
        float f2 = this.mMinVelocityPxPerSecond;
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - f2) / (this.mHighVelocityPxPerSecond - f2)));
        return (fMax * 0.5f) + ((1.0f - fMax) * 0.4f);
    }

    private AnimatorProperties getDismissingProperties(float f, float f2, float f3, float f4) {
        float f5 = f2 - f;
        float fPow = (float) (Math.pow(Math.abs(f5) / f4, 0.5d) * this.mMaxLengthSeconds);
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f3);
        float fCalculateLinearOutFasterInY2 = calculateLinearOutFasterInY2(fAbs2);
        PathInterpolator pathInterpolator = new PathInterpolator(0.0f, 0.0f, 0.5f, fCalculateLinearOutFasterInY2);
        float f6 = ((fCalculateLinearOutFasterInY2 / 0.5f) * fAbs) / fAbs2;
        if (f6 <= fPow) {
            this.mAnimatorProperties.mInterpolator = pathInterpolator;
            fPow = f6;
        } else if (fAbs2 >= this.mMinVelocityPxPerSecond) {
            this.mAnimatorProperties.mInterpolator = new InterpolatorInterpolator(new VelocityInterpolator(fPow, fAbs2, fAbs, 0), pathInterpolator, Interpolators.LINEAR_OUT_SLOW_IN);
        } else {
            this.mAnimatorProperties.mInterpolator = Interpolators.FAST_OUT_LINEAR_IN;
        }
        AnimatorProperties animatorProperties = this.mAnimatorProperties;
        animatorProperties.mDuration = (long) (fPow * 1000.0f);
        return animatorProperties;
    }

    private Interpolator getInterpolator(float f, float f2) {
        if (Float.isNaN(f2)) {
            Log.e(TAG, "Invalid velocity factor", new Throwable());
            return Interpolators.LINEAR_OUT_SLOW_IN;
        }
        if (f != this.mCachedStartGradient || f2 != this.mCachedVelocityFactor) {
            float f3 = (1.0f - f2) * this.mSpeedUpFactor;
            float f4 = f3 * f;
            float f5 = this.mLinearOutSlowInX2;
            float f6 = this.mY2;
            try {
                this.mInterpolator = new PathInterpolator(f3, f4, f5, f6);
                this.mCachedStartGradient = f;
                this.mCachedVelocityFactor = f2;
            } catch (IllegalArgumentException e) {
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("Illegal path with x1=", f3, " y1=", f4, " x2=");
                sbM.append(f5);
                sbM.append(" y2=");
                sbM.append(f6);
                throw new IllegalArgumentException(sbM.toString(), e);
            }
        }
        return this.mInterpolator;
    }

    private AnimatorProperties getProperties(float f, float f2, float f3, float f4) {
        float f5 = f2 - f;
        float fSqrt = (float) (Math.sqrt(Math.abs(f5) / f4) * this.mMaxLengthSeconds);
        float fAbs = Math.abs(f5);
        float fAbs2 = Math.abs(f3);
        float fMin = this.mSpeedUpFactor != 0.0f ? Math.min(fAbs2 / HIGH_VELOCITY_DP_PER_SECOND, 1.0f) : 1.0f;
        float fInterpolate = interpolate(0.75f, this.mY2 / this.mLinearOutSlowInX2, fMin);
        float f6 = (fInterpolate * fAbs) / fAbs2;
        Interpolator interpolator = getInterpolator(fInterpolate, fMin);
        if (f6 <= fSqrt) {
            this.mAnimatorProperties.mInterpolator = interpolator;
            fSqrt = f6;
        } else if (fAbs2 >= this.mMinVelocityPxPerSecond) {
            this.mAnimatorProperties.mInterpolator = new InterpolatorInterpolator(new VelocityInterpolator(fSqrt, fAbs2, fAbs, 0), interpolator, Interpolators.LINEAR_OUT_SLOW_IN);
        } else {
            this.mAnimatorProperties.mInterpolator = Interpolators.FAST_OUT_SLOW_IN;
        }
        AnimatorProperties animatorProperties = this.mAnimatorProperties;
        animatorProperties.mDuration = (long) (fSqrt * 1000.0f);
        return animatorProperties;
    }

    private static float interpolate(float f, float f2, float f3) {
        return (f2 * f3) + ((1.0f - f3) * f);
    }

    public void apply(Animator animator, float f, float f2, float f3, float f4) {
        AnimatorProperties properties = getProperties(f, f2, f3, f4);
        animator.setDuration(properties.mDuration);
        animator.setInterpolator(properties.getInterpolator());
    }

    public void applyDismissing(android.animation.Animator animator, float f, float f2, float f3, float f4) {
        AnimatorProperties dismissingProperties = getDismissingProperties(f, f2, f3, f4);
        animator.setDuration(dismissingProperties.mDuration);
        animator.setInterpolator(dismissingProperties.mInterpolator);
    }

    public float getHighVelocityPxPerSecond() {
        return this.mHighVelocityPxPerSecond;
    }

    public float getMinVelocityPxPerSecond() {
        return this.mMinVelocityPxPerSecond;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AnimatorProperties {
        long mDuration;
        Interpolator mInterpolator;

        public /* synthetic */ AnimatorProperties(int i) {
            this();
        }

        public androidx.core.animation.Interpolator getInterpolator() {
            Interpolator interpolator = this.mInterpolator;
            Objects.requireNonNull(interpolator);
            FlingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0 flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0 = new FlingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0();
            flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0.f$0 = interpolator;
            VarHandle.storeStoreFence();
            return flingAnimationUtils$AnimatorProperties$$ExternalSyntheticLambda0;
        }

        private AnimatorProperties() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class VelocityInterpolator implements Interpolator {
        private float mDiff;
        private float mDurationSeconds;
        private float mVelocity;

        private VelocityInterpolator(float f, float f2, float f3) {
            this.mDurationSeconds = f;
            this.mVelocity = f2;
            this.mDiff = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return ((f * this.mDurationSeconds) * this.mVelocity) / this.mDiff;
        }

        public /* synthetic */ VelocityInterpolator(float f, float f2, float f3, int i) {
            this(f, f2, f3);
        }
    }

    public void applyDismissing(ViewPropertyAnimator viewPropertyAnimator, float f, float f2, float f3, float f4) {
        AnimatorProperties dismissingProperties = getDismissingProperties(f, f2, f3, f4);
        viewPropertyAnimator.setDuration(dismissingProperties.mDuration);
        viewPropertyAnimator.setInterpolator(dismissingProperties.mInterpolator);
    }

    public void apply(Animator animator, float f, float f2, float f3) {
        apply(animator, f, f2, f3, Math.abs(f2 - f));
    }

    public void apply(ViewPropertyAnimator viewPropertyAnimator, float f, float f2, float f3) {
        apply(viewPropertyAnimator, f, f2, f3, Math.abs(f2 - f));
    }

    public void apply(android.animation.Animator animator, float f, float f2, float f3, float f4) {
        AnimatorProperties properties = getProperties(f, f2, f3, f4);
        animator.setDuration(properties.mDuration);
        animator.setInterpolator(properties.mInterpolator);
    }

    public void apply(android.animation.Animator animator, float f, float f2, float f3) {
        apply(animator, f, f2, f3, Math.abs(f2 - f));
    }

    public void apply(ViewPropertyAnimator viewPropertyAnimator, float f, float f2, float f3, float f4) {
        AnimatorProperties properties = getProperties(f, f2, f3, f4);
        viewPropertyAnimator.setDuration(properties.mDuration);
        viewPropertyAnimator.setInterpolator(properties.mInterpolator);
    }

    public FlingAnimationUtils(DisplayMetrics displayMetrics, float f, float f2) {
        this(displayMetrics, f, f2, -1.0f, 1.0f);
    }

    public FlingAnimationUtils(DisplayMetrics displayMetrics, float f) {
        this(displayMetrics, f, 0.0f);
    }
}
