package com.oplus.pantaconnect.sdk.extensions.internal;

import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.extensions.DataBusSubscriber;
import com.oplus.pantaconnect.sdk.extensions.MessageCallback;
import com.oplus.pantaconnect.sdk.extensions.MessageExtensionCallback;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RealDataBusSubscriber implements DataBusSubscriber {
    private final DataBusClients clients;
    private final Topic topic;

    public /* synthetic */ RealDataBusSubscriber(Topic topic, DataBusClients dataBusClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(topic, (i & 2) != 0 ? new DataBusClientsImpl() : dataBusClients);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean release$lambda$5(RealDataBusSubscriber realDataBusSubscriber) throws ServerRemoteException {
        SealedResult sealedResultRemoveSubscriber = realDataBusSubscriber.clients.removeSubscriber(realDataBusSubscriber.getTopic());
        if (sealedResultRemoveSubscriber.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultRemoveSubscriber.getErrorCode().getNumber(), sealedResultRemoveSubscriber.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataBusSubscriber subscribe$lambda$1(RealDataBusSubscriber realDataBusSubscriber, final MessageCallback messageCallback) throws ServerRemoteException {
        realDataBusSubscriber.clients.subscribe(realDataBusSubscriber.getTopic(), new Function3() { // from class: com.oplus.pantaconnect.sdk.extensions.internal.RealDataBusSubscriber$subscribe$1$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((Topic) obj, (String) obj2, (String) obj3);
                return Unit.INSTANCE;
            }

            public final void invoke(Topic topic, String str, String str2) {
                messageCallback.onReceive(topic, str);
            }
        });
        SealedResult sealedResultCreateSubscriber = realDataBusSubscriber.clients.createSubscriber(realDataBusSubscriber.getTopic());
        if (sealedResultCreateSubscriber.getResultCode() == ResultCode.SUCCESS) {
            return realDataBusSubscriber;
        }
        throw new ServerRemoteException(sealedResultCreateSubscriber.getErrorCode().getNumber(), sealedResultCreateSubscriber.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataBusSubscriber subscribe$lambda$3(RealDataBusSubscriber realDataBusSubscriber, final MessageExtensionCallback messageExtensionCallback) throws ServerRemoteException {
        realDataBusSubscriber.clients.subscribe(realDataBusSubscriber.getTopic(), new Function3() { // from class: com.oplus.pantaconnect.sdk.extensions.internal.RealDataBusSubscriber$subscribe$2$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((Topic) obj, (String) obj2, (String) obj3);
                return Unit.INSTANCE;
            }

            public final void invoke(Topic topic, String str, String str2) {
                messageExtensionCallback.onReceive(topic, str, str2);
            }
        });
        SealedResult sealedResultCreateSubscriber = realDataBusSubscriber.clients.createSubscriber(realDataBusSubscriber.getTopic());
        if (sealedResultCreateSubscriber.getResultCode() == ResultCode.SUCCESS) {
            return realDataBusSubscriber;
        }
        throw new ServerRemoteException(sealedResultCreateSubscriber.getErrorCode().getNumber(), sealedResultCreateSubscriber.getMessage());
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusSubscriber
    public Topic getTopic() {
        return this.topic;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusSubscriber
    public CompletableFuture<Boolean> release() {
        RealDataBusSubscriber$$ExternalSyntheticLambda2 realDataBusSubscriber$$ExternalSyntheticLambda2 = new RealDataBusSubscriber$$ExternalSyntheticLambda2();
        realDataBusSubscriber$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusSubscriber$$ExternalSyntheticLambda2);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusSubscriber
    public CompletableFuture<DataBusSubscriber> subscribe(MessageCallback messageCallback) {
        RealDataBusSubscriber$$ExternalSyntheticLambda0 realDataBusSubscriber$$ExternalSyntheticLambda0 = new RealDataBusSubscriber$$ExternalSyntheticLambda0(0);
        realDataBusSubscriber$$ExternalSyntheticLambda0.f$0 = this;
        realDataBusSubscriber$$ExternalSyntheticLambda0.f$1 = messageCallback;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusSubscriber$$ExternalSyntheticLambda0);
    }

    public String toString() {
        return "RealDataBusSubscriber(topic=" + getTopic() + ')';
    }

    public RealDataBusSubscriber(Topic topic, DataBusClients dataBusClients) {
        this.topic = topic;
        this.clients = dataBusClients;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusSubscriber
    public CompletableFuture<DataBusSubscriber> subscribe(MessageExtensionCallback messageExtensionCallback) {
        RealDataBusSubscriber$$ExternalSyntheticLambda0 realDataBusSubscriber$$ExternalSyntheticLambda0 = new RealDataBusSubscriber$$ExternalSyntheticLambda0(1);
        realDataBusSubscriber$$ExternalSyntheticLambda0.f$0 = this;
        realDataBusSubscriber$$ExternalSyntheticLambda0.f$1 = messageExtensionCallback;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusSubscriber$$ExternalSyntheticLambda0);
    }
}
