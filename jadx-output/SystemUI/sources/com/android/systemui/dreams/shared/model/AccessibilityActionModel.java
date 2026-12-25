package com.android.systemui.dreams.shared.model;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AccessibilityActionModel {
    private final Function0 action;
    public final int labelResId;

    public AccessibilityActionModel(int i, Function0 function0) {
        this.labelResId = i;
        this.action = function0;
    }

    public final Function0 component2() {
        return this.action;
    }

    public final AccessibilityActionModel copy(int i, Function0 function0) {
        return new AccessibilityActionModel(i, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessibilityActionModel)) {
            return false;
        }
        AccessibilityActionModel accessibilityActionModel = (AccessibilityActionModel) obj;
        return this.labelResId == accessibilityActionModel.labelResId && Intrinsics.areEqual(this.action, accessibilityActionModel.action);
    }

    public final Function0 getAction() {
        return this.action;
    }

    public final int getLabelResId() {
        return this.labelResId;
    }

    public final int hashCode() {
        return this.action.hashCode() + (Integer.hashCode(this.labelResId) * 31);
    }

    public String toString() {
        return "AccessibilityActionModel(labelResId=" + this.labelResId + ", action=" + this.action + ")";
    }
}
