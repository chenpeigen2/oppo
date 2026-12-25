package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DistanceTracker {
    public float startX = 0.0f;
    public float startY = 0.0f;

    public final float getStartX() {
        return this.startX;
    }

    public final float getStartY() {
        return this.startY;
    }

    public final DistanceGestureState processEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.startX = motionEvent.getX();
            this.startY = motionEvent.getY();
            return new Started(motionEvent.getX(), motionEvent.getY());
        }
        if (actionMasked == 1) {
            return new Finished(motionEvent.getX() - this.startX, motionEvent.getY() - this.startY);
        }
        if (actionMasked != 2) {
            return null;
        }
        return new Moving(motionEvent.getX() - this.startX, motionEvent.getY() - this.startY);
    }

    public final void setStartX(float f) {
        this.startX = f;
    }

    public final void setStartY(float f) {
        this.startY = f;
    }
}
