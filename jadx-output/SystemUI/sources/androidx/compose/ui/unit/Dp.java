package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Dp implements Comparable<Dp> {
    public static final Companion Companion = new Companion();
    public static final float Hairline = m4514constructorimpl(0.0f);
    public static final float Infinity = m4514constructorimpl(Float.POSITIVE_INFINITY);
    public static final float Unspecified = m4514constructorimpl(Float.NaN);
    public float value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getHairline-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m4517getHairlineD9Ej5fM$annotations() {
        }

        /* renamed from: getInfinity-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m4518getInfinityD9Ej5fM$annotations() {
        }

        /* renamed from: getUnspecified-D9Ej5fM$annotations, reason: not valid java name */
        public static /* synthetic */ void m4519getUnspecifiedD9Ej5fM$annotations() {
        }

        /* renamed from: getHairline-D9Ej5fM, reason: not valid java name */
        public final float m4520getHairlineD9Ej5fM() {
            return Dp.Hairline;
        }

        /* renamed from: getInfinity-D9Ej5fM, reason: not valid java name */
        public final float m4521getInfinityD9Ej5fM() {
            return Dp.Infinity;
        }

        /* renamed from: getUnspecified-D9Ej5fM, reason: not valid java name */
        public final float m4522getUnspecifiedD9Ej5fM() {
            return Dp.Unspecified;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Dp m4512boximpl(float f) {
        Dp dp = new Dp();
        dp.value = f;
        VarHandle.storeStoreFence();
        return dp;
    }

    /* renamed from: compareTo-0680j_4, reason: not valid java name */
    public static int m4513compareTo0680j_4(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static float m4514constructorimpl(float f) {
        return f;
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4515equalsimpl0(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4516toStringimpl(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Dp dp) {
        return m4513compareTo0680j_4(this.value, dp.value);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Dp) && Float.compare(this.value, ((Dp) obj).value) == 0;
    }

    public final float getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public String toString() {
        return m4516toStringimpl(this.value);
    }
}
