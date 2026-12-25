package com.android.systemui.volume.panel.ui.viewmodel;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.shared.model.VolumePanelUiComponent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComponentState {
    private final VolumePanelUiComponent component;
    public final boolean isVisible;
    private final String key;

    public ComponentState(String str, VolumePanelUiComponent volumePanelUiComponent, boolean z) {
        this.key = str;
        this.component = volumePanelUiComponent;
        this.isVisible = z;
    }

    public final String component1() {
        return this.key;
    }

    public final VolumePanelUiComponent component2() {
        return this.component;
    }

    public final ComponentState copy(String str, VolumePanelUiComponent volumePanelUiComponent, boolean z) {
        return new ComponentState(str, volumePanelUiComponent, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentState)) {
            return false;
        }
        ComponentState componentState = (ComponentState) obj;
        return Intrinsics.areEqual(this.key, componentState.key) && Intrinsics.areEqual(this.component, componentState.component) && this.isVisible == componentState.isVisible;
    }

    public final VolumePanelUiComponent getComponent() {
        return this.component;
    }

    public final String getKey() {
        return this.key;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isVisible) + ((this.component.hashCode() + (this.key.hashCode() * 31)) * 31);
    }

    public String toString() {
        String str = this.key;
        VolumePanelUiComponent volumePanelUiComponent = this.component;
        StringBuilder sb = new StringBuilder("ComponentState(key=");
        sb.append(str);
        sb.append(", component=");
        sb.append(volumePanelUiComponent);
        sb.append(", isVisible=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.isVisible);
    }
}
