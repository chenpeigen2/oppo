package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingsConfigServiceStatus implements Parcelable {
    private final Bundle extras;
    public final boolean success;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DeviceSettingsConfigServiceStatus> CREATOR = new DeviceSettingsConfigServiceStatus$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceSettingsConfigServiceStatus(boolean z, Bundle bundle) {
        this.success = z;
        this.extras = bundle;
    }

    public final Bundle component2() {
        return this.extras;
    }

    public final DeviceSettingsConfigServiceStatus copy(boolean z, Bundle bundle) {
        return new DeviceSettingsConfigServiceStatus(z, bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingsConfigServiceStatus)) {
            return false;
        }
        DeviceSettingsConfigServiceStatus deviceSettingsConfigServiceStatus = (DeviceSettingsConfigServiceStatus) obj;
        return this.success == deviceSettingsConfigServiceStatus.success && Intrinsics.areEqual(this.extras, deviceSettingsConfigServiceStatus.extras);
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int hashCode() {
        return this.extras.hashCode() + (Boolean.hashCode(this.success) * 31);
    }

    public String toString() {
        return "DeviceSettingsConfigServiceStatus(success=" + this.success + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBoolean(this.success);
        parcel.writeBundle(this.extras);
    }
}
