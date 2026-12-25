package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum ConnectScheduleStrategyType implements Internal.EnumLite {
    PREEMPT(0),
    FIFO(1),
    PRIORITY(2),
    UNRECOGNIZED(-1);

    public static final int FIFO_VALUE = 1;
    public static final int PREEMPT_VALUE = 0;
    public static final int PRIORITY_VALUE = 2;
    private static final Internal.EnumLiteMap<ConnectScheduleStrategyType> internalValueMap = new Internal.EnumLiteMap<ConnectScheduleStrategyType>() { // from class: com.oplus.pantaconnect.agents.ConnectScheduleStrategyType.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public ConnectScheduleStrategyType findValueByNumber(int i) {
            return ConnectScheduleStrategyType.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ConnectScheduleStrategyTypeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new ConnectScheduleStrategyTypeVerifier();

        private ConnectScheduleStrategyTypeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return ConnectScheduleStrategyType.forNumber(i) != null;
        }
    }

    ConnectScheduleStrategyType(int i) {
        this.value = i;
    }

    public static ConnectScheduleStrategyType forNumber(int i) {
        if (i == 0) {
            return PREEMPT;
        }
        if (i == 1) {
            return FIFO;
        }
        if (i != 2) {
            return null;
        }
        return PRIORITY;
    }

    public static Internal.EnumLiteMap<ConnectScheduleStrategyType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ConnectScheduleStrategyTypeVerifier.INSTANCE;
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
    public static ConnectScheduleStrategyType valueOf(int i) {
        return forNumber(i);
    }
}
