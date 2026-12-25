package com.android.mechanics.spec.builder;

import androidx.collection.MutableLongList;
import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class MutablePlacementList {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static MutableLongList m5276constructorimpl(MutableLongList mutableLongList) {
        return mutableLongList;
    }

    /* renamed from: getIndices-impl, reason: not valid java name */
    public static final IntRange m5277getIndicesimpl(MutableLongList mutableLongList) {
        return RangesKt___RangesKt.until(0, mutableLongList._size);
    }

    /* renamed from: last-vzYMgls, reason: not valid java name */
    public static final long m5278lastvzYMgls(MutableLongList mutableLongList) {
        if (mutableLongList._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("LongList is empty.");
        }
        long j = mutableLongList.content[mutableLongList._size - 1];
        EffectPlacement.m5244constructorimpl(j);
        return j;
    }
}
