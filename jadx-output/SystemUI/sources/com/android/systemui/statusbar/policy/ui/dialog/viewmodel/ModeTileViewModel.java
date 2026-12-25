package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModeTileViewModel {
    public final boolean enabled;
    private final Icon icon;
    private final String id;
    private final Function0 onClick;
    private final Function0 onLongClick;
    private final String onLongClickLabel;
    private final String stateDescription;
    private final String subtext;
    private final String subtextDescription;
    private final String text;

    public ModeTileViewModel(String str, Icon icon, String str2, String str3, String str4, boolean z, String str5, Function0 function0, Function0 function02, String str6) {
        this.id = str;
        this.icon = icon;
        this.text = str2;
        this.subtext = str3;
        this.subtextDescription = str4;
        this.enabled = z;
        this.stateDescription = str5;
        this.onClick = function0;
        this.onLongClick = function02;
        this.onLongClickLabel = str6;
    }

    public final String component1() {
        return this.id;
    }

    public final String component10() {
        return this.onLongClickLabel;
    }

    public final Icon component2() {
        return this.icon;
    }

    public final String component3() {
        return this.text;
    }

    public final String component4() {
        return this.subtext;
    }

    public final String component5() {
        return this.subtextDescription;
    }

    public final String component7() {
        return this.stateDescription;
    }

    public final Function0 component8() {
        return this.onClick;
    }

    public final Function0 component9() {
        return this.onLongClick;
    }

    public final ModeTileViewModel copy(String str, Icon icon, String str2, String str3, String str4, boolean z, String str5, Function0 function0, Function0 function02, String str6) {
        return new ModeTileViewModel(str, icon, str2, str3, str4, z, str5, function0, function02, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeTileViewModel)) {
            return false;
        }
        ModeTileViewModel modeTileViewModel = (ModeTileViewModel) obj;
        return Intrinsics.areEqual(this.id, modeTileViewModel.id) && Intrinsics.areEqual(this.icon, modeTileViewModel.icon) && Intrinsics.areEqual(this.text, modeTileViewModel.text) && Intrinsics.areEqual(this.subtext, modeTileViewModel.subtext) && Intrinsics.areEqual(this.subtextDescription, modeTileViewModel.subtextDescription) && this.enabled == modeTileViewModel.enabled && Intrinsics.areEqual(this.stateDescription, modeTileViewModel.stateDescription) && Intrinsics.areEqual(this.onClick, modeTileViewModel.onClick) && Intrinsics.areEqual(this.onLongClick, modeTileViewModel.onLongClick) && Intrinsics.areEqual(this.onLongClickLabel, modeTileViewModel.onLongClickLabel);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final Function0 getOnLongClick() {
        return this.onLongClick;
    }

    public final String getOnLongClickLabel() {
        return this.onLongClickLabel;
    }

    public final String getStateDescription() {
        return this.stateDescription;
    }

    public final String getSubtext() {
        return this.subtext;
    }

    public final String getSubtextDescription() {
        return this.subtextDescription;
    }

    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        return this.onLongClickLabel.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.icon.hashCode() + (this.id.hashCode() * 31)) * 31, 31, this.text), 31, this.subtext), 31, this.subtextDescription), 31, this.enabled), 31, this.stateDescription), 31, this.onClick), 31, this.onLongClick);
    }

    public String toString() {
        String str = this.id;
        Icon icon = this.icon;
        String str2 = this.text;
        String str3 = this.subtext;
        String str4 = this.subtextDescription;
        String str5 = this.stateDescription;
        Function0 function0 = this.onClick;
        Function0 function02 = this.onLongClick;
        String str6 = this.onLongClickLabel;
        StringBuilder sb = new StringBuilder("ModeTileViewModel(id=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", text=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(sb, str2, ", subtext=", str3, ", subtextDescription=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(str4, ", enabled=", ", stateDescription=", sb, this.enabled);
        sb.append(str5);
        sb.append(", onClick=");
        sb.append(function0);
        sb.append(", onLongClick=");
        sb.append(function02);
        sb.append(", onLongClickLabel=");
        sb.append(str6);
        sb.append(")");
        return sb.toString();
    }
}
