package com.oplus.physicsengine.common;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MathUtils {
    public static float abs(float f) {
        return f > 0.0f ? f : -f;
    }

    public static boolean floatEquals(float f, float f2) {
        return ((double) Math.abs(f - f2)) < 1.0E-7d;
    }
}
