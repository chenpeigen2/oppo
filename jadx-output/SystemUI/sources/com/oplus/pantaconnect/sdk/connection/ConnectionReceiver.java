package com.oplus.pantaconnect.sdk.connection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ConnectionReceiver {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int ERROR_CODE_SERVER_PROCESS_DEATH = 20001;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR_CODE_SERVER_PROCESS_DEATH = 20001;

        private Companion() {
        }
    }

    void onConnectionClosed(RemoteConnection remoteConnection, int i);

    void onPayloadReceived(RemoteConnection remoteConnection, Payload payload);

    void onPayloadRequest(RemoteConnection remoteConnection, PayloadRequest payloadRequest);

    void onPayloadTransferUpdate(RemoteConnection remoteConnection, PayloadTransferUpdate payloadTransferUpdate);
}
