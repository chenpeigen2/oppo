package com.android.systemui.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransCalculator {
    public static final TransCalculator INSTANCE = new TransCalculator();

    public static float getSpace(float f, int i) {
        Number numberValueOf;
        if (i == 0) {
            numberValueOf = Float.valueOf(f * 0.2f);
        } else if (i == 1) {
            numberValueOf = Float.valueOf(f * 0.2f * 0.2f);
        } else if (i != 2) {
            numberValueOf = Double.valueOf(Math.pow(0.75d, i - 1) * f * 0.2f * 0.2f);
        } else {
            numberValueOf = Float.valueOf(f * 0.2f * 0.2f * 0.75f);
        }
        return numberValueOf.intValue();
    }
}
