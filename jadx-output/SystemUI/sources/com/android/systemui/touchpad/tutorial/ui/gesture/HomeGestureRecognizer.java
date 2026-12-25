package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.util.MathUtils;
import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HomeGestureRecognizer implements GestureRecognizer {
    public static final Companion Companion = new Companion();
    public int gestureCompletionCount;
    public final int gestureDistanceThresholdPx;
    public final float velocityThresholdPxPerMs;
    private final VelocityTracker velocityTracker;
    private final DistanceTracker distanceTracker = new DistanceTracker();
    private Function1 gestureStateChangedCallback = new HomeGestureRecognizer$$ExternalSyntheticLambda1(0);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public HomeGestureRecognizer(int i, float f, VelocityTracker velocityTracker) {
        this.gestureDistanceThresholdPx = i;
        this.velocityThresholdPxPerMs = f;
        this.velocityTracker = velocityTracker;
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        if (GestureRecognizerKt.isMultifingerTouchpadSwipe(motionEvent)) {
            if (!GestureRecognizerKt.isThreeFingerTouchpadSwipe(motionEvent)) {
                if (motionEvent.getActionMasked() == 1) {
                    this.gestureStateChangedCallback.invoke(GestureState.Error.INSTANCE);
                    return;
                }
                return;
            }
            DistanceGestureState distanceGestureStateProcessEvent = this.distanceTracker.processEvent(motionEvent);
            this.velocityTracker.accept(motionEvent);
            Function1 function1 = this.gestureStateChangedCallback;
            if (distanceGestureStateProcessEvent instanceof Finished) {
                if ((-((Finished) distanceGestureStateProcessEvent).getDeltaY()) < this.gestureDistanceThresholdPx || Math.abs(((VerticalVelocityTracker) this.velocityTracker).m6885calculateVelocityqaMRLV0()) < this.velocityThresholdPxPerMs) {
                    function1.invoke(GestureState.Error.INSTANCE);
                    return;
                } else {
                    function1.invoke(GestureState.Finished.INSTANCE);
                    return;
                }
            }
            if (distanceGestureStateProcessEvent instanceof Moving) {
                function1.invoke(new GestureState.InProgress(MathUtils.saturate((-((Moving) distanceGestureStateProcessEvent).getDeltaY()) / this.gestureDistanceThresholdPx), 2));
            } else if (distanceGestureStateProcessEvent instanceof Started) {
                function1.invoke(new GestureState.InProgress(0.0f, 3));
            }
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public void addGestureStateCallback(Function1 function1) {
        HomeGestureRecognizer$$ExternalSyntheticLambda0 homeGestureRecognizer$$ExternalSyntheticLambda0 = new HomeGestureRecognizer$$ExternalSyntheticLambda0();
        homeGestureRecognizer$$ExternalSyntheticLambda0.f$0 = function1;
        homeGestureRecognizer$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.gestureStateChangedCallback = homeGestureRecognizer$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new HomeGestureRecognizer$$ExternalSyntheticLambda1(1);
        this.gestureCompletionCount = 0;
    }
}
