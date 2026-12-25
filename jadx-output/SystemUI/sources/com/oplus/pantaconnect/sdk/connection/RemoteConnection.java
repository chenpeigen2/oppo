package com.oplus.pantaconnect.sdk.connection;

import android.net.Uri;
import com.oplus.pantaconnect.sdk.Agent;
import java.util.concurrent.CompletableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface RemoteConnection {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        public static CompletableFuture<Boolean> acceptPayload(RemoteConnection remoteConnection, int i) {
            return remoteConnection.acceptPayload(i, null);
        }

        public static void close(RemoteConnection remoteConnection) {
            remoteConnection.close(null);
        }
    }

    CompletableFuture<Boolean> acceptPayload(int i);

    CompletableFuture<Boolean> acceptPayload(int i, Uri uri);

    CompletableFuture<Boolean> cancelPayload(int i);

    void close();

    void close(String str);

    Agent getAgent();

    boolean isCancelled();

    boolean isClosed();

    void registerConnectionReceiver(ConnectionReceiver connectionReceiver);

    CompletableFuture<Boolean> rejectPayload(int i);

    CompletableFuture<Integer> send(Payload payload);

    void setCancelled(boolean z);

    void setClosed(boolean z);

    void unregisterConnectionReceiver(ConnectionReceiver connectionReceiver);
}
