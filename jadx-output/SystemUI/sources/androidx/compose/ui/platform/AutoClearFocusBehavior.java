package androidx.compose.ui.platform;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AutoClearFocusBehavior {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getCursorBased-4UtRPd4, reason: not valid java name */
        public final int m4023getCursorBased4UtRPd4() {
            return 1;
        }

        /* renamed from: getDefault-4UtRPd4, reason: not valid java name */
        public final int m4024getDefault4UtRPd4() {
            return m4023getCursorBased4UtRPd4();
        }

        /* renamed from: getNone-4UtRPd4, reason: not valid java name */
        public final int m4025getNone4UtRPd4() {
            return 0;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof AutoClearFocusBehavior) && this.value == ((AutoClearFocusBehavior) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("AutoClearFocusBehavior(value=", this.value, ')');
    }
}
