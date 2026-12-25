package com.oplusos.systemui.common.model;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SpanSize {
    public final int colSpan;
    public final int rowSpan;

    public SpanSize(int i, int i2) {
        this.colSpan = i;
        this.rowSpan = i2;
    }

    public final SpanSize copy$vendor__oplus__packages__apps__systemui__oplus_common__android_common__OplusCommon(int i, int i2) {
        return new SpanSize(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpanSize)) {
            return false;
        }
        SpanSize spanSize = (SpanSize) obj;
        return this.colSpan == spanSize.colSpan && this.rowSpan == spanSize.rowSpan;
    }

    public final int getColSpan() {
        return this.colSpan;
    }

    public final int getRowSpan() {
        return this.rowSpan;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rowSpan) + (Integer.hashCode(this.colSpan) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SpanSize(colSpan=");
        sb.append(this.colSpan);
        sb.append(", rowSpan=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.rowSpan, ')');
    }
}
