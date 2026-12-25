package com.oplus.synergynotificationsdk.dbs;

import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ DataBusManager f$0;
    public /* synthetic */ DataBusPublisher f$1;
    public /* synthetic */ DataBusMessageWrapper f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DataBusManager dataBusManager = this.f$0;
        DataBusPublisher dataBusPublisher = this.f$1;
        LogUtil.e("DataBusManager", "publish error: " + dataBusPublisher.getTopic() + ", errorMsg: " + ((Throwable) obj).getMessage() + ", message: " + DataBusManager.GSON.toJson(this.f$2.getDbsMessage()));
        String name = dataBusPublisher.getTopic().getName();
        PublisherStatus publisherStatus = (PublisherStatus) dataBusManager.mPublisherStatusMap.remove(name);
        if (publisherStatus != null) {
            DataBusPublisher dataBusPublisher2 = publisherStatus.getDataBusPublisher();
            if (dataBusPublisher2 == null) {
                LogUtil.d("DataBusManager", "skip release, publisher is null, topic: " + name + ", reason: publish error");
            } else {
                CompletableFuture<Boolean> completableFutureRelease = dataBusPublisher2.release();
                DataBusManager$$ExternalSyntheticLambda5 dataBusManager$$ExternalSyntheticLambda5 = new DataBusManager$$ExternalSyntheticLambda5();
                dataBusManager$$ExternalSyntheticLambda5.f$0 = name;
                VarHandle.storeStoreFence();
                CompletableFuture<Void> completableFutureThenAcceptAsync = completableFutureRelease.thenAcceptAsync((Consumer<? super Boolean>) dataBusManager$$ExternalSyntheticLambda5);
                DataBusManager$$ExternalSyntheticLambda6 dataBusManager$$ExternalSyntheticLambda6 = new DataBusManager$$ExternalSyntheticLambda6();
                dataBusManager$$ExternalSyntheticLambda6.f$0 = name;
                VarHandle.storeStoreFence();
                completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) dataBusManager$$ExternalSyntheticLambda6);
            }
        }
        ((ConcurrentHashMap.KeySetView) dataBusManager.mCreatingTopics).remove(dataBusPublisher.getTopic().getName());
        return null;
    }
}
