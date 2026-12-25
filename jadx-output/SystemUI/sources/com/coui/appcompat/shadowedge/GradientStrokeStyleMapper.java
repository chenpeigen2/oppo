package com.coui.appcompat.shadowedge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GradientStrokeStyleMapper {
    public static final GradientStrokeStyleMapper INSTANCE = new GradientStrokeStyleMapper();

    public final float[] toEdgeArray16(GradientStrokeStyleSpec gradientStrokeStyleSpec, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr) {
        float fMax = Math.max(1.0f, f6) * 0.34f;
        float fAccess$at = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineNear());
        float fAccess$at2 = GradientStrokeStyleKt.access$at(6.0f, 1, gradientStrokeStyleSpec.getRectLineNear());
        float fAccess$at3 = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineFar());
        float fAccess$at4 = GradientStrokeStyleKt.access$at(4.0f, 1, gradientStrokeStyleSpec.getRectLineFar());
        float fMax2 = Math.max(1.0f, f) / fMax;
        float fMax3 = Math.max(1.0f, f2) / fMax;
        float fAccess$at5 = GradientStrokeStyleKt.access$at(fMax2, 0, gradientStrokeStyleSpec.getRectLineSize());
        float f7 = fAccess$at5 < 1.0f ? 1.0f : fAccess$at5;
        float fAccess$at6 = GradientStrokeStyleKt.access$at(fMax3, 1, gradientStrokeStyleSpec.getRectLineSize());
        float f8 = fAccess$at6 < 1.0f ? 1.0f : fAccess$at6;
        float fMax4 = Math.max(fAccess$at + fAccess$at2, fAccess$at3 + fAccess$at4);
        if (fMax4 < 1.0E-4f) {
            fMax4 = 1.0E-4f;
        }
        float f9 = ((!Float.isNaN(f3) && f3 > 0.0f) ? f3 : fMax4) / fMax4;
        float[] fArr2 = fArr == null ? new float[16] : fArr;
        fArr2[0] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineColor());
        fArr2[1] = GradientStrokeStyleKt.access$at(0.0f, 1, gradientStrokeStyleSpec.getRectLineColor());
        fArr2[2] = GradientStrokeStyleKt.access$at(0.0f, 2, gradientStrokeStyleSpec.getRectLineColor());
        float f10 = fAccess$at * f9;
        if (f10 < 2.0f) {
            f10 = 2.0f;
        }
        fArr2[3] = f10;
        float f11 = fAccess$at2 * f9;
        if (f11 < 2.0f) {
            f11 = 2.0f;
        }
        fArr2[4] = f11;
        float f12 = fAccess$at3 * f9;
        if (f12 < 2.0f) {
            f12 = 2.0f;
        }
        fArr2[5] = f12;
        float f13 = fAccess$at4 * f9;
        if (f13 < 2.0f) {
            f13 = 2.0f;
        }
        fArr2[6] = f13;
        fArr2[7] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineAlpha()) * f4;
        fArr2[8] = GradientStrokeStyleKt.access$at(0.8f, 1, gradientStrokeStyleSpec.getRectLineAlpha()) * f4;
        GradientStrokeStyleKt.access$rectLineFadeForSize(GradientStrokeStyleKt.access$at(0.0f, 0, gradientStrokeStyleSpec.getRectLineFade()), GradientStrokeStyleKt.access$at(0.0f, 1, gradientStrokeStyleSpec.getRectLineFade()), f7, f8, fMax2, fMax3, fArr2, 9, 10);
        GradientStrokeStyleKt.access$rectLineFadeForSize(GradientStrokeStyleKt.access$at(1.0f, 2, gradientStrokeStyleSpec.getRectLineFade()), GradientStrokeStyleKt.access$at(0.0f, 3, gradientStrokeStyleSpec.getRectLineFade()), f7, f8, fMax2, fMax3, fArr2, 11, 12);
        fArr2[4] = fArr2[4] + fArr2[3];
        fArr2[6] = fArr2[6] + fArr2[5];
        fArr2[10] = fArr2[10] + fArr2[9];
        fArr2[12] = fArr2[12] + fArr2[11];
        fArr2[13] = f5;
        fArr2[14] = gradientStrokeStyleSpec.getRectLinePara1();
        fArr2[15] = gradientStrokeStyleSpec.getRectLinePara2();
        return fArr2;
    }

    public final float[] toEdgeArray16Direct(GradientStrokeStyleSpec gradientStrokeStyleSpec, float f, float f2, float f3, float[] fArr) {
        float fMax = Math.max(1.0f, f3) * 0.34f;
        float fMax2 = Math.max(1.0f, f) / fMax;
        float fMax3 = Math.max(1.0f, f2) / fMax;
        float fAccess$at = GradientStrokeStyleKt.access$at(fMax2, 0, gradientStrokeStyleSpec.getRectLineSize());
        float f4 = fAccess$at < 1.0f ? 1.0f : fAccess$at;
        float fAccess$at2 = GradientStrokeStyleKt.access$at(fMax3, 1, gradientStrokeStyleSpec.getRectLineSize());
        float f5 = fAccess$at2 < 1.0f ? 1.0f : fAccess$at2;
        float[] fArr2 = fArr == null ? new float[16] : fArr;
        fArr2[0] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineColor());
        fArr2[1] = GradientStrokeStyleKt.access$at(0.0f, 1, gradientStrokeStyleSpec.getRectLineColor());
        fArr2[2] = GradientStrokeStyleKt.access$at(0.0f, 2, gradientStrokeStyleSpec.getRectLineColor());
        fArr2[3] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineNear()) * fMax;
        fArr2[4] = GradientStrokeStyleKt.access$at(6.0f, 1, gradientStrokeStyleSpec.getRectLineNear()) * fMax;
        fArr2[5] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineFar()) * fMax;
        fArr2[6] = GradientStrokeStyleKt.access$at(4.0f, 1, gradientStrokeStyleSpec.getRectLineFar()) * fMax;
        fArr2[7] = GradientStrokeStyleKt.access$at(1.0f, 0, gradientStrokeStyleSpec.getRectLineAlpha());
        fArr2[8] = GradientStrokeStyleKt.access$at(0.8f, 1, gradientStrokeStyleSpec.getRectLineAlpha());
        GradientStrokeStyleKt.access$rectLineFadeForSize(GradientStrokeStyleKt.access$at(0.0f, 0, gradientStrokeStyleSpec.getRectLineFade()), GradientStrokeStyleKt.access$at(0.0f, 1, gradientStrokeStyleSpec.getRectLineFade()), f4, f5, fMax2, fMax3, fArr2, 9, 10);
        GradientStrokeStyleKt.access$rectLineFadeForSize(GradientStrokeStyleKt.access$at(1.0f, 2, gradientStrokeStyleSpec.getRectLineFade()), GradientStrokeStyleKt.access$at(0.0f, 3, gradientStrokeStyleSpec.getRectLineFade()), f4, f5, fMax2, fMax3, fArr2, 11, 12);
        fArr2[4] = fArr2[4] + fArr2[3];
        fArr2[6] = fArr2[6] + fArr2[5];
        fArr2[10] = fArr2[10] + fArr2[9];
        fArr2[12] = fArr2[12] + fArr2[11];
        fArr2[13] = gradientStrokeStyleSpec.getAngle();
        fArr2[14] = gradientStrokeStyleSpec.getRectLinePara1();
        fArr2[15] = gradientStrokeStyleSpec.getRectLinePara2();
        return fArr2;
    }
}
