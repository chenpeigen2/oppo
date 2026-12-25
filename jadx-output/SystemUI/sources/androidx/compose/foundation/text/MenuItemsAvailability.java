package androidx.compose.foundation.text;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuItemsAvailability {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getNone-JKCFgKw, reason: not valid java name */
        public final int m752getNoneJKCFgKw() {
            return 0;
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m751constructorimpl(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return (z ? 1 : 0) | (z2 ? 2 : 0) | (z3 ? 4 : 0) | (z4 ? 8 : 0) | (z5 ? 16 : 0);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MenuItemsAvailability) && this.value == ((MenuItemsAvailability) obj).value;
    }

    public final int getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("MenuItemsAvailability(value=", this.value, ')');
    }
}
