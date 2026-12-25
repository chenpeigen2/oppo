package com.android.systemui.statusbar.notification.collection.coalescer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class GroupCoalescer$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ GroupCoalescer f$0;
    public /* synthetic */ EventBatch f$1;

    @Override // java.lang.Runnable
    public final void run() {
        GroupCoalescer groupCoalescer = this.f$0;
        EventBatch eventBatch = this.f$1;
        groupCoalescer.getClass();
        eventBatch.mCancelShortTimeout = null;
        groupCoalescer.emitBatch(eventBatch);
    }
}
