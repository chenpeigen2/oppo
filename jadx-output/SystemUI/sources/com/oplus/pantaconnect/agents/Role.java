package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum Role implements Internal.EnumLite {
    Provider(0),
    Seeker(1),
    UNRECOGNIZED(-1);

    public static final int Provider_VALUE = 0;
    public static final int Seeker_VALUE = 1;
    private static final Internal.EnumLiteMap<Role> internalValueMap = new Internal.EnumLiteMap<Role>() { // from class: com.oplus.pantaconnect.agents.Role.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public Role findValueByNumber(int i) {
            return Role.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class RoleVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new RoleVerifier();

        private RoleVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return Role.forNumber(i) != null;
        }
    }

    Role(int i) {
        this.value = i;
    }

    public static Role forNumber(int i) {
        if (i == 0) {
            return Provider;
        }
        if (i != 1) {
            return null;
        }
        return Seeker;
    }

    public static Internal.EnumLiteMap<Role> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return RoleVerifier.INSTANCE;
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
    public static Role valueOf(int i) {
        return forNumber(i);
    }
}
