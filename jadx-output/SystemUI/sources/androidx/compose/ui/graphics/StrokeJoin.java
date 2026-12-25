package androidx.compose.ui.graphics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StrokeJoin {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getBevel-LxFBmk8, reason: not valid java name */
        public final int m3169getBevelLxFBmk8() {
            return 2;
        }

        /* renamed from: getMiter-LxFBmk8, reason: not valid java name */
        public final int m3170getMiterLxFBmk8() {
            return 0;
        }

        /* renamed from: getRound-LxFBmk8, reason: not valid java name */
        public final int m3171getRoundLxFBmk8() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3168toStringimpl(int i) {
        return i == 0 ? "Miter" : i == 1 ? "Round" : i == 2 ? "Bevel" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof StrokeJoin) && this.value == ((StrokeJoin) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m3168toStringimpl(this.value);
    }
}
