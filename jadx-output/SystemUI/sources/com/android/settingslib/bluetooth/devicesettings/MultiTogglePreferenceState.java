package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiTogglePreferenceState extends DeviceSettingPreferenceState implements Parcelable {
    public static final Parcelable.Creator<MultiTogglePreferenceState> CREATOR = new AnonymousClass1();
    public final Bundle mExtras;
    public final int mState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.MultiTogglePreferenceState$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return new MultiTogglePreferenceState(parcel.readInt(), parcel.readBundle(Bundle.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MultiTogglePreferenceState[i];
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public Bundle mExtras;
        public int mState;

        public Builder setExtras(Bundle bundle) {
            this.mExtras = bundle;
            return this;
        }

        public Builder setState(int i) {
            this.mState = i;
            return this;
        }
    }

    public MultiTogglePreferenceState(int i, Bundle bundle) {
        super(2);
        this.mState = i;
        this.mExtras = bundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MultiTogglePreferenceState) && this.mState == ((MultiTogglePreferenceState) obj).mState;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public int getState() {
        return this.mState;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.mState));
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreferenceState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mState);
        parcel.writeBundle(this.mExtras);
    }
}
