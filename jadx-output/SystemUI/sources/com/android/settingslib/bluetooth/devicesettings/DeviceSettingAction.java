package com.android.settingslib.bluetooth.devicesettings;

import android.os.Parcel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DeviceSettingAction {
    public static final AnonymousClass1 EMPTY_ACTION = new AnonymousClass1(0);
    public final int mActionType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.devicesettings.DeviceSettingAction$1, reason: invalid class name */
    public final class AnonymousClass1 extends DeviceSettingAction {
    }

    public DeviceSettingAction(int i) {
        this.mActionType = i;
    }

    public int getActionType() {
        return this.mActionType;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.mActionType);
    }
}
