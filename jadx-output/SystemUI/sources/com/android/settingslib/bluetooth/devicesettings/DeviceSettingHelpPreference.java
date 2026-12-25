package com.android.settingslib.bluetooth.devicesettings;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingHelpPreference extends DeviceSettingPreference implements Parcelable {
    public static final Parcelable.Creator<DeviceSettingHelpPreference> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public Intent mIntent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingHelpPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return DeviceSettingHelpPreference.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSettingHelpPreference[i];
        }
    }

    public static DeviceSettingHelpPreference readFromParcel(Parcel parcel) {
        Intent intent = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        DeviceSettingHelpPreference deviceSettingHelpPreference = new DeviceSettingHelpPreference(4);
        deviceSettingHelpPreference.mIntent = intent;
        deviceSettingHelpPreference.mExtras = bundle;
        VarHandle.storeStoreFence();
        return deviceSettingHelpPreference;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Intent getIntent() {
        return this.mIntent;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreference, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.mIntent, i);
        parcel.writeBundle(this.mExtras);
    }
}
