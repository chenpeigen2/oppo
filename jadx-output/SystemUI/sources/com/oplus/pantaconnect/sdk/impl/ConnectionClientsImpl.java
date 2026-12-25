package com.oplus.pantaconnect.sdk.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.google.protobuf.ByteString;
import com.oplus.pantaconnect.agents.AdvertisingParams;
import com.oplus.pantaconnect.agents.AgentEvent;
import com.oplus.pantaconnect.agents.AuthenticationParams;
import com.oplus.pantaconnect.agents.ConnectParams;
import com.oplus.pantaconnect.agents.ConnectScheduleStrategyType;
import com.oplus.pantaconnect.agents.DiscoveryParams;
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalPayloadBuffer;
import com.oplus.pantaconnect.agents.InternalPayloadType;
import com.oplus.pantaconnect.agents.OpenConnectionMode;
import com.oplus.pantaconnect.agents.Role;
import com.oplus.pantaconnect.agents.WakeupParams;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.RequestScope;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SdkExtension;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.ConnectionArgs;
import com.oplus.pantaconnect.sdk.connection.ConnectionArgsType;
import com.oplus.pantaconnect.sdk.connection.ConnectionExtension;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.ConnectionTypeKt;
import com.oplus.pantaconnect.sdk.connection.PairActionKt;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.connection.PayloadRequest;
import com.oplus.pantaconnect.sdk.connection.PayloadTransferUpdate;
import com.oplus.pantaconnect.sdk.connection.Wakeup;
import com.oplus.pantaconnect.sdk.discovery.AdvertisingOptions;
import com.oplus.pantaconnect.sdk.discovery.DiscoverableDeviceLevelKt;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryExtension;
import com.oplus.pantaconnect.sdk.discovery.DiscoveryOptions;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.ipc.AppIpc;
import com.oplus.pantaconnect.sdk.ipc.ServerDeathRecipient;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ConnectionClientsImpl implements ConnectionClients {
    private final long connectionId;
    private final Context context;
    private Function0 deathRecipient;
    private final SdkExtension extension;
    private final SdkLogger logger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[Payload.Type.values().length];
            try {
                iArr[Payload.Type.BYTES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Payload.Type.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Payload.Type.STREAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AgentEvent.EventType.values().length];
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_RECEIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AgentEvent.EventType.PAYLOAD_UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AgentEvent.EventType.AGENT_DISCONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InternalPayloadBuffer.TransferStatus.values().length];
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.CANCELED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[InternalPayloadBuffer.TransferStatus.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[InternalPayloadType.values().length];
            try {
                iArr4[InternalPayloadType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[InternalPayloadType.STREAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[InternalPayloadType.BYTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public ConnectionClientsImpl(SdkExtension sdkExtension, long j) {
        this.extension = sdkExtension;
        this.connectionId = j;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "ConnectionClientsImpl", null, 2, null);
        this.context = PlatformInitialization.INSTANCE.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SealedResult authResponse$lambda$1(AuthenticationParams authenticationParams, ConnectionClientsImpl connectionClientsImpl) {
        SealedResult from = SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "authResponse", null, authenticationParams.toByteArray(), 4, null));
        connectionClientsImpl.logger.info("result for authResponse.result: " + from);
        return from;
    }

    private final AuthenticationParams buildAuthenticationParams(Agent agent, boolean z) {
        return AuthenticationParams.newBuilder().setClient(getAgentClient$default(this, agent, null, 1, null)).setIsAgree(z).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatch(AgentEvent agentEvent, Bundle bundle, Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        AgentEvent.EventType type = agentEvent.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
        if (i == 1) {
            function1.invoke(toReceivePayload(agentEvent.getPayload(), bundle));
            return;
        }
        Unit unit = null;
        if (i == 2) {
            if (function12 != null) {
                function12.invoke(toRequestPayload(agentEvent.getPayload()));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.logger.info("payloadRequest dispatch failed: callback is null");
                return;
            }
            return;
        }
        if (i == 3) {
            if (function13 != null) {
                function13.invoke(toTransferUpdate(agentEvent.getPayload(), agentEvent.getErrorCode()));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.logger.info("TransferUpdate dispatch failed: callback is null");
                return;
            }
            return;
        }
        if (i != 4) {
            SdkLogger sdkLogger = this.logger;
            StringBuilder sbCarambola = carambola.carambola("receive payload type: ");
            sbCarambola.append(agentEvent.getType());
            sbCarambola.append(", ignore.");
            sdkLogger.debug(sbCarambola.toString());
            return;
        }
        if (function14 != null) {
            function14.invoke(Integer.valueOf(agentEvent.getErrorCode()));
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.logger.info("agentDisconnected dispatch failed: callback is null");
        }
    }

    private final InternalAgentClient getAgentClient(Agent agent, Role role) {
        return InternalAgentClient.newBuilder().setAgentId(((AgentImpl) agent).getAgentId()).setChannelName(agent.getServiceId()).setPid(Process.myPid()).setPkg(this.context.getPackageName()).setConnectionId(this.connectionId).setRole(role).build();
    }

    public static /* synthetic */ InternalAgentClient getAgentClient$default(ConnectionClientsImpl connectionClientsImpl, Agent agent, Role role, int i, Object obj) {
        if ((i & 1) != 0) {
            role = Role.Seeker;
        }
        return connectionClientsImpl.getAgentClient(agent, role);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SealedResult rejectConnection$lambda$0(ConnectionClientsImpl connectionClientsImpl, Agent agent) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "rejectConnection", null, getAgentClient$default(connectionClientsImpl, agent, null, 1, null).toByteArray(), 4, null));
    }

    private final ExtensionArgs toExtensionArgs(ConnectionArgs connectionArgs) {
        if (connectionArgs.getArgsType() == ConnectionArgsType.AUTH_MESSAGE) {
            return ExtensionArgs.newBuilder().setType("AuthMessage").setArgs(ByteString.copyFromUtf8(connectionArgs.getArgsMessage())).build();
        }
        return null;
    }

    private final InternalPayloadType toInternalType(Payload.Type type) {
        int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            return InternalPayloadType.BYTES;
        }
        if (i == 2) {
            return InternalPayloadType.FILE;
        }
        if (i == 3) {
            return InternalPayloadType.STREAM;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    private final ConnectParams toParams(ConnectionOptions connectionOptions, Agent agent, Role role) {
        this.logger.info("ConnectionOptions.toParams, agent:" + agent);
        Wakeup wakeupArgs = connectionOptions.getWakeupArgs();
        WakeupParams params = wakeupArgs != null ? toParams(wakeupArgs) : null;
        ConnectionArgs connectionArgs = connectionOptions.getConnectionArgs();
        ExtensionArgs extensionArgs = connectionArgs != null ? toExtensionArgs(connectionArgs) : null;
        ConnectParams.Builder scheduleType = ConnectParams.newBuilder().setConnectType(ConnectionTypeKt.toConnectType(connectionOptions.getConnectionType())).setOpenConnectionMode(OpenConnectionMode.CONNECT_AGENT).setClient(getAgentClient(agent, role)).setPairAction(PairActionKt.toPairAction(connectionOptions.getPairAction())).setScheduleType(ConnectScheduleStrategyType.FIFO);
        if (params != null) {
            scheduleType.setWakeup(params);
        }
        ConnectParams.Builder extras = scheduleType.setExtras(((ExtensionArgs) agent.getExtensions()).toByteString());
        if (extensionArgs != null) {
            extras.setExtension(extensionArgs);
        }
        return extras.build();
    }

    private final InternalPayloadBuffer toPayloadBufferWithoutData(Payload payload, Agent agent) {
        return InternalPayloadBuffer.newBuilder().setType(toInternalType(payload.getType())).setClient(getAgentClient$default(this, agent, null, 1, null)).setId(payload.getId()).build();
    }

    private final Payload.Type toPayloadType(InternalPayloadType internalPayloadType) {
        int i = WhenMappings.$EnumSwitchMapping$3[internalPayloadType.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? Payload.Type.BYTES : Payload.Type.BYTES : Payload.Type.STREAM : Payload.Type.FILE;
    }

    private final Payload toReceivePayload(InternalPayloadBuffer internalPayloadBuffer, Bundle bundle) {
        ParcelFileDescriptor parcelFileDescriptor;
        Payload.Type payloadType = toPayloadType(internalPayloadBuffer.getType());
        Payload payload = new Payload(payloadType, null, internalPayloadBuffer.getId(), 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[payloadType.ordinal()];
        if (i == 1) {
            payload.fromBytes(internalPayloadBuffer.getData().toByteArray());
            return payload;
        }
        if (i == 2) {
            payload.fromUri(Uri.parse(internalPayloadBuffer.getData().toString()));
            return payload;
        }
        if (i == 3 && (parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable("parcel_file_descriptor", ParcelFileDescriptor.class)) != null) {
            payload.fromStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
        }
        return payload;
    }

    private final PayloadRequest toRequestPayload(InternalPayloadBuffer internalPayloadBuffer) {
        return new PayloadRequest(internalPayloadBuffer.getId(), toPayloadType(internalPayloadBuffer.getType()), internalPayloadBuffer.getTotalLength(), internalPayloadBuffer.getData().toStringUtf8());
    }

    private final PayloadTransferUpdate toTransferUpdate(InternalPayloadBuffer internalPayloadBuffer, int i) {
        return new PayloadTransferUpdate(internalPayloadBuffer.getId(), toPayloadType(internalPayloadBuffer.getType()), internalPayloadBuffer.getTransferredLength(), internalPayloadBuffer.getTotalLength(), i, toTransferUpdateStatus(internalPayloadBuffer.getStatus()));
    }

    private final PayloadTransferUpdate.Status toTransferUpdateStatus(InternalPayloadBuffer.TransferStatus transferStatus) {
        int i = WhenMappings.$EnumSwitchMapping$2[transferStatus.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? PayloadTransferUpdate.Status.FAILURE : PayloadTransferUpdate.Status.IN_PROGRESS : PayloadTransferUpdate.Status.CANCELED : PayloadTransferUpdate.Status.SUCCESS;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> acceptConnection(Agent agent, ConnectionOptions connectionOptions) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "acceptConnection", null, toParams(connectionOptions, agent, Role.Provider).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.acceptConnection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionExtension connectionExtension;
                SealedResult from = SealedResult.parseFrom(bArr);
                ConnectionClientsImpl.this.logger.info("result for acceptConnection.result: " + from);
                SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
                if (sdkExtension != null && (connectionExtension = sdkExtension.getConnectionExtension()) != null) {
                    connectionExtension.setConnectionInfo(from.getData());
                }
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> acceptPayload(Agent agent, Payload payload) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "acceptPayload", null, toPayloadBuffer(payload, agent).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.acceptPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionClientsImpl.this.logger.info("result for acceptPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> authResponse(Agent agent, boolean z) {
        AuthenticationParams authenticationParamsBuildAuthenticationParams = buildAuthenticationParams(agent, z);
        ConnectionClientsImpl$$ExternalSyntheticLambda0 connectionClientsImpl$$ExternalSyntheticLambda0 = new ConnectionClientsImpl$$ExternalSyntheticLambda0(1);
        connectionClientsImpl$$ExternalSyntheticLambda0.f$1 = authenticationParamsBuildAuthenticationParams;
        connectionClientsImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(connectionClientsImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> cancelPayload(Agent agent, Payload payload) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "cancelPayload", null, toPayloadBufferWithoutData(payload, agent).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.cancelPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionClientsImpl.this.logger.info("result for cancelPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> close(Agent agent, String str) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest(RequestScope.CONNECTION, "closeConnection", str, getAgentClient$default(this, agent, null, 1, null).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.close.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionClientsImpl.this.logger.info("result for closeConnection.");
                SealedResult from = SealedResult.parseFrom(bArr);
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        });
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public void registerPayloadReceiver(Agent agent, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14) {
        InternalAgentClient agentClient$default = getAgentClient$default(this, agent, null, 1, null);
        if (function14 != null) {
            Function0 function0 = new Function0() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl$registerPayloadReceiver$callback$1
                {
                    super(0);
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m10088invoke() {
                    function14.invoke(20001);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m10088invoke();
                    return Unit.INSTANCE;
                }
            };
            ServerDeathRecipient.INSTANCE.registerDeathRecipientCallback(function0);
            this.deathRecipient = function0;
        }
        AppIpc.remoteRequestWithBundleResponse$default(null, "registerPayloadReceiver", null, agentClient$default.toByteArray(), new Function2() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.registerPayloadReceiver.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Boolean invoke(byte[] bArr, Bundle bundle) {
                ConnectionClientsImpl.this.dispatch(AgentEvent.parseFrom(bArr), bundle, function1, function12, function13, function14);
                return Boolean.TRUE;
            }
        }, 5, null);
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> rejectConnection(Agent agent) {
        ConnectionClientsImpl$$ExternalSyntheticLambda0 connectionClientsImpl$$ExternalSyntheticLambda0 = new ConnectionClientsImpl$$ExternalSyntheticLambda0(0);
        connectionClientsImpl$$ExternalSyntheticLambda0.f$0 = this;
        connectionClientsImpl$$ExternalSyntheticLambda0.f$1 = agent;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(connectionClientsImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> rejectPayload(Agent agent, Payload payload) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "rejectPayload", null, toPayloadBufferWithoutData(payload, agent).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.rejectPayload.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionClientsImpl.this.logger.info("result for rejectPayload.");
                SealedResult from = SealedResult.parseFrom(bArr);
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> requestConnection(Agent agent, ConnectionOptions connectionOptions) {
        ConnectParams params;
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
        ConnectionExtension connectionExtension = sdkExtension != null ? sdkExtension.getConnectionExtension() : null;
        if (connectionExtension == null || (params = connectionExtension.connectionOptions()) == null) {
            params = toParams(connectionOptions, agent, Role.Seeker);
        }
        this.logger.info("requestConnection. connectParams: " + params + ", role: " + params.getClient().getRole());
        AppIpc.remoteRequest$default(RequestScope.CONNECTION, "requestConnection", null, params.toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.requestConnection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionExtension connectionExtension2;
                ConnectionClientsImpl.this.logger.info("result for openConnection.");
                SealedResult from = SealedResult.parseFrom(bArr);
                if (from.getResultCode() == ResultCode.SUCCESS) {
                    SdkLogger sdkLogger = ConnectionClientsImpl.this.logger;
                    StringBuilder sbCarambola = carambola.carambola("result for openConnection: ");
                    sbCarambola.append(from.getData());
                    sdkLogger.info(sbCarambola.toString());
                    SdkExtension sdkExtension2 = PlatformInitialization.INSTANCE.getSdkExtension();
                    if (sdkExtension2 != null && (connectionExtension2 = sdkExtension2.getConnectionExtension()) != null) {
                        connectionExtension2.setConnectionInfo(from.getData());
                    }
                    completableFuture.complete(from);
                } else if (from.getResultCode() == ResultCode.CANCELLED) {
                    completableFuture.complete(from);
                } else {
                    SdkLogger sdkLogger2 = ConnectionClientsImpl.this.logger;
                    StringBuilder sbCarambola2 = carambola.carambola("result for openConnection Failed: ");
                    sbCarambola2.append(from.getMessage());
                    sdkLogger2.warning(sbCarambola2.toString());
                    completableFuture.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public CompletableFuture<SealedResult> sendPayload(Agent agent, Payload payload) {
        final CompletableFuture<SealedResult> completableFuture = new CompletableFuture<>();
        int i = WhenMappings.$EnumSwitchMapping$0[payload.getType().ordinal()];
        if (i == 1 || i == 2) {
            AppIpc.remoteRequest$default(RequestScope.CONNECTION, "sendPayload", null, toPayloadBuffer(payload, agent).toByteArray(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.sendPayload.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(byte[] bArr) {
                    ConnectionClientsImpl.this.logger.info("result for sendPayload.");
                    SealedResult from = SealedResult.parseFrom(bArr);
                    ResultCode resultCode = from.getResultCode();
                    ResultCode resultCode2 = ResultCode.SUCCESS;
                    CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                    if (resultCode == resultCode2) {
                        completableFuture2.complete(from);
                    } else {
                        completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                    }
                    return Boolean.TRUE;
                }
            }, 4, null);
            return completableFuture;
        }
        if (i != 3) {
            return completableFuture;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("parcel_file_descriptor", payload.asParcelFileDescriptor());
        AppIpc.remoteRequestBundle$default(RequestScope.CONNECTION, "sendPayload", null, toPayloadBuffer(payload, agent).toByteArray(), bundle, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl.sendPayload.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(byte[] bArr) {
                ConnectionClientsImpl.this.logger.info("result for STREAM.");
                SealedResult from = SealedResult.parseFrom(bArr);
                ResultCode resultCode = from.getResultCode();
                ResultCode resultCode2 = ResultCode.SUCCESS;
                CompletableFuture<SealedResult> completableFuture2 = completableFuture;
                if (resultCode == resultCode2) {
                    completableFuture2.complete(from);
                } else {
                    completableFuture2.completeExceptionally(new ServerRemoteException(from.getResultCode().getNumber(), from.getMessage()));
                }
                return Boolean.TRUE;
            }
        }, 4, null);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public SealedResult startAdvertising(InternalAgentClient internalAgentClient, AdvertisingOptions advertisingOptions) {
        SdkExtension sdkExtension = this.extension;
        AdvertisingParams params = toParams(advertisingOptions, internalAgentClient, sdkExtension != null ? sdkExtension.getDiscoveryExtension(advertisingOptions.getExtensionType()) : null);
        this.logger.info("start adv :" + params);
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "startAdvertising", null, params.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public SealedResult startDiscovery(InternalAgentClient internalAgentClient, DiscoveryOptions discoveryOptions) {
        SdkLogger sdkLogger = this.logger;
        StringBuilder sbCarambola = carambola.carambola("extensionType=");
        sbCarambola.append(discoveryOptions.getExtensionType());
        sdkLogger.info(sbCarambola.toString());
        SdkExtension sdkExtension = this.extension;
        DiscoveryParams params = toParams(discoveryOptions, internalAgentClient, sdkExtension != null ? sdkExtension.getDiscoveryExtension(discoveryOptions.getExtensionType()) : null);
        this.logger.info("start disc :" + params);
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "startDiscovery", null, params.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public SealedResult stopAdvertising(InternalAgentClient internalAgentClient) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "stopAdvertising", null, internalAgentClient.toByteArray(), 4, null));
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public SealedResult stopDiscovery(InternalAgentClient internalAgentClient) {
        return SealedResult.parseFrom(AppIpc.remoteRequest$default(RequestScope.DISCOVERY, "stopDiscovery", null, internalAgentClient.toByteArray(), 4, null));
    }

    public final InternalPayloadBuffer toPayloadBuffer(Payload payload, Agent agent) {
        ByteString byteStringEmpty;
        Payload.Type type = payload.getType();
        InternalPayloadBuffer.Builder id = InternalPayloadBuffer.newBuilder().setType(toInternalType(type)).setClient(getAgentClient$default(this, agent, null, 1, null)).setId(payload.getId());
        try {
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                byteStringEmpty = ByteString.copyFrom(payload.asBytes());
            } else if (i == 2) {
                byteStringEmpty = ByteString.copyFromUtf8(payload.asUri().toString());
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                byteStringEmpty = ByteString.empty();
            }
        } catch (Exception e) {
            this.logger.warning("Convert payload exception: " + e);
            byteStringEmpty = ByteString.empty();
        }
        id.setData(byteStringEmpty);
        return id.build();
    }

    @Override // com.oplus.pantaconnect.sdk.impl.ConnectionClients
    public void unregisterPayloadReceiver(Agent agent) {
        AppIpc.remoteRequest$default(null, "unregisterPayloadReceiver", null, getAgentClient$default(this, agent, null, 1, null).toByteArray(), 5, null);
        Function0 function0 = this.deathRecipient;
        if (function0 != null) {
            ServerDeathRecipient.INSTANCE.unRegisterDeathRecipientCallback(function0);
        }
        this.deathRecipient = null;
    }

    public ConnectionClientsImpl() {
        this(null, 0L, 3, null);
    }

    public /* synthetic */ ConnectionClientsImpl(SdkExtension sdkExtension, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PlatformInitialization.INSTANCE.getSdkExtension() : sdkExtension, (i & 2) != 0 ? 0L : j);
    }

    private final WakeupParams toParams(Wakeup wakeup) {
        return WakeupParams.newBuilder().setAction(wakeup.getAction()).setPkg(wakeup.getPkg()).setComponentType(wakeup.getComponentType()).build();
    }

    private final AdvertisingParams toParams(AdvertisingOptions advertisingOptions, InternalAgentClient internalAgentClient, DiscoveryExtension discoveryExtension) {
        AdvertisingParams.Builder strategy = AdvertisingParams.newBuilder().setStrategy(ConnectionClientsImplKt.toStrategyType(advertisingOptions.getStrategy()));
        if (discoveryExtension != null) {
            strategy.setExtension(ExtensionArgs.newBuilder().setType(discoveryExtension.getType()).setArgs(discoveryExtension.advertisingOptions()).build());
        }
        return strategy.setClient(internalAgentClient).setDiscoverableDeviceLevel(DiscoverableDeviceLevelKt.toInternalDiscoverableDeviceLevel(advertisingOptions.getDiscoverableDeviceLevel())).build();
    }

    private final DiscoveryParams toParams(DiscoveryOptions discoveryOptions, InternalAgentClient internalAgentClient, DiscoveryExtension discoveryExtension) {
        SdkLogger.Companion companion = SdkLogger.Companion;
        StringBuilder sbCarambola = carambola.carambola("DiscoveryOptions.toParams, strategy=");
        sbCarambola.append(discoveryOptions.getStrategy());
        SdkLogger.Companion.getDefault$default(companion, sbCarambola.toString(), null, 2, null);
        DiscoveryParams.Builder strategy = DiscoveryParams.newBuilder().setStrategy(ConnectionClientsImplKt.toStrategyType(discoveryOptions.getStrategy()));
        if (discoveryExtension != null) {
            strategy.setExtension(ExtensionArgs.newBuilder().setType(discoveryExtension.getType()).setArgs(discoveryExtension.discoveryOptions()).build());
        }
        return strategy.setClient(internalAgentClient).build();
    }
}
