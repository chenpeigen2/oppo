package androidx.compose.ui.text.style;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Hyphens {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAuto-vmbZdU8, reason: not valid java name */
        public final int m4403getAutovmbZdU8() {
            return 2;
        }

        /* renamed from: getNone-vmbZdU8, reason: not valid java name */
        public final int m4404getNonevmbZdU8() {
            return 1;
        }

        /* renamed from: getUnspecified-vmbZdU8, reason: not valid java name */
        public final int m4405getUnspecifiedvmbZdU8() {
            return 0;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Hyphens m4401boximpl(int i) {
        Hyphens hyphens = new Hyphens();
        hyphens.value = i;
        VarHandle.storeStoreFence();
        return hyphens;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4402toStringimpl(int i) {
        return i == 1 ? "Hyphens.None" : i == 2 ? "Hyphens.Auto" : i == 0 ? "Hyphens.Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Hyphens) && this.value == ((Hyphens) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4402toStringimpl(this.value);
    }
}
