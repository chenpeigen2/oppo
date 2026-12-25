package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingsProviderServiceStatus implements Parcelable {
    public final boolean enabled;
    private final Bundle extras;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DeviceSettingsProviderServiceStatus> CREATOR = new DeviceSettingsProviderServiceStatus$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceSettingsProviderServiceStatus(boolean z, Bundle bundle) {
        this.enabled = z;
        this.extras = bundle;
    }

    public final Bundle component2() {
        return this.extras;
    }

    public final DeviceSettingsProviderServiceStatus copy(boolean z, Bundle bundle) {
        return new DeviceSettingsProviderServiceStatus(z, bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingsProviderServiceStatus)) {
            return false;
        }
        DeviceSettingsProviderServiceStatus deviceSettingsProviderServiceStatus = (DeviceSettingsProviderServiceStatus) obj;
        return this.enabled == deviceSettingsProviderServiceStatus.enabled && Intrinsics.areEqual(this.extras, deviceSettingsProviderServiceStatus.extras);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final int hashCode() {
        return this.extras.hashCode() + (Boolean.hashCode(this.enabled) * 31);
    }

    public String toString() {
        return "DeviceSettingsProviderServiceStatus(enabled=" + this.enabled + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBoolean(this.enabled);
        parcel.writeBundle(this.extras);
    }
}
