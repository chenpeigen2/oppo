package com.oplus.systemui.qs.base.widget;

import android.util.SparseArray;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SpanSizeLookUp {
    public boolean catchSpanSizeIndices;
    private final Function1 getSpanSizeLookup;
    private final SparseArray<SpanSize> spanSizeCache = new SparseArray<>();

    public SpanSizeLookUp(Function1 function1) {
        this.getSpanSizeLookup = function1;
    }

    public final boolean getCatchSpanSizeIndices() {
        return this.catchSpanSizeIndices;
    }

    public SpanSize getSpanSize(int i, int i2, int i3) {
        if (!this.catchSpanSizeIndices) {
            return getSpanSizeInner(i, i2, i3);
        }
        SpanSize spanSize = this.spanSizeCache.get(i);
        if (spanSize != null) {
            return spanSize;
        }
        SpanSize spanSizeInner = getSpanSizeInner(i, i2, i3);
        this.spanSizeCache.put(i, spanSizeInner);
        return spanSizeInner;
    }

    public final SpanSize getSpanSizeInner(int i, int i2, int i3) {
        SpanSize spanSize;
        Function1 function1 = this.getSpanSizeLookup;
        return (function1 == null || (spanSize = (SpanSize) function1.invoke(Integer.valueOf(i))) == null) ? SpanCache.INSTANCE.spanSize(1, 1) : (i3 != 1 || spanSize.getColSpan() <= i2) ? (i3 != 0 || spanSize.getRowSpan() <= i2) ? spanSize : SpanCache.INSTANCE.spanSize(spanSize.getColSpan(), i2) : SpanCache.INSTANCE.spanSize(i2, spanSize.getRowSpan());
    }

    public Integer getSpecialSizeForFullSpan(int i) {
        return null;
    }

    public final void invalidateSpanSizeCache() {
        this.spanSizeCache.clear();
    }

    public final void setCatchSpanSizeIndices(boolean z) {
        this.catchSpanSizeIndices = z;
        if (z) {
            return;
        }
        this.spanSizeCache.clear();
    }
}
