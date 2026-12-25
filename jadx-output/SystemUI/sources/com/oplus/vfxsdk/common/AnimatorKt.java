package com.oplus.vfxsdk.common;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AnimatorKt {
    public static final <E, T extends Comparable<? super T>> int binarySearchByKey(E[] eArr, T t, Function1 function1) {
        int length = eArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = i + length;
            int iCompareTo = t.compareTo((Comparable) function1.invoke(eArr[i2]));
            if (iCompareTo < 0) {
                length = i2 - 1;
            } else {
                if (iCompareTo <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return i;
    }
}
