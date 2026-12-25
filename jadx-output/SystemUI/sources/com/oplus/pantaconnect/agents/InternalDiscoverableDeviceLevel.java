package com.oplus.pantaconnect.agents;

import com.google.protobuf.Internal;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public enum InternalDiscoverableDeviceLevel implements Internal.EnumLite {
    SAME_ACCOUNT_DEVICE(0),
    ALL_DEVICE(1),
    UNRECOGNIZED(-1);

    public static final int ALL_DEVICE_VALUE = 1;
    public static final int SAME_ACCOUNT_DEVICE_VALUE = 0;
    private static final Internal.EnumLiteMap<InternalDiscoverableDeviceLevel> internalValueMap = new Internal.EnumLiteMap<InternalDiscoverableDeviceLevel>() { // from class: com.oplus.pantaconnect.agents.InternalDiscoverableDeviceLevel.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public InternalDiscoverableDeviceLevel findValueByNumber(int i) {
            return InternalDiscoverableDeviceLevel.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InternalDiscoverableDeviceLevelVerifier implements Internal.EnumVerifier {
        public static final Internal.EnumVerifier INSTANCE = new InternalDiscoverableDeviceLevelVerifier();

        private InternalDiscoverableDeviceLevelVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return InternalDiscoverableDeviceLevel.forNumber(i) != null;
        }
    }

    InternalDiscoverableDeviceLevel(int i) {
        this.value = i;
    }

    public static InternalDiscoverableDeviceLevel forNumber(int i) {
        if (i == 0) {
            return SAME_ACCOUNT_DEVICE;
        }
        if (i != 1) {
            return null;
        }
        return ALL_DEVICE;
    }

    public static Internal.EnumLiteMap<InternalDiscoverableDeviceLevel> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return InternalDiscoverableDeviceLevelVerifier.INSTANCE;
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
    public static InternalDiscoverableDeviceLevel valueOf(int i) {
        return forNumber(i);
    }
}
