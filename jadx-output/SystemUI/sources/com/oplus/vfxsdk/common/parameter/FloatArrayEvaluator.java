package com.oplus.vfxsdk.common.parameter;

import android.animation.TypeEvaluator;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FloatArrayEvaluator implements TypeEvaluator {
    @Override // android.animation.TypeEvaluator
    public float[] evaluate(float f, float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            float f2 = fArr[i];
            fArr3[i] = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(fArr2[i], f2, f, f2);
        }
        return fArr3;
    }
}
