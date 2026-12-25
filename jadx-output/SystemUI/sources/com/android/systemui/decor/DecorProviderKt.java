package com.android.systemui.decor;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DecorProviderKt {
    public static final Integer getProperBound(List<? extends DecorProvider> list) {
        Object next;
        if (list.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((DecorProvider) next).getNumOfAlignedBound() == 1) {
                break;
            }
        }
        DecorProvider decorProvider = (DecorProvider) next;
        if (decorProvider != null) {
            return decorProvider.getAlignedBounds().get(0);
        }
        int[] iArr = new int[4];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        Iterator<? extends DecorProvider> it2 = list.iterator();
        while (it2.hasNext()) {
            Iterator<Integer> it3 = it2.next().getAlignedBounds().iterator();
            while (it3.hasNext()) {
                int iIntValue = it3.next().intValue();
                iArr[iIntValue] = iArr[iIntValue] + 1;
            }
        }
        Integer[] numArr = {1, 3, 0, 2};
        Integer num = null;
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            Integer num2 = numArr[i2];
            int i3 = iArr[num2.intValue()];
            if (i3 > i) {
                num = num2;
                i = i3;
            }
        }
        return num;
    }

    public static final Pair<List<DecorProvider>, List<DecorProvider>> partitionAlignedBound(List<? extends DecorProvider> list, int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((DecorProvider) obj).getAlignedBounds().contains(Integer.valueOf(i))) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }
}
