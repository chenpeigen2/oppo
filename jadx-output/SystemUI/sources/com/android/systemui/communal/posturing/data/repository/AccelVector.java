package com.android.systemui.communal.posturing.data.repository;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AccelVector {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: zero-MQjTfx0, reason: not valid java name */
        public final float[] m5592zeroMQjTfx0() {
            return AccelVector.m5586constructorimpl(new float[]{0.0f, 0.0f, 0.0f});
        }
    }

    /* renamed from: addSquare-Y8nfYAc, reason: not valid java name */
    public static final void m5584addSquareY8nfYAc(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0];
        fArr[0] = (f2 * f2) + f;
        float f3 = fArr[1];
        float f4 = fArr2[1];
        fArr[1] = (f4 * f4) + f3;
        float f5 = fArr[2];
        float f6 = fArr2[2];
        fArr[2] = (f6 * f6) + f5;
    }

    /* renamed from: componentwiseProductAssign-Y8nfYAc, reason: not valid java name */
    public static final void m5585componentwiseProductAssignY8nfYAc(float[] fArr, float[] fArr2) {
        fArr[0] = fArr[0] * fArr2[0];
        fArr[1] = fArr[1] * fArr2[1];
        fArr[2] = fArr[2] * fArr2[2];
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static float[] m5586constructorimpl(float[] fArr) {
        return fArr;
    }

    /* renamed from: copy-MQjTfx0, reason: not valid java name */
    public static final float[] m5587copyMQjTfx0(float[] fArr) {
        return m5586constructorimpl((float[]) fArr.clone());
    }

    /* renamed from: minusAssign-Y8nfYAc, reason: not valid java name */
    public static final void m5588minusAssignY8nfYAc(float[] fArr, float[] fArr2) {
        fArr[0] = fArr[0] - fArr2[0];
        fArr[1] = fArr[1] - fArr2[1];
        fArr[2] = fArr[2] - fArr2[2];
    }

    /* renamed from: plusAssign-Y8nfYAc, reason: not valid java name */
    public static final void m5589plusAssignY8nfYAc(float[] fArr, float[] fArr2) {
        fArr[0] = fArr[0] + fArr2[0];
        fArr[1] = fArr[1] + fArr2[1];
        fArr[2] = fArr[2] + fArr2[2];
    }

    /* renamed from: set-impl, reason: not valid java name */
    public static final void m5590setimpl(float[] fArr, float f, float f2, float f3) {
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m5591toStringimpl(float[] fArr) {
        return DpCornerSize$$ExternalSyntheticOutline0.m(fArr[2], ")", MonoSpline$$ExternalSyntheticOutline0.m("(", fArr[0], ", ", fArr[1], ", "));
    }
}
