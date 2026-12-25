package androidx.compose.ui.unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DpOffset {
    public static final Companion Companion = new Companion();
    public long packedValue;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getUnspecified-RKDOV3M, reason: not valid java name */
        public final long m4533getUnspecifiedRKDOV3M() {
            return 9205357640488583168L;
        }

        /* renamed from: getZero-RKDOV3M, reason: not valid java name */
        public final long m4534getZeroRKDOV3M() {
            return 0L;
        }
    }

    /* renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m4528getXD9Ej5fM(long j) {
        return Dp.m4514constructorimpl(Float.intBitsToFloat((int) (j >> 32)));
    }

    /* renamed from: getX-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4529getXD9Ej5fM$annotations() {
    }

    /* renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m4530getYD9Ej5fM(long j) {
        return Dp.m4514constructorimpl(Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    /* renamed from: getY-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m4531getYD9Ej5fM$annotations() {
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4532toStringimpl(long j) {
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) Dp.m4516toStringimpl(m4528getXD9Ej5fM(j))) + ", " + ((Object) Dp.m4516toStringimpl(m4530getYD9Ej5fM(j))) + ')';
    }

    public final boolean equals(Object obj) {
        return (obj instanceof DpOffset) && this.packedValue == ((DpOffset) obj).packedValue;
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public String toString() {
        return m4532toStringimpl(this.packedValue);
    }
}
