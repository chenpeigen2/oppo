package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActionSwitchPreferenceState extends DeviceSettingPreferenceState implements Parcelable {
    public static final Parcelable.Creator<ActionSwitchPreferenceState> CREATOR = new AnonymousClass1();
    public final boolean mChecked;
    public final Bundle mExtras;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.ActionSwitchPreferenceState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return new ActionSwitchPreferenceState(parcel.readBoolean(), parcel.readBundle(Bundle.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ActionSwitchPreferenceState[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public boolean mChecked;
        public Bundle mExtras;

        public Builder setChecked(boolean z) {
            this.mChecked = z;
            return this;
        }

        public Builder setExtras(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }
    }

    public ActionSwitchPreferenceState(boolean z, Bundle bundle) {
        super(1);
        this.mChecked = z;
        this.mExtras = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ActionSwitchPreferenceState) && this.mChecked == ((ActionSwitchPreferenceState) obj).mChecked;
    }

    public boolean getChecked() {
        return this.mChecked;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.mChecked));
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreferenceState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeBoolean(this.mChecked);
        parcel.writeBundle(this.mExtras);
    }
}
