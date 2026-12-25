package com.android.settingslib.bluetooth.devicesettings.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToggleModel {
    private final DeviceSettingIcon icon;
    private final String label;

    public ToggleModel(String str, DeviceSettingIcon deviceSettingIcon) {
        this.label = str;
        this.icon = deviceSettingIcon;
    }

    public final String component1() {
        return this.label;
    }

    public final DeviceSettingIcon component2() {
        return this.icon;
    }

    public final ToggleModel copy(String str, DeviceSettingIcon deviceSettingIcon) {
        return new ToggleModel(str, deviceSettingIcon);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ToggleModel)) {
            return false;
        }
        ToggleModel toggleModel = (ToggleModel) obj;
        return Intrinsics.areEqual(this.label, toggleModel.label) && Intrinsics.areEqual(this.icon, toggleModel.icon);
    }

    public final DeviceSettingIcon getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        return this.icon.hashCode() + (this.label.hashCode() * 31);
    }

    public String toString() {
        return "ToggleModel(label=" + this.label + ", icon=" + this.icon + ")";
    }
}
