package com.oplus.synergynotificationsdk.dbs;

import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DataBusManager$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ DataBusManager f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Topic f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DataBusManager dataBusManager = this.f$0;
        String str = this.f$1;
        Topic topic = this.f$2;
        boolean zEquals = Boolean.TRUE.equals(dataBusManager.mSubscriberAvailability.get(str));
        LogUtil.d("DataBusManager", "createPublisher success, topic: " + str + ", hasSubscriber: " + zEquals);
        PublisherStatus publisherStatus = new PublisherStatus();
        publisherStatus.setTopic(topic);
        publisherStatus.setHasSubscriber(zEquals);
        publisherStatus.setDataBusPublisher((DataBusPublisher) obj);
        publisherStatus.setCreate(true);
        dataBusManager.mPublisherStatusMap.put(str, publisherStatus);
        ((ConcurrentHashMap.KeySetView) dataBusManager.mCreatingTopics).remove(str);
        if (zEquals) {
            dataBusManager.publishMsg(topic);
        }
    }
}
