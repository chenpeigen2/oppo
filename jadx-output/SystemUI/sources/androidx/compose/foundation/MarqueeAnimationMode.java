package androidx.compose.foundation;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MarqueeAnimationMode {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getImmediately-ZbEOnfQ, reason: not valid java name */
        public final int m185getImmediatelyZbEOnfQ() {
            return 0;
        }

        /* renamed from: getWhileFocused-ZbEOnfQ, reason: not valid java name */
        public final int m186getWhileFocusedZbEOnfQ() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m184toStringimpl(int i) {
        if (i == 0) {
            return "Immediately";
        }
        if (i == 1) {
            return "WhileFocused";
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(i, "invalid value: "));
        return null;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MarqueeAnimationMode) && this.value == ((MarqueeAnimationMode) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m184toStringimpl(this.value);
    }
}
