package com.android.systemui.keyguard.ui.view.layout.sections.transitions;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.view.ViewGroup;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockPositionAnimationArgs;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultClockSteppingTransition extends Transition {
    public static final Companion Companion = new Companion();
    private static final String PROP_BOUNDS_LEFT = "DefaultClockSteppingTransition:boundsLeft";
    private static final String PROP_X_IN_WINDOW = "DefaultClockSteppingTransition:xInWindow";
    private static final String[] TRANSITION_PROPERTIES = {PROP_BOUNDS_LEFT, PROP_X_IN_WINDOW};
    private final ClockController clock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.view.layout.sections.transitions.DefaultClockSteppingTransition$createAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ int $direction;
        public /* synthetic */ int $fromLeft;
        public /* synthetic */ DefaultClockSteppingTransition this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.this$0.clock.getLargeClock().getAnimations().onPositionAnimated(new ClockPositionAnimationArgs(this.$fromLeft, this.$direction, valueAnimator.getAnimatedFraction()));
        }
    }

    public DefaultClockSteppingTransition(ClockController clockController) {
        this.clock = clockController;
        setInterpolator(Interpolators.LINEAR);
        setDuration(1000L);
        addTarget(clockController.getLargeClock().getView());
        addTarget(R.id.date_smartspace_view_large);
    }

    public static void captureValues(TransitionValues transitionValues) {
        transitionValues.values.put(PROP_BOUNDS_LEFT, Integer.valueOf(transitionValues.view.getLeft()));
        int[] iArr = new int[2];
        transitionValues.view.getLocationInWindow(iArr);
        transitionValues.values.put(PROP_X_IN_WINDOW, Integer.valueOf(iArr[0]));
    }

    @Override // android.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        int iIntValue = ((Integer) transitionValues.values.get(PROP_BOUNDS_LEFT)).intValue();
        int i = ((Integer) transitionValues2.values.get(PROP_X_IN_WINDOW)).intValue() - ((Integer) transitionValues.values.get(PROP_X_IN_WINDOW)).intValue() > 0 ? 1 : -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$fromLeft = iIntValue;
        anonymousClass1.$direction = i;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        return valueAnimatorOfFloat;
    }

    @Override // android.transition.Transition
    public String[] getTransitionProperties() {
        return TRANSITION_PROPERTIES;
    }
}
