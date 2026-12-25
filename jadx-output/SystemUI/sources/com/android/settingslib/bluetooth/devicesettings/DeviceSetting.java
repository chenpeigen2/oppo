package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSetting implements Parcelable {
    public static final Parcelable.Creator<DeviceSetting> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public DeviceSettingPreference mPreference;
    public int mSettingId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSetting$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            DeviceSettingPreference fromParcel;
            int i = parcel.readInt();
            Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
            int i2 = parcel.readInt();
            if (i2 == 1) {
                fromParcel = ActionSwitchPreference.readFromParcel(parcel);
            } else if (i2 == 2) {
                fromParcel = MultiTogglePreference.readFromParcel(parcel);
            } else if (i2 != 3) {
                fromParcel = i2 != 4 ? i2 != 5 ? DeviceSettingPreference.UNKNOWN : BannerPreference.readFromParcel(parcel) : DeviceSettingHelpPreference.readFromParcel(parcel);
            } else {
                Parcelable.Creator<DeviceSettingFooterPreference> creator = DeviceSettingFooterPreference.CREATOR;
                String string = parcel.readString();
                Bundle bundle2 = parcel.readBundle(Bundle.class.getClassLoader());
                DeviceSettingFooterPreference deviceSettingFooterPreference = new DeviceSettingFooterPreference(3);
                deviceSettingFooterPreference.mFooterText = string;
                deviceSettingFooterPreference.mExtras = bundle2;
                VarHandle.storeStoreFence();
                fromParcel = deviceSettingFooterPreference;
            }
            DeviceSetting deviceSetting = new DeviceSetting();
            deviceSetting.mSettingId = i;
            deviceSetting.mPreference = fromParcel;
            deviceSetting.mExtras = bundle;
            VarHandle.storeStoreFence();
            return deviceSetting;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSetting[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public DeviceSettingPreference getPreference() {
        return this.mPreference;
    }

    public int getSettingId() {
        return this.mSettingId;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSettingId);
        parcel.writeBundle(this.mExtras);
        this.mPreference.writeToParcel(parcel, i);
    }
}
