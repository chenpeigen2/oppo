package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceFetchTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceFetchTrigger[] $VALUES;
    public static final DeviceFetchTrigger BLUETOOTH_CALLBACK_RECEIVED;
    public static final DeviceFetchTrigger BLUETOOTH_STATE_CHANGE_RECEIVED;
    public static final DeviceFetchTrigger FIRST_LOAD;

    static {
        DeviceFetchTrigger deviceFetchTrigger = new DeviceFetchTrigger("FIRST_LOAD", 0);
        FIRST_LOAD = deviceFetchTrigger;
        DeviceFetchTrigger deviceFetchTrigger2 = new DeviceFetchTrigger("BLUETOOTH_STATE_CHANGE_RECEIVED", 1);
        BLUETOOTH_STATE_CHANGE_RECEIVED = deviceFetchTrigger2;
        DeviceFetchTrigger deviceFetchTrigger3 = new DeviceFetchTrigger("BLUETOOTH_CALLBACK_RECEIVED", 2);
        BLUETOOTH_CALLBACK_RECEIVED = deviceFetchTrigger3;
        DeviceFetchTrigger[] deviceFetchTriggerArr = {deviceFetchTrigger, deviceFetchTrigger2, deviceFetchTrigger3};
        $VALUES = deviceFetchTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceFetchTriggerArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DeviceFetchTrigger valueOf(String str) {
        return (DeviceFetchTrigger) Enum.valueOf(DeviceFetchTrigger.class, str);
    }

    public static DeviceFetchTrigger[] values() {
        return (DeviceFetchTrigger[]) $VALUES.clone();
    }
}
