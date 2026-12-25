package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingsConfig implements Parcelable {
    private static final String SETTING_GROUPS_KEY = "settingGroups";
    private final Bundle extras;
    private final List<DeviceSettingItem> mainContentItems;
    private final DeviceSettingItem moreSettingsHelpItem;
    private final List<DeviceSettingItem> moreSettingsItems;
    private final Bundle processedExtras;
    private final List<DeviceSettingGroup> settingGroups;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DeviceSettingsConfig> CREATOR = new DeviceSettingsConfig$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceSettingsConfig(List<DeviceSettingItem> list, List<DeviceSettingItem> list2, DeviceSettingItem deviceSettingItem, List<DeviceSettingGroup> list3, Bundle bundle) {
        this.mainContentItems = list;
        this.moreSettingsItems = list2;
        this.moreSettingsHelpItem = deviceSettingItem;
        this.settingGroups = list3;
        this.extras = bundle;
        Bundle bundle2 = new Bundle(bundle);
        if (list3 != null) {
            bundle2.putParcelableArrayList(SETTING_GROUPS_KEY, new ArrayList<>(list3));
        }
        this.processedExtras = bundle2;
    }

    public final List<DeviceSettingItem> component1() {
        return this.mainContentItems;
    }

    public final List<DeviceSettingItem> component2() {
        return this.moreSettingsItems;
    }

    public final DeviceSettingItem component3() {
        return this.moreSettingsHelpItem;
    }

    public final List<DeviceSettingGroup> component4() {
        return this.settingGroups;
    }

    public final Bundle component5() {
        return this.extras;
    }

    public final DeviceSettingsConfig copy(List<DeviceSettingItem> list, List<DeviceSettingItem> list2, DeviceSettingItem deviceSettingItem, List<DeviceSettingGroup> list3, Bundle bundle) {
        return new DeviceSettingsConfig(list, list2, deviceSettingItem, list3, bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingsConfig)) {
            return false;
        }
        DeviceSettingsConfig deviceSettingsConfig = (DeviceSettingsConfig) obj;
        return Intrinsics.areEqual(this.mainContentItems, deviceSettingsConfig.mainContentItems) && Intrinsics.areEqual(this.moreSettingsItems, deviceSettingsConfig.moreSettingsItems) && Intrinsics.areEqual(this.moreSettingsHelpItem, deviceSettingsConfig.moreSettingsHelpItem) && Intrinsics.areEqual(this.settingGroups, deviceSettingsConfig.settingGroups) && Intrinsics.areEqual(this.extras, deviceSettingsConfig.extras);
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final List<DeviceSettingItem> getMainContentItems() {
        return this.mainContentItems;
    }

    public final DeviceSettingItem getMoreSettingsHelpItem() {
        return this.moreSettingsHelpItem;
    }

    public final List<DeviceSettingItem> getMoreSettingsItems() {
        return this.moreSettingsItems;
    }

    public final List<DeviceSettingGroup> getSettingGroups() {
        return this.settingGroups;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.mainContentItems.hashCode() * 31, 31, this.moreSettingsItems);
        DeviceSettingItem deviceSettingItem = this.moreSettingsHelpItem;
        int iHashCode = (iM + (deviceSettingItem == null ? 0 : deviceSettingItem.hashCode())) * 31;
        List<DeviceSettingGroup> list = this.settingGroups;
        return this.extras.hashCode() + ((iHashCode + (list != null ? list.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "DeviceSettingsConfig(mainContentItems=" + this.mainContentItems + ", moreSettingsItems=" + this.moreSettingsItems + ", moreSettingsHelpItem=" + this.moreSettingsHelpItem + ", settingGroups=" + this.settingGroups + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.mainContentItems);
        parcel.writeTypedList(this.moreSettingsItems);
        parcel.writeParcelable(this.moreSettingsHelpItem, i);
        parcel.writeBundle(this.processedExtras);
    }
}
