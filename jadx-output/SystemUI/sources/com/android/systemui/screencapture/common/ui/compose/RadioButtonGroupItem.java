package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RadioButtonGroupItem {
    private final String contentDescription;
    public final boolean hasTooltip;
    private final Icon icon;
    public final boolean isSelected;
    private final String label;
    private final Modifier modifier;
    private final Function0 onClick;
    private final String stateDescription;

    public /* synthetic */ RadioButtonGroupItem(boolean z, Icon.Loaded loaded, String str, String str2, String str3, boolean z2, Function0 function0, Modifier modifier, int i) {
        this(z, loaded, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z2, function0, (i & 128) != 0 ? Modifier.Companion : modifier);
    }

    public final Icon component2() {
        return this.icon;
    }

    public final String component3() {
        return this.label;
    }

    public final String component4() {
        return this.contentDescription;
    }

    public final String component5() {
        return this.stateDescription;
    }

    public final Function0 component7() {
        return this.onClick;
    }

    public final Modifier component8() {
        return this.modifier;
    }

    public final RadioButtonGroupItem copy(boolean z, Icon icon, String str, String str2, String str3, boolean z2, Function0 function0, Modifier modifier) {
        return new RadioButtonGroupItem(z, icon, str, str2, str3, z2, function0, modifier);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioButtonGroupItem)) {
            return false;
        }
        RadioButtonGroupItem radioButtonGroupItem = (RadioButtonGroupItem) obj;
        return this.isSelected == radioButtonGroupItem.isSelected && Intrinsics.areEqual(this.icon, radioButtonGroupItem.icon) && Intrinsics.areEqual(this.label, radioButtonGroupItem.label) && Intrinsics.areEqual(this.contentDescription, radioButtonGroupItem.contentDescription) && Intrinsics.areEqual(this.stateDescription, radioButtonGroupItem.stateDescription) && this.hasTooltip == radioButtonGroupItem.hasTooltip && Intrinsics.areEqual(this.onClick, radioButtonGroupItem.onClick) && Intrinsics.areEqual(this.modifier, radioButtonGroupItem.modifier);
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final boolean getHasTooltip() {
        return this.hasTooltip;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final String getStateDescription() {
        return this.stateDescription;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isSelected) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentDescription;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stateDescription;
        return this.modifier.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.hasTooltip), 31, this.onClick);
    }

    public String toString() {
        Icon icon = this.icon;
        String str = this.label;
        String str2 = this.contentDescription;
        String str3 = this.stateDescription;
        Function0 function0 = this.onClick;
        Modifier modifier = this.modifier;
        StringBuilder sb = new StringBuilder("RadioButtonGroupItem(isSelected=");
        sb.append(this.isSelected);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", label=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str, ", contentDescription=", str2, ", stateDescription=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str3, ", hasTooltip=", ", onClick=", sb, this.hasTooltip);
        sb.append(function0);
        sb.append(", modifier=");
        sb.append(modifier);
        sb.append(")");
        return sb.toString();
    }

    public RadioButtonGroupItem(boolean z, Icon icon, String str, String str2, String str3, boolean z2, Function0 function0, Modifier modifier) {
        this.isSelected = z;
        this.icon = icon;
        this.label = str;
        this.contentDescription = str2;
        this.stateDescription = str3;
        this.hasTooltip = z2;
        this.onClick = function0;
        this.modifier = modifier;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RadioButtonGroupItem(String str, Icon icon, Icon icon2, boolean z, Function0 function0, String str2, String str3, boolean z2, Modifier modifier) {
        Function0 function02;
        String str4;
        if (z) {
            function02 = function0;
            str4 = str3;
        } else {
            function02 = function0;
            str4 = str3;
            icon = icon2;
        }
        this(z, icon, str, str2, str4, z2, function02, modifier);
    }
}
