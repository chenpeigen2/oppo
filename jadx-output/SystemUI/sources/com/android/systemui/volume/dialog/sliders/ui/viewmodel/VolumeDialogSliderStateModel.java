package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSliderStateModel {
    private final Icon.Loaded icon;
    public final boolean isDisabled;
    private final String label;
    public final float value;
    private final ClosedFloatingPointRange valueRange;

    public VolumeDialogSliderStateModel(float f, boolean z, ClosedFloatingPointRange closedFloatingPointRange, Icon.Loaded loaded, String str) {
        this.value = f;
        this.isDisabled = z;
        this.valueRange = closedFloatingPointRange;
        this.icon = loaded;
        this.label = str;
    }

    public final ClosedFloatingPointRange component3() {
        return this.valueRange;
    }

    public final Icon.Loaded component4() {
        return this.icon;
    }

    public final String component5() {
        return this.label;
    }

    public final VolumeDialogSliderStateModel copy(float f, boolean z, ClosedFloatingPointRange closedFloatingPointRange, Icon.Loaded loaded, String str) {
        return new VolumeDialogSliderStateModel(f, z, closedFloatingPointRange, loaded, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogSliderStateModel)) {
            return false;
        }
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = (VolumeDialogSliderStateModel) obj;
        return Float.compare(this.value, volumeDialogSliderStateModel.value) == 0 && this.isDisabled == volumeDialogSliderStateModel.isDisabled && Intrinsics.areEqual(this.valueRange, volumeDialogSliderStateModel.valueRange) && Intrinsics.areEqual(this.icon, volumeDialogSliderStateModel.icon) && Intrinsics.areEqual(this.label, volumeDialogSliderStateModel.label);
    }

    public final Icon.Loaded getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final float getValue() {
        return this.value;
    }

    public final ClosedFloatingPointRange getValueRange() {
        return this.valueRange;
    }

    public final int hashCode() {
        return this.label.hashCode() + ((this.icon.hashCode() + ((this.valueRange.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(Float.hashCode(this.value) * 31, 31, this.isDisabled)) * 31)) * 31);
    }

    public String toString() {
        ClosedFloatingPointRange closedFloatingPointRange = this.valueRange;
        Icon.Loaded loaded = this.icon;
        String str = this.label;
        StringBuilder sb = new StringBuilder("VolumeDialogSliderStateModel(value=");
        sb.append(this.value);
        sb.append(", isDisabled=");
        sb.append(this.isDisabled);
        sb.append(", valueRange=");
        sb.append(closedFloatingPointRange);
        sb.append(", icon=");
        sb.append(loaded);
        sb.append(", label=");
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
