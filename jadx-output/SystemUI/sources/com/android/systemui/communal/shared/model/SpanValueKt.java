package com.android.systemui.communal.shared.model;

import com.android.systemui.communal.shared.model.SpanValue;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SpanValueKt {
    public static final int toFixed(SpanValue spanValue) {
        if (spanValue instanceof SpanValue.Fixed) {
            return ((SpanValue.Fixed) spanValue).value;
        }
        if (spanValue instanceof SpanValue.Responsive) {
            return RangesKt___RangesKt.coerceIn(((SpanValue.Responsive) spanValue).value * 3, 3, 6);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public static final int toResponsive(SpanValue spanValue) {
        if (spanValue instanceof SpanValue.Responsive) {
            return ((SpanValue.Responsive) spanValue).value;
        }
        if (!(spanValue instanceof SpanValue.Fixed)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return 0;
        }
        int i = ((SpanValue.Fixed) spanValue).value / 3;
        if (i > 1) {
            return 1;
        }
        return i;
    }
}
