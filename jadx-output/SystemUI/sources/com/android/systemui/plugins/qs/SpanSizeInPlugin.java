package com.android.systemui.plugins.qs;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SpanSizeInPlugin {
    public static final int $stable = 0;
    private final int colSpan;
    private final int rowSpan;

    public /* synthetic */ SpanSizeInPlugin(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? 1 : i2);
    }

    public static /* synthetic */ SpanSizeInPlugin copy$default(SpanSizeInPlugin spanSizeInPlugin, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = spanSizeInPlugin.colSpan;
        }
        if ((i3 & 2) != 0) {
            i2 = spanSizeInPlugin.rowSpan;
        }
        return spanSizeInPlugin.copy(i, i2);
    }

    public final int component1() {
        return this.colSpan;
    }

    public final int component2() {
        return this.rowSpan;
    }

    public final SpanSizeInPlugin copy(int i, int i2) {
        return new SpanSizeInPlugin(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpanSizeInPlugin)) {
            return false;
        }
        SpanSizeInPlugin spanSizeInPlugin = (SpanSizeInPlugin) obj;
        return this.colSpan == spanSizeInPlugin.colSpan && this.rowSpan == spanSizeInPlugin.rowSpan;
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public int hashCode() {
        return Integer.hashCode(this.rowSpan) + (Integer.hashCode(this.colSpan) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("SpanSizeInPlugin(colSpan=", this.colSpan, this.rowSpan, ", rowSpan=", ")");
    }

    public SpanSizeInPlugin(int i, int i2) {
        this.colSpan = i;
        this.rowSpan = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpanSizeInPlugin() {
        int i = 0;
        this(i, i, 3, null);
    }
}
