package com.android.systemui.statusbar.notification.collection.coalescer;

import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EventBatch {
    public ExecutorImpl.ExecutionToken mCancelShortTimeout;
    public long mCreatedTimestamp;
    public String mGroupKey;
    public List mMembers;
}
