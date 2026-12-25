package androidx.compose.ui.unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DpSize {
    public static final Companion Companion = new Companion();
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getUnspecified-MYxV2XQ, reason: not valid java name */
        public final long m4545getUnspecifiedMYxV2XQ() {
            return 9205357640488583168L;
        }

        /* renamed from: getZero-MYxV2XQ, reason: not valid java name */
        public final long m4546getZeroMYxV2XQ() {
            return 0L;
        }
    }

    /* renamed from: copy-DwJknco$default, reason: not valid java name */
    public static long m4539copyDwJknco$default(int i, float f, float f2, long j) {
        if ((i & 1) != 0) {
            f = m4542getWidthD9Ej5fM(j);
        }
        if ((i & 2) != 0) {
            f2 = m4540getHeightD9Ej5fM(j);
        }
        return (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
    }

    /* renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public static final float m4540getHeightD9Ej5fM(long j) {
        return Dp.m4514constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* renamed from: getHeight-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4541getHeightD9Ej5fM$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public static final float m4542getWidthD9Ej5fM(long j) {
        return Dp.m4514constructorimpl(Float.intBitsToFloat((int) (j >> 32)));
    }

    /* renamed from: getWidth-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4543getWidthD9Ej5fM$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4544toStringimpl(long j) {
        if (j == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) Dp.m4516toStringimpl(m4542getWidthD9Ej5fM(j))) + " x " + ((Object) Dp.m4516toStringimpl(m4540getHeightD9Ej5fM(j)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpSize) && this.packedValue == ((DpSize) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m4544toStringimpl(this.packedValue);
    }
}
