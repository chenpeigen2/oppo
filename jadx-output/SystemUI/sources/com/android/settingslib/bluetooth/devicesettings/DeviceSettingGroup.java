package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingGroup implements Parcelable {
    private final Bundle extras;
    private final String preferenceCategoryTitle;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<DeviceSettingGroup> CREATOR = new DeviceSettingGroup$Companion$CREATOR$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DeviceSettingGroup(String str, Bundle bundle) {
        this.preferenceCategoryTitle = str;
        this.extras = bundle;
    }

    public final String component1() {
        return this.preferenceCategoryTitle;
    }

    public final Bundle component2() {
        return this.extras;
    }

    public final DeviceSettingGroup copy(String str, Bundle bundle) {
        return new DeviceSettingGroup(str, bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceSettingGroup)) {
            return false;
        }
        DeviceSettingGroup deviceSettingGroup = (DeviceSettingGroup) obj;
        return Intrinsics.areEqual(this.preferenceCategoryTitle, deviceSettingGroup.preferenceCategoryTitle) && Intrinsics.areEqual(this.extras, deviceSettingGroup.extras);
    }

    public final Bundle getExtras() {
        return this.extras;
    }

    public final String getPreferenceCategoryTitle() {
        return this.preferenceCategoryTitle;
    }

    public final int hashCode() {
        String str = this.preferenceCategoryTitle;
        return this.extras.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return "DeviceSettingGroup(preferenceCategoryTitle=" + this.preferenceCategoryTitle + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.preferenceCategoryTitle);
        parcel.writeBundle(this.extras);
    }
}
