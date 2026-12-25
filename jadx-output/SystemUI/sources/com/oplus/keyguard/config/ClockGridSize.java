package com.oplus.keyguard.config;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClockGridSize {
    private final int columnCount;
    private final int rowCount;

    public ClockGridSize(int i, int i2) {
        this.columnCount = i;
        this.rowCount = i2;
    }

    public static /* synthetic */ ClockGridSize copy$default(ClockGridSize clockGridSize, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = clockGridSize.columnCount;
        }
        if ((i3 & 2) != 0) {
            i2 = clockGridSize.rowCount;
        }
        return clockGridSize.copy(i, i2);
    }

    public final int component1() {
        return this.columnCount;
    }

    public final int component2() {
        return this.rowCount;
    }

    public final ClockGridSize copy(int i, int i2) {
        return new ClockGridSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClockGridSize)) {
            return false;
        }
        ClockGridSize clockGridSize = (ClockGridSize) obj;
        return this.columnCount == clockGridSize.columnCount && this.rowCount == clockGridSize.rowCount;
    }

    public final int getColumnCount() {
        return this.columnCount;
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.rowCount) + (Integer.hashCode(this.columnCount) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("ClockGridSize(columnCount=", this.columnCount, this.rowCount, ", rowCount=", ")");
    }
}
