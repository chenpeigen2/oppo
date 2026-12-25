package com.android.settingslib.bluetooth.devicesettings.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ButtonModel {
    private final DeviceSettingActionModel action;
    private final String label;

    public ButtonModel(String str, DeviceSettingActionModel deviceSettingActionModel) {
        this.label = str;
        this.action = deviceSettingActionModel;
    }

    public final String component1() {
        return this.label;
    }

    public final DeviceSettingActionModel component2() {
        return this.action;
    }

    public final ButtonModel copy(String str, DeviceSettingActionModel deviceSettingActionModel) {
        return new ButtonModel(str, deviceSettingActionModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonModel)) {
            return false;
        }
        ButtonModel buttonModel = (ButtonModel) obj;
        return Intrinsics.areEqual(this.label, buttonModel.label) && Intrinsics.areEqual(this.action, buttonModel.action);
    }

    public final DeviceSettingActionModel getAction() {
        return this.action;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        DeviceSettingActionModel deviceSettingActionModel = this.action;
        return iHashCode + (deviceSettingActionModel == null ? 0 : deviceSettingActionModel.hashCode());
    }

    public String toString() {
        return "ButtonModel(label=" + this.label + ", action=" + this.action + ")";
    }
}
