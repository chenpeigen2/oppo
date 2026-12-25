package androidx.compose.ui.input.pointer;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PointerKeyboardModifiers {
    public int packedValue;

    public final boolean equals(Object obj) {
        return (obj instanceof PointerKeyboardModifiers) && this.packedValue == ((PointerKeyboardModifiers) obj).packedValue;
    }

    public final int hashCode() {
        return Integer.hashCode(this.packedValue);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("PointerKeyboardModifiers(packedValue=", this.packedValue, ')');
    }
}
