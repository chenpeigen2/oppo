package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingsConfig$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        Parcelable.Creator<DeviceSettingItem> creator = DeviceSettingItem.CREATOR;
        parcel.readTypedList(arrayList, creator);
        ArrayList arrayList2 = new ArrayList();
        parcel.readTypedList(arrayList2, creator);
        DeviceSettingItem deviceSettingItem = (DeviceSettingItem) parcel.readParcelable(DeviceSettingItem.class.getClassLoader());
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        Bundle bundle2 = bundle;
        bundle2.setClassLoader(DeviceSettingGroup.class.getClassLoader());
        return new DeviceSettingsConfig(arrayList, arrayList2, deviceSettingItem, bundle2.getParcelableArrayList("settingGroups", DeviceSettingGroup.class), bundle2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DeviceSettingsConfig[i];
    }
}
