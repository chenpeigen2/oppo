package com.airbnb.lottie.value;

import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ScaleXY {
    public float scaleX;
    public float scaleY;

    public ScaleXY(float f, float f2) {
        this.scaleX = f;
        this.scaleY = f2;
    }

    public float getScaleX() {
        return this.scaleX;
    }

    public float getScaleY() {
        return this.scaleY;
    }

    public final String toString() {
        return getScaleX() + SurfaceAnimValueHolder.PROPERTY_X + getScaleY();
    }

    public ScaleXY() {
        this(1.0f, 1.0f);
    }
}
