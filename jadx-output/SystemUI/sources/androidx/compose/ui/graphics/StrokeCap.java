package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StrokeCap {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getButt-KaPHkGw, reason: not valid java name */
        public final int m3165getButtKaPHkGw() {
            return 0;
        }

        /* renamed from: getRound-KaPHkGw, reason: not valid java name */
        public final int m3166getRoundKaPHkGw() {
            return 1;
        }

        /* renamed from: getSquare-KaPHkGw, reason: not valid java name */
        public final int m3167getSquareKaPHkGw() {
            return 2;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3164toStringimpl(int i) {
        return i == 0 ? "Butt" : i == 1 ? "Round" : i == 2 ? "Square" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StrokeCap) && this.value == ((StrokeCap) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3164toStringimpl(this.value);
    }
}
