package com.android.settingslib.bluetooth.devicesettings.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingConfigModel {
    private final DeviceSettingLayout mainItems;
    private final DeviceSettingConfigNodeModel$Item moreSettingsHelpItem;
    private final DeviceSettingLayout moreSettingsItems;

    public DeviceSettingConfigModel(DeviceSettingLayout deviceSettingLayout, DeviceSettingLayout deviceSettingLayout2, DeviceSettingConfigNodeModel$Item deviceSettingConfigNodeModel$Item) {
        this.mainItems = deviceSettingLayout;
        this.moreSettingsItems = deviceSettingLayout2;
        this.moreSettingsHelpItem = deviceSettingConfigNodeModel$Item;
    }

    public final DeviceSettingLayout component1() {
        return this.mainItems;
    }

    public final DeviceSettingLayout component2() {
        return this.moreSettingsItems;
    }

    public final DeviceSettingConfigNodeModel$Item component3() {
        return this.moreSettingsHelpItem;
    }

    public final DeviceSettingConfigModel copy(DeviceSettingLayout deviceSettingLayout, DeviceSettingLayout deviceSettingLayout2, DeviceSettingConfigNodeModel$Item deviceSettingConfigNodeModel$Item) {
        return new DeviceSettingConfigModel(deviceSettingLayout, deviceSettingLayout2, deviceSettingConfigNodeModel$Item);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingConfigModel)) {
            return false;
        }
        DeviceSettingConfigModel deviceSettingConfigModel = (DeviceSettingConfigModel) obj;
        return Intrinsics.areEqual(this.mainItems, deviceSettingConfigModel.mainItems) && Intrinsics.areEqual(this.moreSettingsItems, deviceSettingConfigModel.moreSettingsItems) && Intrinsics.areEqual(this.moreSettingsHelpItem, deviceSettingConfigModel.moreSettingsHelpItem);
    }

    public final DeviceSettingLayout getMainItems() {
        return this.mainItems;
    }

    public final DeviceSettingConfigNodeModel$Item getMoreSettingsHelpItem() {
        return this.moreSettingsHelpItem;
    }

    public final DeviceSettingLayout getMoreSettingsItems() {
        return this.moreSettingsItems;
    }

    public final int hashCode() {
        int iHashCode = (this.moreSettingsItems.hashCode() + (this.mainItems.hashCode() * 31)) * 31;
        DeviceSettingConfigNodeModel$Item deviceSettingConfigNodeModel$Item = this.moreSettingsHelpItem;
        return iHashCode + (deviceSettingConfigNodeModel$Item == null ? 0 : deviceSettingConfigNodeModel$Item.hashCode());
    }

    public String toString() {
        return "DeviceSettingConfigModel(mainItems=" + this.mainItems + ", moreSettingsItems=" + this.moreSettingsItems + ", moreSettingsHelpItem=" + this.moreSettingsHelpItem + ")";
    }
}
