package com.oplus.pantaconnect.sdk.discovery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoverableDeviceLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DiscoverableDeviceLevel[] $VALUES;
    public static final DiscoverableDeviceLevel SAME_ACCOUNT = new DiscoverableDeviceLevel("SAME_ACCOUNT", 0);
    public static final DiscoverableDeviceLevel ALL = new DiscoverableDeviceLevel("ALL", 1);

    private static final /* synthetic */ DiscoverableDeviceLevel[] $values() {
        return new DiscoverableDeviceLevel[]{SAME_ACCOUNT, ALL};
    }

    static {
        DiscoverableDeviceLevel[] discoverableDeviceLevelArr$values = $values();
        $VALUES = discoverableDeviceLevelArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(discoverableDeviceLevelArr$values);
    }

    private DiscoverableDeviceLevel(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DiscoverableDeviceLevel valueOf(String str) {
        return (DiscoverableDeviceLevel) Enum.valueOf(DiscoverableDeviceLevel.class, str);
    }

    public static DiscoverableDeviceLevel[] values() {
        return (DiscoverableDeviceLevel[]) $VALUES.clone();
    }
}
