package androidx.compose.ui.text.font;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FontSynthesis {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAll-GVVA2EU, reason: not valid java name */
        public final int m4282getAllGVVA2EU() {
            return 65535;
        }

        /* renamed from: getNone-GVVA2EU, reason: not valid java name */
        public final int m4283getNoneGVVA2EU() {
            return 0;
        }

        /* renamed from: getStyle-GVVA2EU, reason: not valid java name */
        public final int m4284getStyleGVVA2EU() {
            return 2;
        }

        /* renamed from: getWeight-GVVA2EU, reason: not valid java name */
        public final int m4285getWeightGVVA2EU() {
            return 1;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ FontSynthesis m4280boximpl(int i) {
        FontSynthesis fontSynthesis = new FontSynthesis();
        fontSynthesis.value = i;
        VarHandle.storeStoreFence();
        return fontSynthesis;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4281toStringimpl(int i) {
        return i == 0 ? "None" : i == 1 ? "Weight" : i == 2 ? "Style" : i == 65535 ? "All" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof FontSynthesis) && this.value == ((FontSynthesis) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4281toStringimpl(this.value);
    }
}
