package androidx.compose.foundation.text.input;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextObfuscationMode {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getHidden-vTwcZD0, reason: not valid java name */
        public final int m820getHiddenvTwcZD0() {
            return 2;
        }

        /* renamed from: getRevealLastTyped-vTwcZD0, reason: not valid java name */
        public final int m821getRevealLastTypedvTwcZD0() {
            return 1;
        }

        /* renamed from: getVisible-vTwcZD0, reason: not valid java name */
        public final int m822getVisiblevTwcZD0() {
            return 0;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof TextObfuscationMode) && this.value == ((TextObfuscationMode) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("TextObfuscationMode(value=", this.value, ')');
    }
}
