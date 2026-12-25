package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DividerSnapAlgorithmTemp {
    public final SnapTargetTemp findClosestSnapTarget(int i, List<Float> list, Rect rect, int i2) {
        Object obj;
        int iWidth = i2 == 1 ? rect.width() : rect.height();
        int i3 = i2 == 1 ? rect.left : rect.top;
        List<Float> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            arrayList.add(new Pair(Integer.valueOf(((int) (iWidth * fFloatValue)) + i3), Float.valueOf(fFloatValue)));
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            if (it2.hasNext()) {
                int iAbs = Math.abs(((Number) ((Pair) next).component1()).intValue() - i);
                do {
                    Object next2 = it2.next();
                    int iAbs2 = Math.abs(((Number) ((Pair) next2).component1()).intValue() - i);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it2.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Pair pair = (Pair) obj;
        return new SnapTargetTemp(pair != null ? ((Number) pair.getFirst()).intValue() : i3 + (iWidth / 2), pair != null ? ((Number) pair.getSecond()).floatValue() : 0.5f, false);
    }
}
