package com.android.systemui.statusbar.notification;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.animation.ScreenOffAnimationGuardKt;
import com.oplus.systemui.notification.base.RowAnimatorExt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class PropertyAnimator {
    public static final RowAnimatorExt rowAnimatorExt = (RowAnimatorExt) DependencyEx.sDependency.getDependency(RowAnimatorExt.class);

    public static void cancelAnimation(View view, AnimatableProperty animatableProperty) {
        ValueAnimator valueAnimator = (ValueAnimator) view.getTag(animatableProperty.getAnimatorTag());
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public static void setProperty(View view, AnimatableProperty animatableProperty, float f, AnimationProperties animationProperties, boolean z) {
        int animatorTag = animatableProperty.getAnimatorTag();
        ViewState.AnonymousClass1 anonymousClass1 = ViewState.NO_NEW_ANIMATIONS;
        if (((ValueAnimator) view.getTag(animatorTag)) == null && !z) {
            animatableProperty.getProperty().set(view, Float.valueOf(f));
            return;
        }
        if (!z) {
            animationProperties = null;
        }
        startAnimation(view, animatableProperty, f, animationProperties);
    }

    public static void startAnimation(final View view, AnimatableProperty animatableProperty, float f, AnimationProperties animationProperties) {
        Property property = animatableProperty.getProperty();
        final int animationStartTag = animatableProperty.getAnimationStartTag();
        final int animationEndTag = animatableProperty.getAnimationEndTag();
        ViewState.AnonymousClass1 anonymousClass1 = ViewState.NO_NEW_ANIMATIONS;
        Float f2 = (Float) view.getTag(animationStartTag);
        Float f3 = (Float) view.getTag(animationEndTag);
        if (f3 == null || f3.floatValue() != f) {
            final int animatorTag = animatableProperty.getAnimatorTag();
            ValueAnimator valueAnimator = (ValueAnimator) view.getTag(animatorTag);
            AnimationFilter animationFilter = animationProperties != null ? animationProperties.getAnimationFilter() : null;
            if (animationFilter == null || !animationFilter.shouldAnimateProperty(property)) {
                if (valueAnimator == null) {
                    property.set(view, Float.valueOf(f));
                    return;
                }
                PropertyValuesHolder[] values = valueAnimator.getValues();
                float fFloatValue = f2.floatValue() + (f - f3.floatValue());
                values[0].setFloatValues(fFloatValue, f);
                view.setTag(animationStartTag, Float.valueOf(fFloatValue));
                view.setTag(animationEndTag, Float.valueOf(f));
                valueAnimator.setCurrentPlayTime(valueAnimator.getCurrentPlayTime());
                return;
            }
            Float f4 = (Float) property.get(view);
            AnimatorListenerAdapter animationFinishListener = animationProperties.getAnimationFinishListener(property);
            if (f4.equals(Float.valueOf(f))) {
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (animationFinishListener != null) {
                    animationFinishListener.onAnimationEnd(null);
                    return;
                }
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f4.floatValue(), f);
            PropertyAnimator$$ExternalSyntheticLambda0 propertyAnimator$$ExternalSyntheticLambda0 = new PropertyAnimator$$ExternalSyntheticLambda0();
            propertyAnimator$$ExternalSyntheticLambda0.f$0 = property;
            propertyAnimator$$ExternalSyntheticLambda0.f$1 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(propertyAnimator$$ExternalSyntheticLambda0);
            Interpolator customInterpolator = animationProperties.getCustomInterpolator(property);
            if (customInterpolator == null) {
                customInterpolator = Interpolators.FAST_OUT_SLOW_IN;
            }
            valueAnimatorOfFloat.setInterpolator(customInterpolator);
            valueAnimatorOfFloat.setDuration(ViewState.cancelAnimatorAndGetNewDuration(valueAnimator, animationProperties.duration));
            if (animationProperties.delay > 0 && (valueAnimator == null || valueAnimator.getAnimatedFraction() == 0.0f)) {
                valueAnimatorOfFloat.setStartDelay(animationProperties.delay);
            }
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.PropertyAnimator.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (((Animator) view.getTag(animatorTag)) != animator) {
                        Log.e("PropertyAnimator", "Unexpected Animator set during onAnimationEnd. Not cleaning up.");
                        return;
                    }
                    view.setTag(animatorTag, null);
                    view.setTag(animationStartTag, null);
                    view.setTag(animationEndTag, null);
                }
            });
            if (animationFinishListener != null) {
                valueAnimatorOfFloat.addListener(animationFinishListener);
            }
            ScreenOffAnimationGuardKt.enableScreenOffAnimationGuard(valueAnimatorOfFloat, view.getContext());
            ViewState.startAnimator(valueAnimatorOfFloat, animationFinishListener);
            view.setTag(animatorTag, valueAnimatorOfFloat);
            view.setTag(animationStartTag, f4);
            view.setTag(animationEndTag, Float.valueOf(f));
            rowAnimatorExt.onAnimatorStart(view, valueAnimatorOfFloat, animatorTag);
        }
    }
}
