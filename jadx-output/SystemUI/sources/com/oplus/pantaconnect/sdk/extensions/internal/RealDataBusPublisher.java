package com.oplus.pantaconnect.sdk.extensions.internal;

import com.oplus.pantaconnect.sdk.ResultCode;
import com.oplus.pantaconnect.sdk.SealedResult;
import com.oplus.pantaconnect.sdk.exception.ServerRemoteException;
import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.pantaconnect.sdk.extensions.PublishEventCallback;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RealDataBusPublisher implements DataBusPublisher {
    private final DataBusClients clients;
    private final Topic topic;

    public /* synthetic */ RealDataBusPublisher(Topic topic, DataBusClients dataBusClients, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(topic, (i & 2) != 0 ? new DataBusClientsImpl() : dataBusClients);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataBusPublisher create$lambda$1(RealDataBusPublisher realDataBusPublisher, final PublishEventCallback publishEventCallback) throws ServerRemoteException {
        realDataBusPublisher.clients.observeSubscriber(realDataBusPublisher.getTopic(), new Function2() { // from class: com.oplus.pantaconnect.sdk.extensions.internal.RealDataBusPublisher$create$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Topic) obj, ((Boolean) obj2).booleanValue());
                return Unit.INSTANCE;
            }

            public void invoke(Topic topic, boolean z) {
                publishEventCallback.onSubscriberAvailable(topic, z);
            }
        });
        SealedResult sealedResultCreatePublisher = realDataBusPublisher.clients.createPublisher(realDataBusPublisher.getTopic());
        if (sealedResultCreatePublisher.getResultCode() == ResultCode.SUCCESS) {
            return realDataBusPublisher;
        }
        throw new ServerRemoteException(sealedResultCreatePublisher.getErrorCode().getNumber(), sealedResultCreatePublisher.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataBusPublisher create$lambda$3(RealDataBusPublisher realDataBusPublisher) throws ServerRemoteException {
        SealedResult sealedResultCreatePublisher = realDataBusPublisher.clients.createPublisher(realDataBusPublisher.getTopic());
        if (sealedResultCreatePublisher.getResultCode() == ResultCode.SUCCESS) {
            return realDataBusPublisher;
        }
        throw new ServerRemoteException(sealedResultCreatePublisher.getErrorCode().getNumber(), sealedResultCreatePublisher.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean publish$lambda$5(RealDataBusPublisher realDataBusPublisher, String str) throws ServerRemoteException {
        SealedResult sealedResultPublish = realDataBusPublisher.clients.publish(realDataBusPublisher.getTopic(), str);
        if (sealedResultPublish.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultPublish.getErrorCode().getNumber(), sealedResultPublish.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean release$lambda$7(RealDataBusPublisher realDataBusPublisher) throws ServerRemoteException {
        SealedResult sealedResultRemovePublisher = realDataBusPublisher.clients.removePublisher(realDataBusPublisher.getTopic());
        if (sealedResultRemovePublisher.getResultCode() == ResultCode.SUCCESS) {
            return Boolean.TRUE;
        }
        throw new ServerRemoteException(sealedResultRemovePublisher.getErrorCode().getNumber(), sealedResultRemovePublisher.getMessage());
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusPublisher
    public CompletableFuture<DataBusPublisher> create(PublishEventCallback publishEventCallback) {
        RealDataBusPublisher$$ExternalSyntheticLambda0 realDataBusPublisher$$ExternalSyntheticLambda0 = new RealDataBusPublisher$$ExternalSyntheticLambda0(0);
        realDataBusPublisher$$ExternalSyntheticLambda0.f$0 = this;
        realDataBusPublisher$$ExternalSyntheticLambda0.f$1 = publishEventCallback;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusPublisher$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusPublisher
    public Topic getTopic() {
        return this.topic;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusPublisher
    public CompletableFuture<Boolean> publish(String str) {
        RealDataBusPublisher$$ExternalSyntheticLambda0 realDataBusPublisher$$ExternalSyntheticLambda0 = new RealDataBusPublisher$$ExternalSyntheticLambda0(1);
        realDataBusPublisher$$ExternalSyntheticLambda0.f$0 = this;
        realDataBusPublisher$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusPublisher$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusPublisher
    public CompletableFuture<Boolean> release() {
        RealDataBusPublisher$$ExternalSyntheticLambda1 realDataBusPublisher$$ExternalSyntheticLambda1 = new RealDataBusPublisher$$ExternalSyntheticLambda1(0);
        realDataBusPublisher$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusPublisher$$ExternalSyntheticLambda1);
    }

    public String toString() {
        return "RealDataBusPublisher(topic=" + getTopic() + ')';
    }

    public RealDataBusPublisher(Topic topic, DataBusClients dataBusClients) {
        this.topic = topic;
        this.clients = dataBusClients;
    }

    @Override // com.oplus.pantaconnect.sdk.extensions.DataBusPublisher
    public CompletableFuture<DataBusPublisher> create() {
        RealDataBusPublisher$$ExternalSyntheticLambda1 realDataBusPublisher$$ExternalSyntheticLambda1 = new RealDataBusPublisher$$ExternalSyntheticLambda1(1);
        realDataBusPublisher$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return CompletableFuture.supplyAsync(realDataBusPublisher$$ExternalSyntheticLambda1);
    }
}
