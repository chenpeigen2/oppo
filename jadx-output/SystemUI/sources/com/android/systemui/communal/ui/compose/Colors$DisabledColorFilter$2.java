package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.graphics.ColorMatrix;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Colors$DisabledColorFilter$2 implements Function0 {
    public static final Colors$DisabledColorFilter$2 INSTANCE = new Colors$DisabledColorFilter$2();

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Colors.INSTANCE.getClass();
        float[] fArrM3042constructorimpl = ColorMatrix.m3042constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        fArrM3042constructorimpl[0] = 0.5f;
        fArrM3042constructorimpl[6] = 0.5f;
        fArrM3042constructorimpl[12] = 0.5f;
        fArrM3042constructorimpl[4] = 127.0f;
        fArrM3042constructorimpl[9] = 127.0f;
        fArrM3042constructorimpl[14] = 127.0f;
        float[] fArrM3042constructorimpl2 = ColorMatrix.m3042constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        if (fArrM3042constructorimpl2.length >= 20) {
            fArrM3042constructorimpl2[0] = 1.0f;
            fArrM3042constructorimpl2[1] = 0.0f;
            fArrM3042constructorimpl2[2] = 0.0f;
            fArrM3042constructorimpl2[3] = 0.0f;
            fArrM3042constructorimpl2[4] = 0.0f;
            fArrM3042constructorimpl2[5] = 0.0f;
            fArrM3042constructorimpl2[6] = 1.0f;
            fArrM3042constructorimpl2[7] = 0.0f;
            fArrM3042constructorimpl2[8] = 0.0f;
            fArrM3042constructorimpl2[9] = 0.0f;
            fArrM3042constructorimpl2[10] = 0.0f;
            fArrM3042constructorimpl2[11] = 0.0f;
            fArrM3042constructorimpl2[12] = 1.0f;
            fArrM3042constructorimpl2[13] = 0.0f;
            fArrM3042constructorimpl2[14] = 0.0f;
            fArrM3042constructorimpl2[15] = 0.0f;
            fArrM3042constructorimpl2[16] = 0.0f;
            fArrM3042constructorimpl2[17] = 0.0f;
            fArrM3042constructorimpl2[18] = 1.0f;
            fArrM3042constructorimpl2[19] = 0.0f;
            fArrM3042constructorimpl2[0] = 0.213f;
            fArrM3042constructorimpl2[1] = 0.715f;
            fArrM3042constructorimpl2[2] = 0.072f;
            fArrM3042constructorimpl2[5] = 0.213f;
            fArrM3042constructorimpl2[6] = 0.715f;
            fArrM3042constructorimpl2[7] = 0.072f;
            fArrM3042constructorimpl2[10] = 0.213f;
            fArrM3042constructorimpl2[11] = 0.715f;
            fArrM3042constructorimpl2[12] = 0.072f;
        }
        ColorMatrix.m3045timesAssignjHGOpc(fArrM3042constructorimpl2, fArrM3042constructorimpl);
        return new ColorMatrix(fArrM3042constructorimpl2);
    }
}
