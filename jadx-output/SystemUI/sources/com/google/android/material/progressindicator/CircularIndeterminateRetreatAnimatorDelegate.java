package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.android.systemui.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.math.MathUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.google.android.material.progressindicator.DrawingDelegate;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CircularIndeterminateRetreatAnimatorDelegate extends IndeterminateAnimatorDelegate {
    public static final AnonymousClass3 ANIMATION_FRACTION;
    public static final AnonymousClass3 COMPLETE_END_FRACTION;
    public static final FastOutSlowInInterpolator DEFAULT_INTERPOLATOR = AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
    public static final int[] DELAY_SPINS_IN_MS = {0, 1500, 3000, 4500};
    public static final float[] END_FRACTION_RANGE = {0.1f, 0.87f};
    public float animationFraction;
    public ObjectAnimator animator;
    public Animatable2Compat.AnimationCallback animatorCompleteCallback;
    public final CircularProgressIndicatorSpec baseSpec;
    public ObjectAnimator completeEndAnimator;
    public float completeEndFraction;
    public int indicatorColorIndexOffset;
    public final TimeInterpolator standardInterpolator;

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate$3] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate$3] */
    static {
        final int i = 0;
        Class<Float> cls = Float.class;
        ANIMATION_FRACTION = new Property(cls, "animationFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate.3
            @Override // android.util.Property
            public final Object get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((CircularIndeterminateRetreatAnimatorDelegate) obj).getAnimationFraction());
                    default:
                        return Float.valueOf(((CircularIndeterminateRetreatAnimatorDelegate) obj).getCompleteEndFraction());
                }
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((CircularIndeterminateRetreatAnimatorDelegate) obj).setAnimationFraction(((Float) obj2).floatValue());
                        break;
                    default:
                        ((CircularIndeterminateRetreatAnimatorDelegate) obj).setCompleteEndFraction(((Float) obj2).floatValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        COMPLETE_END_FRACTION = new Property(cls, "completeEndFraction") { // from class: com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate.3
            @Override // android.util.Property
            public final Object get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((CircularIndeterminateRetreatAnimatorDelegate) obj).getAnimationFraction());
                    default:
                        return Float.valueOf(((CircularIndeterminateRetreatAnimatorDelegate) obj).getCompleteEndFraction());
                }
            }

            @Override // android.util.Property
            public final void set(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((CircularIndeterminateRetreatAnimatorDelegate) obj).setAnimationFraction(((Float) obj2).floatValue());
                        break;
                    default:
                        ((CircularIndeterminateRetreatAnimatorDelegate) obj).setCompleteEndFraction(((Float) obj2).floatValue());
                        break;
                }
            }
        };
    }

    public CircularIndeterminateRetreatAnimatorDelegate(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.indicatorColorIndexOffset = 0;
        this.animatorCompleteCallback = null;
        this.baseSpec = circularProgressIndicatorSpec;
        this.standardInterpolator = MotionUtils.resolveThemeInterpolator(context, R.attr.motionEasingStandardInterpolator, DEFAULT_INTERPOLATOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimationFraction() {
        return this.animationFraction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCompleteEndFraction() {
        return this.completeEndFraction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCompleteEndFraction(float f) {
        this.completeEndFraction = f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void cancelAnimatorImmediately() {
        ObjectAnimator objectAnimator = this.animator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void invalidateSpecValues() {
        maybeInitializeAnimators$1();
        ObjectAnimator objectAnimator = this.animator;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = this.baseSpec;
        objectAnimator.setDuration((long) (circularProgressIndicatorSpec.indeterminateAnimatorDurationScale * 6000.0f));
        this.completeEndAnimator.setDuration((long) (circularProgressIndicatorSpec.indeterminateAnimatorDurationScale * 500.0f));
        resetPropertiesForNewStart();
    }

    public final void maybeInitializeAnimators$1() {
        ObjectAnimator objectAnimator = this.animator;
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = this.baseSpec;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, 0.0f, 1.0f);
            this.animator = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration((long) (circularProgressIndicatorSpec.indeterminateAnimatorDurationScale * 6000.0f));
            this.animator.setInterpolator(null);
            this.animator.setRepeatCount(-1);
            final int i = 0;
            this.animator.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate.1
                public final /* synthetic */ CircularIndeterminateRetreatAnimatorDelegate this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 1:
                            super.onAnimationEnd(animator);
                            this.this$0.cancelAnimatorImmediately();
                            CircularIndeterminateRetreatAnimatorDelegate circularIndeterminateRetreatAnimatorDelegate = this.this$0;
                            Animatable2Compat.AnimationCallback animationCallback = circularIndeterminateRetreatAnimatorDelegate.animatorCompleteCallback;
                            if (animationCallback != null) {
                                animationCallback.onAnimationEnd(circularIndeterminateRetreatAnimatorDelegate.drawable);
                                break;
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    switch (i) {
                        case 0:
                            super.onAnimationRepeat(animator);
                            CircularIndeterminateRetreatAnimatorDelegate circularIndeterminateRetreatAnimatorDelegate = this.this$0;
                            circularIndeterminateRetreatAnimatorDelegate.indicatorColorIndexOffset = (circularIndeterminateRetreatAnimatorDelegate.indicatorColorIndexOffset + CircularIndeterminateRetreatAnimatorDelegate.DELAY_SPINS_IN_MS.length) % circularIndeterminateRetreatAnimatorDelegate.baseSpec.indicatorColors.length;
                            break;
                        default:
                            super.onAnimationRepeat(animator);
                            break;
                    }
                }
            });
        }
        if (this.completeEndAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, COMPLETE_END_FRACTION, 0.0f, 1.0f);
            this.completeEndAnimator = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration((long) (circularProgressIndicatorSpec.indeterminateAnimatorDurationScale * 500.0f));
            final int i2 = 1;
            this.completeEndAnimator.addListener(new AnimatorListenerAdapter(this) { // from class: com.google.android.material.progressindicator.CircularIndeterminateRetreatAnimatorDelegate.1
                public final /* synthetic */ CircularIndeterminateRetreatAnimatorDelegate this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 1:
                            super.onAnimationEnd(animator);
                            this.this$0.cancelAnimatorImmediately();
                            CircularIndeterminateRetreatAnimatorDelegate circularIndeterminateRetreatAnimatorDelegate = this.this$0;
                            Animatable2Compat.AnimationCallback animationCallback = circularIndeterminateRetreatAnimatorDelegate.animatorCompleteCallback;
                            if (animationCallback != null) {
                                animationCallback.onAnimationEnd(circularIndeterminateRetreatAnimatorDelegate.drawable);
                                break;
                            }
                            break;
                        default:
                            super.onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                    switch (i2) {
                        case 0:
                            super.onAnimationRepeat(animator);
                            CircularIndeterminateRetreatAnimatorDelegate circularIndeterminateRetreatAnimatorDelegate = this.this$0;
                            circularIndeterminateRetreatAnimatorDelegate.indicatorColorIndexOffset = (circularIndeterminateRetreatAnimatorDelegate.indicatorColorIndexOffset + CircularIndeterminateRetreatAnimatorDelegate.DELAY_SPINS_IN_MS.length) % circularIndeterminateRetreatAnimatorDelegate.baseSpec.indicatorColors.length;
                            break;
                        default:
                            super.onAnimationRepeat(animator);
                            break;
                    }
                }
            });
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void registerAnimatorsCompleteCallback(BaseProgressIndicator.AnonymousClass3 anonymousClass3) {
        this.animatorCompleteCallback = anonymousClass3;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void requestCancelAnimatorAfterCurrentCycle() {
        ObjectAnimator objectAnimator = this.completeEndAnimator;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.drawable.isVisible()) {
            this.completeEndAnimator.start();
        } else {
            cancelAnimatorImmediately();
        }
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void resetPropertiesForNewStart() {
        this.indicatorColorIndexOffset = 0;
        ((DrawingDelegate.ActiveIndicator) ((ArrayList) this.activeIndicators).get(0)).color = this.baseSpec.indicatorColors[0];
        this.completeEndFraction = 0.0f;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void setAnimationFraction(float f) {
        this.animationFraction = f;
        int i = (int) (f * 6000.0f);
        DrawingDelegate.ActiveIndicator activeIndicator = (DrawingDelegate.ActiveIndicator) ((ArrayList) this.activeIndicators).get(0);
        float f2 = this.animationFraction * 1080.0f;
        int[] iArr = DELAY_SPINS_IN_MS;
        float interpolation = 0.0f;
        for (int i2 : iArr) {
            interpolation += this.standardInterpolator.getInterpolation(IndeterminateAnimatorDelegate.getFractionInRange(i, i2, 500)) * 90.0f;
        }
        activeIndicator.rotationDegree = f2 + interpolation;
        float interpolation2 = this.standardInterpolator.getInterpolation(IndeterminateAnimatorDelegate.getFractionInRange(i, 0, 3000)) - this.standardInterpolator.getInterpolation(IndeterminateAnimatorDelegate.getFractionInRange(i, 3000, 3000));
        activeIndicator.startFraction = 0.0f;
        float[] fArr = END_FRACTION_RANGE;
        float fLerp = MathUtils.lerp(fArr[0], fArr[1], interpolation2);
        activeIndicator.endFraction = fLerp;
        float f3 = this.completeEndFraction;
        if (f3 > 0.0f) {
            activeIndicator.endFraction = (1.0f - f3) * fLerp;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= iArr.length) {
                break;
            }
            float fractionInRange = IndeterminateAnimatorDelegate.getFractionInRange(i, iArr[i3], 100);
            if (fractionInRange >= 0.0f && fractionInRange <= 1.0f) {
                int i4 = i3 + this.indicatorColorIndexOffset;
                int[] iArr2 = this.baseSpec.indicatorColors;
                int length = i4 % iArr2.length;
                int length2 = (length + 1) % iArr2.length;
                int i5 = iArr2[length];
                int i6 = iArr2[length2];
                float interpolation3 = this.standardInterpolator.getInterpolation(fractionInRange);
                DrawingDelegate.ActiveIndicator activeIndicator2 = (DrawingDelegate.ActiveIndicator) ((ArrayList) this.activeIndicators).get(0);
                ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
                Integer numValueOf = Integer.valueOf(i5);
                Integer numValueOf2 = Integer.valueOf(i6);
                argbEvaluatorCompat.getClass();
                activeIndicator2.color = ArgbEvaluatorCompat.evaluate(interpolation3, numValueOf, numValueOf2).intValue();
                break;
            }
            i3++;
        }
        this.drawable.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void startAnimator() {
        maybeInitializeAnimators$1();
        resetPropertiesForNewStart();
        this.animator.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public final void unregisterAnimatorsCompleteCallback() {
        this.animatorCompleteCallback = null;
    }
}
