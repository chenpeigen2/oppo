package com.oplus.vfxsdk.common;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class COEParseKt {
    private static final float[] DefaultSpring = {0.0f, 0.6f, 0.0f};
    private static final float[] DefaultBezier = {0.3f, 0.0f, 0.1f, 1.0f};

    public static final void correctBezier(float[] fArr) {
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            if (i % 2 == 0) {
                float f = fArr[i];
                if (f < 0.0f) {
                    f = 0.0f;
                }
                fArr[i] = f;
            }
        }
    }

    public static final float[] getDefaultBezier() {
        return DefaultBezier;
    }

    public static final float[] getDefaultSpring() {
        return DefaultSpring;
    }
}
