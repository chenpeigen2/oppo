package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingState implements Parcelable {
    public static final Parcelable.Creator<DeviceSettingState> CREATOR = new AnonymousClass1();
    public final Bundle mExtras;
    public final DeviceSettingPreferenceState mPreferenceState;
    public final int mSettingId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            DeviceSettingPreferenceState actionSwitchPreferenceState;
            DeviceSettingPreferenceState deviceSettingPreferenceState;
            int i = parcel.readInt();
            Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
            int i2 = parcel.readInt();
            if (i2 == 1) {
                Parcelable.Creator<ActionSwitchPreferenceState> creator = ActionSwitchPreferenceState.CREATOR;
                actionSwitchPreferenceState = new ActionSwitchPreferenceState(parcel.readBoolean(), parcel.readBundle(Bundle.class.getClassLoader()));
            } else {
                if (i2 != 2) {
                    deviceSettingPreferenceState = DeviceSettingPreferenceState.UNKNOWN;
                    return new DeviceSettingState(i, deviceSettingPreferenceState, bundle);
                }
                Parcelable.Creator<MultiTogglePreferenceState> creator2 = MultiTogglePreferenceState.CREATOR;
                actionSwitchPreferenceState = new MultiTogglePreferenceState(parcel.readInt(), parcel.readBundle(Bundle.class.getClassLoader()));
            }
            deviceSettingPreferenceState = actionSwitchPreferenceState;
            return new DeviceSettingState(i, deviceSettingPreferenceState, bundle);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSettingState[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Bundle mExtras;
        public int mSettingId;
        public DeviceSettingPreferenceState mSettingPreferenceState;

        public Builder setExtras(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }

        public Builder setPreferenceState(DeviceSettingPreferenceState deviceSettingPreferenceState) {
            this.mSettingPreferenceState = deviceSettingPreferenceState;
            return this;
        }

        public Builder setSettingId(int i) {
            this.mSettingId = i;
            return this;
        }
    }

    public DeviceSettingState(int i, DeviceSettingPreferenceState deviceSettingPreferenceState, Bundle bundle) {
        if (deviceSettingPreferenceState == null) {
            Path$$ExternalSyntheticBUOutline0.m("PreferenceState must be set");
            throw null;
        }
        this.mSettingId = i;
        this.mPreferenceState = deviceSettingPreferenceState;
        this.mExtras = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DeviceSettingState) {
            DeviceSettingState deviceSettingState = (DeviceSettingState) obj;
            if (this.mSettingId == deviceSettingState.mSettingId && Objects.equals(this.mPreferenceState, deviceSettingState.mPreferenceState)) {
                return true;
            }
        }
        return false;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public DeviceSettingPreferenceState getPreferenceState() {
        return this.mPreferenceState;
    }

    public int getSettingId() {
        return this.mSettingId;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mSettingId), this.mPreferenceState);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mSettingId);
        parcel.writeBundle(this.mExtras);
        this.mPreferenceState.writeToParcel(parcel, i);
    }
}
