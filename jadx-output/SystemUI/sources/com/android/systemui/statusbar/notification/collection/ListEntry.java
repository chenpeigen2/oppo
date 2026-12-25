package com.android.systemui.statusbar.notification.collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ListEntry extends PipelineEntry {
    public int bucket;
    public final long creationTime;

    public ListEntry(String str, long j) {
        super(str);
        this.creationTime = j;
        this.bucket = 5;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public ListEntry asListEntry() {
        return this;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public int getBucket() {
        return this.bucket;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry
    public int getBucketForLogging() {
        return getBucket();
    }

    public final long getCreationTime() {
        return this.creationTime;
    }

    public final PipelineEntry getPreviousParent() {
        return getPreviousAttachState().getParent();
    }

    public abstract NotificationEntry getRepresentativeEntry();

    public void setBucket(int i) {
        this.bucket = i;
    }
}
