package com.android.systemui.controls.ui;

import android.content.ComponentName;
import android.service.controls.Control;
import com.android.systemui.controls.controller.ControlInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlWithState {
    private final ControlInfo ci;
    private final ComponentName componentName;
    private final Control control;

    public ControlWithState(ComponentName componentName, ControlInfo controlInfo, Control control) {
        this.componentName = componentName;
        this.ci = controlInfo;
        this.control = control;
    }

    public final ComponentName component1() {
        return this.componentName;
    }

    public final ControlInfo component2() {
        return this.ci;
    }

    public final Control component3() {
        return this.control;
    }

    public final ControlWithState copy(ComponentName componentName, ControlInfo controlInfo, Control control) {
        return new ControlWithState(componentName, controlInfo, control);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ControlWithState)) {
            return false;
        }
        ControlWithState controlWithState = (ControlWithState) obj;
        return Intrinsics.areEqual(this.componentName, controlWithState.componentName) && Intrinsics.areEqual(this.ci, controlWithState.ci) && Intrinsics.areEqual(this.control, controlWithState.control);
    }

    public final ControlInfo getCi() {
        return this.ci;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final Control getControl() {
        return this.control;
    }

    public final int hashCode() {
        int iHashCode = (this.ci.hashCode() + (this.componentName.hashCode() * 31)) * 31;
        Control control = this.control;
        return iHashCode + (control == null ? 0 : control.hashCode());
    }

    public String toString() {
        return "ControlWithState(componentName=" + this.componentName + ", ci=" + this.ci + ", control=" + this.control + ")";
    }
}
