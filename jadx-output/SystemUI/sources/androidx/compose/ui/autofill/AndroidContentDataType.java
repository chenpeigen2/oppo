package androidx.compose.ui.autofill;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidContentDataType implements ContentDataType {
    public int androidAutofillType;

    public final boolean equals(Object obj) {
        return (obj instanceof AndroidContentDataType) && this.androidAutofillType == ((AndroidContentDataType) obj).androidAutofillType;
    }

    public final int getAndroidAutofillType() {
        return this.androidAutofillType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.androidAutofillType);
    }

    public final String toString() {
        return TransferableContent$Source$$ExternalSyntheticOutline0.m("AndroidContentDataType(androidAutofillType=", this.androidAutofillType, ')');
    }
}
