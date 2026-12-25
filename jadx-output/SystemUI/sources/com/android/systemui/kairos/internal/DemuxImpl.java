package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DemuxImpl {
    private final DemuxLifecycle dmux;
    private final NameData nameData;

    public DemuxImpl(NameData nameData, DemuxLifecycle demuxLifecycle) {
        this.nameData = nameData;
        this.dmux = demuxLifecycle;
    }

    public final EventsImpl eventsForKey(Object obj) {
        DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1 = new DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1();
        demuxImpl$eventsForKey$$inlined$EventsImplCheap$1.this$0 = this;
        demuxImpl$eventsForKey$$inlined$EventsImplCheap$1.$key$inlined = obj;
        VarHandle.storeStoreFence();
        return demuxImpl$eventsForKey$$inlined$EventsImplCheap$1;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
