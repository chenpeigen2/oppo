package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.util.MathUtils;
import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecentAppsGestureRecognizer implements GestureRecognizer {
    public final int gestureDistanceThresholdPx;
    public final float velocityThresholdPxPerMs;
    private final VelocityTracker velocityTracker;
    private final DistanceTracker distanceTracker = new DistanceTracker();
    private Function1 gestureStateChangedCallback = new RecentAppsGestureRecognizer$$ExternalSyntheticLambda0(0);

    public RecentAppsGestureRecognizer(int i, float f, VelocityTracker velocityTracker) {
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
            if (!(distanceGestureStateProcessEvent instanceof Finished)) {
                if (distanceGestureStateProcessEvent instanceof Moving) {
                    function1.invoke(new GestureState.InProgress(MathUtils.saturate((-((Moving) distanceGestureStateProcessEvent).getDeltaY()) / this.gestureDistanceThresholdPx), 2));
                    return;
                } else {
                    if (distanceGestureStateProcessEvent instanceof Started) {
                        function1.invoke(new GestureState.InProgress(0.0f, 3));
                        return;
                    }
                    return;
                }
            }
            boolean z = (-((Finished) distanceGestureStateProcessEvent).getDeltaY()) >= ((float) this.gestureDistanceThresholdPx);
            boolean z2 = Math.abs(((VerticalVelocityTracker) this.velocityTracker).m6885calculateVelocityqaMRLV0()) >= this.velocityThresholdPxPerMs;
            if (z && z2) {
                function1.invoke(GestureState.Finished.INSTANCE);
            } else {
                function1.invoke(GestureState.Error.INSTANCE);
            }
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public void addGestureStateCallback(Function1 function1) {
        this.gestureStateChangedCallback = function1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new RecentAppsGestureRecognizer$$ExternalSyntheticLambda0(1);
    }
}
