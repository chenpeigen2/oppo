package com.coui.appcompat.shadowedge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class GradientStrokeStyleKt {
    public static final float access$at(float f, int i, float[] fArr) {
        return (i < 0 || i >= fArr.length) ? f : fArr[i];
    }

    public static final void access$rectLineFadeForSize(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, int i, int i2) {
        float f7 = (f4 + f3) * 2.0f;
        float f8 = (f6 + f5) * 2.0f;
        float f9 = f + f2;
        float f10 = f9 * f7;
        if (f10 > f3) {
            float f11 = f2 * f7;
            fArr[i] = (((f10 - f3) + f5) - f11) / f8;
            fArr[i2] = f11 / f8;
            return;
        }
        float f12 = f3 - f10;
        if (f9 <= 0.0f) {
            fArr[i] = f;
            fArr[i2] = f2;
        } else {
            float f13 = (f5 - f12) / f8;
            fArr[i] = (f * f13) / f9;
            fArr[i2] = (f13 * f2) / f9;
        }
    }
}
