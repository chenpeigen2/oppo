package com.android.systemui.statusbar.pipeline.mobile.data.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DataConnectionStateKt {
    public static final DataConnectionState toDataConnectionType(int i) {
        switch (i) {
            case -1:
                return DataConnectionState.Unknown;
            case 0:
                return DataConnectionState.Disconnected;
            case 1:
                return DataConnectionState.Connecting;
            case 2:
                return DataConnectionState.Connected;
            case 3:
                return DataConnectionState.Suspended;
            case 4:
                return DataConnectionState.Disconnecting;
            case 5:
                return DataConnectionState.HandoverInProgress;
            default:
                return DataConnectionState.Invalid;
        }
    }
}
