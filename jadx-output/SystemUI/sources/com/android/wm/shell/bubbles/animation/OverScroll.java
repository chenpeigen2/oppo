package com.android.wm.shell.bubbles.animation;

import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OverScroll {
    private static final float OVERSCROLL_DAMP_FACTOR = 0.07f;

    public static int dampedScroll(float f, int i) {
        if (Float.compare(f, 0.0f) == 0) {
            return 0;
        }
        float f2 = i;
        float f3 = f / f2;
        float fAbs = (f3 / Math.abs(f3)) * overScrollInfluenceCurve(Math.abs(f3));
        if (Math.abs(fAbs) >= 1.0f) {
            fAbs /= Math.abs(fAbs);
        }
        return Math.round(fAbs * 0.07f * f2);
    }

    private static float overScrollInfluenceCurve(float f) {
        float f2 = f - 1.0f;
        return Cam$$ExternalSyntheticOutline0.m(f2, f2, f2, 1.0f);
    }
}
