package com.coui.appcompat.shadowedge;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InnerShadowStyleMapper {
    public static final InnerShadowStyleMapper INSTANCE = new InnerShadowStyleMapper();

    public final float[] toShadowArray16(InnerShadowStyleSpec innerShadowStyleSpec, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr) {
        float fMax = Math.max(1.0f, f6) * 0.34f;
        float fMax2 = Math.max(1.0f, f) / fMax;
        float fMax3 = Math.max(1.0f, f2) / fMax;
        if (fArr == null) {
            fArr = new float[16];
        }
        fArr[0] = InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeColor());
        fArr[1] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeColor());
        fArr[2] = InnerShadowStyleKt.access$at(0.0f, 2, innerShadowStyleSpec.getFadeColor());
        fArr[3] = InnerShadowStyleKt.access$at(0.0f, 0, innerShadowStyleSpec.getFadeAlpha()) * f4;
        fArr[4] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeAlpha()) * f4;
        fArr[5] = InnerShadowStyleKt.access$at(0.0f, 2, innerShadowStyleSpec.getFadeAlpha()) * f5;
        fArr[6] = innerShadowStyleSpec.getFadeIn() * f3 * fMax;
        fArr[7] = InnerShadowStyleKt.access$at(0.0f, 0, innerShadowStyleSpec.getFadeOffset()) * fMax;
        fArr[8] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeOffset()) * fMax;
        fArr[9] = (((InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeScale()) - 1.0f) * InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeSize())) / fMax2) + 1.0f;
        fArr[10] = (((InnerShadowStyleKt.access$at(1.0f, 1, innerShadowStyleSpec.getFadeScale()) - 1.0f) * InnerShadowStyleKt.access$at(1.0f, 1, innerShadowStyleSpec.getFadeSize())) / fMax3) + 1.0f;
        fArr[11] = innerShadowStyleSpec.getFadeInPara1();
        fArr[12] = innerShadowStyleSpec.getFadeInPara2();
        fArr[13] = innerShadowStyleSpec.getFadeOut() * f3 * fMax;
        fArr[14] = innerShadowStyleSpec.getFadeOutPara1();
        fArr[15] = innerShadowStyleSpec.getFadeOutPara2();
        return fArr;
    }

    public final float[] toShadowArray16Direct(InnerShadowStyleSpec innerShadowStyleSpec, float f, float f2, float f3, float[] fArr) {
        float fMax = Math.max(1.0f, f3) * 0.34f;
        float fMax2 = Math.max(1.0f, f) / fMax;
        float fMax3 = Math.max(1.0f, f2) / fMax;
        if (fArr == null) {
            fArr = new float[16];
        }
        fArr[0] = InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeColor());
        fArr[1] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeColor());
        fArr[2] = InnerShadowStyleKt.access$at(0.0f, 2, innerShadowStyleSpec.getFadeColor());
        fArr[3] = InnerShadowStyleKt.access$at(0.0f, 0, innerShadowStyleSpec.getFadeAlpha());
        fArr[4] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeAlpha());
        fArr[5] = InnerShadowStyleKt.access$at(0.0f, 2, innerShadowStyleSpec.getFadeAlpha());
        fArr[6] = innerShadowStyleSpec.getFadeIn() * fMax;
        fArr[7] = InnerShadowStyleKt.access$at(0.0f, 0, innerShadowStyleSpec.getFadeOffset()) * fMax;
        fArr[8] = InnerShadowStyleKt.access$at(0.0f, 1, innerShadowStyleSpec.getFadeOffset()) * fMax;
        fArr[9] = (((InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeScale()) - 1.0f) * InnerShadowStyleKt.access$at(1.0f, 0, innerShadowStyleSpec.getFadeSize())) / fMax2) + 1.0f;
        fArr[10] = (((InnerShadowStyleKt.access$at(1.0f, 1, innerShadowStyleSpec.getFadeScale()) - 1.0f) * InnerShadowStyleKt.access$at(1.0f, 1, innerShadowStyleSpec.getFadeSize())) / fMax3) + 1.0f;
        fArr[11] = innerShadowStyleSpec.getFadeInPara1();
        fArr[12] = innerShadowStyleSpec.getFadeInPara2();
        fArr[13] = innerShadowStyleSpec.getFadeOut() * fMax;
        fArr[14] = innerShadowStyleSpec.getFadeOutPara1();
        fArr[15] = innerShadowStyleSpec.getFadeOutPara2();
        return fArr;
    }
}
