package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.Internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public enum DesktopTaskTilingState implements Internal.EnumLite {
    NONE(1),
    LEFT(2),
    RIGHT(3);

    public static final int LEFT_VALUE = 2;
    public static final int NONE_VALUE = 1;
    public static final int RIGHT_VALUE = 3;
    private static final Internal.EnumLiteMap<DesktopTaskTilingState> internalValueMap = new Internal.EnumLiteMap<DesktopTaskTilingState>() { // from class: com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public DesktopTaskTilingState findValueByNumber(int i) {
            return DesktopTaskTilingState.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DesktopTaskTilingStateVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new DesktopTaskTilingStateVerifier();

        private DesktopTaskTilingStateVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return DesktopTaskTilingState.forNumber(i) != null;
        }
    }

    DesktopTaskTilingState(int i) {
        this.value = i;
    }

    public static DesktopTaskTilingState forNumber(int i) {
        if (i == 1) {
            return NONE;
        }
        if (i == 2) {
            return LEFT;
        }
        if (i != 3) {
            return null;
        }
        return RIGHT;
    }

    public static Internal.EnumLiteMap<DesktopTaskTilingState> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return DesktopTaskTilingStateVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DesktopTaskTilingState valueOf(int i) {
        return forNumber(i);
    }
}
