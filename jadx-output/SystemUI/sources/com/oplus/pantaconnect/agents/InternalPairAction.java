package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum InternalPairAction implements Internal.EnumLite {
    ACCEPT(0),
    REJECT(1),
    PIN_AUTH(2),
    CUSTOMIZE_AUTH(3),
    UNRECOGNIZED(-1);

    public static final int ACCEPT_VALUE = 0;
    public static final int CUSTOMIZE_AUTH_VALUE = 3;
    public static final int PIN_AUTH_VALUE = 2;
    public static final int REJECT_VALUE = 1;
    private static final Internal.EnumLiteMap<InternalPairAction> internalValueMap = new Internal.EnumLiteMap<InternalPairAction>() { // from class: com.oplus.pantaconnect.agents.InternalPairAction.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public InternalPairAction findValueByNumber(int i) {
            return InternalPairAction.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InternalPairActionVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new InternalPairActionVerifier();

        private InternalPairActionVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return InternalPairAction.forNumber(i) != null;
        }
    }

    InternalPairAction(int i) {
        this.value = i;
    }

    public static InternalPairAction forNumber(int i) {
        if (i == 0) {
            return ACCEPT;
        }
        if (i == 1) {
            return REJECT;
        }
        if (i == 2) {
            return PIN_AUTH;
        }
        if (i != 3) {
            return null;
        }
        return CUSTOMIZE_AUTH;
    }

    public static Internal.EnumLiteMap<InternalPairAction> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return InternalPairActionVerifier.INSTANCE;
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
    public static InternalPairAction valueOf(int i) {
        return forNumber(i);
    }
}
