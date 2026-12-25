package androidx.compose.ui.semantics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LiveRegionMode {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAssertive-0phEisY, reason: not valid java name */
        public final int m4070getAssertive0phEisY() {
            return 1;
        }

        /* renamed from: getPolite-0phEisY, reason: not valid java name */
        public final int m4071getPolite0phEisY() {
            return 0;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4069toStringimpl(int i) {
        return i == 0 ? "Polite" : i == 1 ? "Assertive" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LiveRegionMode) && this.value == ((LiveRegionMode) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4069toStringimpl(this.value);
    }
}
