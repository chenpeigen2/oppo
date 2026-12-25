package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum OpenConnectionMode implements Internal.EnumLite {
    CONNECT_AGENT(0),
    PAIR_ONLY(1),
    CONNECT_CHANNEL_ONLY(2),
    UNRECOGNIZED(-1);

    public static final int CONNECT_AGENT_VALUE = 0;
    public static final int CONNECT_CHANNEL_ONLY_VALUE = 2;
    public static final int PAIR_ONLY_VALUE = 1;
    private static final Internal.EnumLiteMap<OpenConnectionMode> internalValueMap = new Internal.EnumLiteMap<OpenConnectionMode>() { // from class: com.oplus.pantaconnect.agents.OpenConnectionMode.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public OpenConnectionMode findValueByNumber(int i) {
            return OpenConnectionMode.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class OpenConnectionModeVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new OpenConnectionModeVerifier();

        private OpenConnectionModeVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return OpenConnectionMode.forNumber(i) != null;
        }
    }

    OpenConnectionMode(int i) {
        this.value = i;
    }

    public static OpenConnectionMode forNumber(int i) {
        if (i == 0) {
            return CONNECT_AGENT;
        }
        if (i == 1) {
            return PAIR_ONLY;
        }
        if (i != 2) {
            return null;
        }
        return CONNECT_CHANNEL_ONLY;
    }

    public static Internal.EnumLiteMap<OpenConnectionMode> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return OpenConnectionModeVerifier.INSTANCE;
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
    public static OpenConnectionMode valueOf(int i) {
        return forNumber(i);
    }
}
