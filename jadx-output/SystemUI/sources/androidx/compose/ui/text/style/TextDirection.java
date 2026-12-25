package androidx.compose.ui.text.style;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TextDirection {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getContent-s_7X-co, reason: not valid java name */
        public final int m4461getContents_7Xco() {
            return 3;
        }

        /* renamed from: getContentOrLtr-s_7X-co, reason: not valid java name */
        public final int m4462getContentOrLtrs_7Xco() {
            return 4;
        }

        /* renamed from: getContentOrRtl-s_7X-co, reason: not valid java name */
        public final int m4463getContentOrRtls_7Xco() {
            return 5;
        }

        /* renamed from: getLtr-s_7X-co, reason: not valid java name */
        public final int m4464getLtrs_7Xco() {
            return 1;
        }

        /* renamed from: getRtl-s_7X-co, reason: not valid java name */
        public final int m4465getRtls_7Xco() {
            return 2;
        }

        /* renamed from: getUnspecified-s_7X-co, reason: not valid java name */
        public final int m4466getUnspecifieds_7Xco() {
            return 0;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextDirection m4459boximpl(int i) {
        TextDirection textDirection = new TextDirection();
        textDirection.value = i;
        VarHandle.storeStoreFence();
        return textDirection;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4460toStringimpl(int i) {
        return i == 1 ? "Ltr" : i == 2 ? "Rtl" : i == 3 ? "Content" : i == 4 ? "ContentOrLtr" : i == 5 ? "ContentOrRtl" : i == 0 ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextDirection) && this.value == ((TextDirection) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4460toStringimpl(this.value);
    }
}
