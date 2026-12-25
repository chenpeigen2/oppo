package com.android.systemui.qs.panels.ui.viewmodel.toolbar;

import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PowerMenuToggleButtonUiState {
    public final float chevronRotation;
    public final boolean isSelected;
    private final Function0 onClick;
    public final int stateDescriptionRes;
    public static final Companion Companion = new Companion();
    private static final Icon.Resource powerIcon = new Icon.Resource(R.drawable.ic_qs_footer_power, new ContentDescription.Resource(R.string.accessibility_quick_settings_power_menu));
    private static final Icon.Resource chevronIcon = new Icon.Resource(R.drawable.ic_chevron_icon, null);
    private final Icon icon = powerIcon;
    private final Icon chevron = chevronIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PowerMenuToggleButtonUiState(Function0 function0, boolean z) {
        this.onClick = function0;
        this.isSelected = z;
        this.chevronRotation = z ? 270.0f : 90.0f;
        this.stateDescriptionRes = z ? R.string.accessibility_quick_settings_power_menu_expanded : R.string.accessibility_quick_settings_power_menu_collapsed;
    }

    public final Function0 component1() {
        return this.onClick;
    }

    public final PowerMenuToggleButtonUiState copy(Function0 function0, boolean z) {
        return new PowerMenuToggleButtonUiState(function0, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PowerMenuToggleButtonUiState)) {
            return false;
        }
        PowerMenuToggleButtonUiState powerMenuToggleButtonUiState = (PowerMenuToggleButtonUiState) obj;
        return Intrinsics.areEqual(this.onClick, powerMenuToggleButtonUiState.onClick) && this.isSelected == powerMenuToggleButtonUiState.isSelected;
    }

    public final Icon getChevron() {
        return this.chevron;
    }

    public final float getChevronRotation() {
        return this.chevronRotation;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int getStateDescriptionRes() {
        return this.stateDescriptionRes;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isSelected) + (this.onClick.hashCode() * 31);
    }

    public String toString() {
        return "PowerMenuToggleButtonUiState(onClick=" + this.onClick + ", isSelected=" + this.isSelected + ")";
    }
}
