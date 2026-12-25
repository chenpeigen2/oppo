package com.android.settingslib.bluetooth.devicesettings;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingIcon implements Parcelable {
    public static final Parcelable.Creator<DeviceSettingIcon> CREATOR;
    public static final DeviceSettingIcon NO_ICON = null;
    public final Bitmap mCustomizedIcon;
    public final int mDefaultIcon;
    public final Bundle mExtras;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingIcon$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new DeviceSettingIcon(parcel.readInt(), (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader()), parcel.readBundle(Bundle.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSettingIcon[i];
        }
    }

    static {
        new DeviceSettingIcon(0, null, Bundle.EMPTY);
        CREATOR = new AnonymousClass1();
    }

    public DeviceSettingIcon(int i, Bitmap bitmap, Bundle bundle) {
        this.mDefaultIcon = i;
        this.mCustomizedIcon = bitmap;
        this.mExtras = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DeviceSettingIcon) {
            DeviceSettingIcon deviceSettingIcon = (DeviceSettingIcon) obj;
            if (this.mDefaultIcon == deviceSettingIcon.mDefaultIcon && Objects.equals(this.mCustomizedIcon, deviceSettingIcon.mCustomizedIcon)) {
                return true;
            }
        }
        return false;
    }

    public Bitmap getCustomizedIcon() {
        return this.mCustomizedIcon;
    }

    public int getDefaultIcon() {
        return this.mDefaultIcon;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mDefaultIcon), this.mCustomizedIcon);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mDefaultIcon);
        parcel.writeParcelable(this.mCustomizedIcon, i);
        parcel.writeBundle(this.mExtras);
    }
}
