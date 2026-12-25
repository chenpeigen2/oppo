package com.android.systemui.kairos.internal.util;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Bag {
    private final MutableObjectIntMap intMap = ObjectIntMapKt.mutableObjectIntMapOf();

    public final ScatterSet addAll(ScatterSet scatterSet, Object obj) {
        MutableScatterSet mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
        Object[] objArr = scatterSet.elements;
        long[] jArr = scatterSet.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj2 = objArr[(i << 3) + i3];
                            if (!Intrinsics.areEqual(obj2, obj)) {
                                boolean z = this.intMap.findKeyIndex(obj2) >= 0;
                                MutableObjectIntMap mutableObjectIntMap = this.intMap;
                                if (z) {
                                    this.intMap.set(mutableObjectIntMap.get(obj2) + 1, obj2);
                                } else {
                                    mutableObjectIntMap.set(1, obj2);
                                    mutableScatterSetMutableScatterSetOf.add(obj2);
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        if (mutableScatterSetMutableScatterSetOf.isEmpty()) {
            return null;
        }
        return mutableScatterSetMutableScatterSetOf;
    }

    public final void addAllKeysTo(MutableScatterSet mutableScatterSet) {
        MutableObjectIntMap mutableObjectIntMap = this.intMap;
        Object[] objArr = mutableObjectIntMap.keys;
        long[] jArr = mutableObjectIntMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        mutableScatterSet.add(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean isNotEmpty() {
        return this.intMap._size != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.collection.ScatterSet removeAll(androidx.collection.ScatterSet r15) {
        /*
            r14 = this;
            androidx.collection.MutableScatterSet r0 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            java.lang.Object[] r1 = r15.elements
            long[] r15 = r15.metadata
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L63
            r3 = 0
            r4 = r3
        Lf:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5e
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L5c
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L58
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.collection.MutableObjectIntMap r11 = r14.intMap
            int r11 = r11.findKeyIndex(r10)
            if (r11 < 0) goto L58
            androidx.collection.MutableObjectIntMap r11 = r14.intMap
            int r11 = r11.get(r10)
            androidx.collection.MutableObjectIntMap r12 = r14.intMap
            r13 = 1
            if (r11 > r13) goto L53
            r12.remove(r10)
            r0.add(r10)
            goto L58
        L53:
            int r11 = r11 + (-1)
            r12.set(r11, r10)
        L58:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L5c:
            if (r7 != r8) goto L63
        L5e:
            if (r4 == r2) goto L63
            int r4 = r4 + 1
            goto Lf
        L63:
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto L6b
            r14 = 0
            return r14
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.util.Bag.removeAll(androidx.collection.ScatterSet):androidx.collection.ScatterSet");
    }

    public String toString() {
        return this.intMap.toString();
    }
}
