package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableLongIntMap extends LongIntMap {
    public int growthLimit;

    public MutableLongIntMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = LongSetKt.getEmptyLongArray();
        this.values = IntSetKt.getEmptyIntArray();
        if (!(i >= 0)) {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        initializeStorage(ScatterMapKt.unloadedCapacity(i));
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
                            int[] iArr = this.values;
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
                                            iArr[iFindFirstAvailableSlot2] = iArr[i25];
                                            iArr[i25] = i;
                                        } else {
                                            i3 = i20;
                                            i4 = i30;
                                            jArr3 = jArr5;
                                            jArr3[i31] = ((r9 & 127) << i32) | (j13 & (~(255 << i32)));
                                            long j14 = jArr6[iFindFirstAvailableSlot2];
                                            jArr6[iFindFirstAvailableSlot2] = jArr6[i25];
                                            jArr6[i25] = j14;
                                            int i33 = iArr[iFindFirstAvailableSlot2];
                                            iArr[iFindFirstAvailableSlot2] = iArr[i25];
                                            iArr[i25] = i33;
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
                    int[] iArr2 = this.values;
                    int i34 = this._capacity;
                    initializeStorage(iNextCapacity);
                    long[] jArr9 = this.metadata;
                    long[] jArr10 = this.keys;
                    int[] iArr3 = this.values;
                    int i35 = this._capacity;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr7[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j4) {
                            long j15 = jArr8[i36];
                            int iHashCode3 = Long.hashCode(j15) * i18;
                            int i37 = iHashCode3 ^ (iHashCode3 << 16);
                            int iFindFirstAvailableSlot3 = findFirstAvailableSlot(i37 >>> 7);
                            jArr = jArr9;
                            jArr2 = jArr7;
                            long j16 = i37 & 127;
                            int i38 = iFindFirstAvailableSlot3 >> 3;
                            int i39 = (iFindFirstAvailableSlot3 & 7) << 3;
                            long j17 = (jArr[i38] & (~(255 << i39))) | (j16 << i39);
                            jArr[i38] = j17;
                            jArr[(((iFindFirstAvailableSlot3 - 7) & i35) + (i35 & 7)) >> 3] = j17;
                            jArr10[iFindFirstAvailableSlot3] = j15;
                            iArr3[iFindFirstAvailableSlot3] = iArr2[i36];
                        } else {
                            jArr = jArr9;
                            jArr2 = jArr7;
                        }
                        i36++;
                        jArr7 = jArr2;
                        jArr9 = jArr;
                    }
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i7);
                }
                this._size++;
                int i40 = this.growthLimit;
                long[] jArr11 = this.metadata;
                int i41 = iFindFirstAvailableSlot >> 3;
                long j18 = jArr11[i41];
                int i42 = (iFindFirstAvailableSlot & 7) << 3;
                if (((j18 >> i42) & j2) != j4) {
                    i2 = i;
                }
                this.growthLimit = i40 - i2;
                int i43 = this._capacity;
                long j19 = (j18 & (~(j2 << i42))) | (j3 << i42);
                jArr11[i41] = j19;
                jArr11[(((iFindFirstAvailableSlot - 7) & i43) + (i43 & 7)) >> 3] = j19;
                return ~iFindFirstAvailableSlot;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            i5 = i18;
        }
    }

    public final int getOrPut(long j, Function0 function0) {
        int iFindInsertIndex = findInsertIndex(j);
        if (iFindInsertIndex >= 0) {
            return this.values[iFindInsertIndex];
        }
        int iIntValue = ((Number) function0.invoke()).intValue();
        int i = ~iFindInsertIndex;
        this.keys[i] = j;
        this.values[i] = iIntValue;
        return iIntValue;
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
        this.values = new int[iMax];
    }

    public final void minusAssign(LongSet longSet) {
        int iFindKeyIndex;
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
                    if ((255 & j) < 128 && (iFindKeyIndex = findKeyIndex(jArr[(i << 3) + i3])) >= 0) {
                        removeValueAt(iFindKeyIndex);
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

    public final void plusAssign(LongIntMap longIntMap) {
        putAll(longIntMap);
    }

    public final void putAll(LongIntMap longIntMap) {
        long[] jArr = longIntMap.keys;
        int[] iArr = longIntMap.values;
        long[] jArr2 = longIntMap.metadata;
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
                        set(iArr[i4], jArr[i4]);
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
                        if (((Boolean) function2.invoke(Long.valueOf(this.keys[i4]), Integer.valueOf(this.values[i4]))).booleanValue()) {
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

    public final void removeValueAt(int i) {
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    public final void set(int i, long j) {
        int iFindInsertIndex = findInsertIndex(j);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        this.keys[iFindInsertIndex] = j;
        this.values[iFindInsertIndex] = i;
    }

    public /* synthetic */ MutableLongIntMap() {
        this(6);
    }

    public final void minusAssign(long[] jArr) {
        for (long j : jArr) {
            int iFindKeyIndex = findKeyIndex(j);
            if (iFindKeyIndex >= 0) {
                removeValueAt(iFindKeyIndex);
            }
        }
    }

    public final void minusAssign(LongList longList) {
        long[] jArr = longList.content;
        int i = longList._size;
        for (int i2 = 0; i2 < i; i2++) {
            int iFindKeyIndex = findKeyIndex(jArr[i2]);
            if (iFindKeyIndex >= 0) {
                removeValueAt(iFindKeyIndex);
            }
        }
    }
}
