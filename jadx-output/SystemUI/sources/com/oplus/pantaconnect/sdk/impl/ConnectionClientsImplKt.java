package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.StrategyType;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryStrategy;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectionClientsImplKt {
    private static final String KEY_RESPONSE_PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";
    private static final String KEY_SEND_PARCEL_FILE_DESCRIPTOR = "parcel_file_descriptor";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DiscoveryStrategy.values().length];
            try {
                iArr[DiscoveryStrategy.BLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DiscoveryStrategy.NSD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DiscoveryStrategy.BASED_CONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DiscoveryStrategy.RTC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DiscoveryStrategy.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DiscoveryStrategy.LAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ConnectionClients createConnectionClients() {
        return new ConnectionClientsImpl(null, 0L, 3, null);
    }

    public static final StrategyType toStrategyType(DiscoveryStrategy discoveryStrategy) {
        switch (WhenMappings.$EnumSwitchMapping$0[discoveryStrategy.ordinal()]) {
            case 1:
                return StrategyType.BLE;
            case 2:
                return StrategyType.NSD;
            case 3:
                return StrategyType.BASED_CONNECT;
            case 4:
                return StrategyType.RTC;
            case 5:
                return StrategyType.AUTO;
            case 6:
                return StrategyType.LAN;
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }
}
