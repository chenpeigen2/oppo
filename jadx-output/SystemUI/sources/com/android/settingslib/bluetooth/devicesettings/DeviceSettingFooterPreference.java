package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingFooterPreference extends DeviceSettingPreference implements Parcelable {
    public static final Parcelable.Creator<DeviceSettingFooterPreference> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public String mFooterText;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingFooterPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            String string = parcel.readString();
            Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
            DeviceSettingFooterPreference deviceSettingFooterPreference = new DeviceSettingFooterPreference(3);
            deviceSettingFooterPreference.mFooterText = string;
            deviceSettingFooterPreference.mExtras = bundle;
            VarHandle.storeStoreFence();
            return deviceSettingFooterPreference;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSettingFooterPreference[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public String getFooterText() {
        return this.mFooterText;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreference, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mFooterText);
        parcel.writeBundle(this.mExtras);
    }
}
