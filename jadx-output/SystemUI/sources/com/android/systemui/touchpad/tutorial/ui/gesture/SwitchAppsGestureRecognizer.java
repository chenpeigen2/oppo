package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.util.MathUtils;
import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SwitchAppsGestureRecognizer implements GestureRecognizer {
    public final int gestureDistanceThresholdPx;
    private final DistanceTracker distanceTracker = new DistanceTracker();
    private Function1 gestureStateChangedCallback = new SwitchAppsGestureRecognizer$$ExternalSyntheticLambda0(0);

    public SwitchAppsGestureRecognizer(int i) {
        this.gestureDistanceThresholdPx = i;
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        if (GestureRecognizerKt.isMultifingerTouchpadSwipe(motionEvent)) {
            if (!GestureRecognizerKt.isFourFingerTouchpadSwipe(motionEvent)) {
                if (motionEvent.getActionMasked() == 1) {
                    this.gestureStateChangedCallback.invoke(GestureState.Error.INSTANCE);
                    return;
                }
                return;
            }
            DistanceGestureState distanceGestureStateProcessEvent = this.distanceTracker.processEvent(motionEvent);
            Function1 function1 = this.gestureStateChangedCallback;
            if (distanceGestureStateProcessEvent instanceof Finished) {
                if (((Finished) distanceGestureStateProcessEvent).getDeltaX() >= this.gestureDistanceThresholdPx) {
                    function1.invoke(GestureState.Finished.INSTANCE);
                    return;
                } else {
                    function1.invoke(GestureState.Error.INSTANCE);
                    return;
                }
            }
            if (distanceGestureStateProcessEvent instanceof Moving) {
                function1.invoke(new GestureState.InProgress(MathUtils.saturate(((Moving) distanceGestureStateProcessEvent).getDeltaX() / this.gestureDistanceThresholdPx), 2));
            } else if (distanceGestureStateProcessEvent instanceof Started) {
                function1.invoke(new GestureState.InProgress(0.0f, 3));
            }
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public void addGestureStateCallback(Function1 function1) {
        this.gestureStateChangedCallback = function1;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new SwitchAppsGestureRecognizer$$ExternalSyntheticLambda0(1);
    }
}
