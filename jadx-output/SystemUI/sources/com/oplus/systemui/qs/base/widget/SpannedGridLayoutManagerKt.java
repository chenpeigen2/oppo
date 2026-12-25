package com.oplus.systemui.qs.base.widget;

import com.oplusos.systemui.common.model.SpanSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SpannedGridLayoutManagerKt {
    public static final boolean isFullSpan(SpanSize spanSize, int i, int i2) {
        return i2 == 1 ? spanSize.getColSpan() == i : spanSize.getRowSpan() == i;
    }
}
