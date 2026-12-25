package com.oplusos.systemui.common.util.collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class ArrayMapExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Comparable, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <K, T extends java.lang.Comparable<? super T>> T maxOrNull(androidx.collection.ArrayMap r5) {
        /*
            int r0 = r5.size
            r1 = 0
            r2 = 0
        L4:
            if (r2 >= r0) goto L1c
            java.lang.Object r3 = r5.valueAt(r2)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            if (r1 != 0) goto Lf
            goto L18
        Lf:
            r3.getClass()
            int r4 = r1.compareTo(r3)
            if (r4 >= 0) goto L19
        L18:
            r1 = r3
        L19:
            int r2 = r2 + 1
            goto L4
        L1c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.util.collection.ArrayMapExtKt.maxOrNull(androidx.collection.ArrayMap):java.lang.Comparable");
    }
}
