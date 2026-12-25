package com.oplus.pantaconnect.sdk;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.RemoteConnection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface Agent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        public static CompletableFuture<RemoteConnection> acceptConnection(Agent agent) {
            return agent.acceptConnection(null);
        }

        public static CompletableFuture<RemoteConnection> requestConnection(Agent agent) {
            return agent.requestConnection(null);
        }

        public static /* synthetic */ CompletableFuture requestConnection$default(Agent agent, ConnectionOptions connectionOptions, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: requestConnection");
                return null;
            }
            if ((i & 1) != 0) {
                connectionOptions = null;
            }
            return agent.requestConnection(connectionOptions);
        }
    }

    CompletableFuture<RemoteConnection> acceptConnection();

    CompletableFuture<RemoteConnection> acceptConnection(ConnectionOptions connectionOptions);

    CompletableFuture<Boolean> authResponse(boolean z);

    CompletableFuture<Boolean> close();

    List<RemoteConnection> getConnections();

    CharSequence getDisplayName();

    Object getExtensions();

    String getServiceId();

    CompletableFuture<Boolean> rejectConnection();

    CompletableFuture<RemoteConnection> requestConnection();

    CompletableFuture<RemoteConnection> requestConnection(ConnectionOptions connectionOptions);
}
