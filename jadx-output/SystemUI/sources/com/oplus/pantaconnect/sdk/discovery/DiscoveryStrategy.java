package com.oplus.pantaconnect.sdk.discovery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoveryStrategy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DiscoveryStrategy[] $VALUES;
    public static final DiscoveryStrategy BLE = new DiscoveryStrategy("BLE", 0);
    public static final DiscoveryStrategy NSD = new DiscoveryStrategy("NSD", 1);
    public static final DiscoveryStrategy BASED_CONNECT = new DiscoveryStrategy("BASED_CONNECT", 2);
    public static final DiscoveryStrategy RTC = new DiscoveryStrategy("RTC", 3);
    public static final DiscoveryStrategy AUTO = new DiscoveryStrategy("AUTO", 4);
    public static final DiscoveryStrategy LAN = new DiscoveryStrategy("LAN", 5);

    private static final /* synthetic */ DiscoveryStrategy[] $values() {
        return new DiscoveryStrategy[]{BLE, NSD, BASED_CONNECT, RTC, AUTO, LAN};
    }

    static {
        DiscoveryStrategy[] discoveryStrategyArr$values = $values();
        $VALUES = discoveryStrategyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(discoveryStrategyArr$values);
    }

    private DiscoveryStrategy(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DiscoveryStrategy valueOf(String str) {
        return (DiscoveryStrategy) Enum.valueOf(DiscoveryStrategy.class, str);
    }

    public static DiscoveryStrategy[] values() {
        return (DiscoveryStrategy[]) $VALUES.clone();
    }
}
