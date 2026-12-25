package com.oplus.pantaconnect.sdk;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum ResultCode implements Internal.EnumLite {
    UNKNOWN(0),
    SUCCESS(1),
    ERROR(2),
    CANCELLED(3),
    UNRECOGNIZED(-1);

    public static final int CANCELLED_VALUE = 3;
    public static final int ERROR_VALUE = 2;
    public static final int SUCCESS_VALUE = 1;
    public static final int UNKNOWN_VALUE = 0;
    private static final Internal.EnumLiteMap<ResultCode> internalValueMap = new Internal.EnumLiteMap<ResultCode>() { // from class: com.oplus.pantaconnect.sdk.ResultCode.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public ResultCode findValueByNumber(int i) {
            return ResultCode.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ResultCodeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new ResultCodeVerifier();

        private ResultCodeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return ResultCode.forNumber(i) != null;
        }
    }

    ResultCode(int i) {
        this.value = i;
    }

    public static ResultCode forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return SUCCESS;
        }
        if (i == 2) {
            return ERROR;
        }
        if (i != 3) {
            return null;
        }
        return CANCELLED;
    }

    public static Internal.EnumLiteMap<ResultCode> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return ResultCodeVerifier.INSTANCE;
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
    public static ResultCode valueOf(int i) {
        return forNumber(i);
    }
}
