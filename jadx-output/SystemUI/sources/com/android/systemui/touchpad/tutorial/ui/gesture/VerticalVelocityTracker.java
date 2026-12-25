package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VerticalVelocityTracker implements VelocityTracker {
    private final VelocityTracker1D velocityTracker;

    public VerticalVelocityTracker(VelocityTracker1D velocityTracker1D) {
        this.velocityTracker = velocityTracker1D;
    }

    @Override // java.util.function.Consumer
    public void accept(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.velocityTracker.resetTracking();
        }
        this.velocityTracker.addDataPoint(motionEvent.getY(), motionEvent.getEventTime());
    }

    /* renamed from: calculateVelocity-qaMRLV0, reason: not valid java name */
    public final float m6885calculateVelocityqaMRLV0() {
        return this.velocityTracker.calculateVelocity() / 1000.0f;
    }
}
