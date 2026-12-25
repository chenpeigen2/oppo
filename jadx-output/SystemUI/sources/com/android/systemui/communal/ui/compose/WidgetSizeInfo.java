package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetSizeInfo {
    public final int maxHeightPx;
    public final int minHeightPx;

    public WidgetSizeInfo(int i, int i2) {
        this.minHeightPx = i;
        this.maxHeightPx = i2;
    }

    public final WidgetSizeInfo copy(int i, int i2) {
        return new WidgetSizeInfo(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetSizeInfo)) {
            return false;
        }
        WidgetSizeInfo widgetSizeInfo = (WidgetSizeInfo) obj;
        return this.minHeightPx == widgetSizeInfo.minHeightPx && this.maxHeightPx == widgetSizeInfo.maxHeightPx;
    }

    public final int getMaxHeightPx() {
        return this.maxHeightPx;
    }

    public final int getMinHeightPx() {
        return this.minHeightPx;
    }

    public final int hashCode() {
        return Integer.hashCode(this.maxHeightPx) + (Integer.hashCode(this.minHeightPx) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("WidgetSizeInfo(minHeightPx=", this.minHeightPx, this.maxHeightPx, ", maxHeightPx=", ")");
    }
}
