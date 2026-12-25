package androidx.compose.ui.text.font;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class FontLoadingStrategy {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAsync-PKNRLFQ, reason: not valid java name */
        public final int m4268getAsyncPKNRLFQ() {
            return 2;
        }

        /* renamed from: getBlocking-PKNRLFQ, reason: not valid java name */
        public final int m4269getBlockingPKNRLFQ() {
            return 0;
        }

        /* renamed from: getOptionalLocal-PKNRLFQ, reason: not valid java name */
        public final int m4270getOptionalLocalPKNRLFQ() {
            return 1;
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4267toStringimpl(int i) {
        return i == 0 ? "Blocking" : i == 1 ? "Optional" : i == 2 ? "Async" : TransferableContent$Source$$ExternalSyntheticOutline0.m("Invalid(value=", i, ')');
    }
}
