package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new AnonymousClass1();
    public final String mBluetoothAddress;
    public final Bundle mExtras;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new DeviceInfo(parcel.readString(), parcel.readBundle(Bundle.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceInfo[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public String mBluetoothAddress;
        public Bundle mExtras = Bundle.EMPTY;

        public Builder setBluetoothAddress(String str) {
            this.mBluetoothAddress = str;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }
    }

    public DeviceInfo(String str, Bundle bundle) {
        if (str == null) {
            Path$$ExternalSyntheticBUOutline0.m("Bluetooth address must be set");
            throw null;
        }
        this.mBluetoothAddress = str;
        this.mExtras = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DeviceInfo) {
            return Objects.equals(this.mBluetoothAddress, ((DeviceInfo) obj).getBluetoothAddress());
        }
        return false;
    }

    public String getBluetoothAddress() {
        return this.mBluetoothAddress;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public final int hashCode() {
        return Objects.hash(this.mBluetoothAddress);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mBluetoothAddress);
        parcel.writeBundle(this.mExtras);
    }
}
