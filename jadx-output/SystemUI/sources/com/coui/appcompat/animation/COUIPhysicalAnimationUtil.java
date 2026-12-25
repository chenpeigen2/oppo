package com.coui.appcompat.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class COUIPhysicalAnimationUtil {
    public static int calcOverFlingDecelerateDist(int i, int i2, int i3) {
        float f = i3 * 0.3731f;
        return i + ((int) ((i2 * f) / Math.sqrt((f * f) + (i2 * i2))));
    }

    public static int calcRealOverScrollDist(int i, int i2, int i3) {
        return (int) ((((1.0f - Math.min((Math.abs(i2) * 1.0f) / i3, 1.0f)) * i) / 5.0f) * 2.0f);
    }
}
