package com.android.personalcontext.ace.visualizer.templates.call;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CallVisualizerRowItem {
    private final CallVisualizerRowItemText content;
    private final String contentDescription;
    private final CallVisualizerRowItemText contentSummary;
    private final CallVisualizerRowItemText label;

    public CallVisualizerRowItem(CallVisualizerRowItemText callVisualizerRowItemText, CallVisualizerRowItemText callVisualizerRowItemText2, CallVisualizerRowItemText callVisualizerRowItemText3, String str) {
        this.label = callVisualizerRowItemText;
        this.content = callVisualizerRowItemText2;
        this.contentSummary = callVisualizerRowItemText3;
        this.contentDescription = str;
    }

    public final CallVisualizerRowItemText component1() {
        return this.label;
    }

    public final CallVisualizerRowItemText component2() {
        return this.content;
    }

    public final CallVisualizerRowItemText component3() {
        return this.contentSummary;
    }

    public final String component4() {
        return this.contentDescription;
    }

    public final CallVisualizerRowItem copy(CallVisualizerRowItemText callVisualizerRowItemText, CallVisualizerRowItemText callVisualizerRowItemText2, CallVisualizerRowItemText callVisualizerRowItemText3, String str) {
        return new CallVisualizerRowItem(callVisualizerRowItemText, callVisualizerRowItemText2, callVisualizerRowItemText3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallVisualizerRowItem)) {
            return false;
        }
        CallVisualizerRowItem callVisualizerRowItem = (CallVisualizerRowItem) obj;
        return Intrinsics.areEqual(this.label, callVisualizerRowItem.label) && Intrinsics.areEqual(this.content, callVisualizerRowItem.content) && Intrinsics.areEqual(this.contentSummary, callVisualizerRowItem.contentSummary) && Intrinsics.areEqual(this.contentDescription, callVisualizerRowItem.contentDescription);
    }

    public final CallVisualizerRowItemText getContent() {
        return this.content;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final CallVisualizerRowItemText getContentSummary() {
        return this.contentSummary;
    }

    public final CallVisualizerRowItemText getLabel() {
        return this.label;
    }

    public final int hashCode() {
        int iHashCode = (this.content.hashCode() + (this.label.hashCode() * 31)) * 31;
        CallVisualizerRowItemText callVisualizerRowItemText = this.contentSummary;
        return this.contentDescription.hashCode() + ((iHashCode + (callVisualizerRowItemText == null ? 0 : callVisualizerRowItemText.hashCode())) * 31);
    }

    public String toString() {
        return "CallVisualizerRowItem(label=" + this.label + ", content=" + this.content + ", contentSummary=" + this.contentSummary + ", contentDescription=" + this.contentDescription + ")";
    }
}
