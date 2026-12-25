package com.android.personalcontext.ace.visualizer.templates.call;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerFullLengthRow {
    private final CallVisualizerRowItem item;

    public CallVisualizerFullLengthRow(CallVisualizerRowItem callVisualizerRowItem) {
        this.item = callVisualizerRowItem;
    }

    public final CallVisualizerRowItem component1() {
        return this.item;
    }

    public final CallVisualizerFullLengthRow copy(CallVisualizerRowItem callVisualizerRowItem) {
        return new CallVisualizerFullLengthRow(callVisualizerRowItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CallVisualizerFullLengthRow) && Intrinsics.areEqual(this.item, ((CallVisualizerFullLengthRow) obj).item);
    }

    public final CallVisualizerRowItem getItem() {
        return this.item;
    }

    public final int hashCode() {
        return this.item.hashCode();
    }

    public String toString() {
        return "CallVisualizerFullLengthRow(item=" + this.item + ")";
    }
}
