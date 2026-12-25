package com.android.systemui.accessibility.shortcutchooser.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DialogRequestModel {
    public final int displayId;
    public final int shortcutType;

    public DialogRequestModel(int i, int i2) {
        this.shortcutType = i;
        this.displayId = i2;
    }

    public final DialogRequestModel copy(int i, int i2) {
        return new DialogRequestModel(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogRequestModel)) {
            return false;
        }
        DialogRequestModel dialogRequestModel = (DialogRequestModel) obj;
        return this.shortcutType == dialogRequestModel.shortcutType && this.displayId == dialogRequestModel.displayId;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final int getShortcutType() {
        return this.shortcutType;
    }

    public final int hashCode() {
        return Integer.hashCode(this.displayId) + (Integer.hashCode(this.shortcutType) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("DialogRequestModel(shortcutType=", this.shortcutType, this.displayId, ", displayId=", ")");
    }
}
