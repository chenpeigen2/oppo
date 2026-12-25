package androidx.compose.runtime.retain.impl;

import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SafeMultiValueMap {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ValueSafetyWrapper {
        private final Object value;

        public ValueSafetyWrapper(Object obj) {
            this.value = obj;
        }

        public final Object getValue() {
            return this.value;
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <K, V> MutableScatterMap m2691constructorimpl(MutableScatterMap mutableScatterMap) {
        return mutableScatterMap;
    }

    /* renamed from: forEachValue-impl, reason: not valid java name */
    public static final void m2693forEachValueimpl(MutableScatterMap mutableScatterMap, Function1 function1) {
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
                            MutableObjectList mutableObjectList = (MutableObjectList) obj;
                            Object[] objArr2 = mutableObjectList.content;
                            int i4 = mutableObjectList._size;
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

    /* renamed from: removeFirst-impl, reason: not valid java name */
    public static final Object m2694removeFirstimpl(MutableScatterMap mutableScatterMap, Object obj, Object obj2) {
        if (obj == null) {
            obj = SafeMultiValueMapKt.NULL_SENTINEL;
        }
        Object obj3 = mutableScatterMap.get(obj);
        if (obj3 == null) {
            return obj2;
        }
        if (!(obj3 instanceof MutableObjectList)) {
            Object objRemove = mutableScatterMap.remove(obj);
            if (objRemove instanceof ValueSafetyWrapper) {
                return ((ValueSafetyWrapper) objRemove).getValue();
            }
            if (objRemove == SafeMultiValueMapKt.NULL_SENTINEL) {
                return null;
            }
            return objRemove;
        }
        MutableObjectList mutableObjectList = (MutableObjectList) obj3;
        Object objRemoveAt = mutableObjectList.removeAt(0);
        if (mutableObjectList.isEmpty()) {
            mutableScatterMap.remove(obj);
        }
        if (mutableObjectList.getSize() == 1) {
            mutableScatterMap.set(obj, m2697safeWrapIfNecessaryimpl$runtime_retain(mutableScatterMap, mutableObjectList.first()));
        }
        return objRemoveAt;
    }

    /* renamed from: removeLast-impl, reason: not valid java name */
    public static final Object m2696removeLastimpl(MutableScatterMap mutableScatterMap, Object obj, Object obj2) {
        if (obj == null) {
            obj = SafeMultiValueMapKt.NULL_SENTINEL;
        }
        Object obj3 = mutableScatterMap.get(obj);
        if (obj3 == null) {
            return obj2;
        }
        if (!(obj3 instanceof MutableObjectList)) {
            mutableScatterMap.remove(obj);
            if (obj3 instanceof ValueSafetyWrapper) {
                return ((ValueSafetyWrapper) obj3).getValue();
            }
            if (obj3 == SafeMultiValueMapKt.NULL_SENTINEL) {
                return null;
            }
            return obj3;
        }
        MutableObjectList mutableObjectList = (MutableObjectList) obj3;
        Object objRemoveAt = mutableObjectList.removeAt(mutableObjectList.getSize() - 1);
        if (mutableObjectList.isEmpty()) {
            mutableScatterMap.remove(obj);
        }
        if (mutableObjectList.getSize() == 1) {
            mutableScatterMap.set(obj, m2697safeWrapIfNecessaryimpl$runtime_retain(mutableScatterMap, mutableObjectList.first()));
        }
        return objRemoveAt;
    }

    /* renamed from: safeWrapIfNecessary-impl$runtime_retain, reason: not valid java name */
    public static final Object m2697safeWrapIfNecessaryimpl$runtime_retain(MutableScatterMap mutableScatterMap, Object obj) {
        return obj instanceof MutableObjectList ? new ValueSafetyWrapper(obj) : obj == null ? SafeMultiValueMapKt.NULL_SENTINEL : obj;
    }

    /* renamed from: unwrapSafeValue-impl$runtime_retain, reason: not valid java name */
    public static final Object m2698unwrapSafeValueimpl$runtime_retain(MutableScatterMap mutableScatterMap, Object obj) {
        if (obj instanceof ValueSafetyWrapper) {
            return ((ValueSafetyWrapper) obj).getValue();
        }
        if (obj == SafeMultiValueMapKt.NULL_SENTINEL) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* renamed from: values-impl, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.collection.ObjectList m2699valuesimpl(androidx.collection.MutableScatterMap r14) {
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
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.retain.impl.SafeMultiValueMap.m2699valuesimpl(androidx.collection.MutableScatterMap):androidx.collection.ObjectList");
    }

    /* renamed from: removeLast-impl, reason: not valid java name */
    public static final Object m2695removeLastimpl(MutableScatterMap mutableScatterMap, Object obj) {
        if (obj == null) {
            obj = SafeMultiValueMapKt.NULL_SENTINEL;
        }
        Object obj2 = mutableScatterMap.get(obj);
        if (obj2 == null) {
            return null;
        }
        if (obj2 instanceof MutableObjectList) {
            MutableObjectList mutableObjectList = (MutableObjectList) obj2;
            Object objRemoveAt = mutableObjectList.removeAt(mutableObjectList.getSize() - 1);
            if (mutableObjectList.getSize() == 1) {
                mutableScatterMap.set(obj, m2697safeWrapIfNecessaryimpl$runtime_retain(mutableScatterMap, mutableObjectList.first()));
            }
            return objRemoveAt;
        }
        mutableScatterMap.remove(obj);
        if (obj2 instanceof ValueSafetyWrapper) {
            return ((ValueSafetyWrapper) obj2).getValue();
        }
        if (obj2 == SafeMultiValueMapKt.NULL_SENTINEL) {
            return null;
        }
        return obj2;
    }

    /* renamed from: forEachValue-impl, reason: not valid java name */
    public static final void m2692forEachValueimpl(MutableScatterMap mutableScatterMap, Object obj, Function1 function1) {
        if (obj == null) {
            obj = SafeMultiValueMapKt.NULL_SENTINEL;
        }
        Object value = mutableScatterMap.get(obj);
        if (value != null) {
            if (value instanceof MutableObjectList) {
                MutableObjectList mutableObjectList = (MutableObjectList) value;
                Object[] objArr = mutableObjectList.content;
                int i = mutableObjectList._size;
                for (int i2 = 0; i2 < i; i2++) {
                    function1.invoke(objArr[i2]);
                }
                return;
            }
            if (value instanceof ValueSafetyWrapper) {
                value = ((ValueSafetyWrapper) value).getValue();
            } else if (value == SafeMultiValueMapKt.NULL_SENTINEL) {
                value = null;
            }
            function1.invoke(value);
        }
    }
}
