package io.grpc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectivityState {
    public static final /* synthetic */ ConnectivityState[] $VALUES;
    public static final ConnectivityState CONNECTING;
    public static final ConnectivityState IDLE;
    public static final ConnectivityState SHUTDOWN;
    public static final ConnectivityState TRANSIENT_FAILURE;

    static {
        ConnectivityState connectivityState = new ConnectivityState("CONNECTING", 0);
        CONNECTING = connectivityState;
        ConnectivityState connectivityState2 = new ConnectivityState("READY", 1);
        ConnectivityState connectivityState3 = new ConnectivityState("TRANSIENT_FAILURE", 2);
        TRANSIENT_FAILURE = connectivityState3;
        ConnectivityState connectivityState4 = new ConnectivityState("IDLE", 3);
        IDLE = connectivityState4;
        ConnectivityState connectivityState5 = new ConnectivityState("SHUTDOWN", 4);
        SHUTDOWN = connectivityState5;
        $VALUES = new ConnectivityState[]{connectivityState, connectivityState2, connectivityState3, connectivityState4, connectivityState5};
    }

    public static ConnectivityState valueOf(String str) {
        return (ConnectivityState) Enum.valueOf(ConnectivityState.class, str);
    }

    public static ConnectivityState[] values() {
        return (ConnectivityState[]) $VALUES.clone();
    }
}
