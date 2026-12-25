package com.oplus.systemui.statusbar;

import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ListEntryWrapper {
    private final PipelineEntry listEntry;
    private final Long postTime;

    public ListEntryWrapper(PipelineEntry pipelineEntry, Long l) {
        this.listEntry = pipelineEntry;
        this.postTime = l;
    }

    public final PipelineEntry component1() {
        return this.listEntry;
    }

    public final Long component2() {
        return this.postTime;
    }

    public final ListEntryWrapper copy(PipelineEntry pipelineEntry, Long l) {
        return new ListEntryWrapper(pipelineEntry, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListEntryWrapper)) {
            return false;
        }
        ListEntryWrapper listEntryWrapper = (ListEntryWrapper) obj;
        return Intrinsics.areEqual(this.listEntry, listEntryWrapper.listEntry) && Intrinsics.areEqual(this.postTime, listEntryWrapper.postTime);
    }

    public final PipelineEntry getListEntry() {
        return this.listEntry;
    }

    public final Long getPostTime() {
        return this.postTime;
    }

    public final int hashCode() {
        int iHashCode = this.listEntry.hashCode() * 31;
        Long l = this.postTime;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public String toString() {
        return "ListEntryWrapper(listEntry=" + this.listEntry + ", postTime=" + this.postTime + ")";
    }
}
