package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MultiTogglePreference extends DeviceSettingPreference implements Parcelable {
    public static final Parcelable.Creator<MultiTogglePreference> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public boolean mIsActive;
    public boolean mIsAllowedChangingState;
    public int mState;
    public String mTitle;
    public ImmutableList mToggleInfos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.MultiTogglePreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return MultiTogglePreference.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new MultiTogglePreference[i];
        }
    }

    public static MultiTogglePreference readFromParcel(Parcel parcel) {
        String string = parcel.readString();
        ArrayList arrayList = new ArrayList();
        parcel.readTypedList(arrayList, ToggleInfo.CREATOR);
        int i = parcel.readInt();
        boolean z = parcel.readBoolean();
        boolean z2 = parcel.readBoolean();
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        MultiTogglePreference multiTogglePreference = new MultiTogglePreference(2);
        if (string == null) {
            Path$$ExternalSyntheticBUOutline0.m("Title must be set");
            return null;
        }
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m("State must be a non-negative integer");
            return null;
        }
        multiTogglePreference.mTitle = string;
        multiTogglePreference.mToggleInfos = ImmutableList.copyOf((Collection) arrayList);
        multiTogglePreference.mState = i;
        multiTogglePreference.mIsActive = z;
        multiTogglePreference.mIsAllowedChangingState = z2;
        multiTogglePreference.mExtras = bundle;
        VarHandle.storeStoreFence();
        return multiTogglePreference;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public int getState() {
        return this.mState;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public List<ToggleInfo> getToggleInfos() {
        return this.mToggleInfos;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreference, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mTitle);
        parcel.writeTypedList(this.mToggleInfos, i);
        parcel.writeInt(this.mState);
        parcel.writeBoolean(this.mIsActive);
        parcel.writeBoolean(this.mIsAllowedChangingState);
        parcel.writeBundle(this.mExtras);
    }
}
