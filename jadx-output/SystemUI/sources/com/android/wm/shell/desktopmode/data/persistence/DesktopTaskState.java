package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.Internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public enum DesktopTaskState implements Internal.EnumLite {
    VISIBLE(0),
    MINIMIZED(1);

    public static final int MINIMIZED_VALUE = 1;
    public static final int VISIBLE_VALUE = 0;
    private static final Internal.EnumLiteMap<DesktopTaskState> internalValueMap = new Internal.EnumLiteMap<DesktopTaskState>() { // from class: com.android.wm.shell.desktopmode.data.persistence.DesktopTaskState.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public DesktopTaskState findValueByNumber(int i) {
            return DesktopTaskState.forNumber(i);
        }
    };
    private final int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DesktopTaskStateVerifier implements Internal.EnumVerifier {
        static final Internal.EnumVerifier INSTANCE = new DesktopTaskStateVerifier();

        private DesktopTaskStateVerifier() {
        }

        @Override // com.google.protobuf.Internal.EnumVerifier
        public boolean isInRange(int i) {
            return DesktopTaskState.forNumber(i) != null;
        }
    }

    DesktopTaskState(int i) {
        this.value = i;
    }

    public static DesktopTaskState forNumber(int i) {
        if (i == 0) {
            return VISIBLE;
        }
        if (i != 1) {
            return null;
        }
        return MINIMIZED;
    }

    public static Internal.EnumLiteMap<DesktopTaskState> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal.EnumVerifier internalGetVerifier() {
        return DesktopTaskStateVerifier.INSTANCE;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DesktopTaskState valueOf(int i) {
        return forNumber(i);
    }
}
