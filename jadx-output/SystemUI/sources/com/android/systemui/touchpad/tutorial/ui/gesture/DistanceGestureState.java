package com.android.systemui.touchpad.tutorial.ui.gesture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DistanceGestureState {
    public final float deltaX;
    public final float deltaY;

    public DistanceGestureState(float f, float f2) {
        this.deltaX = f;
        this.deltaY = f2;
    }

    public final float getDeltaX() {
        return this.deltaX;
    }

    public final float getDeltaY() {
        return this.deltaY;
    }
}
