package com.oplus.pantaconnect.sdk.impl;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ConnectionClients {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        public static /* synthetic */ void registerPayloadReceiver$default(ConnectionClients connectionClients, Agent agent, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i, Object obj) {
            if (obj != null) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: registerPayloadReceiver");
                return;
            }
            if ((i & 4) != 0) {
                function12 = null;
            }
            if ((i & 8) != 0) {
                function13 = null;
            }
            if ((i & 16) != 0) {
                function14 = null;
            }
            connectionClients.registerPayloadReceiver(agent, function1, function12, function13, function14);
        }
    }

    CompletableFuture<SealedResult> acceptConnection(Agent agent, ConnectionOptions connectionOptions);

    CompletableFuture<SealedResult> acceptPayload(Agent agent, Payload payload);

    CompletableFuture<SealedResult> authResponse(Agent agent, boolean z);

    CompletableFuture<SealedResult> cancelPayload(Agent agent, Payload payload);

    CompletableFuture<SealedResult> close(Agent agent, String str);

    void registerPayloadReceiver(Agent agent, Function1 function1, Function1 function12, Function1 function13, Function1 function14);

    CompletableFuture<SealedResult> rejectConnection(Agent agent);

    CompletableFuture<SealedResult> rejectPayload(Agent agent, Payload payload);

    CompletableFuture<SealedResult> requestConnection(Agent agent, ConnectionOptions connectionOptions);

    CompletableFuture<SealedResult> sendPayload(Agent agent, Payload payload);

    SealedResult startAdvertising(InternalAgentClient internalAgentClient, AdvertisingOptions advertisingOptions);

    SealedResult startDiscovery(InternalAgentClient internalAgentClient, DiscoveryOptions discoveryOptions);

    SealedResult stopAdvertising(InternalAgentClient internalAgentClient);

    SealedResult stopDiscovery(InternalAgentClient internalAgentClient);

    void unregisterPayloadReceiver(Agent agent);
}
