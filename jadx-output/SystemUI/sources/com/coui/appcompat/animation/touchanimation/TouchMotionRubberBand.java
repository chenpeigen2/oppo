package com.coui.appcompat.animation.touchanimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TouchMotionRubberBand {
    public static final TouchMotionRubberBand INSTANCE = new TouchMotionRubberBand();

    public static final float apply(float f, float f2, float f3) {
        if (f3 <= 0.0f) {
            return 0.0f;
        }
        return Math.signum(f) * (1.0f - (1.0f / (((Math.abs(f) * f2) / f3) + 1.0f))) * f3;
    }

    public static final float inverse(float f, float f2, float f3) {
        float fSignum;
        if (f3 > 0.0f) {
            float fAbs = Math.abs(f);
            if (fAbs >= f3) {
                fSignum = Math.signum(f);
            } else {
                float f4 = f3 - fAbs;
                if (f2 > 0.0f && f4 > 0.0f) {
                    f3 = (f3 * fAbs) / (f2 * f4);
                    fSignum = Math.signum(f);
                }
            }
            return fSignum * f3;
        }
        return f;
    }
}
