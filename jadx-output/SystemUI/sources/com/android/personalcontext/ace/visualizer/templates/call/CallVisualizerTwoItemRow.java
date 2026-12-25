package com.android.personalcontext.ace.visualizer.templates.call;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerTwoItemRow {
    private final CallVisualizerRowItem itemOne;
    private final CallVisualizerRowItem itemTwo;

    public CallVisualizerTwoItemRow(CallVisualizerRowItem callVisualizerRowItem, CallVisualizerRowItem callVisualizerRowItem2) {
        this.itemOne = callVisualizerRowItem;
        this.itemTwo = callVisualizerRowItem2;
    }

    public final CallVisualizerRowItem component1() {
        return this.itemOne;
    }

    public final CallVisualizerRowItem component2() {
        return this.itemTwo;
    }

    public final CallVisualizerTwoItemRow copy(CallVisualizerRowItem callVisualizerRowItem, CallVisualizerRowItem callVisualizerRowItem2) {
        return new CallVisualizerTwoItemRow(callVisualizerRowItem, callVisualizerRowItem2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerTwoItemRow)) {
            return false;
        }
        CallVisualizerTwoItemRow callVisualizerTwoItemRow = (CallVisualizerTwoItemRow) obj;
        return Intrinsics.areEqual(this.itemOne, callVisualizerTwoItemRow.itemOne) && Intrinsics.areEqual(this.itemTwo, callVisualizerTwoItemRow.itemTwo);
    }

    public final CallVisualizerRowItem getItemOne() {
        return this.itemOne;
    }

    public final CallVisualizerRowItem getItemTwo() {
        return this.itemTwo;
    }

    public final int hashCode() {
        return this.itemTwo.hashCode() + (this.itemOne.hashCode() * 31);
    }

    public String toString() {
        return "CallVisualizerTwoItemRow(itemOne=" + this.itemOne + ", itemTwo=" + this.itemTwo + ")";
    }
}
