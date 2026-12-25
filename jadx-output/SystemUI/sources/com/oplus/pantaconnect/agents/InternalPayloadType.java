package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum InternalPayloadType implements Internal.EnumLite {
    BYTES(0),
    STREAM(1),
    FILE(2),
    UNRECOGNIZED(-1);

    public static final int BYTES_VALUE = 0;
    public static final int FILE_VALUE = 2;
    public static final int STREAM_VALUE = 1;
    private static final Internal.EnumLiteMap<InternalPayloadType> internalValueMap = new Internal.EnumLiteMap<InternalPayloadType>() { // from class: com.oplus.pantaconnect.agents.InternalPayloadType.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public InternalPayloadType findValueByNumber(int i) {
            return InternalPayloadType.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InternalPayloadTypeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new InternalPayloadTypeVerifier();

        private InternalPayloadTypeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return InternalPayloadType.forNumber(i) != null;
        }
    }

    InternalPayloadType(int i) {
        this.value = i;
    }

    public static InternalPayloadType forNumber(int i) {
        if (i == 0) {
            return BYTES;
        }
        if (i == 1) {
            return STREAM;
        }
        if (i != 2) {
            return null;
        }
        return FILE;
    }

    public static Internal.EnumLiteMap<InternalPayloadType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return InternalPayloadTypeVerifier.INSTANCE;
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
    public static InternalPayloadType valueOf(int i) {
        return forNumber(i);
    }
}
