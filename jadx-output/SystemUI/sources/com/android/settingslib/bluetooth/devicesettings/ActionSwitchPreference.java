package com.android.settingslib.bluetooth.devicesettings;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ActionSwitchPreference extends DeviceSettingPreference implements Parcelable {
    public static final Parcelable.Creator<ActionSwitchPreference> CREATOR = new AnonymousClass1();
    public DeviceSettingAction mAction;
    public boolean mChecked;
    public Bundle mExtras;
    public boolean mHasSwitch;
    public Bitmap mIcon;
    public boolean mIsAllowedChangingState;
    public String mSummary;
    public String mTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.ActionSwitchPreference$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return ActionSwitchPreference.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ActionSwitchPreference[i];
        }
    }

    public static ActionSwitchPreference readFromParcel(Parcel parcel) {
        String string = parcel.readString();
        String string2 = parcel.readString();
        Bitmap bitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        int i = parcel.readInt();
        DeviceSettingAction fromParcel = i != 1 ? i != 2 ? DeviceSettingAction.EMPTY_ACTION : DeviceSettingPendingIntentAction.readFromParcel(parcel) : DeviceSettingIntentAction.readFromParcel(parcel);
        boolean z = parcel.readBoolean();
        boolean z2 = parcel.readBoolean();
        boolean z3 = parcel.readBoolean();
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        ActionSwitchPreference actionSwitchPreference = new ActionSwitchPreference(1);
        if (string == null) {
            Path$$ExternalSyntheticBUOutline0.m("Title must be set");
            return null;
        }
        actionSwitchPreference.mTitle = string;
        actionSwitchPreference.mSummary = string2;
        actionSwitchPreference.mIcon = bitmap;
        actionSwitchPreference.mAction = fromParcel;
        actionSwitchPreference.mHasSwitch = z;
        actionSwitchPreference.mChecked = z2;
        actionSwitchPreference.mIsAllowedChangingState = z3;
        actionSwitchPreference.mExtras = bundle;
        VarHandle.storeStoreFence();
        return actionSwitchPreference;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public DeviceSettingAction getAction() {
        return this.mAction;
    }

    public boolean getChecked() {
        return this.mChecked;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public Bitmap getIcon() {
        return this.mIcon;
    }

    public String getSummary() {
        return this.mSummary;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingPreference, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mSummary);
        parcel.writeParcelable(this.mIcon, i);
        this.mAction.writeToParcel(parcel, i);
        parcel.writeBoolean(this.mHasSwitch);
        parcel.writeBoolean(this.mChecked);
        parcel.writeBoolean(this.mIsAllowedChangingState);
        parcel.writeBundle(this.mExtras);
    }
}
