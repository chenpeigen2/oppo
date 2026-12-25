package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MutableObjectIntMap extends ObjectIntMap {
    public int growthLimit;

    public MutableObjectIntMap(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.keys = ContainerHelpersKt.EMPTY_OBJECTS;
        this.values = IntSetKt.getEmptyIntArray();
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
        ArraysKt___ArraysJvmKt.fill(this.keys, (Object) null, 0, this._capacity);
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

    public final int findInsertIndex(Object obj) {
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        int i;
        int i2 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr4 = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr4[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr4[i9] >>> i10);
            long j5 = i5;
            int i11 = i5;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L);
            while (j7 != 0) {
                int iNumberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                int i12 = i2;
                if (Intrinsics.areEqual(this.keys[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j7 &= j7 - 1;
                i2 = i12;
            }
            int i13 = i2;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                long j8 = 255;
                if (this.growthLimit != 0 || ((this.metadata[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                } else {
                    int i14 = this._capacity;
                    if (i14 > 8) {
                        int i15 = 8;
                        if (Long.compareUnsigned(this._size * 32, i14 * 25) <= 0) {
                            long[] jArr5 = this.metadata;
                            int i16 = this._capacity;
                            Object[] objArr = this.keys;
                            int[] iArr = this.values;
                            j3 = 128;
                            int i17 = (i16 + 7) >> 3;
                            int i18 = 0;
                            while (i18 < i17) {
                                long j9 = j8;
                                long j10 = jArr5[i18] & (-9187201950435737472L);
                                jArr5[i18] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i18++;
                                i15 = i15;
                                j5 = j5;
                                j8 = j9;
                            }
                            j = j8;
                            j2 = j5;
                            int i19 = i15;
                            int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr5);
                            int i20 = lastIndex - 1;
                            long j11 = 72057594037927935L;
                            jArr5[i20] = (jArr5[i20] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[lastIndex] = jArr5[0];
                            int i21 = 0;
                            while (i21 != i16) {
                                int i22 = i21 >> 3;
                                int i23 = (i21 & 7) << 3;
                                long j12 = (jArr5[i22] >> i23) & j;
                                if (j12 != 128 && j12 == 254) {
                                    Object obj2 = objArr[i21];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i13;
                                    int i24 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                    int iFindFirstAvailableSlot2 = findFirstAvailableSlot(i24);
                                    int i25 = i24 & i16;
                                    long j13 = j11;
                                    if (((iFindFirstAvailableSlot2 - i25) & i16) / 8 == ((i21 - i25) & i16) / i19) {
                                        jArr5[i22] = ((r8 & 127) << i23) | (jArr5[i22] & (~(j << i23)));
                                        jArr5[ArraysKt___ArraysKt.getLastIndex(jArr5)] = (jArr5[0] & j13) | Long.MIN_VALUE;
                                        i21++;
                                        i19 = i19;
                                        j11 = j13;
                                    } else {
                                        int i26 = i19;
                                        int i27 = iFindFirstAvailableSlot2 >> 3;
                                        long j14 = jArr5[i27];
                                        int i28 = (iFindFirstAvailableSlot2 & 7) << 3;
                                        if (((j14 >> i28) & j) == 128) {
                                            jArr3 = jArr5;
                                            i = i16;
                                            jArr3[i27] = ((~(j << i28)) & j14) | ((r8 & 127) << i28);
                                            jArr3[i22] = (jArr3[i22] & (~(j << i23))) | (128 << i23);
                                            objArr[iFindFirstAvailableSlot2] = objArr[i21];
                                            objArr[i21] = null;
                                            iArr[iFindFirstAvailableSlot2] = iArr[i21];
                                            iArr[i21] = 0;
                                        } else {
                                            jArr3 = jArr5;
                                            i = i16;
                                            jArr3[i27] = ((r8 & 127) << i28) | ((~(j << i28)) & j14);
                                            Object obj3 = objArr[iFindFirstAvailableSlot2];
                                            objArr[iFindFirstAvailableSlot2] = objArr[i21];
                                            objArr[i21] = obj3;
                                            int i29 = iArr[iFindFirstAvailableSlot2];
                                            iArr[iFindFirstAvailableSlot2] = iArr[i21];
                                            iArr[i21] = i29;
                                            i21--;
                                        }
                                        jArr3[ArraysKt___ArraysKt.getLastIndex(jArr3)] = (jArr3[0] & j13) | Long.MIN_VALUE;
                                        i21++;
                                        jArr5 = jArr3;
                                        i19 = i26;
                                        j11 = j13;
                                        i16 = i;
                                    }
                                } else {
                                    i21++;
                                }
                            }
                            this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
                        }
                        iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                    }
                    j = 255;
                    j2 = j5;
                    j3 = 128;
                    int iNextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                    long[] jArr6 = this.metadata;
                    Object[] objArr2 = this.keys;
                    int[] iArr2 = this.values;
                    int i30 = this._capacity;
                    initializeStorage(iNextCapacity);
                    long[] jArr7 = this.metadata;
                    Object[] objArr3 = this.keys;
                    int[] iArr3 = this.values;
                    int i31 = this._capacity;
                    int i32 = 0;
                    while (i32 < i30) {
                        if (((jArr6[i32 >> 3] >> ((i32 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr2[i32];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i13;
                            int i33 = iHashCode3 ^ (iHashCode3 << 16);
                            int iFindFirstAvailableSlot3 = findFirstAvailableSlot(i33 >>> 7);
                            jArr = jArr7;
                            jArr2 = jArr6;
                            long j15 = i33 & 127;
                            int i34 = iFindFirstAvailableSlot3 >> 3;
                            int i35 = (iFindFirstAvailableSlot3 & 7) << 3;
                            long j16 = (jArr[i34] & (~(255 << i35))) | (j15 << i35);
                            jArr[i34] = j16;
                            jArr[(((iFindFirstAvailableSlot3 - 7) & i31) + (i31 & 7)) >> 3] = j16;
                            objArr3[iFindFirstAvailableSlot3] = obj4;
                            iArr3[iFindFirstAvailableSlot3] = iArr2[i32];
                        } else {
                            jArr = jArr7;
                            jArr2 = jArr6;
                        }
                        i32++;
                        jArr6 = jArr2;
                        jArr7 = jArr;
                    }
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                }
                this._size++;
                int i36 = this.growthLimit;
                long[] jArr8 = this.metadata;
                int i37 = iFindFirstAvailableSlot >> 3;
                long j17 = jArr8[i37];
                int i38 = (iFindFirstAvailableSlot & 7) << 3;
                this.growthLimit = i36 - (((j17 >> i38) & j) == j3 ? 1 : 0);
                int i39 = this._capacity;
                long j18 = (j17 & (~(j << i38))) | (j2 << i38);
                jArr8[i37] = j18;
                jArr8[(((iFindFirstAvailableSlot - 7) & i39) + (i39 & 7)) >> 3] = j18;
                return ~iFindFirstAvailableSlot;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = i13;
        }
    }

    public final int getOrPut(Object obj, Function0 function0) {
        int iFindInsertIndex = findInsertIndex(obj);
        if (iFindInsertIndex >= 0) {
            return this.values[iFindInsertIndex];
        }
        int iIntValue = ((Number) function0.invoke()).intValue();
        int i = ~iFindInsertIndex;
        this.keys[i] = obj;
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
        this.keys = new Object[iMax];
        this.values = new int[iMax];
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

    public final void plusAssign(ObjectIntMap objectIntMap) {
        putAll(objectIntMap);
    }

    public final void putAll(ObjectIntMap objectIntMap) {
        Object[] objArr = objectIntMap.keys;
        int[] iArr = objectIntMap.values;
        long[] jArr = objectIntMap.metadata;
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

    public final void remove(Object obj) {
        int iFindKeyIndex = findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            removeValueAt(iFindKeyIndex);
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
                        if (((Boolean) function2.invoke(this.keys[i4], Integer.valueOf(this.values[i4]))).booleanValue()) {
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
        this.keys[i] = null;
    }

    public final void set(int i, Object obj) {
        int iFindInsertIndex = findInsertIndex(obj);
        if (iFindInsertIndex < 0) {
            iFindInsertIndex = ~iFindInsertIndex;
        }
        this.keys[iFindInsertIndex] = obj;
        this.values[iFindInsertIndex] = i;
    }

    public /* synthetic */ MutableObjectIntMap() {
        this(6);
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

    public final void minusAssign(Object[] objArr) {
        for (Object obj : objArr) {
            remove(obj);
        }
    }
}
