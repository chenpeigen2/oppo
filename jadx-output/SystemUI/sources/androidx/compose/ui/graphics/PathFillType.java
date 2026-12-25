package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PathFillType {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getEvenOdd-Rg-k1Os, reason: not valid java name */
        public final int m3118getEvenOddRgk1Os() {
            return 1;
        }

        /* renamed from: getNonZero-Rg-k1Os, reason: not valid java name */
        public final int m3119getNonZeroRgk1Os() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3117toStringimpl(int i) {
        return i == 0 ? "NonZero" : i == 1 ? "EvenOdd" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof PathFillType) && this.value == ((PathFillType) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3117toStringimpl(this.value);
    }
}
