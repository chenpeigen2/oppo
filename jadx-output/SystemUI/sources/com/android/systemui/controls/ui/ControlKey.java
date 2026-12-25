package com.android.systemui.controls.ui;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlKey {
    private final ComponentName componentName;
    private final String controlId;

    public ControlKey(ComponentName componentName, String str) {
        this.componentName = componentName;
        this.controlId = str;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final String component2() {
        return this.controlId;
    }

    public final ControlKey copy(ComponentName componentName, String str) {
        return new ControlKey(componentName, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ControlKey)) {
            return false;
        }
        ControlKey controlKey = (ControlKey) obj;
        return Intrinsics.areEqual(this.componentName, controlKey.componentName) && Intrinsics.areEqual(this.controlId, controlKey.controlId);
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final String getControlId() {
        return this.controlId;
    }

    public final int hashCode() {
        return this.controlId.hashCode() + (this.componentName.hashCode() * 31);
    }

    public String toString() {
        return "ControlKey(componentName=" + this.componentName + ", controlId=" + this.controlId + ")";
    }
}
