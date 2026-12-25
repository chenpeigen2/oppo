package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import java.util.Arrays;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SparseArrayCompatKt {
    private static final Object DELETED = new Object();

    public static final void access$gc(SparseArrayCompat sparseArrayCompat) {
        int i = sparseArrayCompat.size;
        int[] iArr = sparseArrayCompat.keys;
        Object[] objArr = sparseArrayCompat.values;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        sparseArrayCompat.garbage = false;
        sparseArrayCompat.size = i2;
    }

    public static final <E> void commonAppend(SparseArrayCompat sparseArrayCompat, int i, E e) {
        int i2 = sparseArrayCompat.size;
        if (i2 != 0 && i <= sparseArrayCompat.keys[i2 - 1]) {
            sparseArrayCompat.put(i, e);
            return;
        }
        if (sparseArrayCompat.garbage && i2 >= sparseArrayCompat.keys.length) {
            access$gc(sparseArrayCompat);
        }
        int i3 = sparseArrayCompat.size;
        if (i3 >= sparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i3 + 1);
            sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
            sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
        }
        sparseArrayCompat.keys[i3] = i;
        sparseArrayCompat.values[i3] = e;
        sparseArrayCompat.size = i3 + 1;
    }

    public static final <E> void commonClear(SparseArrayCompat sparseArrayCompat) {
        int i = sparseArrayCompat.size;
        Object[] objArr = sparseArrayCompat.values;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        sparseArrayCompat.size = 0;
        sparseArrayCompat.garbage = false;
    }

    public static final <E> boolean commonContainsKey(SparseArrayCompat sparseArrayCompat, int i) {
        return sparseArrayCompat.indexOfKey(i) >= 0;
    }

    public static final <E> boolean commonContainsValue(SparseArrayCompat sparseArrayCompat, E e) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        int i = sparseArrayCompat.size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            }
            if (sparseArrayCompat.values[i2] == e) {
                break;
            }
            i2++;
        }
        return i2 >= 0;
    }

    public static final <E> E commonGet(SparseArrayCompat sparseArrayCompat, int i) {
        E e;
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
        if (iBinarySearch < 0 || (e = (E) sparseArrayCompat.values[iBinarySearch]) == DELETED) {
            return null;
        }
        return e;
    }

    public static final <E> int commonIndexOfKey(SparseArrayCompat sparseArrayCompat, int i) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        return ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
    }

    public static final <E> int commonIndexOfValue(SparseArrayCompat sparseArrayCompat, E e) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        int i = sparseArrayCompat.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (sparseArrayCompat.values[i2] == e) {
                return i2;
            }
        }
        return -1;
    }

    public static final <E> boolean commonIsEmpty(SparseArrayCompat sparseArrayCompat) {
        return sparseArrayCompat.size() == 0;
    }

    public static final <E> int commonKeyAt(SparseArrayCompat sparseArrayCompat, int i) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        if (i >= sparseArrayCompat.size || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return sparseArrayCompat.keys[i];
    }

    public static final <E> void commonPut(SparseArrayCompat sparseArrayCompat, int i, E e) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
        if (iBinarySearch >= 0) {
            sparseArrayCompat.values[iBinarySearch] = e;
            return;
        }
        int i2 = ~iBinarySearch;
        int i3 = sparseArrayCompat.size;
        if (i2 < i3) {
            Object[] objArr = sparseArrayCompat.values;
            if (objArr[i2] == DELETED) {
                sparseArrayCompat.keys[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (sparseArrayCompat.garbage && i3 >= sparseArrayCompat.keys.length) {
            access$gc(sparseArrayCompat);
            i2 = ~ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
        }
        int i4 = sparseArrayCompat.size;
        if (i4 >= sparseArrayCompat.keys.length) {
            int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
            sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
            sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
        }
        int i5 = sparseArrayCompat.size;
        if (i5 - i2 != 0) {
            int[] iArr = sparseArrayCompat.keys;
            int i6 = i2 + 1;
            ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i6, i2, i5);
            Object[] objArr2 = sparseArrayCompat.values;
            ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i6, i2, sparseArrayCompat.size);
        }
        sparseArrayCompat.keys[i2] = i;
        sparseArrayCompat.values[i2] = e;
        sparseArrayCompat.size++;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <E> void commonPutAll(androidx.collection.SparseArrayCompat r9, androidx.collection.SparseArrayCompat r10) {
        /*
            int r0 = r10.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L8a
            int r2 = r10.keyAt(r1)
            java.lang.Object r3 = r10.valueAt(r1)
            int[] r4 = r9.keys
            int r5 = r9.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            if (r4 < 0) goto L1e
            java.lang.Object[] r2 = r9.values
            r2[r4] = r3
            goto L86
        L1e:
            int r4 = ~r4
            int r5 = r9.size
            if (r4 >= r5) goto L32
            java.lang.Object[] r6 = r9.values
            r7 = r6[r4]
            java.lang.Object r8 = androidx.collection.SparseArrayCompatKt.DELETED
            if (r7 != r8) goto L32
            int[] r5 = r9.keys
            r5[r4] = r2
            r6[r4] = r3
            goto L86
        L32:
            boolean r6 = r9.garbage
            if (r6 == 0) goto L47
            int[] r6 = r9.keys
            int r6 = r6.length
            if (r5 < r6) goto L47
            access$gc(r9)
            int[] r4 = r9.keys
            int r5 = r9.size
            int r4 = androidx.collection.internal.ContainerHelpersKt.binarySearch(r4, r5, r2)
            int r4 = ~r4
        L47:
            int r5 = r9.size
            int[] r6 = r9.keys
            int r6 = r6.length
            if (r5 < r6) goto L64
            int r5 = r5 + 1
            int r5 = androidx.collection.internal.ContainerHelpersKt.idealIntArraySize(r5)
            int[] r6 = r9.keys
            int[] r6 = java.util.Arrays.copyOf(r6, r5)
            r9.keys = r6
            java.lang.Object[] r6 = r9.values
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r6, r5)
            r9.values = r5
        L64:
            int r5 = r9.size
            int r6 = r5 - r4
            if (r6 == 0) goto L78
            int[] r6 = r9.keys
            int r7 = r4 + 1
            kotlin.collections.ArraysKt___ArraysJvmKt.copyInto(r6, r6, r7, r4, r5)
            java.lang.Object[] r5 = r9.values
            int r6 = r9.size
            kotlin.collections.ArraysKt___ArraysJvmKt.copyInto(r5, r5, r7, r4, r6)
        L78:
            int[] r5 = r9.keys
            r5[r4] = r2
            java.lang.Object[] r2 = r9.values
            r2[r4] = r3
            int r2 = r9.size
            int r2 = r2 + 1
            r9.size = r2
        L86:
            int r1 = r1 + 1
            goto L5
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SparseArrayCompatKt.commonPutAll(androidx.collection.SparseArrayCompat, androidx.collection.SparseArrayCompat):void");
    }

    public static final <E> E commonPutIfAbsent(SparseArrayCompat sparseArrayCompat, int i, E e) {
        E e2 = (E) commonGet(sparseArrayCompat, i);
        if (e2 == null) {
            int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
            if (iBinarySearch >= 0) {
                sparseArrayCompat.values[iBinarySearch] = e;
                return e2;
            }
            int i2 = ~iBinarySearch;
            int i3 = sparseArrayCompat.size;
            if (i2 < i3) {
                Object[] objArr = sparseArrayCompat.values;
                if (objArr[i2] == DELETED) {
                    sparseArrayCompat.keys[i2] = i;
                    objArr[i2] = e;
                    return e2;
                }
            }
            if (sparseArrayCompat.garbage && i3 >= sparseArrayCompat.keys.length) {
                access$gc(sparseArrayCompat);
                i2 = ~ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
            }
            int i4 = sparseArrayCompat.size;
            if (i4 >= sparseArrayCompat.keys.length) {
                int iIdealIntArraySize = ContainerHelpersKt.idealIntArraySize(i4 + 1);
                sparseArrayCompat.keys = Arrays.copyOf(sparseArrayCompat.keys, iIdealIntArraySize);
                sparseArrayCompat.values = Arrays.copyOf(sparseArrayCompat.values, iIdealIntArraySize);
            }
            int i5 = sparseArrayCompat.size;
            if (i5 - i2 != 0) {
                int[] iArr = sparseArrayCompat.keys;
                int i6 = i2 + 1;
                ArraysKt___ArraysJvmKt.copyInto(iArr, iArr, i6, i2, i5);
                Object[] objArr2 = sparseArrayCompat.values;
                ArraysKt___ArraysJvmKt.copyInto(objArr2, objArr2, i6, i2, sparseArrayCompat.size);
            }
            sparseArrayCompat.keys[i2] = i;
            sparseArrayCompat.values[i2] = e;
            sparseArrayCompat.size++;
        }
        return e2;
    }

    public static final <E> void commonRemove(SparseArrayCompat sparseArrayCompat, int i) {
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
        if (iBinarySearch >= 0) {
            Object[] objArr = sparseArrayCompat.values;
            Object obj = objArr[iBinarySearch];
            Object obj2 = DELETED;
            if (obj != obj2) {
                objArr[iBinarySearch] = obj2;
                sparseArrayCompat.garbage = true;
            }
        }
    }

    public static final <E> void commonRemoveAt(SparseArrayCompat sparseArrayCompat, int i) {
        Object[] objArr = sparseArrayCompat.values;
        Object obj = objArr[i];
        Object obj2 = DELETED;
        if (obj != obj2) {
            objArr[i] = obj2;
            sparseArrayCompat.garbage = true;
        }
    }

    public static final <E> void commonRemoveAtRange(SparseArrayCompat sparseArrayCompat, int i, int i2) {
        int iMin = Math.min(i2, i + i2);
        while (i < iMin) {
            sparseArrayCompat.removeAt(i);
            i++;
        }
    }

    public static final <E> boolean commonReplace(SparseArrayCompat sparseArrayCompat, int i, E e, E e2) {
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(sparseArrayCompat.values[iIndexOfKey], e)) {
            return false;
        }
        sparseArrayCompat.values[iIndexOfKey] = e2;
        return true;
    }

    public static final <E> void commonSetValueAt(SparseArrayCompat sparseArrayCompat, int i, E e) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        sparseArrayCompat.values[i] = e;
    }

    public static final <E> int commonSize(SparseArrayCompat sparseArrayCompat) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        return sparseArrayCompat.size;
    }

    public static final <E> String commonToString(SparseArrayCompat sparseArrayCompat) {
        if (sparseArrayCompat.size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(sparseArrayCompat.size * 28);
        sb.append('{');
        int i = sparseArrayCompat.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(sparseArrayCompat.keyAt(i2));
            sb.append('=');
            Object objValueAt = sparseArrayCompat.valueAt(i2);
            if (objValueAt != sparseArrayCompat) {
                sb.append(objValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public static final <E> E commonValueAt(SparseArrayCompat sparseArrayCompat, int i) {
        if (sparseArrayCompat.garbage) {
            access$gc(sparseArrayCompat);
        }
        if (i >= sparseArrayCompat.size || i < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return (E) sparseArrayCompat.values[i];
    }

    public static final <E> E commonGet(SparseArrayCompat sparseArrayCompat, int i, E e) {
        E e2;
        int iBinarySearch = ContainerHelpersKt.binarySearch(sparseArrayCompat.keys, sparseArrayCompat.size, i);
        return (iBinarySearch < 0 || (e2 = (E) sparseArrayCompat.values[iBinarySearch]) == DELETED) ? e : e2;
    }

    public static final <E> boolean commonRemove(SparseArrayCompat sparseArrayCompat, int i, Object obj) {
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey < 0 || !Intrinsics.areEqual(obj, sparseArrayCompat.valueAt(iIndexOfKey))) {
            return false;
        }
        sparseArrayCompat.removeAt(iIndexOfKey);
        return true;
    }

    public static final <E> E commonReplace(SparseArrayCompat sparseArrayCompat, int i, E e) {
        int iIndexOfKey = sparseArrayCompat.indexOfKey(i);
        if (iIndexOfKey < 0) {
            return null;
        }
        Object[] objArr = sparseArrayCompat.values;
        E e2 = (E) objArr[iIndexOfKey];
        objArr[iIndexOfKey] = e;
        return e2;
    }
}
