package androidx.compose.foundation.text.input;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextHighlightType {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getHandwritingDeletePreview-s-xJuwY, reason: not valid java name */
        public final int m818getHandwritingDeletePreviewsxJuwY() {
            return 1;
        }

        /* renamed from: getHandwritingSelectPreview-s-xJuwY, reason: not valid java name */
        public final int m819getHandwritingSelectPreviewsxJuwY() {
            return 0;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextHighlightType) && this.value == ((TextHighlightType) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("TextHighlightType(value=", this.value, ')');
    }
}
