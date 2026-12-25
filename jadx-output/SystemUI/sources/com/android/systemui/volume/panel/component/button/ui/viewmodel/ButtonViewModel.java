package com.android.systemui.volume.panel.component.button.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ButtonViewModel {
    private final Icon icon;
    public final boolean isActive;
    private final String label;
    private final String stateDescription;

    public ButtonViewModel(Icon icon, String str, boolean z, String str2) {
        this.icon = icon;
        this.label = str;
        this.isActive = z;
        this.stateDescription = str2;
    }

    public final Icon component1() {
        return this.icon;
    }

    public final String component2() {
        return this.label;
    }

    public final String component4() {
        return this.stateDescription;
    }

    public final ButtonViewModel copy(Icon icon, String str, boolean z, String str2) {
        return new ButtonViewModel(icon, str, z, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonViewModel)) {
            return false;
        }
        ButtonViewModel buttonViewModel = (ButtonViewModel) obj;
        return Intrinsics.areEqual(this.icon, buttonViewModel.icon) && Intrinsics.areEqual(this.label, buttonViewModel.label) && this.isActive == buttonViewModel.isActive && Intrinsics.areEqual(this.stateDescription, buttonViewModel.stateDescription);
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getStateDescription() {
        return this.stateDescription;
    }

    public final int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, 31, this.label), 31, this.isActive);
        String str = this.stateDescription;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ButtonViewModel(icon=" + this.icon + ", label=" + this.label + ", isActive=" + this.isActive + ", stateDescription=" + this.stateDescription + ")";
    }
}
