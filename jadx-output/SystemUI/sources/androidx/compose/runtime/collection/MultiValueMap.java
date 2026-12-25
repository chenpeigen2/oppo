package androidx.compose.runtime.collection;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ObjectList;
import androidx.collection.ObjectListKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiValueMap {
    private final MutableScatterMap map;

    public /* synthetic */ MultiValueMap(MutableScatterMap mutableScatterMap) {
        this.map = mutableScatterMap;
    }

    /* renamed from: add-impl, reason: not valid java name */
    public static final void m2604addimpl(MutableScatterMap mutableScatterMap, Object obj, Object obj2) {
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(obj);
        boolean z = iFindInsertIndex < 0;
        Object obj3 = z ? null : mutableScatterMap.values[iFindInsertIndex];
        TypeIntrinsics.isMutableList(obj3);
        if (obj3 != null) {
            if (obj3 instanceof MutableObjectList) {
                MutableObjectList mutableObjectList = (MutableObjectList) obj3;
                mutableObjectList.add(obj2);
                obj2 = mutableObjectList;
            } else {
                obj2 = ObjectListKt.mutableObjectListOf(obj3, obj2);
            }
        }
        if (!z) {
            mutableScatterMap.values[iFindInsertIndex] = obj2;
            return;
        }
        int i = ~iFindInsertIndex;
        mutableScatterMap.keys[i] = obj;
        mutableScatterMap.values[i] = obj2;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> MutableScatterMap m2605constructorimpl(MutableScatterMap mutableScatterMap) {
        return mutableScatterMap;
    }

    /* renamed from: contains-impl, reason: not valid java name */
    public static final boolean m2607containsimpl(MutableScatterMap mutableScatterMap, Object obj) {
        return mutableScatterMap.contains(obj);
    }

    /* renamed from: forEachValue-impl, reason: not valid java name */
    public static final void m2609forEachValueimpl(MutableScatterMap mutableScatterMap, Function1 function1) {
        Object[] objArr = mutableScatterMap.values;
        long[] jArr = mutableScatterMap.metadata;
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
                        Object obj = objArr[(i << 3) + i3];
                        if (obj instanceof MutableObjectList) {
                            ObjectList objectList = (ObjectList) obj;
                            Object[] objArr2 = objectList.content;
                            int i4 = objectList._size;
                            for (int i5 = 0; i5 < i4; i5++) {
                                function1.invoke(objArr2[i5]);
                            }
                        } else {
                            function1.invoke(obj);
                        }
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

    /* renamed from: get-impl, reason: not valid java name */
    public static final ObjectList m2610getimpl(MutableScatterMap mutableScatterMap, Object obj) {
        Object obj2 = mutableScatterMap.get(obj);
        return obj2 == null ? ObjectListKt.emptyObjectList() : obj2 instanceof MutableObjectList ? (ObjectList) obj2 : ObjectListKt.objectListOf(obj2);
    }

    /* renamed from: removeFirst-impl, reason: not valid java name */
    public static final Object m2611removeFirstimpl(MutableScatterMap mutableScatterMap, Object obj) {
        Object obj2 = mutableScatterMap.get(obj);
        if (obj2 == null) {
            return null;
        }
        if (!(obj2 instanceof MutableObjectList)) {
            mutableScatterMap.remove(obj);
            return obj2;
        }
        MutableObjectList mutableObjectList = (MutableObjectList) obj2;
        Object objRemoveAt = mutableObjectList.removeAt(0);
        if (mutableObjectList.isEmpty()) {
            mutableScatterMap.remove(obj);
        }
        if (mutableObjectList.getSize() == 1) {
            mutableScatterMap.set(obj, mutableObjectList.first());
        }
        return objRemoveAt;
    }

    /* renamed from: removeLast-impl, reason: not valid java name */
    public static final Object m2612removeLastimpl(MutableScatterMap mutableScatterMap, Object obj) {
        Object obj2 = mutableScatterMap.get(obj);
        if (obj2 == null) {
            return null;
        }
        if (!(obj2 instanceof MutableObjectList)) {
            mutableScatterMap.remove(obj);
            return obj2;
        }
        MutableObjectList mutableObjectList = (MutableObjectList) obj2;
        Object objRemoveLast = ExtensionsKt.removeLast(mutableObjectList);
        if (mutableObjectList.isEmpty()) {
            mutableScatterMap.remove(obj);
        }
        if (mutableObjectList.getSize() == 1) {
            mutableScatterMap.set(obj, mutableObjectList.first());
        }
        return objRemoveLast;
    }

    /* renamed from: removeValueIf-impl, reason: not valid java name */
    public static final void m2613removeValueIfimpl(MutableScatterMap mutableScatterMap, Object obj, Function1 function1) {
        Object obj2 = mutableScatterMap.get(obj);
        if (obj2 != null) {
            if (!(obj2 instanceof MutableObjectList)) {
                if (((Boolean) function1.invoke(obj2)).booleanValue()) {
                    mutableScatterMap.remove(obj);
                    return;
                }
                return;
            }
            MutableObjectList mutableObjectList = (MutableObjectList) obj2;
            int i = mutableObjectList._size;
            Object[] objArr = mutableObjectList.content;
            int i2 = 0;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, i);
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                while (true) {
                    objArr[first - i2] = objArr[first];
                    if (((Boolean) function1.invoke(objArr[first])).booleanValue()) {
                        i2++;
                    }
                    if (first == last) {
                        break;
                    } else {
                        first++;
                    }
                }
            }
            ArraysKt___ArraysJvmKt.fill(objArr, (Object) null, i - i2, i);
            mutableObjectList._size -= i2;
            if (mutableObjectList.isEmpty()) {
                mutableScatterMap.remove(obj);
            }
            if (mutableObjectList.getSize() == 0) {
                mutableScatterMap.set(obj, mutableObjectList.first());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* renamed from: values-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.collection.ObjectList m2614valuesimpl(androidx.collection.MutableScatterMap r14) {
        /*
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto Lb
            androidx.collection.ObjectList r14 = androidx.collection.ObjectListKt.emptyObjectList()
            return r14
        Lb:
            androidx.collection.MutableObjectList r0 = new androidx.collection.MutableObjectList
            r0.<init>()
            java.lang.Object[] r1 = r14.values
            long[] r14 = r14.metadata
            int r2 = r14.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L5d
            r3 = 0
            r4 = r3
        L1b:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L58
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L35:
            if (r9 >= r7) goto L56
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L52
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r10 instanceof androidx.collection.MutableObjectList
            if (r11 == 0) goto L4f
            androidx.collection.MutableObjectList r10 = (androidx.collection.MutableObjectList) r10
            r0.addAll(r10)
            goto L52
        L4f:
            r0.add(r10)
        L52:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L56:
            if (r7 != r8) goto L5d
        L58:
            if (r4 == r2) goto L5d
            int r4 = r4 + 1
            goto L1b
        L5d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.MultiValueMap.m2614valuesimpl(androidx.collection.MutableScatterMap):androidx.collection.ObjectList");
    }

    public final boolean equals(Object obj) {
        return (obj instanceof MultiValueMap) && Intrinsics.areEqual(this.map, ((MultiValueMap) obj).map);
    }

    public final int hashCode() {
        return this.map.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.map + ')';
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MutableScatterMap m2615unboximpl() {
        return this.map;
    }

    /* renamed from: forEachValue-impl, reason: not valid java name */
    public static final void m2608forEachValueimpl(MutableScatterMap mutableScatterMap, Object obj, Function1 function1) {
        Object obj2 = mutableScatterMap.get(obj);
        if (obj2 != null) {
            if (obj2 instanceof MutableObjectList) {
                ObjectList objectList = (ObjectList) obj2;
                Object[] objArr = objectList.content;
                int i = objectList._size;
                for (int i2 = 0; i2 < i; i2++) {
                    function1.invoke(objArr[i2]);
                }
                return;
            }
            function1.invoke(obj2);
        }
    }
}
