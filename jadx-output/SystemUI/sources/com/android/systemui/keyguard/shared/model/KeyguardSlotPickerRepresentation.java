package com.android.systemui.keyguard.shared.model;

import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardSlotPickerRepresentation {
    private final String id;
    public final int maxSelectedAffordances;

    public KeyguardSlotPickerRepresentation(String str, int i) {
        this.id = str;
        this.maxSelectedAffordances = i;
    }

    public final String component1() {
        return this.id;
    }

    public final KeyguardSlotPickerRepresentation copy(String str, int i) {
        return new KeyguardSlotPickerRepresentation(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardSlotPickerRepresentation)) {
            return false;
        }
        KeyguardSlotPickerRepresentation keyguardSlotPickerRepresentation = (KeyguardSlotPickerRepresentation) obj;
        return Intrinsics.areEqual(this.id, keyguardSlotPickerRepresentation.id) && this.maxSelectedAffordances == keyguardSlotPickerRepresentation.maxSelectedAffordances;
    }

    public final String getId() {
        return this.id;
    }

    public final int getMaxSelectedAffordances() {
        return this.maxSelectedAffordances;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxSelectedAffordances) + (this.id.hashCode() * 31);
    }

    public String toString() {
        return ConstraintSet$$ExternalSyntheticOutline0.m(this.maxSelectedAffordances, "KeyguardSlotPickerRepresentation(id=", this.id, ", maxSelectedAffordances=", ")");
    }
}
