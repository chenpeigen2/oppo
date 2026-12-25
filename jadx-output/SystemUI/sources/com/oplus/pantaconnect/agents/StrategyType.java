package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum StrategyType implements Internal.EnumLite {
    BLE(0),
    NSD(1),
    BASED_CONNECT(2),
    RTC(3),
    AUTO(4),
    LAN(5),
    UNRECOGNIZED(-1);

    public static final int AUTO_VALUE = 4;
    public static final int BASED_CONNECT_VALUE = 2;
    public static final int BLE_VALUE = 0;
    public static final int LAN_VALUE = 5;
    public static final int NSD_VALUE = 1;
    public static final int RTC_VALUE = 3;
    private static final Internal.EnumLiteMap<StrategyType> internalValueMap = new Internal.EnumLiteMap<StrategyType>() { // from class: com.oplus.pantaconnect.agents.StrategyType.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public StrategyType findValueByNumber(int i) {
            return StrategyType.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class StrategyTypeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new StrategyTypeVerifier();

        private StrategyTypeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return StrategyType.forNumber(i) != null;
        }
    }

    StrategyType(int i) {
        this.value = i;
    }

    public static StrategyType forNumber(int i) {
        if (i == 0) {
            return BLE;
        }
        if (i == 1) {
            return NSD;
        }
        if (i == 2) {
            return BASED_CONNECT;
        }
        if (i == 3) {
            return RTC;
        }
        if (i == 4) {
            return AUTO;
        }
        if (i != 5) {
            return null;
        }
        return LAN;
    }

    public static Internal.EnumLiteMap<StrategyType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return StrategyTypeVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        Path$$ExternalSyntheticBUOutline0.m("Can't get the number of an unknown enum value.");
        return 0;
    }

    @Deprecated
    public static StrategyType valueOf(int i) {
        return forNumber(i);
    }
}
