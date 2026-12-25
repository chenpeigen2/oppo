package com.android.settingslib.bluetooth.devicesettings;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceSettingPendingIntentAction extends DeviceSettingAction implements Parcelable {
    public static final Parcelable.Creator<DeviceSettingPendingIntentAction> CREATOR = new AnonymousClass1();
    public Bundle mExtras;
    public PendingIntent mPendingIntent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingPendingIntentAction$1, reason: invalid class name */
    public final class AnonymousClass1 implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.readInt();
            return DeviceSettingPendingIntentAction.readFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new DeviceSettingPendingIntentAction[i];
        }
    }

    public static DeviceSettingPendingIntentAction readFromParcel(Parcel parcel) {
        PendingIntent pendingIntent = (PendingIntent) parcel.readParcelable(PendingIntent.class.getClassLoader());
        Bundle bundle = parcel.readBundle(Bundle.class.getClassLoader());
        DeviceSettingPendingIntentAction deviceSettingPendingIntentAction = new DeviceSettingPendingIntentAction(2);
        if (pendingIntent == null) {
            Path$$ExternalSyntheticBUOutline0.m("PendingIntent must be set");
            return null;
        }
        deviceSettingPendingIntentAction.mPendingIntent = pendingIntent;
        deviceSettingPendingIntentAction.mExtras = bundle;
        VarHandle.storeStoreFence();
        return deviceSettingPendingIntentAction;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    @Override // com.android.settingslib.bluetooth.devicesettings.DeviceSettingAction, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.mPendingIntent, i);
        parcel.writeBundle(this.mExtras);
    }
}
