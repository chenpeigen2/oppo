package com.oplus.synergynotificationsdk.dbs;

import com.oplus.pantaconnect.sdk.extensions.DataBusPublisher;
import com.oplus.pantaconnect.sdk.extensions.Topic;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PublisherStatus {
    public DataBusPublisher mDataBusPublisher;
    public boolean mHasSubscriber;
    public boolean mIsCreate;
    public Topic mTopic;

    public DataBusPublisher getDataBusPublisher() {
        return this.mDataBusPublisher;
    }

    public Topic getTopic() {
        return this.mTopic;
    }

    public void setCreate(boolean z) {
        this.mIsCreate = z;
    }

    public void setDataBusPublisher(DataBusPublisher dataBusPublisher) {
        this.mDataBusPublisher = dataBusPublisher;
    }

    public void setHasSubscriber(boolean z) {
        this.mHasSubscriber = z;
    }

    public void setTopic(Topic topic) {
        this.mTopic = topic;
    }
}
