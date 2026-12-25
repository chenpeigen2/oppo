package com.android.settingslib.bluetooth.devicesettings;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ButtonInfo implements Parcelable {
    public static final Parcelable.Creator<ButtonInfo> CREATOR = new AnonymousClass1();
    public DeviceSettingAction mAction;
    public Bundle mExtras;
    public String mLabel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.ButtonInfo$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            int i = parcel.readInt();
            DeviceSettingAction fromParcel = i != 1 ? i != 2 ? DeviceSettingAction.EMPTY_ACTION : DeviceSettingPendingIntentAction.readFromParcel(parcel) : DeviceSettingIntentAction.readFromParcel(parcel);
            Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
            ButtonInfo buttonInfo = new ButtonInfo();
            if (string == null) {
                Path$$ExternalSyntheticBUOutline0.m("Label must be set");
                return null;
            }
            buttonInfo.mLabel = string;
            buttonInfo.mAction = fromParcel;
            buttonInfo.mExtras = bundle;
            VarHandle.storeStoreFence();
            return buttonInfo;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ButtonInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public DeviceSettingAction getAction() {
        return this.mAction;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public String getLabel() {
        return this.mLabel;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mLabel);
        this.mAction.writeToParcel(parcel, i);
        parcel.writeBundle(this.mExtras);
    }
}
