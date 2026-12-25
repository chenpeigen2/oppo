package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import com.android.systemui.common.shared.model.Color;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConnectedDeviceViewModel {
    private final CharSequence deviceName;
    private final Color deviceNameColor;
    private final CharSequence label;
    private final Color labelColor;

    public ConnectedDeviceViewModel(CharSequence charSequence, Color color, CharSequence charSequence2, Color color2) {
        this.label = charSequence;
        this.labelColor = color;
        this.deviceName = charSequence2;
        this.deviceNameColor = color2;
    }

    public final CharSequence component1() {
        return this.label;
    }

    public final Color component2() {
        return this.labelColor;
    }

    public final CharSequence component3() {
        return this.deviceName;
    }

    public final Color component4() {
        return this.deviceNameColor;
    }

    public final ConnectedDeviceViewModel copy(CharSequence charSequence, Color color, CharSequence charSequence2, Color color2) {
        return new ConnectedDeviceViewModel(charSequence, color, charSequence2, color2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectedDeviceViewModel)) {
            return false;
        }
        ConnectedDeviceViewModel connectedDeviceViewModel = (ConnectedDeviceViewModel) obj;
        return Intrinsics.areEqual(this.label, connectedDeviceViewModel.label) && Intrinsics.areEqual(this.labelColor, connectedDeviceViewModel.labelColor) && Intrinsics.areEqual(this.deviceName, connectedDeviceViewModel.deviceName) && Intrinsics.areEqual(this.deviceNameColor, connectedDeviceViewModel.deviceNameColor);
    }

    public final CharSequence getDeviceName() {
        return this.deviceName;
    }

    public final Color getDeviceNameColor() {
        return this.deviceNameColor;
    }

    public final CharSequence getLabel() {
        return this.label;
    }

    public final Color getLabelColor() {
        return this.labelColor;
    }

    public final int hashCode() {
        int iHashCode = (this.labelColor.hashCode() + (this.label.hashCode() * 31)) * 31;
        CharSequence charSequence = this.deviceName;
        return this.deviceNameColor.hashCode() + ((iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31);
    }

    public String toString() {
        CharSequence charSequence = this.label;
        Color color = this.labelColor;
        CharSequence charSequence2 = this.deviceName;
        return "ConnectedDeviceViewModel(label=" + ((Object) charSequence) + ", labelColor=" + color + ", deviceName=" + ((Object) charSequence2) + ", deviceNameColor=" + this.deviceNameColor + ")";
    }
}
