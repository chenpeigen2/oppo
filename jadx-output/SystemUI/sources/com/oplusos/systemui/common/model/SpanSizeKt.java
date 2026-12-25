package com.oplusos.systemui.common.model;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SpanSizeKt {
    public static final int getArea(SpanSize spanSize) {
        return spanSize.getRowSpan() * spanSize.getColSpan();
    }

    public static final boolean isFourXTwo(SpanSize spanSize) {
        return spanSize.getColSpan() == 4 && spanSize.getRowSpan() == 2;
    }

    public static final boolean isLessThan(SpanSize spanSize, SpanSize spanSize2) {
        if (spanSize.getColSpan() >= spanSize2.getColSpan() || spanSize.getRowSpan() > spanSize2.getRowSpan()) {
            return spanSize.getColSpan() <= spanSize2.getColSpan() && spanSize.getRowSpan() < spanSize2.getRowSpan();
        }
        return true;
    }

    public static final boolean isOneXOne(SpanSize spanSize) {
        return spanSize.getColSpan() == 1 && spanSize.getRowSpan() == 1;
    }

    public static final boolean isTwoXOne(SpanSize spanSize) {
        return spanSize.getColSpan() == 2 && spanSize.getRowSpan() == 1;
    }

    public static final boolean isTwoXTwo(SpanSize spanSize) {
        return spanSize.getColSpan() == 2 && spanSize.getRowSpan() == 2;
    }
}
