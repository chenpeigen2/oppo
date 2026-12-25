package com.android.systemui.content.res;

import android.content.res.TypedArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TypedArrayExtKt {
    public static final <T> List<T> map(TypedArray typedArray, Function2 function2) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, typedArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<T> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(function2.invoke(typedArray, Integer.valueOf(((IntIterator) it).nextInt())));
        }
        return arrayList;
    }
}
