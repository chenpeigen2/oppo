package com.oplus.systemui.navigationbar.gesture.utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class RubberbandKt {
    public static final float calculateRubberBand(float f, float f2, int i) {
        float fAbs = Math.abs(f2) * f;
        float f3 = i;
        return Math.signum(f2) * (1.0f - (1.0f / ((fAbs / f3) + 1.0f))) * f3;
    }
}
