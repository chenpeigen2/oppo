package com.android.systemui.doze.util;

import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class BurnInHelperKt {
    public static final int getBurnInOffset(int i, boolean z) {
        return (int) zigzag(System.currentTimeMillis() / 60000.0f, i, z ? 43.0f : 271.0f);
    }

    public static final float getBurnInProgressOffset() {
        return zigzag(System.currentTimeMillis() / 60000.0f, 1.0f, 89.0f);
    }

    public static final float getBurnInScale() {
        return zigzag(System.currentTimeMillis() / 60000.0f, 0.2f, 181.0f) + 0.75f;
    }

    public static final float zigzag(float f, float f2, float f3) {
        float f4 = (f % f3) / (f3 / 2.0f);
        if (f4 > 1.0f) {
            f4 = 2.0f - f4;
        }
        return MathUtils.lerp(0.0f, f2, f4);
    }
}
