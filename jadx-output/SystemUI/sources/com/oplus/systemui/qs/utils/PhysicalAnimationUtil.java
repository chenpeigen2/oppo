package com.oplus.systemui.qs.utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PhysicalAnimationUtil {
    public static final PhysicalAnimationUtil INSTANCE = new PhysicalAnimationUtil();

    public static final int calcRealOverScrollDist(int i, int i2, int i3, int i4) {
        return (int) (((1.0f - (Math.abs(i2) / i3)) * i) / i4);
    }
}
