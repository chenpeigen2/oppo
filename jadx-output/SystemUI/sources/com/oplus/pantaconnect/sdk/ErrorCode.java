package com.oplus.pantaconnect.sdk;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum ErrorCode implements Internal.EnumLite {
    ERROR_CODE_UNKNOWN(0),
    ERROR_CODE_FOR_DISCOVERY(1),
    ERROR_CODE_FOR_CONNECTION(2),
    ERROR_CODE_FOR_TRANSPORT(3),
    ERROR_CODE_FOR_DATA_BUS(4),
    ERROR_CODE_FOR_DEVICE_MANAGER(5),
    ERROR_CODE_FOR_NETWORK_MANAGER(6),
    UNRECOGNIZED(-1);

    public static final int ERROR_CODE_FOR_CONNECTION_VALUE = 2;
    public static final int ERROR_CODE_FOR_DATA_BUS_VALUE = 4;
    public static final int ERROR_CODE_FOR_DEVICE_MANAGER_VALUE = 5;
    public static final int ERROR_CODE_FOR_DISCOVERY_VALUE = 1;
    public static final int ERROR_CODE_FOR_NETWORK_MANAGER_VALUE = 6;
    public static final int ERROR_CODE_FOR_TRANSPORT_VALUE = 3;
    public static final int ERROR_CODE_UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<ErrorCode> internalValueMap = new Internal.EnumLiteMap<ErrorCode>() { // from class: com.oplus.pantaconnect.sdk.ErrorCode.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public ErrorCode findValueByNumber(int i) {
            return ErrorCode.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ErrorCodeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new ErrorCodeVerifier();

        private ErrorCodeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return ErrorCode.forNumber(i) != null;
        }
    }

    ErrorCode(int i) {
        this.value = i;
    }

    public static ErrorCode forNumber(int i) {
        switch (i) {
            case 0:
                return ERROR_CODE_UNKNOWN;
            case 1:
                return ERROR_CODE_FOR_DISCOVERY;
            case 2:
                return ERROR_CODE_FOR_CONNECTION;
            case 3:
                return ERROR_CODE_FOR_TRANSPORT;
            case 4:
                return ERROR_CODE_FOR_DATA_BUS;
            case 5:
                return ERROR_CODE_FOR_DEVICE_MANAGER;
            case 6:
                return ERROR_CODE_FOR_NETWORK_MANAGER;
            default:
                return null;
        }
    }

    public static Internal.EnumLiteMap<ErrorCode> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ErrorCodeVerifier.INSTANCE;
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
    public static ErrorCode valueOf(int i) {
        return forNumber(i);
    }
}
