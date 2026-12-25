package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableLongObjectMap extends LongObjectMap {
    public int growthLimit;

    public MutableLongObjectMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = LongSetKt.getEmptyLongArray();
        this.values = ContainerHelpersKt.EMPTY_OBJECTS;
        if (!(i >= 0)) {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        initializeStorage(ScatterMapKt.unloadedCapacity(i));
    }

    public final void clear() {
        this._size = 0;
        long[] jArr = this.metadata;
        if (jArr != ScatterMapKt.EmptyGroup) {
            ArraysKt___ArraysJvmKt.fill(jArr, -9187201950435737472L, 0, jArr.length);
            long[] jArr2 = this.metadata;
            int i = this._capacity;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        ArraysKt___ArraysJvmKt.fill(this.values, (Object) null, 0, this._capacity);
        this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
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

    public final int findInsertIndex(long j) {
        long j2;
        long j3;
        int i;
        int i2;
        long j4;
        long[] jArr;
        long[] jArr2;
        long j5;
        int i3;
        int i4;
        long[] jArr3;
        int i5 = -862048943;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this._capacity;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr4 = this.metadata;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            long j6 = ((jArr4[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr4[i12] >>> i13);
            long j7 = i8;
            int i15 = i11;
            int i16 = 0;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                int i17 = i5;
                if (this.keys[iNumberOfTrailingZeros] == j) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                i5 = i17;
            }
            int i18 = i5;
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                if (this.growthLimit != 0 || ((this.metadata[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j2 = 255;
                    j3 = j7;
                    i = 0;
                    i2 = 1;
                    j4 = 128;
                } else {
                    int i19 = this._capacity;
                    if (i19 > 8) {
                        j4 = 128;
                        if (Long.compareUnsigned(this._size * 32, i19 * 25) <= 0) {
                            long[] jArr5 = this.metadata;
                            int i20 = this._capacity;
                            long[] jArr6 = this.keys;
                            Object[] objArr = this.values;
                            int i21 = (i20 + 7) >> 3;
                            j2 = 255;
                            int i22 = 0;
                            while (i22 < i21) {
                                long j10 = jArr5[i22] & (-9187201950435737472L);
                                jArr5[i22] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i22++;
                                i14 = i14;
                                i16 = i16;
                                j7 = j7;
                            }
                            j3 = j7;
                            i = i16;
                            int i23 = i14;
                            char c = 7;
                            int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr5);
                            int i24 = lastIndex - 1;
                            long j11 = 72057594037927935L;
                            jArr5[i24] = (jArr5[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[lastIndex] = jArr5[i];
                            int i25 = i;
                            while (i25 != i20) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j12 = (jArr5[i26] >> i27) & 255;
                                if (j12 != 128 && j12 == 254) {
                                    int iHashCode2 = Long.hashCode(jArr6[i25]) * i18;
                                    int i28 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                    int iFindFirstAvailableSlot2 = findFirstAvailableSlot(i28);
                                    int i29 = i28 & i20;
                                    char c2 = c;
                                    if (((iFindFirstAvailableSlot2 - i29) & i20) / 8 == ((i25 - i29) & i20) / 8) {
                                        j5 = j11;
                                        jArr5[i26] = ((r9 & 127) << i27) | (jArr5[i26] & (~(255 << i27)));
                                        jArr5[ArraysKt___ArraysKt.getLastIndex(jArr5)] = (jArr5[i] & j5) | Long.MIN_VALUE;
                                        i25++;
                                        i23 = i23;
                                        c = c2;
                                    } else {
                                        int i30 = i23;
                                        j5 = j11;
                                        int i31 = iFindFirstAvailableSlot2 >> 3;
                                        long j13 = jArr5[i31];
                                        int i32 = (iFindFirstAvailableSlot2 & 7) << 3;
                                        if (((j13 >> i32) & 255) == 128) {
                                            i4 = i30;
                                            jArr3 = jArr5;
                                            i3 = i20;
                                            jArr3[i31] = (j13 & (~(255 << i32))) | ((r9 & 127) << i32);
                                            jArr3[i26] = (jArr3[i26] & (~(255 << i27))) | (128 << i27);
                                            jArr6[iFindFirstAvailableSlot2] = jArr6[i25];
                                            jArr6[i25] = 0;
                                            objArr[iFindFirstAvailableSlot2] = objArr[i25];
                                            objArr[i25] = null;
                                        } else {
                                            i3 = i20;
                                            i4 = i30;
                                            jArr3 = jArr5;
                                            jArr3[i31] = ((r9 & 127) << i32) | (j13 & (~(255 << i32)));
                                            long j14 = jArr6[iFindFirstAvailableSlot2];
                                            jArr6[iFindFirstAvailableSlot2] = jArr6[i25];
                                            jArr6[i25] = j14;
                                            Object obj = objArr[iFindFirstAvailableSlot2];
                                            objArr[iFindFirstAvailableSlot2] = objArr[i25];
                                            objArr[i25] = obj;
                                            i25--;
                                        }
                                        jArr3[ArraysKt___ArraysKt.getLastIndex(jArr3)] = (jArr3[i] & j5) | Long.MIN_VALUE;
                                        i25++;
                                        jArr5 = jArr3;
                                        i23 = i4;
                                        c = c2;
                                        i20 = i3;
                                    }
                                    j11 = j5;
                                } else {
                                    i25++;
                                }
                            }
                            i2 = i23;
                            this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
                        }
                        iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                    } else {
                        j4 = 128;
                    }
                    j2 = 255;
                    j3 = j7;
                    i = 0;
                    i2 = 1;
                    int iNextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                    long[] jArr7 = this.metadata;
                    long[] jArr8 = this.keys;
                    Object[] objArr2 = this.values;
                    int i33 = this._capacity;
                    initializeStorage(iNextCapacity);
                    long[] jArr9 = this.metadata;
                    long[] jArr10 = this.keys;
                    Object[] objArr3 = this.values;
                    int i34 = this._capacity;
                    int i35 = 0;
                    while (i35 < i33) {
                        if (((jArr7[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < j4) {
                            long j15 = jArr8[i35];
                            int iHashCode3 = Long.hashCode(j15) * i18;
                            int i36 = iHashCode3 ^ (iHashCode3 << 16);
                            int iFindFirstAvailableSlot3 = findFirstAvailableSlot(i36 >>> 7);
                            jArr = jArr9;
                            jArr2 = jArr7;
                            long j16 = i36 & 127;
                            int i37 = iFindFirstAvailableSlot3 >> 3;
                            int i38 = (iFindFirstAvailableSlot3 & 7) << 3;
                            long j17 = (jArr[i37] & (~(255 << i38))) | (j16 << i38);
                            jArr[i37] = j17;
                            jArr[(((iFindFirstAvailableSlot3 - 7) & i34) + (i34 & 7)) >> 3] = j17;
                            jArr10[iFindFirstAvailableSlot3] = j15;
                            objArr3[iFindFirstAvailableSlot3] = objArr2[i35];
                        } else {
                            jArr = jArr9;
                            jArr2 = jArr7;
                        }
                        i35++;
                        jArr7 = jArr2;
                        jArr9 = jArr;
                    }
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                }
                this._size++;
                int i39 = this.growthLimit;
                long[] jArr11 = this.metadata;
                int i40 = iFindFirstAvailableSlot >> 3;
                long j18 = jArr11[i40];
                int i41 = (iFindFirstAvailableSlot & 7) << 3;
                if (((j18 >> i41) & j2) != j4) {
                    i2 = i;
                }
                this.growthLimit = i39 - i2;
                int i42 = this._capacity;
                long j19 = (j18 & (~(j2 << i41))) | (j3 << i41);
                jArr11[i40] = j19;
                jArr11[(((iFindFirstAvailableSlot - 7) & i42) + (i42 & 7)) >> 3] = j19;
                return ~iFindFirstAvailableSlot;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i5 = i18;
        }
    }

    public final Object getOrPut(long j, Function0 function0) {
        int iFindInsertIndex = findInsertIndex(j);
        if (iFindInsertIndex < 0) {
            Object objInvoke = function0.invoke();
            int i = ~iFindInsertIndex;
            this.keys[i] = j;
            this.values[i] = objInvoke;
            return objInvoke;
        }
        Object obj = this.values[iFindInsertIndex];
        if (obj != null) {
            return obj;
        }
        Object objInvoke2 = function0.invoke();
        this.keys[iFindInsertIndex] = j;
        this.values[iFindInsertIndex] = objInvoke2;
        return objInvoke2;
    }

    public final void initializeStorage(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, ScatterMapKt.normalizeCapacity(i)) : 0;
        this._capacity = iMax;
        if (iMax == 0) {
            jArr = ScatterMapKt.EmptyGroup;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            ArraysKt___ArraysJvmKt.fill(jArr2, -9187201950435737472L, 0, i2);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
        this.keys = new long[iMax];
        this.values = new Object[iMax];
    }

    public final void minusAssign(LongSet longSet) {
        long[] jArr = longSet.elements;
        long[] jArr2 = longSet.metadata;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        remove(jArr[(i << 3) + i3]);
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

    public final void plusAssign(LongObjectMap longObjectMap) {
        putAll(longObjectMap);
    }

    public final Object put(long j, Object obj) {
        int iFindInsertIndex = findInsertIndex(j);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        Object[] objArr = this.values;
        Object obj2 = objArr[iFindInsertIndex];
        this.keys[iFindInsertIndex] = j;
        objArr[iFindInsertIndex] = obj;
        return obj2;
    }

    public final void putAll(LongObjectMap longObjectMap) {
        long[] jArr = longObjectMap.keys;
        Object[] objArr = longObjectMap.values;
        long[] jArr2 = longObjectMap.metadata;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        set(jArr[i4], objArr[i4]);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0062, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(long r14) {
        /*
            r13 = this;
            int r0 = java.lang.Long.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13._capacity
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.metadata
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5b
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            long[] r11 = r13.keys
            r11 = r11[r10]
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 != 0) goto L55
            goto L65
        L55:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L5b:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6e
            r10 = -1
        L65:
            if (r10 < 0) goto L6c
            java.lang.Object r13 = r13.removeValueAt(r10)
            return r13
        L6c:
            r13 = 0
            return r13
        L6e:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableLongObjectMap.remove(long):java.lang.Object");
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
                        if (((Boolean) function2.invoke(Long.valueOf(this.keys[i4]), this.values[i4])).booleanValue()) {
                            removeValueAt(i4);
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
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        Object[] objArr = this.values;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final void set(long j, Object obj) {
        int iFindInsertIndex = findInsertIndex(j);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        this.keys[iFindInsertIndex] = j;
        this.values[iFindInsertIndex] = obj;
    }

    public /* synthetic */ MutableLongObjectMap() {
        this(6);
    }

    public final void minusAssign(long[] jArr) {
        for (long j : jArr) {
            remove(j);
        }
    }

    public final void minusAssign(LongList longList) {
        long[] jArr = longList.content;
        int i = longList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(jArr[i2]);
        }
    }
}
