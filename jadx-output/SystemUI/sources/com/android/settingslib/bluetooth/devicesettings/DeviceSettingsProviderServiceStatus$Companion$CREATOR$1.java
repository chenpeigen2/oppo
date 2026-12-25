package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingsProviderServiceStatus$Companion$CREATOR$1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z = parcel.readBoolean();
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        bundle.getClass();
        return new DeviceSettingsProviderServiceStatus(z, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new DeviceSettingsProviderServiceStatus[i];
    }
}
