package com.oplus.pantaconnect.sdk.impl;

import android.net.Uri;
import com.oplus.pantaconnect.sdk.Agent;
import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.carambola;
import com.oplus.pantaconnect.sdk.connection.ConnectionReceiver;
import com.oplus.pantaconnect.sdk.connection.Payload;
import com.oplus.pantaconnect.sdk.connection.PayloadRequest;
import com.oplus.pantaconnect.sdk.connection.PayloadTransferUpdate;
import com.oplus.pantaconnect.sdk.connection.RemoteConnection;
import com.oplus.pantaconnect.sdk.logger.SdkLogger;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RemoteConnectionImpl implements RemoteConnection {
    private final Agent agent;
    private final ConnectionClients connectionClients;
    private long connectionId;
    private boolean isCancelled;
    private boolean isClosed;
    private final SdkLogger logger;

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ RemoteConnectionImpl(com.oplus.pantaconnect.sdk.Agent r8, boolean r9, boolean r10, long r11, com.oplus.pantaconnect.sdk.impl.ConnectionClients r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r15 = r14 & 8
            if (r15 == 0) goto L6
            r11 = 0
        L6:
            r2 = r11
            r11 = r14 & 16
            if (r11 == 0) goto L1a
            com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl r0 = new com.oplus.pantaconnect.sdk.impl.ConnectionClientsImpl
            r4 = 1
            r5 = 0
            r1 = 0
            r0.<init>(r1, r2, r4, r5)
            r6 = r0
            r1 = r8
            r4 = r2
            r0 = r7
        L17:
            r2 = r9
            r3 = r10
            goto L1f
        L1a:
            r6 = r13
            r0 = r7
            r1 = r8
            r4 = r2
            goto L17
        L1f:
            r0.<init>(r1, r2, r3, r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.<init>(com.oplus.pantaconnect.sdk.Agent, boolean, boolean, long, com.oplus.pantaconnect.sdk.impl.ConnectionClients, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean acceptPayload$lambda$10(RemoteConnectionImpl remoteConnectionImpl, Payload payload) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.acceptPayload(remoteConnectionImpl.getAgent(), payload).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean cancelPayload$lambda$9(RemoteConnectionImpl remoteConnectionImpl, int i) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.cancelPayload(remoteConnectionImpl.getAgent(), new Payload(Payload.Type.FILE, null, i, 2, null)).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerConnectionReceiver$lambda$2(final RemoteConnectionImpl remoteConnectionImpl, final ConnectionReceiver connectionReceiver) {
        remoteConnectionImpl.connectionClients.registerPayloadReceiver(remoteConnectionImpl.getAgent(), new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Payload payload) {
                try {
                    connectionReceiver.onPayloadReceived(remoteConnectionImpl, payload);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadReceived exception: " + e);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Payload) obj);
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(PayloadRequest payloadRequest) {
                try {
                    connectionReceiver.onPayloadRequest(remoteConnectionImpl, payloadRequest);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadRequest exception: " + e);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PayloadRequest) obj);
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(PayloadTransferUpdate payloadTransferUpdate) {
                try {
                    connectionReceiver.onPayloadTransferUpdate(remoteConnectionImpl, payloadTransferUpdate);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onPayloadTransferUpdate exception: " + e);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((PayloadTransferUpdate) obj);
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl$registerConnectionReceiver$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(int i) {
                try {
                    connectionReceiver.onConnectionClosed(remoteConnectionImpl, i);
                } catch (Exception e) {
                    remoteConnectionImpl.getLogger().warning("onConnectionClosed exception: " + e);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void registerConnectionReceiver$lambda$4(RemoteConnectionImpl remoteConnectionImpl, Throwable th) {
        remoteConnectionImpl.logger.error(th.getMessage());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean rejectPayload$lambda$8(RemoteConnectionImpl remoteConnectionImpl, int i) throws ExecutionException, InterruptedException {
        remoteConnectionImpl.connectionClients.rejectPayload(remoteConnectionImpl.getAgent(), new Payload(Payload.Type.FILE, null, i, 2, null)).get();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void send$lambda$1(CompletableFuture completableFuture, Throwable th) {
        completableFuture.completeExceptionally(th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int toInt32(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        return byteBufferWrap.getInt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unregisterConnectionReceiver$lambda$5(RemoteConnectionImpl remoteConnectionImpl) {
        remoteConnectionImpl.connectionClients.unregisterPayloadReceiver(remoteConnectionImpl.getAgent());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void unregisterConnectionReceiver$lambda$7(RemoteConnectionImpl remoteConnectionImpl, Throwable th) {
        remoteConnectionImpl.logger.error(th.getMessage());
        return null;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public CompletableFuture<Boolean> acceptPayload(int i, Uri uri) {
        Payload.Type type = (uri == null || uri.equals(Uri.EMPTY)) ? Payload.Type.STREAM : Payload.Type.FILE;
        this.logger.info("accept payload, type: " + type);
        return acceptPayload(new Payload(type, uri, i));
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public CompletableFuture<Boolean> cancelPayload(int i) {
        RemoteConnectionImpl$$ExternalSyntheticLambda3 remoteConnectionImpl$$ExternalSyntheticLambda3 = new RemoteConnectionImpl$$ExternalSyntheticLambda3(1);
        remoteConnectionImpl$$ExternalSyntheticLambda3.f$0 = this;
        remoteConnectionImpl$$ExternalSyntheticLambda3.f$1 = i;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(remoteConnectionImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void close(String str) {
        ConnectionClients connectionClients = this.connectionClients;
        Agent agent = getAgent();
        if (str == null) {
            str = "no reason.";
        }
        connectionClients.close(agent, str);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public Agent getAgent() {
        return this.agent;
    }

    public final SdkLogger getLogger() {
        return this.logger;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public boolean isCancelled() {
        return this.isCancelled;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public boolean isClosed() {
        return this.isClosed;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void registerConnectionReceiver(ConnectionReceiver connectionReceiver) {
        int i = 1;
        RemoteConnectionImpl$$ExternalSyntheticLambda2 remoteConnectionImpl$$ExternalSyntheticLambda2 = new RemoteConnectionImpl$$ExternalSyntheticLambda2(i);
        remoteConnectionImpl$$ExternalSyntheticLambda2.f$0 = this;
        remoteConnectionImpl$$ExternalSyntheticLambda2.f$1 = connectionReceiver;
        VarHandle.storeStoreFence();
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(remoteConnectionImpl$$ExternalSyntheticLambda2);
        Function1 function1 = new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.registerConnectionReceiver.2
            public final void invoke(Unit unit) {
                RemoteConnectionImpl.this.getLogger().info("register payload receiver success.");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }
        };
        RemoteConnectionImpl$$ExternalSyntheticLambda0 remoteConnectionImpl$$ExternalSyntheticLambda0 = new RemoteConnectionImpl$$ExternalSyntheticLambda0(i);
        remoteConnectionImpl$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        CompletableFuture<Void> completableFutureThenAcceptAsync = completableFutureSupplyAsync.thenAcceptAsync((Consumer) remoteConnectionImpl$$ExternalSyntheticLambda0);
        RemoteConnectionImpl$$ExternalSyntheticLambda6 remoteConnectionImpl$$ExternalSyntheticLambda6 = new RemoteConnectionImpl$$ExternalSyntheticLambda6(0);
        remoteConnectionImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) remoteConnectionImpl$$ExternalSyntheticLambda6);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public CompletableFuture<Boolean> rejectPayload(int i) {
        RemoteConnectionImpl$$ExternalSyntheticLambda3 remoteConnectionImpl$$ExternalSyntheticLambda3 = new RemoteConnectionImpl$$ExternalSyntheticLambda3(0);
        remoteConnectionImpl$$ExternalSyntheticLambda3.f$0 = this;
        remoteConnectionImpl$$ExternalSyntheticLambda3.f$1 = i;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(remoteConnectionImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public CompletableFuture<Integer> send(Payload payload) {
        final CompletableFuture<Integer> completableFuture = new CompletableFuture<>();
        CompletableFuture<SealedResult> completableFutureSendPayload = this.connectionClients.sendPayload(getAgent(), payload);
        Function1 function1 = new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.send.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(SealedResult sealedResult) {
                if (sealedResult.getResultCode() == ResultCode.SUCCESS) {
                    byte[] byteArray = sealedResult.getData().toByteArray();
                    completableFuture.complete(Integer.valueOf(byteArray.length == 0 ? 0 : RemoteConnectionImpl.this.toInt32(byteArray)));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((SealedResult) obj);
                return Unit.INSTANCE;
            }
        };
        RemoteConnectionImpl$$ExternalSyntheticLambda0 remoteConnectionImpl$$ExternalSyntheticLambda0 = new RemoteConnectionImpl$$ExternalSyntheticLambda0(0);
        remoteConnectionImpl$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        CompletableFuture<Void> completableFutureThenAcceptAsync = completableFutureSendPayload.thenAcceptAsync((Consumer<? super SealedResult>) remoteConnectionImpl$$ExternalSyntheticLambda0);
        RemoteConnectionImpl$$ExternalSyntheticLambda6 remoteConnectionImpl$$ExternalSyntheticLambda6 = new RemoteConnectionImpl$$ExternalSyntheticLambda6(2);
        remoteConnectionImpl$$ExternalSyntheticLambda6.f$0 = completableFuture;
        VarHandle.storeStoreFence();
        completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) remoteConnectionImpl$$ExternalSyntheticLambda6);
        return completableFuture;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void setCancelled(boolean z) {
        this.isCancelled = z;
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void setClosed(boolean z) {
        this.isClosed = z;
    }

    public String toString() {
        StringBuilder sbCarambola = carambola.carambola("RemoteConnectionImpl(connectionId=");
        sbCarambola.append(this.connectionId);
        sbCarambola.append(", serviceId='");
        sbCarambola.append(getAgent().getServiceId());
        sbCarambola.append("', displayName=");
        sbCarambola.append((Object) getAgent().getDisplayName());
        sbCarambola.append(')');
        return sbCarambola.toString();
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void unregisterConnectionReceiver(ConnectionReceiver connectionReceiver) {
        RemoteConnectionImpl$$ExternalSyntheticLambda7 remoteConnectionImpl$$ExternalSyntheticLambda7 = new RemoteConnectionImpl$$ExternalSyntheticLambda7();
        remoteConnectionImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        CompletableFuture completableFutureSupplyAsync = CompletableFuture.supplyAsync(remoteConnectionImpl$$ExternalSyntheticLambda7);
        Function1 function1 = new Function1() { // from class: com.oplus.pantaconnect.sdk.impl.RemoteConnectionImpl.unregisterConnectionReceiver.2
            public final void invoke(Unit unit) {
                RemoteConnectionImpl.this.getLogger().info("unregister payload receiver.");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.INSTANCE;
            }
        };
        RemoteConnectionImpl$$ExternalSyntheticLambda0 remoteConnectionImpl$$ExternalSyntheticLambda0 = new RemoteConnectionImpl$$ExternalSyntheticLambda0(2);
        remoteConnectionImpl$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        CompletableFuture<Void> completableFutureThenAcceptAsync = completableFutureSupplyAsync.thenAcceptAsync((Consumer) remoteConnectionImpl$$ExternalSyntheticLambda0);
        RemoteConnectionImpl$$ExternalSyntheticLambda6 remoteConnectionImpl$$ExternalSyntheticLambda6 = new RemoteConnectionImpl$$ExternalSyntheticLambda6(1);
        remoteConnectionImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) remoteConnectionImpl$$ExternalSyntheticLambda6);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public void close() {
        RemoteConnection.DefaultImpls.close(this);
    }

    public RemoteConnectionImpl(Agent agent, boolean z, boolean z2, long j, ConnectionClients connectionClients) {
        this.agent = agent;
        this.isClosed = z;
        this.isCancelled = z2;
        this.connectionId = j;
        this.connectionClients = connectionClients;
        this.logger = SdkLogger.Companion.getDefault$default(SdkLogger.Companion, "RemoteConnection", null, 2, null);
    }

    @Override // com.oplus.pantaconnect.sdk.connection.RemoteConnection
    public CompletableFuture<Boolean> acceptPayload(int i) {
        return RemoteConnection.DefaultImpls.acceptPayload(this, i);
    }

    private final CompletableFuture<Boolean> acceptPayload(Payload payload) {
        RemoteConnectionImpl$$ExternalSyntheticLambda2 remoteConnectionImpl$$ExternalSyntheticLambda2 = new RemoteConnectionImpl$$ExternalSyntheticLambda2(0);
        remoteConnectionImpl$$ExternalSyntheticLambda2.f$0 = this;
        remoteConnectionImpl$$ExternalSyntheticLambda2.f$1 = payload;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(remoteConnectionImpl$$ExternalSyntheticLambda2);
    }
}
