package com.oplus.pantaconnect.sdk.impl;

import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.PlatformInitialization;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SdkExtension;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.ConnectionExtension;
import com.oplus.pantaconnect.sdk.connection.ConnectionOptions;
import com.oplus.pantaconnect.sdk.connection.RemoteConnection;
import com.oplus.pantaconnect.sdk.ext.CompletableFutureExt;
import com.oplus.pantaconnect.sdk.ext.CompletableFutureExt$sam$i$java_util_function_Consumer$0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AgentImpl implements Agent {
    private final String agentId;
    private final ConnectionClients connectionClients;
    private final List<RemoteConnection> connections;
    private final CharSequence displayName;
    private final Object extensions;
    private final String serviceId;

    public /* synthetic */ AgentImpl(String str, String str2, CharSequence charSequence, List list, Object obj, ConnectionClients connectionClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, charSequence, (i & 8) != 0 ? new ArrayList() : list, (i & 16) != 0 ? null : obj, (i & 32) != 0 ? new ConnectionClientsImpl(null, 0L, 3, null) : connectionClients);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConnection acceptConnection$lambda$3(final AgentImpl agentImpl, ConnectionOptions connectionOptions) {
        CompletableFuture<SealedResult> completableFutureAcceptConnection = agentImpl.connectionClients.acceptConnection(agentImpl, connectionOptions);
        final CompletableFuture completableFuture = new CompletableFuture();
        completableFutureAcceptConnection.thenAcceptAsync((Consumer<? super SealedResult>) new CompletableFutureExt$sam$i$java_util_function_Consumer$0(new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.AgentImpl$acceptConnection$lambda$3$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m10083invoke(SealedResult sealedResult) {
                ConnectionExtension connectionExtension;
                CompletableFuture completableFuture2 = completableFuture;
                SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
                completableFuture2.complete(new RemoteConnectionImpl(agentImpl, false, false, (sdkExtension == null || (connectionExtension = sdkExtension.getConnectionExtension()) == null) ? 0L : connectionExtension.getConnectionId(), null, 16, null));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10083invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        })).exceptionally((Function<Throwable, ? extends Void>) new CompletableFutureExt.AnonymousClass2(completableFuture));
        return (RemoteConnection) completableFuture.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean authResponse$lambda$6(AgentImpl agentImpl, boolean z) {
        CompletableFuture<SealedResult> completableFutureAuthResponse = agentImpl.connectionClients.authResponse(agentImpl, z);
        final CompletableFuture completableFuture = new CompletableFuture();
        completableFutureAuthResponse.thenAcceptAsync((Consumer<? super SealedResult>) new CompletableFutureExt$sam$i$java_util_function_Consumer$0(new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.AgentImpl$authResponse$lambda$6$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m10084invoke(SealedResult sealedResult) {
                completableFuture.complete(Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10084invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        })).exceptionally((Function<Throwable, ? extends Void>) new CompletableFutureExt.AnonymousClass2(completableFuture));
        return (Boolean) completableFuture.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean close$lambda$8(AgentImpl agentImpl) {
        CompletableFuture<SealedResult> completableFutureClose = agentImpl.connectionClients.close(agentImpl, "agent close.");
        final CompletableFuture completableFuture = new CompletableFuture();
        completableFutureClose.thenAcceptAsync((Consumer<? super SealedResult>) new CompletableFutureExt$sam$i$java_util_function_Consumer$0(new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.AgentImpl$close$lambda$8$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m10085invoke(SealedResult sealedResult) {
                completableFuture.complete(Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10085invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        })).exceptionally((Function<Throwable, ? extends Void>) new CompletableFutureExt.AnonymousClass2(completableFuture));
        return (Boolean) completableFuture.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConnection requestConnection$lambda$1(final AgentImpl agentImpl, ConnectionOptions connectionOptions) {
        CompletableFuture<SealedResult> completableFutureRequestConnection = agentImpl.connectionClients.requestConnection(agentImpl, connectionOptions);
        final CompletableFuture completableFuture = new CompletableFuture();
        completableFutureRequestConnection.thenAcceptAsync((Consumer<? super SealedResult>) new CompletableFutureExt$sam$i$java_util_function_Consumer$0(new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.AgentImpl$requestConnection$lambda$1$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m10087invoke(SealedResult sealedResult) {
                ConnectionExtension connectionExtension;
                CompletableFuture completableFuture2 = completableFuture;
                boolean z = sealedResult.getResultCode() == ResultCode.CANCELLED;
                SdkExtension sdkExtension = PlatformInitialization.INSTANCE.getSdkExtension();
                completableFuture2.complete(new RemoteConnectionImpl(agentImpl, false, z, (sdkExtension == null || (connectionExtension = sdkExtension.getConnectionExtension()) == null) ? 0L : connectionExtension.getConnectionId(), null, 16, null));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10087invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        })).exceptionally((Function<Throwable, ? extends Void>) new CompletableFutureExt.AnonymousClass2(completableFuture));
        return (RemoteConnection) completableFuture.get();
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<RemoteConnection> acceptConnection(ConnectionOptions connectionOptions) {
        if (connectionOptions == null) {
            connectionOptions = new ConnectionOptions(null, null, null, null, 15, null);
        }
        AgentImpl$$ExternalSyntheticLambda0 agentImpl$$ExternalSyntheticLambda0 = new AgentImpl$$ExternalSyntheticLambda0(0);
        agentImpl$$ExternalSyntheticLambda0.f$0 = this;
        agentImpl$$ExternalSyntheticLambda0.f$1 = connectionOptions;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(agentImpl$$ExternalSyntheticLambda0);
    }

    public final void addRemoteConnection$core_release(RemoteConnection remoteConnection) {
        getConnections().add(remoteConnection);
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<Boolean> authResponse(boolean z) {
        AgentImpl$$ExternalSyntheticLambda2 agentImpl$$ExternalSyntheticLambda2 = new AgentImpl$$ExternalSyntheticLambda2();
        agentImpl$$ExternalSyntheticLambda2.f$0 = this;
        agentImpl$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(agentImpl$$ExternalSyntheticLambda2);
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<Boolean> close() {
        AgentImpl$$ExternalSyntheticLambda1 agentImpl$$ExternalSyntheticLambda1 = new AgentImpl$$ExternalSyntheticLambda1();
        agentImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(agentImpl$$ExternalSyntheticLambda1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!AgentImpl.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AgentImpl agentImpl = (AgentImpl) obj;
        return Intrinsics.areEqual(this.agentId, agentImpl.agentId) && Intrinsics.areEqual(getServiceId(), agentImpl.getServiceId()) && Intrinsics.areEqual(getDisplayName(), agentImpl.getDisplayName());
    }

    public final String getAgentId() {
        return this.agentId;
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public List<RemoteConnection> getConnections() {
        return this.connections;
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CharSequence getDisplayName() {
        return this.displayName;
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public Object getExtensions() {
        return this.extensions;
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public String getServiceId() {
        return this.serviceId;
    }

    public int hashCode() {
        return getDisplayName().hashCode() + ((getServiceId().hashCode() + (this.agentId.hashCode() * 31)) * 31);
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<Boolean> rejectConnection() {
        CompletableFuture<SealedResult> completableFutureRejectConnection = this.connectionClients.rejectConnection(this);
        final CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        completableFutureRejectConnection.thenAcceptAsync((Consumer<? super SealedResult>) new CompletableFutureExt$sam$i$java_util_function_Consumer$0(new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.AgentImpl$rejectConnection$$inlined$map$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m10086invoke(SealedResult sealedResult) {
                completableFuture.complete(Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10086invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        })).exceptionally((Function<Throwable, ? extends Void>) new CompletableFutureExt.AnonymousClass2(completableFuture));
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<RemoteConnection> requestConnection(ConnectionOptions connectionOptions) {
        if (connectionOptions == null) {
            connectionOptions = new ConnectionOptions(null, null, null, null, 15, null);
        }
        AgentImpl$$ExternalSyntheticLambda0 agentImpl$$ExternalSyntheticLambda0 = new AgentImpl$$ExternalSyntheticLambda0(1);
        agentImpl$$ExternalSyntheticLambda0.f$0 = this;
        agentImpl$$ExternalSyntheticLambda0.f$1 = connectionOptions;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(agentImpl$$ExternalSyntheticLambda0);
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("AgentImpl(agentId='");
        sbCarambola.append(this.agentId);
        sbCarambola.append("', serviceId='");
        sbCarambola.append(getServiceId());
        sbCarambola.append("', displayName=");
        sbCarambola.append((Object) getDisplayName());
        sbCarambola.append(", connections='");
        sbCarambola.append(getConnections());
        sbCarambola.append("')");
        return sbCarambola.toString();
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<RemoteConnection> acceptConnection() {
        return Agent.DefaultImpls.acceptConnection(this);
    }

    @Override // com.oplus.pantaconnect.sdk.Agent
    public CompletableFuture<RemoteConnection> requestConnection() {
        return Agent.DefaultImpls.requestConnection(this);
    }

    public AgentImpl(String str, String str2, CharSequence charSequence, List<RemoteConnection> list, Object obj, ConnectionClients connectionClients) {
        this.agentId = str;
        this.serviceId = str2;
        this.displayName = charSequence;
        this.connections = list;
        this.extensions = obj;
        this.connectionClients = connectionClients;
    }
}
