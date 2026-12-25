package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.ui.unit.IntRectKt;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class LazyGridStateExtKt {
    /* renamed from: firstItemAtOffset-Uv8p0NA, reason: not valid java name */
    public static final LazyGridItemInfo m5664firstItemAtOffsetUv8p0NA(Iterable<? extends LazyGridItemInfo> iterable, long j) {
        LazyGridItemInfo next;
        Iterator<? extends LazyGridItemInfo> it = iterable.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) next;
            if (IntRectKt.toRect(IntRectKt.m4571IntRectVbeCjmY(lazyGridMeasuredItem.mo560getOffsetnOccac(), lazyGridMeasuredItem.mo561getSizeYbymL2g())).m2847containsk4lQ0M(j)) {
                break;
            }
        }
        return next;
    }

    /* renamed from: firstItemAtOffset-Uv8p0NA, reason: not valid java name */
    public static final LazyGridItemInfo m5665firstItemAtOffsetUv8p0NA(Sequence sequence, long j) {
        Object next;
        Iterator<Object> it = sequence.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) next);
            if (IntRectKt.toRect(IntRectKt.m4571IntRectVbeCjmY(lazyGridMeasuredItem.mo560getOffsetnOccac(), lazyGridMeasuredItem.mo561getSizeYbymL2g())).m2847containsk4lQ0M(j)) {
                break;
            }
        }
        return (LazyGridItemInfo) next;
    }
}
