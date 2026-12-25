package androidx.compose.animation.core;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MonoSplineKt {
    public static final float hermiteDifferential(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7 = f2 * f2;
        float f8 = f5 - (((2.0f * f5) + f6) * (2.0f * f2));
        return MonoSpline$$ExternalSyntheticOutline0.m(f3, f4, (f2 - f7) * 6.0f, (((f5 + f6) * 3.0f * f7) + f8) * f);
    }
}
