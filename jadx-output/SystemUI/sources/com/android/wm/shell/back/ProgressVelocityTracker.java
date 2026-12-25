package com.android.wm.shell.back;

import android.view.MotionEvent;
import android.view.VelocityTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ProgressVelocityTracker {
    private final VelocityTracker velocityTracker = VelocityTracker.obtain();
    private long downTime = -1;

    public final void addPosition(long j, float f) {
        if (this.downTime == -1) {
            this.downTime = j;
        }
        this.velocityTracker.addMovement(MotionEvent.obtain(this.downTime, j, 2, f, 0.0f, 0));
    }

    public final float calculateVelocity() {
        this.velocityTracker.computeCurrentVelocity(1000);
        return this.velocityTracker.getXVelocity();
    }

    public final void resetTracking() {
        this.velocityTracker.clear();
        this.downTime = -1L;
    }
}
