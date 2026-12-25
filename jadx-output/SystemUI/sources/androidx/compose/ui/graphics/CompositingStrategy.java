package androidx.compose.ui.graphics;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CompositingStrategy {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        /* renamed from: getAuto--NrFUSI, reason: not valid java name */
        public final int m3051getAutoNrFUSI() {
            return 0;
        }

        /* renamed from: getModulateAlpha--NrFUSI, reason: not valid java name */
        public final int m3052getModulateAlphaNrFUSI() {
            return 2;
        }

        /* renamed from: getOffscreen--NrFUSI, reason: not valid java name */
        public final int m3053getOffscreenNrFUSI() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m3050toStringimpl(int i) {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("CompositingStrategy(value=", i, ')');
    }

    public final boolean equals(Object obj) {
        return (obj instanceof CompositingStrategy) && this.value == ((CompositingStrategy) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return m3050toStringimpl(this.value);
    }
}
