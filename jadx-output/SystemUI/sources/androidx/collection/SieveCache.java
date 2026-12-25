package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SieveCache {
    public int _capacity;
    public int _count;
    public final int _maxSize;
    public int _size;
    private final Function1 createValueFromKey;
    public int growthLimit;
    public int hand;
    public int head;
    public Object[] keys;
    public long[] metadata = ScatterMapKt.EmptyGroup;
    private long[] nodes;
    private final Function4 onEntryRemoved;
    private final Function2 sizeOf;
    public int tail;
    public Object[] values;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.collection.SieveCache$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return null;
        }
    }

    public SieveCache(int i, int i2, Function2 function2, Function1 function1, Function4 function4) {
        this.sizeOf = function2;
        this.createValueFromKey = function1;
        this.onEntryRemoved = function4;
        Object[] objArr = ContainerHelpersKt.EMPTY_OBJECTS;
        this.keys = objArr;
        this.values = objArr;
        this.nodes = SieveCacheKt.getEmptyNodes();
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
        this.hand = Integer.MAX_VALUE;
        if (!(i > 0)) {
            RuntimeHelpersKt.throwIllegalArgumentException("maxSize must be > 0");
        }
        this._maxSize = i;
        initializeStorage(ScatterMapKt.unloadedCapacity(i2));
    }

    public static /* synthetic */ void getKeys$annotations() {
    }

    public static /* synthetic */ void getMetadata$annotations() {
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public final boolean all(Function2 function2) {
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        if (!((Boolean) function2.invoke(objArr[i4], objArr2[i4])).booleanValue()) {
                            return false;
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean any(kotlin.jvm.functions.Function2 r15) {
        /*
            r14 = this;
            java.lang.Object[] r0 = r14.keys
            java.lang.Object[] r1 = r14.values
            long[] r14 = r14.metadata
            int r2 = r14.length
            int r2 = r2 + (-2)
            r3 = 0
            if (r2 < 0) goto L52
            r4 = r3
        Ld:
            r5 = r14[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4d
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4b
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L47
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r1[r10]
            java.lang.Object r10 = r15.invoke(r11, r10)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L47
            r14 = 1
            return r14
        L47:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4b:
            if (r7 != r8) goto L52
        L4d:
            if (r4 == r2) goto L52
            int r4 = r4 + 1
            goto Ld
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SieveCache.any(kotlin.jvm.functions.Function2):boolean");
    }

    public final boolean contains(Object obj) {
        return findKeyIndex(obj) >= 0;
    }

    public final boolean containsKey(Object obj) {
        return findKeyIndex(obj) >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean containsValue(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object[] r0 = r13.values
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            r2 = 0
            if (r1 < 0) goto L48
            r3 = r2
        Lb:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L25:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r9)
            if (r9 == 0) goto L3d
            r13 = 1
            return r13
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L25
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto Lb
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SieveCache.containsValue(java.lang.Object):boolean");
    }

    public final int count(Function2 function2) {
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j) < 128) {
                        int i5 = (i << 3) + i4;
                        if (((Boolean) function2.invoke(objArr[i5], objArr2[i5])).booleanValue()) {
                            i2++;
                        }
                    }
                    j >>= 8;
                }
                if (i3 != 8) {
                    return i2;
                }
            }
            if (i == length) {
                return i2;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof androidx.collection.SieveCache
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            androidx.collection.SieveCache r1 = (androidx.collection.SieveCache) r1
            int r3 = r1.getSize()
            int r5 = r0.getSize()
            if (r3 != r5) goto L70
            int r3 = r1._count
            int r5 = r0._count
            if (r3 == r5) goto L21
            goto L70
        L21:
            java.lang.Object[] r3 = r0.keys
            java.lang.Object[] r5 = r0.values
            long[] r0 = r0.metadata
            int r6 = r0.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L6f
            r7 = r4
        L2d:
            r8 = r0[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L6a
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L47:
            if (r12 >= r10) goto L68
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L64
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r5[r13]
            java.lang.Object r14 = r1.get(r14)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 != 0) goto L64
            return r4
        L64:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L47
        L68:
            if (r10 != r11) goto L6f
        L6a:
            if (r7 == r6) goto L6f
            int r7 = r7 + 1
            goto L2d
        L6f:
            return r2
        L70:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SieveCache.equals(java.lang.Object):boolean");
    }

    public final int findFirstAvailableSlot(int i) {
        int i2 = this._capacity;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final int findKeyIndex(Object obj) {
        int i = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this._capacity;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.metadata;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (Intrinsics.areEqual(this.keys[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final void forEach(Function2 function2) {
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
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
                        int i4 = (i << 3) + i3;
                        function2.invoke(objArr[i4], objArr2[i4]);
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

    public final void forEachIndexed(Function1 function1) {
        long[] jArr = this.metadata;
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
                        function1.invoke(Integer.valueOf((i << 3) + i3));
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

    public final void forEachKey(Function1 function1) {
        Object[] objArr = this.keys;
        long[] jArr = this.metadata;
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
                        function1.invoke(objArr[(i << 3) + i3]);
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

    public final void forEachValue(Function1 function1) {
        Object[] objArr = this.values;
        long[] jArr = this.metadata;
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
                        function1.invoke(objArr[(i << 3) + i3]);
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

    public final Object get(Object obj) {
        int iFindKeyIndex = findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            long[] jArr = this.nodes;
            jArr[iFindKeyIndex] = (jArr[iFindKeyIndex] & 4611686018427387903L) | 4611686018427387904L;
            return this.values[iFindKeyIndex];
        }
        Object objInvoke = this.createValueFromKey.invoke(obj);
        if (objInvoke == null) {
            return null;
        }
        put(obj, objInvoke);
        return objInvoke;
    }

    public final int getCapacity() {
        return this._capacity;
    }

    public final int getCount() {
        return this._count;
    }

    public final int getMaxSize() {
        return this._maxSize;
    }

    public final int getSize() {
        return this._size;
    }

    public final int hashCode() {
        Object[] objArr = this.keys;
        Object[] objArr2 = this.values;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        iHashCode += objArr2[i4].hashCode() ^ obj.hashCode();
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    public final void initializeStorage(int i) {
        long[] jArr;
        long[] emptyNodes;
        int iMax = i > 0 ? Math.max(7, ScatterMapKt.normalizeCapacity(i)) : 0;
        this._capacity = iMax;
        if (iMax == 0) {
            jArr = ScatterMapKt.EmptyGroup;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            ArraysKt___ArraysJvmKt.fill(jArr2, -9187201950435737472L, 0, i2);
            int i3 = iMax >> 3;
            long j = 255 << ((iMax & 7) << 3);
            jArr2[i3] = (jArr2[i3] & (~j)) | j;
            jArr = jArr2;
        }
        this.metadata = jArr;
        this.growthLimit = ScatterMapKt.loadedCapacity(this._capacity) - getCount();
        this.keys = iMax == 0 ? ContainerHelpersKt.EMPTY_OBJECTS : new Object[iMax];
        this.values = iMax == 0 ? ContainerHelpersKt.EMPTY_OBJECTS : new Object[iMax];
        if (iMax == 0) {
            emptyNodes = SieveCacheKt.getEmptyNodes();
        } else {
            long[] jArr3 = new long[iMax];
            ArraysKt___ArraysJvmKt.fill(jArr3, 4611686018427387903L, 0, iMax);
            emptyNodes = jArr3;
        }
        this.nodes = emptyNodes;
    }

    public final void minusAssign(ScatterSet scatterSet) {
        Object[] objArr = scatterSet.elements;
        long[] jArr = scatterSet.metadata;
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
                        remove(objArr[(i << 3) + i3]);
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

    public final void plusAssign(Pair<Object, Object> pair) {
        put(pair.getFirst(), pair.getSecond());
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x03b2, code lost:
    
        r9 = r12[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x03b6, code lost:
    
        r7 = (r7 | r9) << 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03bd, code lost:
    
        if (r13 != Integer.MAX_VALUE) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x03bf, code lost:
    
        r9 = Integer.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03c1, code lost:
    
        r9 = r12[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03c5, code lost:
    
        r3[r6] = r7 | r9;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x03cc, code lost:
    
        r3 = r48.head;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03d1, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03d3, code lost:
    
        r48.head = r12[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x03d7, code lost:
    
        r3 = r48.tail;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03d9, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x03db, code lost:
    
        r48.tail = r12[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03df, code lost:
    
        r3 = r48.hand;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x03e1, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x03e3, code lost:
    
        r48.hand = r12[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x03e7, code lost:
    
        r4 = findFirstAvailableSlot(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x03eb, code lost:
    
        r48._count++;
        r3 = r48.growthLimit;
        r5 = r48.metadata;
        r6 = r4 >> 3;
        r7 = r5[r6];
        r9 = (r4 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0403, code lost:
    
        if (((r7 >> r9) & r31) != r29) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0405, code lost:
    
        r34 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0407, code lost:
    
        r48.growthLimit = r3 - r34;
        r3 = r48._capacity;
        r7 = (r7 & (~(r31 << r9))) | (r10 << r9);
        r5[r6] = r7;
        r5[(((r4 - 7) & r3) + (r3 & 7)) >> 3] = r7;
        r14 = ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0088, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008a, code lost:
    
        r4 = findFirstAvailableSlot(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0094, code lost:
    
        if (r48.growthLimit != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a8, code lost:
    
        if (((r48.metadata[r4 >> 3] >> ((r4 & 7) << 3)) & 255) != 254) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00aa, code lost:
    
        r34 = 0;
        r31 = 255;
        r29 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b8, code lost:
    
        if (r48._capacity <= 8) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ba, code lost:
    
        r29 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d1, code lost:
    
        if (java.lang.Long.compareUnsigned(getCount() * 32, r48._capacity * 25) > 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
    
        r4 = r48.metadata;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d5, code lost:
    
        if (r4 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d7, code lost:
    
        r34 = 0;
        r31 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00df, code lost:
    
        r6 = r48._capacity;
        r7 = r48.keys;
        r8 = r48.values;
        r9 = r48.nodes;
        r31 = 255;
        r12 = new long[r6];
        r14 = 9223372034707292159L;
        kotlin.collections.ArraysKt___ArraysJvmKt.fill(r12, 9223372034707292159L, 0, r6);
        r34 = 0;
        r3 = (r6 + 7) >> 3;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0100, code lost:
    
        if (r13 >= r3) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0102, code lost:
    
        r37 = r14;
        r14 = r4[r13] & (-9187201950435737472L);
        r4[r13] = ((~r14) + (r14 >>> 7)) & (-72340172838076674L);
        r13 = r13 + 1;
        r7 = r7;
        r8 = r8;
        r14 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0121, code lost:
    
        r35 = r7;
        r36 = r8;
        r37 = r14;
        r3 = kotlin.collections.ArraysKt___ArraysKt.getLastIndex(r4);
        r7 = r3 - 1;
        r4[r7] = (r4[r7] & 72057594037927935L) | (-72057594037927936L);
        r4[r3] = r4[0];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0142, code lost:
    
        if (r3 == r6) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0144, code lost:
    
        r13 = r3 >> 3;
        r18 = (r3 & 7) << 3;
        r14 = (r4[r13] >> r18) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0152, code lost:
    
        if (r14 != 128) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0154, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0159, code lost:
    
        if (r14 == 254) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x015c, code lost:
    
        r14 = r35[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x015e, code lost:
    
        if (r14 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0160, code lost:
    
        r14 = r14.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0165, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0167, code lost:
    
        r14 = r14 * r16;
        r15 = (r14 ^ (r14 << 16)) >>> 7;
        r7 = findFirstAvailableSlot(r15);
        r8 = r15 & r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0185, code lost:
    
        if ((((r7 - r8) & r6) / 8) != (((r3 - r8) & r6) / 8)) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0187, code lost:
    
        r41 = r6;
        r4[r13] = ((~(255 << r18)) & r4[r13]) | ((r14 & 127) << r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x019d, code lost:
    
        if (r12[r3] != r37) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x019f, code lost:
    
        r6 = r3;
        r12[r3] = r6 | (r6 << 32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a5, code lost:
    
        r4[r4.length - 1] = r4[0];
        r3 = r3 + 1;
        r6 = r41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b1, code lost:
    
        r41 = r6;
        r6 = r7 >> 3;
        r42 = r4[r6];
        r8 = (r7 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01c6, code lost:
    
        if (((r42 >> r8) & 255) != 128) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01c8, code lost:
    
        r46 = r9;
        r4[r6] = (r42 & (~(255 << r8))) | ((r14 & 127) << r8);
        r4[r13] = (r4[r13] & (~(255 << r18))) | (128 << r18);
        r35[r7] = r35[r3];
        r35[r3] = null;
        r36[r7] = r36[r3];
        r36[r3] = null;
        r46[r7] = r46[r3];
        r46[r3] = 4611686018427387903L;
        r6 = (int) ((r12[r3] >> 32) & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0206, code lost:
    
        if (r6 == Integer.MAX_VALUE) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0208, code lost:
    
        r12[r6] = (r12[r6] & (-4294967296L)) | r7;
        r12[r3] = (r12[r3] & 4294967295L) | (-4294967296L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0219, code lost:
    
        r12[r3] = 9223372032559808512L | r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0222, code lost:
    
        r12[r7] = (r3 << 32) | 2147483647L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x022a, code lost:
    
        r46 = r9;
        r4[r6] = ((r14 & 127) << r8) | (r42 & (~(255 << r8)));
        r6 = r35[r7];
        r35[r7] = r35[r3];
        r35[r3] = r6;
        r6 = r36[r7];
        r36[r7] = r36[r3];
        r36[r3] = r6;
        r8 = r46[r7];
        r46[r7] = r46[r3];
        r46[r3] = r8;
        r6 = (int) ((r12[r3] >> 32) & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x025d, code lost:
    
        if (r6 == Integer.MAX_VALUE) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x025f, code lost:
    
        r13 = r7;
        r12[r6] = (r12[r6] & (-4294967296L)) | r13;
        r12[r3] = (r12[r3] & 4294967295L) | (r13 << 32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0271, code lost:
    
        r8 = r7;
        r12[r3] = r8 | (r8 << 32);
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0278, code lost:
    
        r12[r7] = (r6 << 32) | r3;
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0281, code lost:
    
        r4[r4.length - 1] = r4[0];
        r3 = r3 + 1;
        r6 = r41;
        r9 = r46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0290, code lost:
    
        r48.growthLimit = androidx.collection.ScatterMapKt.loadedCapacity(r48._capacity) - getCount();
        r3 = r48.nodes;
        r4 = r3.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02a7, code lost:
    
        if (r6 >= r4) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x02a9, code lost:
    
        r7 = r3[r6];
        r9 = (int) ((r7 >> 31) & 2147483647L);
        r13 = (int) (r7 & 2147483647L);
        r7 = r7 & (-4611686018427387904L);
        r14 = Integer.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02b8, code lost:
    
        if (r9 != Integer.MAX_VALUE) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02bb, code lost:
    
        r14 = (int) (r12[r9] & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02c1, code lost:
    
        r7 = (r7 | r14) << 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02c8, code lost:
    
        if (r13 != Integer.MAX_VALUE) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02ca, code lost:
    
        r9 = Integer.MAX_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02ce, code lost:
    
        r9 = (int) (r12[r13] & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02d3, code lost:
    
        r3[r6] = r7 | r9;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02da, code lost:
    
        r3 = r48.head;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02df, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02e1, code lost:
    
        r48.head = (int) (r12[r3] & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02e8, code lost:
    
        r3 = r48.tail;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02ea, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02ec, code lost:
    
        r48.tail = (int) (r12[r3] & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02f3, code lost:
    
        r3 = r48.hand;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02f5, code lost:
    
        if (r3 == Integer.MAX_VALUE) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02f7, code lost:
    
        r48.hand = (int) (r12[r3] & 4294967295L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0300, code lost:
    
        r34 = 0;
        r31 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0307, code lost:
    
        r29 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x030a, code lost:
    
        r3 = androidx.collection.ScatterMapKt.nextCapacity(r48._capacity);
        r4 = r48.metadata;
        r6 = r48.keys;
        r7 = r48.values;
        r8 = r48.nodes;
        r9 = r48._capacity;
        r12 = new int[r9];
        initializeStorage(r3);
        r3 = r48.metadata;
        r13 = r48.keys;
        r14 = r48.values;
        r15 = r48.nodes;
        r3 = r48._capacity;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x032f, code lost:
    
        if (r3 >= r9) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x033f, code lost:
    
        if (((r4[r3 >> 3] >> ((r3 & 7) << 3)) & 255) >= r29) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0341, code lost:
    
        r19 = r6[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0343, code lost:
    
        if (r19 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0345, code lost:
    
        r27 = r19.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x034a, code lost:
    
        r27 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x034c, code lost:
    
        r27 = r27 * r16;
        r27 = r27 ^ (r27 << 16);
        r28 = r3;
        r3 = findFirstAvailableSlot(r27 >>> 7);
        r3 = r27 & 127;
        r27 = r4;
        r36 = r3 >> 3;
        r37 = (r3 & 7) << 3;
        r3 = (r3[r36] & (~(255 << r37))) | (r3 << r37);
        r3[r36] = r3;
        r3[(((r3 - 7) & r3) + (r3 & 7)) >> 3] = r3;
        r13[r3] = r19;
        r14[r3] = r7[r28];
        r15[r3] = r8[r28];
        r12[r28] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x038f, code lost:
    
        r28 = r3;
        r27 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0393, code lost:
    
        r3 = r28 + 1;
        r4 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0398, code lost:
    
        r3 = r48.nodes;
        r4 = r3.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x039d, code lost:
    
        if (r6 >= r4) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x039f, code lost:
    
        r7 = r3[r6];
        r9 = (int) ((r7 >> 31) & 2147483647L);
        r13 = (int) (r7 & 2147483647L);
        r7 = r7 & (-4611686018427387904L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03ae, code lost:
    
        if (r9 != Integer.MAX_VALUE) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x03b0, code lost:
    
        r9 = Integer.MAX_VALUE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r49, java.lang.Object r50) {
        /*
            Method dump skipped, instructions count: 1183
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.SieveCache.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public final void putAll(ScatterMap scatterMap) {
        Object[] objArr = scatterMap.keys;
        Object[] objArr2 = scatterMap.values;
        long[] jArr = scatterMap.metadata;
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
                        int i4 = (i << 3) + i3;
                        put(objArr[i4], objArr2[i4]);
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

    public final boolean remove(Object obj, Object obj2) {
        Object objRemoveValueAt;
        int iFindKeyIndex = findKeyIndex(obj);
        if (iFindKeyIndex < 0 || !Intrinsics.areEqual(this.values[iFindKeyIndex], obj2) || (objRemoveValueAt = removeValueAt(iFindKeyIndex)) == null) {
            return false;
        }
        this._size -= ((Number) this.sizeOf.invoke(obj, objRemoveValueAt)).intValue();
        this.onEntryRemoved.invoke(obj, objRemoveValueAt, null, Boolean.FALSE);
        return true;
    }

    public final void removeIf(Function2 function2) {
        long[] jArr = this.metadata;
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
                        int i4 = (i << 3) + i3;
                        Object obj = this.keys[i4];
                        if (((Boolean) function2.invoke(obj, this.values[i4])).booleanValue()) {
                            Object objRemoveValueAt = removeValueAt(i4);
                            if (objRemoveValueAt == null) {
                                return;
                            }
                            this._size -= ((Number) this.sizeOf.invoke(obj, objRemoveValueAt)).intValue();
                            this.onEntryRemoved.invoke(obj, objRemoveValueAt, null, Boolean.FALSE);
                        } else {
                            continue;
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

    public final Object removeValueAt(int i) {
        this._count--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.keys[i] = null;
        Object[] objArr = this.values;
        Object obj = objArr[i];
        objArr[i] = null;
        long[] jArr2 = this.nodes;
        long j2 = jArr2[i];
        int i5 = (int) ((j2 >> 31) & 2147483647L);
        int i6 = (int) (j2 & 2147483647L);
        if (i5 != Integer.MAX_VALUE) {
            jArr2[i5] = (jArr2[i5] & (-2147483648L)) | (i6 & 2147483647L);
        } else {
            this.head = i6;
        }
        if (i6 != Integer.MAX_VALUE) {
            jArr2[i6] = ((i5 & 2147483647L) << 31) | (jArr2[i6] & (-4611686016279904257L));
        } else {
            this.tail = i5;
        }
        if (this.hand == i) {
            this.hand = i5;
        }
        jArr2[i] = 4611686018427387903L;
        return obj;
    }

    public final void set(Object obj, Object obj2) {
        put(obj, obj2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SieveCache[maxSize=");
        sb.append(this._maxSize);
        sb.append(", size=");
        sb.append(this._size);
        sb.append(", capacity=");
        sb.append(this._capacity);
        sb.append(", count=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this._count, ']');
    }

    public final void trimToSize(int i) {
        while (this._size > i && getCount() != 0) {
            long[] jArr = this.nodes;
            int i2 = this.hand;
            if (i2 == Integer.MAX_VALUE) {
                i2 = this.tail;
            }
            while (i2 != Integer.MAX_VALUE) {
                long j = jArr[i2];
                if (((int) ((j >> 62) & 1)) == 0) {
                    break;
                }
                int i3 = (int) (2147483647L & (j >> 31));
                jArr[i2] = 4611686018427387903L & j;
                i2 = i3 != Integer.MAX_VALUE ? i3 : this.tail;
            }
            int i4 = (int) (2147483647L & (jArr[i2] >> 31));
            if (i4 == Integer.MAX_VALUE) {
                i4 = Integer.MAX_VALUE;
            }
            this.hand = i4;
            if (i2 == Integer.MAX_VALUE) {
                return;
            }
            Object obj = this.keys[i2];
            Object objRemoveValueAt = removeValueAt(i2);
            if (objRemoveValueAt != null) {
                this._size -= ((Number) this.sizeOf.invoke(obj, objRemoveValueAt)).intValue();
                this.onEntryRemoved.invoke(obj, objRemoveValueAt, null, Boolean.TRUE);
            }
        }
    }

    public final void plusAssign(Pair<Object, Object>[] pairArr) {
        putAll(pairArr);
    }

    public final void plusAssign(Iterable<? extends Pair<Object, Object>> iterable) {
        putAll(iterable);
    }

    public final void plusAssign(Sequence sequence) {
        putAll(sequence);
    }

    public final void plusAssign(Map<Object, Object> map) {
        putAll(map);
    }

    public final void plusAssign(ScatterMap scatterMap) {
        putAll(scatterMap);
    }

    public final void plusAssign(SieveCache sieveCache) {
        putAll(sieveCache);
    }

    public final Object remove(Object obj) {
        Object objRemoveValueAt;
        int iFindKeyIndex = findKeyIndex(obj);
        if (iFindKeyIndex < 0 || (objRemoveValueAt = removeValueAt(iFindKeyIndex)) == null) {
            return null;
        }
        this._size -= ((Number) this.sizeOf.invoke(obj, objRemoveValueAt)).intValue();
        this.onEntryRemoved.invoke(obj, objRemoveValueAt, null, Boolean.FALSE);
        return objRemoveValueAt;
    }

    public final void minusAssign(Object[] objArr) {
        for (Object obj : objArr) {
            remove(obj);
        }
    }

    public final void minusAssign(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void minusAssign(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    public final void putAll(Iterable<? extends Pair<Object, Object>> iterable) {
        for (Pair<Object, Object> pair : iterable) {
            put(pair.component1(), pair.component2());
        }
    }

    public final void minusAssign(Object obj) {
        remove(obj);
    }

    public final void putAll(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            put(pair.component1(), pair.component2());
        }
    }

    public final void minusAssign(ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(objArr[i2]);
        }
    }

    public final void putAll(Map<Object, Object> map) {
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public final void putAll(Pair<Object, Object>[] pairArr) {
        for (Pair<Object, Object> pair : pairArr) {
            put(pair.component1(), pair.component2());
        }
    }

    public final void putAll(SieveCache sieveCache) {
        Object[] objArr = sieveCache.keys;
        Object[] objArr2 = sieveCache.values;
        long[] jArr = sieveCache.metadata;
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
                        int i4 = (i << 3) + i3;
                        put(objArr[i4], objArr2[i4]);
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
}
