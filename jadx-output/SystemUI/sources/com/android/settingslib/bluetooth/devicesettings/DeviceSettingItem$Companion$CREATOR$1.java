package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingItem$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        boolean z = parcel.readBoolean();
        String string4 = parcel.readString();
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        Bundle bundle2 = bundle;
        int i2 = bundle2.getInt("groupIndex", -1);
        return new DeviceSettingItem(i, string, string2, string3, string4, z, i2 == -1 ? null : Integer.valueOf(i2), bundle2.getBoolean("isOptional", false), bundle2);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DeviceSettingItem[i];
    }
}
