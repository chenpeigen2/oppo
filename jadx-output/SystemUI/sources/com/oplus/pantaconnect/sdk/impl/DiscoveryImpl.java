package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.connection.ConnectionCallback;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.Discovery;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryCallback;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DiscoveryImpl implements Discovery {
    private final AgentsRegister agentsRegister;
    private final ConnectionClients connectionClients;
    private final SdkLogger logger;

    public DiscoveryImpl(AgentsRegister agentsRegister, ConnectionClients connectionClients) {
        this.agentsRegister = agentsRegister;
        this.connectionClients = connectionClients;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "DiscoveryImpl", null, 2, null);
    }

    private final String getIdentityHash() {
        return String.valueOf(System.identityHashCode(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean startAdvertising$lambda$1(DiscoveryImpl discoveryImpl, String str, AdvertisingOptions advertisingOptions, final ConnectionCallback connectionCallback) throws ServerRemoteException {
        SealedResult sealedResultStartAdvertising = discoveryImpl.connectionClients.startAdvertising(discoveryImpl.agentsRegister.registerAgents(discoveryImpl.getClientId(), str, Role.Provider, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.DiscoveryImpl$startAdvertising$1$client$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                AgentsRegisterImplKt.handleEvents(connectionCallback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        }), advertisingOptions);
        if (sealedResultStartAdvertising.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStartAdvertising.getErrorCode().getNumber(), sealedResultStartAdvertising.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean startDiscovery$lambda$3(DiscoveryImpl discoveryImpl, String str, DiscoveryOptions discoveryOptions, final DiscoveryCallback discoveryCallback) throws ServerRemoteException {
        SealedResult sealedResultStartDiscovery = discoveryImpl.connectionClients.startDiscovery(discoveryImpl.agentsRegister.registerAgents(discoveryImpl.getClientId(), str, Role.Seeker, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.DiscoveryImpl$startDiscovery$1$client$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                AgentsRegisterImplKt.handleEvents(discoveryCallback, AgentEvent.parseFrom(bArr));
                return Boolean.TRUE;
            }
        }), discoveryOptions);
        if (sealedResultStartDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStartDiscovery.getErrorCode().getNumber(), sealedResultStartDiscovery.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopAdvertising$lambda$7(DiscoveryImpl discoveryImpl) throws ServerRemoteException {
        SealedResult sealedResultStopAdvertising = discoveryImpl.connectionClients.stopAdvertising(AgentsRegisterImplKt.buildAgentClient(discoveryImpl.getClientId()));
        if (sealedResultStopAdvertising.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopAdvertising.getErrorCode().getNumber(), sealedResultStopAdvertising.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean stopDiscovery$lambda$5(DiscoveryImpl discoveryImpl) throws ServerRemoteException {
        SealedResult sealedResultStopDiscovery = discoveryImpl.connectionClients.stopDiscovery(AgentsRegisterImplKt.buildAgentClient(discoveryImpl.getClientId()));
        if (sealedResultStopDiscovery.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultStopDiscovery.getErrorCode().getNumber(), sealedResultStopDiscovery.getMessage());
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    public String getClientId() {
        return getIdentityHash();
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    public CompletableFuture<Boolean> startAdvertising(String str, AdvertisingOptions advertisingOptions, ConnectionCallback connectionCallback) {
        this.logger.info("startAdvertising, serviceId, " + str);
        DiscoveryImpl$$ExternalSyntheticLambda0 discoveryImpl$$ExternalSyntheticLambda0 = new DiscoveryImpl$$ExternalSyntheticLambda0(0);
        discoveryImpl$$ExternalSyntheticLambda0.f$0 = this;
        discoveryImpl$$ExternalSyntheticLambda0.f$1 = str;
        discoveryImpl$$ExternalSyntheticLambda0.f$2 = advertisingOptions;
        discoveryImpl$$ExternalSyntheticLambda0.f$3 = connectionCallback;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(discoveryImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    public CompletableFuture<Boolean> startDiscovery(String str, DiscoveryOptions discoveryOptions, DiscoveryCallback discoveryCallback) {
        this.logger.printPTCSdkInfo();
        this.logger.info("startDiscovery, serviceId, " + str);
        DiscoveryImpl$$ExternalSyntheticLambda0 discoveryImpl$$ExternalSyntheticLambda0 = new DiscoveryImpl$$ExternalSyntheticLambda0(1);
        discoveryImpl$$ExternalSyntheticLambda0.f$0 = this;
        discoveryImpl$$ExternalSyntheticLambda0.f$1 = str;
        discoveryImpl$$ExternalSyntheticLambda0.f$2 = discoveryOptions;
        discoveryImpl$$ExternalSyntheticLambda0.f$3 = discoveryCallback;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(discoveryImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    public CompletableFuture<Boolean> stopAdvertising() {
        DiscoveryImpl$$ExternalSyntheticLambda1 discoveryImpl$$ExternalSyntheticLambda1 = new DiscoveryImpl$$ExternalSyntheticLambda1(1);
        discoveryImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(discoveryImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.oplus.pantaconnect.sdk.discovery.Discovery
    public CompletableFuture<Boolean> stopDiscovery() {
        DiscoveryImpl$$ExternalSyntheticLambda1 discoveryImpl$$ExternalSyntheticLambda1 = new DiscoveryImpl$$ExternalSyntheticLambda1(0);
        discoveryImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(discoveryImpl$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryImpl() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DiscoveryImpl(AgentsRegister agentsRegister, ConnectionClients connectionClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AgentsRegisterImplKt.getAgentRegister() : agentsRegister, (i & 2) != 0 ? ConnectionClientsImplKt.createConnectionClients() : connectionClients);
    }
}
