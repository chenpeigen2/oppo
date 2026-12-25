package com.oplus.synergynotificationsdk.dbs;

import android.os.SystemClock;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.pantaconnect.sdk.extensions.PublishEventCallback;
import com.oplus.pantaconnect.sdk.extensions.Topic;
import com.oplus.synergynotificationsdk.SynergyNotificationManager;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.synergynotificationsdk.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DataBusManager {
    public static final Gson GSON = new Gson();
    public static volatile DataBusManager sInstance;
    public final AnonymousClass1 mDatabusEventCallback;
    public final Map mPublisherStatusMap = new ConcurrentHashMap();
    public final Set mCreatingTopics = ConcurrentHashMap.newKeySet();
    public final Queue mPublishMsgQueue = new ConcurrentLinkedQueue();
    public final Map mSubscriberAvailability = new ConcurrentHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.synergynotificationsdk.dbs.DataBusManager$1, reason: invalid class name */
    public final class AnonymousClass1 implements PublishEventCallback {
        public /* synthetic */ DataBusManager this$0;

        @Override // com.oplus.pantaconnect.sdk.extensions.PublishEventCallback
        public final void onSubscriberAvailable(Topic topic, boolean z) {
            DataBusManager dataBusManager = this.this$0;
            String name = topic.getName();
            LogUtil.d("DataBusManager", "mDatabusEventCallback topic: " + name + ", isAvailable: " + z);
            dataBusManager.mSubscriberAvailability.put(name, Boolean.valueOf(z));
            PublisherStatus publisherStatus = (PublisherStatus) dataBusManager.mPublisherStatusMap.get(name);
            if (publisherStatus != null) {
                publisherStatus.setHasSubscriber(z);
            }
            if (z) {
                if (publisherStatus == null || publisherStatus.getDataBusPublisher() == null) {
                    return;
                }
                dataBusManager.publishMsg(topic);
                return;
            }
            dataBusManager.clearPublishQueue("subscriber unavailable, topic=" + name);
            SynergyNotificationManager.Companion.getInstance().removeNotificationInvokers(name);
        }
    }

    public DataBusManager() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDatabusEventCallback = anonymousClass1;
    }

    public static DataBusManager getInstance() {
        if (sInstance == null) {
            synchronized (DataBusManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DataBusManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void clearPublishQueue(String str) {
        int size = ((ConcurrentLinkedQueue) this.mPublishMsgQueue).size();
        if (size == 0) {
            return;
        }
        this.mPublishMsgQueue.clear();
        LogUtil.w("DataBusManager", "clearPublishQueue reason=" + str + ", cleared=" + size);
    }

    public final void createPublisher(String str) {
        PublisherStatus publisherStatus = (PublisherStatus) this.mPublisherStatusMap.get(str);
        if ((publisherStatus == null || !publisherStatus.mIsCreate) && ((ConcurrentHashMap.KeySetView) this.mCreatingTopics).add(str)) {
            LogUtil.d("DataBusManager", "createPublisher topic ".concat(str));
            try {
                Topic topicCreate = Topic.create(str);
                CompletableFuture<DataBusPublisher> completableFutureCreate = DataBusPublisher.build(topicCreate).create(this.mDatabusEventCallback);
                DataBusManager$$ExternalSyntheticLambda2 dataBusManager$$ExternalSyntheticLambda2 = new DataBusManager$$ExternalSyntheticLambda2();
                dataBusManager$$ExternalSyntheticLambda2.f$0 = this;
                dataBusManager$$ExternalSyntheticLambda2.f$1 = str;
                dataBusManager$$ExternalSyntheticLambda2.f$2 = topicCreate;
                VarHandle.storeStoreFence();
                CompletableFuture<Void> completableFutureThenAcceptAsync = completableFutureCreate.thenAcceptAsync((Consumer<? super DataBusPublisher>) dataBusManager$$ExternalSyntheticLambda2);
                DataBusManager$$ExternalSyntheticLambda3 dataBusManager$$ExternalSyntheticLambda3 = new DataBusManager$$ExternalSyntheticLambda3();
                dataBusManager$$ExternalSyntheticLambda3.f$0 = this;
                dataBusManager$$ExternalSyntheticLambda3.f$1 = str;
                VarHandle.storeStoreFence();
                completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) dataBusManager$$ExternalSyntheticLambda3);
            } catch (Exception e) {
                ((ConcurrentHashMap.KeySetView) this.mCreatingTopics).remove(str);
                LogUtil.e("DataBusManager", "createPublisher sync exception, topic=" + str + IssueRecordingState.TAG_TITLE_DELIMITER + e.getMessage());
            }
        }
    }

    public final void enqueuePublishMessage(String str, String str2) {
        if (!Constants.TOPIC_Publisher_SYNERGY_PCCONNECT_NOTIFICATION_SYNC.equals(str2)) {
            return;
        }
        Iterator it = ((ConcurrentLinkedQueue) this.mPublishMsgQueue).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!((DataBusMessageWrapper) it.next()).getValidMsg()) {
                it.remove();
                i++;
            }
        }
        if (i > 0) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "purgeExpiredMessages removed=", ", queueSize=");
            sbM.append(((ConcurrentLinkedQueue) this.mPublishMsgQueue).size());
            LogUtil.d("DataBusManager", sbM.toString());
        }
        PublisherStatus publisherStatus = (PublisherStatus) this.mPublisherStatusMap.get(str2);
        boolean z = publisherStatus != null && publisherStatus.mIsCreate && publisherStatus.mHasSubscriber;
        if (!z) {
            LogUtil.w("DataBusManager", "enqueue while publisher not ready, creating=" + ((ConcurrentHashMap.KeySetView) this.mCreatingTopics).contains(str2) + ", queueSize=" + ((ConcurrentLinkedQueue) this.mPublishMsgQueue).size());
        }
        String asString = null;
        try {
            Gson gson = GSON;
            JsonObject jsonObject = (JsonObject) gson.fromJson(JsonObject.class, str);
            if (jsonObject != null) {
                LinkedTreeMap linkedTreeMap = jsonObject.members;
                if (linkedTreeMap.containsKey(Constants.KEY)) {
                    String asString2 = jsonObject.get(Constants.KEY).getAsString();
                    if (Constants.SYNERGY_NOTIFICATION_ADD.equals(asString2) && linkedTreeMap.containsKey("value")) {
                        JsonObject jsonObject2 = (JsonObject) gson.fromJson(JsonObject.class, jsonObject.get("value").getAsString());
                        if (jsonObject2 != null && jsonObject2.members.containsKey(Constants.KEY)) {
                            asString = jsonObject2.get(Constants.KEY).getAsString();
                        }
                    } else if (Constants.SYNERGY_NOTIFICATION_DELETE.equals(asString2) && linkedTreeMap.containsKey("value")) {
                        asString = jsonObject.get("value").getAsString();
                    }
                }
            }
        } catch (Exception e) {
            LogUtil.e("DataBusManager", "extractNotificationKey error: " + e.getMessage());
        }
        Iterator it2 = ((ConcurrentLinkedQueue) this.mPublishMsgQueue).iterator();
        while (it2.hasNext()) {
            if (((DataBusMessageWrapper) it2.next()).getDbsMessage().equals(str)) {
                return;
            }
        }
        if (asString != null) {
            Iterator it3 = ((ConcurrentLinkedQueue) this.mPublishMsgQueue).iterator();
            while (it3.hasNext()) {
                if (asString.equals(((DataBusMessageWrapper) it3.next()).getNotificationKey())) {
                    it3.remove();
                }
            }
        }
        while (true) {
            int size = ((ConcurrentLinkedQueue) this.mPublishMsgQueue).size();
            Queue queue = this.mPublishMsgQueue;
            if (size < 50) {
                DataBusMessageWrapper dataBusMessageWrapper = new DataBusMessageWrapper();
                dataBusMessageWrapper.mDbsMessage = str;
                dataBusMessageWrapper.mNotificationKey = asString;
                dataBusMessageWrapper.mMsgTime = SystemClock.elapsedRealtime();
                VarHandle.storeStoreFence();
                queue.add(dataBusMessageWrapper);
                LogUtil.d("DataBusManager", "mPublishMsgQueue add msg, size=" + ((ConcurrentLinkedQueue) this.mPublishMsgQueue).size() + ", publisherReady=" + z);
                return;
            }
            DataBusMessageWrapper dataBusMessageWrapper2 = (DataBusMessageWrapper) ((ConcurrentLinkedQueue) queue).poll();
            StringBuilder sb = new StringBuilder("publish queue full, drop oldest message, valid=");
            sb.append(dataBusMessageWrapper2 != null && dataBusMessageWrapper2.getValidMsg());
            LogUtil.w("DataBusManager", sb.toString());
        }
    }

    public final synchronized void publish(String str, String str2) {
        try {
            try {
                enqueuePublishMessage(str, str2);
                if (!this.mPublisherStatusMap.isEmpty()) {
                    Iterator it = ((ConcurrentHashMap) this.mPublisherStatusMap).entrySet().iterator();
                    while (it.hasNext()) {
                        publishMsg(((PublisherStatus) ((Map.Entry) it.next()).getValue()).getTopic());
                    }
                }
                createPublisher(str2);
            } catch (Exception e) {
                LogUtil.e("DataBusManager", "publish exception: " + e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void publishMsg(Topic topic) {
        PublisherStatus publisherStatus;
        if (this.mPublisherStatusMap.containsKey(topic.getName()) && (publisherStatus = (PublisherStatus) this.mPublisherStatusMap.get(topic.getName())) != null && publisherStatus.mHasSubscriber) {
            DataBusPublisher dataBusPublisher = publisherStatus.getDataBusPublisher();
            Queue queue = this.mPublishMsgQueue;
            if (queue == null || queue.isEmpty() || dataBusPublisher == null) {
                return;
            }
            StringBuilder sb = new StringBuilder("sendMessage queue size: ");
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) queue;
            sb.append(concurrentLinkedQueue.size());
            LogUtil.d("DataBusManager", sb.toString());
            while (!queue.isEmpty()) {
                DataBusMessageWrapper dataBusMessageWrapper = (DataBusMessageWrapper) concurrentLinkedQueue.poll();
                if (dataBusMessageWrapper != null && dataBusMessageWrapper.getValidMsg()) {
                    CompletableFuture<Boolean> completableFuturePublish = dataBusPublisher.publish(dataBusMessageWrapper.getDbsMessage());
                    DataBusManager$$ExternalSyntheticLambda0 dataBusManager$$ExternalSyntheticLambda0 = new DataBusManager$$ExternalSyntheticLambda0();
                    dataBusManager$$ExternalSyntheticLambda0.f$0 = dataBusPublisher;
                    dataBusManager$$ExternalSyntheticLambda0.f$1 = dataBusMessageWrapper;
                    VarHandle.storeStoreFence();
                    CompletableFuture<Void> completableFutureThenAcceptAsync = completableFuturePublish.thenAcceptAsync((Consumer<? super Boolean>) dataBusManager$$ExternalSyntheticLambda0);
                    DataBusManager$$ExternalSyntheticLambda1 dataBusManager$$ExternalSyntheticLambda1 = new DataBusManager$$ExternalSyntheticLambda1();
                    dataBusManager$$ExternalSyntheticLambda1.f$0 = this;
                    dataBusManager$$ExternalSyntheticLambda1.f$1 = dataBusPublisher;
                    dataBusManager$$ExternalSyntheticLambda1.f$2 = dataBusMessageWrapper;
                    VarHandle.storeStoreFence();
                    completableFutureThenAcceptAsync.exceptionally((Function<Throwable, ? extends Void>) dataBusManager$$ExternalSyntheticLambda1);
                }
            }
        }
    }
}
