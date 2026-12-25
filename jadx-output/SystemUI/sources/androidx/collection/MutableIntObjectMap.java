package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableIntObjectMap extends IntObjectMap {
    public int growthLimit;

    public MutableIntObjectMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = IntSetKt.getEmptyIntArray();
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

    public final int findInsertIndex(int i) {
        long j;
        long j2;
        int i2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        int i3;
        int i4;
        int i5 = -862048943;
        int iHashCode = Integer.hashCode(i) * (-862048943);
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
            long j4 = ((jArr4[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr4[i12] >>> i13);
            long j5 = i8;
            int i15 = i11;
            int i16 = 0;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j7) >> 3)) & i9;
                int i17 = i5;
                int i18 = i16;
                if (this.keys[iNumberOfTrailingZeros] == i) {
                    return iNumberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i5 = i17;
                i16 = i18;
            }
            int i19 = i5;
            int i20 = i16;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                long j8 = 255;
                if (this.growthLimit != 0 || ((this.metadata[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i21 = this._capacity;
                    if (i21 > 8) {
                        j3 = 128;
                        if (Long.compareUnsigned(this._size * 32, i21 * 25) <= 0) {
                            long[] jArr5 = this.metadata;
                            int i22 = this._capacity;
                            int[] iArr = this.keys;
                            Object[] objArr = this.values;
                            int i23 = (i22 + 7) >> 3;
                            int i24 = i20;
                            while (i24 < i23) {
                                long j9 = j8;
                                long j10 = jArr5[i24] & (-9187201950435737472L);
                                jArr5[i24] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i24++;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr5);
                            int i25 = lastIndex - 1;
                            long j11 = 72057594037927935L;
                            jArr5[i25] = (jArr5[i25] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[lastIndex] = jArr5[i20];
                            int i26 = i20;
                            while (i26 != i22) {
                                int i27 = i26 >> 3;
                                int i28 = (i26 & 7) << 3;
                                long j12 = (jArr5[i27] >> i28) & j;
                                if (j12 != 128 && j12 == 254) {
                                    int iHashCode2 = Integer.hashCode(iArr[i26]) * i19;
                                    int i29 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                    int iFindFirstAvailableSlot2 = findFirstAvailableSlot(i29);
                                    int i30 = i29 & i22;
                                    if (((iFindFirstAvailableSlot2 - i30) & i22) / 8 == ((i26 - i30) & i22) / 8) {
                                        long j13 = j11;
                                        jArr5[i27] = ((r8 & 127) << i28) | ((~(j << i28)) & jArr5[i27]);
                                        jArr5[ArraysKt___ArraysKt.getLastIndex(jArr5)] = (jArr5[i20] & j13) | Long.MIN_VALUE;
                                        i26++;
                                        j11 = j13;
                                    } else {
                                        long j14 = j11;
                                        int i31 = iFindFirstAvailableSlot2 >> 3;
                                        long j15 = jArr5[i31];
                                        int i32 = (iFindFirstAvailableSlot2 & 7) << 3;
                                        if (((j15 >> i32) & j) == 128) {
                                            i4 = i14;
                                            jArr3 = jArr5;
                                            i3 = i22;
                                            jArr3[i31] = ((~(j << i32)) & j15) | ((r8 & 127) << i32);
                                            jArr3[i27] = (jArr3[i27] & (~(j << i28))) | (128 << i28);
                                            iArr[iFindFirstAvailableSlot2] = iArr[i26];
                                            iArr[i26] = i20;
                                            objArr[iFindFirstAvailableSlot2] = objArr[i26];
                                            objArr[i26] = null;
                                        } else {
                                            jArr3 = jArr5;
                                            i3 = i22;
                                            i4 = i14;
                                            jArr3[i31] = ((r8 & 127) << i32) | ((~(j << i32)) & j15);
                                            int i33 = iArr[iFindFirstAvailableSlot2];
                                            iArr[iFindFirstAvailableSlot2] = iArr[i26];
                                            iArr[i26] = i33;
                                            Object obj = objArr[iFindFirstAvailableSlot2];
                                            objArr[iFindFirstAvailableSlot2] = objArr[i26];
                                            objArr[i26] = obj;
                                            i26--;
                                        }
                                        jArr3[ArraysKt___ArraysKt.getLastIndex(jArr3)] = (jArr3[i20] & j14) | Long.MIN_VALUE;
                                        i26++;
                                        j11 = j14;
                                        i14 = i4;
                                        jArr5 = jArr3;
                                        i22 = i3;
                                    }
                                } else {
                                    i26++;
                                }
                            }
                            i2 = i14;
                            this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
                        }
                        iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                    } else {
                        j3 = 128;
                    }
                    j = 255;
                    j2 = j5;
                    i2 = 1;
                    int iNextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                    long[] jArr6 = this.metadata;
                    int[] iArr2 = this.keys;
                    Object[] objArr2 = this.values;
                    int i34 = this._capacity;
                    initializeStorage(iNextCapacity);
                    long[] jArr7 = this.metadata;
                    int[] iArr3 = this.keys;
                    Object[] objArr3 = this.values;
                    int i35 = this._capacity;
                    int i36 = i20;
                    while (i36 < i34) {
                        if (((jArr6[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j3) {
                            int i37 = iArr2[i36];
                            int iHashCode3 = Integer.hashCode(i37) * i19;
                            int i38 = iHashCode3 ^ (iHashCode3 << 16);
                            int iFindFirstAvailableSlot3 = findFirstAvailableSlot(i38 >>> 7);
                            long j16 = i38 & 127;
                            int i39 = iFindFirstAvailableSlot3 >> 3;
                            int i40 = (iFindFirstAvailableSlot3 & 7) << 3;
                            jArr = jArr7;
                            jArr2 = jArr6;
                            long j17 = (jArr7[i39] & (~(255 << i40))) | (j16 << i40);
                            jArr[i39] = j17;
                            jArr[(((iFindFirstAvailableSlot3 - 7) & i35) + (i35 & 7)) >> 3] = j17;
                            iArr3[iFindFirstAvailableSlot3] = i37;
                            objArr3[iFindFirstAvailableSlot3] = objArr2[i36];
                        } else {
                            jArr = jArr7;
                            jArr2 = jArr6;
                        }
                        i36++;
                        jArr6 = jArr2;
                        jArr7 = jArr;
                    }
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                }
                this._size++;
                int i41 = this.growthLimit;
                long[] jArr8 = this.metadata;
                int i42 = iFindFirstAvailableSlot >> 3;
                long j18 = jArr8[i42];
                int i43 = (iFindFirstAvailableSlot & 7) << 3;
                if (((j18 >> i43) & j) != j3) {
                    i2 = i20;
                }
                this.growthLimit = i41 - i2;
                int i44 = this._capacity;
                long j19 = (j18 & (~(j << i43))) | (j2 << i43);
                jArr8[i42] = j19;
                jArr8[(((iFindFirstAvailableSlot - 7) & i44) + (i44 & 7)) >> 3] = j19;
                return ~iFindFirstAvailableSlot;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i5 = i19;
        }
    }

    public final Object getOrPut(int i, Function0 function0) {
        int iFindInsertIndex = findInsertIndex(i);
        if (iFindInsertIndex < 0) {
            Object objInvoke = function0.invoke();
            int i2 = ~iFindInsertIndex;
            this.keys[i2] = i;
            this.values[i2] = objInvoke;
            return objInvoke;
        }
        Object obj = this.values[iFindInsertIndex];
        if (obj != null) {
            return obj;
        }
        Object objInvoke2 = function0.invoke();
        this.keys[iFindInsertIndex] = i;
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
        this.keys = new int[iMax];
        this.values = new Object[iMax];
    }

    public final void minusAssign(IntSet intSet) {
        int[] iArr = intSet.elements;
        long[] jArr = intSet.metadata;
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
                        remove(iArr[(i << 3) + i3]);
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

    public final void plusAssign(IntObjectMap intObjectMap) {
        putAll(intObjectMap);
    }

    public final Object put(int i, Object obj) {
        int iFindInsertIndex = findInsertIndex(i);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        Object[] objArr = this.values;
        Object obj2 = objArr[iFindInsertIndex];
        this.keys[iFindInsertIndex] = i;
        objArr[iFindInsertIndex] = obj;
        return obj2;
    }

    public final void putAll(IntObjectMap intObjectMap) {
        int[] iArr = intObjectMap.keys;
        Object[] objArr = intObjectMap.values;
        long[] jArr = intObjectMap.metadata;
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
                        set(iArr[i4], objArr[i4]);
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

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0060, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0062, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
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
            if (r12 == 0) goto L59
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.keys
            r11 = r11[r10]
            if (r11 != r14) goto L53
            goto L63
        L53:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L59:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6c
            r10 = -1
        L63:
            if (r10 < 0) goto L6a
            java.lang.Object r13 = r13.removeValueAt(r10)
            return r13
        L6a:
            r13 = 0
            return r13
        L6c:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableIntObjectMap.remove(int):java.lang.Object");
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
                        if (((Boolean) function2.invoke(Integer.valueOf(this.keys[i4]), this.values[i4])).booleanValue()) {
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

    public final void set(int i, Object obj) {
        int iFindInsertIndex = findInsertIndex(i);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        this.keys[iFindInsertIndex] = i;
        this.values[iFindInsertIndex] = obj;
    }

    public /* synthetic */ MutableIntObjectMap(Object obj) {
        this(6);
    }

    public final void minusAssign(int[] iArr) {
        for (int i : iArr) {
            remove(i);
        }
    }

    public final void minusAssign(IntList intList) {
        int[] iArr = intList.content;
        int i = intList._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(iArr[i2]);
        }
    }
}
