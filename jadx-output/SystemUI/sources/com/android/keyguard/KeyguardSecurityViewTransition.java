package com.android.keyguard;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyguardSecurityViewTransition extends Transition {
    public static final Companion Companion = new Companion();
    public static final String PROP_BOUNDS = "securityViewLocation:bounds";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.KeyguardSecurityViewTransition$createAnimator$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ Rect $endRect;
        public /* synthetic */ Interpolator $fadeInInterpolator;
        public /* synthetic */ Interpolator $fadeOutInterpolator;
        public /* synthetic */ float $initialAlpha;
        public /* synthetic */ Interpolator $positionInterpolator;
        public /* synthetic */ Rect $startRect;
        public /* synthetic */ int $totalTranslation;
        public /* synthetic */ View $v;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            boolean z = valueAnimator.getAnimatedFraction() < 0.2f;
            float interpolation = this.$positionInterpolator.getInterpolation(valueAnimator.getAnimatedFraction());
            int i = this.$totalTranslation;
            int i2 = (int) (interpolation * i);
            int i3 = i - i2;
            if (this.$endRect.left < this.$startRect.left) {
                i2 = -i2;
                i3 = -i3;
            }
            if (z) {
                this.$v.setAlpha(this.$fadeOutInterpolator.getInterpolation(MathUtils.constrainedMap(1.0f, 0.0f, 0.0f, 0.2f, valueAnimator.getAnimatedFraction())) * this.$initialAlpha);
                View view = this.$v;
                boolean z2 = view instanceof KeyguardSecurityViewFlipper;
                Rect rect = this.$startRect;
                if (z2) {
                    view.setLeftTopRightBottom(rect.left + i2, rect.top, rect.right + i2, rect.bottom);
                    return;
                } else {
                    view.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
                    return;
                }
            }
            this.$v.setAlpha(this.$fadeInInterpolator.getInterpolation(MathUtils.constrainedMap(0.0f, 1.0f, 0.2f, 1.0f, valueAnimator.getAnimatedFraction())));
            View view2 = this.$v;
            boolean z3 = view2 instanceof KeyguardSecurityViewFlipper;
            Rect rect2 = this.$endRect;
            if (z3) {
                view2.setLeftTopRightBottom(rect2.left - i3, rect2.top, rect2.right - i3, rect2.bottom);
            } else {
                view2.setLeftTopRightBottom(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
    }

    public static void captureValues(TransitionValues transitionValues) {
        Rect rect = new Rect();
        rect.left = transitionValues.view.getLeft();
        rect.top = transitionValues.view.getTop();
        rect.right = transitionValues.view.getRight();
        rect.bottom = transitionValues.view.getBottom();
        transitionValues.values.put(PROP_BOUNDS, rect);
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        if (transitionValues != null) {
            captureValues(transitionValues);
        }
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        if (transitionValues != null) {
            captureValues(transitionValues);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, android.animation.ValueAnimator] */
    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) throws Resources.NotFoundException {
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(viewGroup.getContext(), R.interpolator.fast_out_extra_slow_in);
        Interpolator interpolator = Interpolators.FAST_OUT_LINEAR_IN;
        Interpolator interpolator2 = Interpolators.LINEAR_OUT_SLOW_IN;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? OfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ref$ObjectRef.element = OfFloat;
        OfFloat.setDuration(500L);
        ((ValueAnimator) ref$ObjectRef.element).setInterpolator(Interpolators.LINEAR);
        Rect rect = (Rect) transitionValues.values.get(PROP_BOUNDS);
        Rect rect2 = (Rect) transitionValues2.values.get(PROP_BOUNDS);
        final View view = transitionValues.view;
        int dimension = (int) viewGroup.getResources().getDimension(com.android.systemui.R.dimen.security_shift_animation_translation);
        final boolean z = view.hasOverlappingRendering() && view.getLayerType() != 2;
        if (z) {
            view.setLayerType(2, null);
        }
        float alpha = view.getAlpha();
        ((ValueAnimator) ref$ObjectRef.element).addListener(new AnimatorListenerAdapter() { // from class: com.android.keyguard.KeyguardSecurityViewTransition.createAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ref$ObjectRef.element = null;
                if (z) {
                    view.setLayerType(0, null);
                }
            }
        });
        ValueAnimator valueAnimator = (ValueAnimator) ref$ObjectRef.element;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$positionInterpolator = interpolatorLoadInterpolator;
        anonymousClass2.$totalTranslation = dimension;
        anonymousClass2.$endRect = rect2;
        anonymousClass2.$startRect = rect;
        anonymousClass2.$fadeOutInterpolator = interpolator;
        anonymousClass2.$v = view;
        anonymousClass2.$initialAlpha = alpha;
        anonymousClass2.$fadeInInterpolator = interpolator2;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(anonymousClass2);
        ((ValueAnimator) ref$ObjectRef.element).start();
        return (Animator) ref$ObjectRef.element;
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return new String[]{PROP_BOUNDS};
    }
}
