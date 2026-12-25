package androidx.collection;

import androidx.collection.internal.ContainerHelpersKt;
import androidx.collection.internal.RuntimeHelpersKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MutableOrderedScatterSet extends OrderedScatterSet {
    public int growthLimit;

    public MutableOrderedScatterSet(int i) {
        this.metadata = ScatterMapKt.EmptyGroup;
        this.elements = ContainerHelpersKt.EMPTY_OBJECTS;
        this.nodes = SieveCacheKt.getEmptyNodes();
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
        if (!(i >= 0)) {
            RuntimeHelpersKt.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        initializeStorage(ScatterMapKt.unloadedCapacity(i));
    }

    public final boolean add(Object obj) {
        int size = getSize();
        int iFindAbsoluteInsertIndex = findAbsoluteInsertIndex(obj);
        this.elements[iFindAbsoluteInsertIndex] = obj;
        long[] jArr = this.nodes;
        int i = this.head;
        jArr[iFindAbsoluteInsertIndex] = (i & 2147483647L) | 4611686016279904256L;
        if (i != Integer.MAX_VALUE) {
            jArr[i] = ((iFindAbsoluteInsertIndex & 2147483647L) << 31) | (jArr[i] & (-4611686016279904257L));
        }
        this.head = iFindAbsoluteInsertIndex;
        if (this.tail == Integer.MAX_VALUE) {
            this.tail = iFindAbsoluteInsertIndex;
        }
        return getSize() != size;
    }

    public final boolean addAll(Object[] objArr) {
        int size = getSize();
        plusAssign(objArr);
        return size != getSize();
    }

    public final Set<Object> asMutableSet() {
        return new MutableOrderedSetWrapper(this);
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
        ArraysKt___ArraysJvmKt.fill(this.elements, (Object) null, 0, this._capacity);
        long[] jArr3 = this.nodes;
        ArraysKt___ArraysJvmKt.fill(jArr3, 4611686018427387903L, 0, jArr3.length);
        this.head = Integer.MAX_VALUE;
        this.tail = Integer.MAX_VALUE;
        this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
    }

    public final int findAbsoluteInsertIndex(Object obj) {
        int i;
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i2 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = iHashCode ^ (iHashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this._capacity;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j5 = ((jArr3[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[i9] >>> i10);
            long j6 = i5;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j8) >> 3) + i7) & i6;
                int i11 = i2;
                if (Intrinsics.areEqual(this.elements[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j8 &= j8 - 1;
                i2 = i11;
            }
            int i12 = i2;
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                long j9 = 255;
                if (this.growthLimit != 0 || ((this.metadata[iFindFirstAvailableSlot >> 3] >> ((iFindFirstAvailableSlot & 7) << 3)) & 255) == 254) {
                    i = 0;
                    j = j6;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i13 = this._capacity;
                    if (i13 > 8) {
                        c = 31;
                        j3 = 128;
                        if (Long.compareUnsigned(this._size * 32, i13 * 25) <= 0) {
                            long[] jArr4 = this.metadata;
                            if (jArr4 == null) {
                                i = 0;
                                j = j6;
                                j2 = 255;
                            } else {
                                int i14 = this._capacity;
                                Object[] objArr = this.elements;
                                long[] jArr5 = this.nodes;
                                long[] jArr6 = new long[i14];
                                ArraysKt___ArraysJvmKt.fill(jArr6, 9223372034707292159L, 0, i14);
                                i = 0;
                                int i15 = (i14 + 7) >> 3;
                                int i16 = 0;
                                while (i16 < i15) {
                                    long j10 = j9;
                                    long j11 = jArr4[i16] & (-9187201950435737472L);
                                    int i17 = i16;
                                    jArr4[i17] = ((~j11) + (j11 >>> 7)) & (-72340172838076674L);
                                    i16 = i17 + 1;
                                    j9 = j10;
                                }
                                j2 = j9;
                                int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr4);
                                int i18 = lastIndex - 1;
                                jArr4[i18] = (jArr4[i18] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[lastIndex] = jArr4[0];
                                int i19 = 0;
                                while (i19 != i14) {
                                    int i20 = i19 >> 3;
                                    int i21 = (i19 & 7) << 3;
                                    long j12 = (jArr4[i20] >> i21) & j2;
                                    if (j12 != 128 && j12 == 254) {
                                        Object obj2 = objArr[i19];
                                        int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i12;
                                        int i22 = (iHashCode2 ^ (iHashCode2 << 16)) >>> 7;
                                        int iFindFirstAvailableSlot2 = findFirstAvailableSlot(i22);
                                        int i23 = i22 & i14;
                                        if (((iFindFirstAvailableSlot2 - i23) & i14) / 8 == ((i19 - i23) & i14) / 8) {
                                            int i24 = i14;
                                            Object[] objArr2 = objArr;
                                            jArr4[i20] = (jArr4[i20] & (~(j2 << i21))) | ((r17 & 127) << i21);
                                            if (jArr6[i19] == 9223372034707292159L) {
                                                long j13 = i19;
                                                jArr6[i19] = j13 | (j13 << 32);
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i19++;
                                            i14 = i24;
                                            objArr = objArr2;
                                        } else {
                                            int i25 = i14;
                                            Object[] objArr3 = objArr;
                                            int i26 = iFindFirstAvailableSlot2 >> 3;
                                            long j14 = jArr4[i26];
                                            int i27 = (iFindFirstAvailableSlot2 & 7) << 3;
                                            if (((j14 >> i27) & j2) == 128) {
                                                jArr4[i26] = (j14 & (~(j2 << i27))) | ((r17 & 127) << i27);
                                                jArr4[i20] = (jArr4[i20] & (~(j2 << i21))) | (128 << i21);
                                                objArr3[iFindFirstAvailableSlot2] = objArr3[i19];
                                                objArr3[i19] = null;
                                                jArr5[iFindFirstAvailableSlot2] = jArr5[i19];
                                                jArr5[i19] = 4611686018427387903L;
                                                int i28 = (int) ((jArr6[i19] >> 32) & 4294967295L);
                                                if (i28 != Integer.MAX_VALUE) {
                                                    j4 = j6;
                                                    jArr6[i28] = iFindFirstAvailableSlot2 | (jArr6[i28] & (-4294967296L));
                                                    jArr6[i19] = (jArr6[i19] & 4294967295L) | (-4294967296L);
                                                } else {
                                                    j4 = j6;
                                                    jArr6[i19] = 9223372032559808512L | iFindFirstAvailableSlot2;
                                                }
                                                jArr6[iFindFirstAvailableSlot2] = (i19 << 32) | 2147483647L;
                                            } else {
                                                j4 = j6;
                                                jArr4[i26] = ((r17 & 127) << i27) | (j14 & (~(j2 << i27)));
                                                Object obj3 = objArr3[iFindFirstAvailableSlot2];
                                                objArr3[iFindFirstAvailableSlot2] = objArr3[i19];
                                                objArr3[i19] = obj3;
                                                long j15 = jArr5[iFindFirstAvailableSlot2];
                                                jArr5[iFindFirstAvailableSlot2] = jArr5[i19];
                                                jArr5[i19] = j15;
                                                int i29 = (int) ((jArr6[i19] >> 32) & 4294967295L);
                                                if (i29 != Integer.MAX_VALUE) {
                                                    long j16 = iFindFirstAvailableSlot2;
                                                    jArr6[i29] = (jArr6[i29] & (-4294967296L)) | j16;
                                                    jArr6[i19] = (jArr6[i19] & 4294967295L) | (j16 << 32);
                                                } else {
                                                    long j17 = iFindFirstAvailableSlot2;
                                                    jArr6[i19] = j17 | (j17 << 32);
                                                    i29 = i19;
                                                }
                                                jArr6[iFindFirstAvailableSlot2] = (i29 << 32) | i19;
                                                i19--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i19++;
                                            i14 = i25;
                                            objArr = objArr3;
                                            j6 = j4;
                                        }
                                    } else {
                                        i19++;
                                    }
                                }
                                j = j6;
                                this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
                                long[] jArr7 = this.nodes;
                                int length = jArr7.length;
                                for (int i30 = 0; i30 < length; i30++) {
                                    long j18 = jArr7[i30];
                                    jArr7[i30] = (((j18 & (-4611686018427387904L)) | (((int) ((j18 >> 31) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r4] & 4294967295L))) << 31) | (((int) (j18 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (jArr6[r6] & 4294967295L));
                                }
                                int i31 = this.head;
                                if (i31 != Integer.MAX_VALUE) {
                                    this.head = (int) (jArr6[i31] & 4294967295L);
                                }
                                int i32 = this.tail;
                                if (i32 != Integer.MAX_VALUE) {
                                    this.tail = (int) (jArr6[i32] & 4294967295L);
                                }
                            }
                        }
                        iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                    } else {
                        c = 31;
                        j3 = 128;
                    }
                    i = 0;
                    j = j6;
                    j2 = 255;
                    int iNextCapacity = ScatterMapKt.nextCapacity(this._capacity);
                    long[] jArr8 = this.metadata;
                    Object[] objArr4 = this.elements;
                    long[] jArr9 = this.nodes;
                    int i33 = this._capacity;
                    int[] iArr = new int[i33];
                    initializeStorage(iNextCapacity);
                    long[] jArr10 = this.metadata;
                    Object[] objArr5 = this.elements;
                    long[] jArr11 = this.nodes;
                    int i34 = this._capacity;
                    int i35 = 0;
                    while (i35 < i33) {
                        if (((jArr8[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < j3) {
                            Object obj4 = objArr4[i35];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i12;
                            int i36 = iHashCode3 ^ (iHashCode3 << 16);
                            int iFindFirstAvailableSlot3 = findFirstAvailableSlot(i36 >>> 7);
                            jArr = jArr10;
                            jArr2 = jArr8;
                            long j19 = i36 & 127;
                            int i37 = iFindFirstAvailableSlot3 >> 3;
                            int i38 = (iFindFirstAvailableSlot3 & 7) << 3;
                            long j20 = (jArr[i37] & (~(255 << i38))) | (j19 << i38);
                            jArr[i37] = j20;
                            jArr[(((iFindFirstAvailableSlot3 - 7) & i34) + (i34 & 7)) >> 3] = j20;
                            objArr5[iFindFirstAvailableSlot3] = obj4;
                            jArr11[iFindFirstAvailableSlot3] = jArr9[i35];
                            iArr[i35] = iFindFirstAvailableSlot3;
                        } else {
                            jArr = jArr10;
                            jArr2 = jArr8;
                        }
                        i35++;
                        jArr8 = jArr2;
                        jArr10 = jArr;
                    }
                    long[] jArr12 = this.nodes;
                    int length2 = jArr12.length;
                    for (int i39 = 0; i39 < length2; i39++) {
                        long j21 = jArr12[i39];
                        jArr12[i39] = (((j21 & (-4611686018427387904L)) | (((int) ((j21 >> c) & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r4])) << c) | (((int) (j21 & 2147483647L)) == Integer.MAX_VALUE ? Integer.MAX_VALUE : iArr[r6]);
                    }
                    int i40 = this.head;
                    if (i40 != Integer.MAX_VALUE) {
                        this.head = iArr[i40];
                    }
                    int i41 = this.tail;
                    if (i41 != Integer.MAX_VALUE) {
                        this.tail = iArr[i41];
                    }
                    iFindFirstAvailableSlot = findFirstAvailableSlot(i4);
                }
                this._size++;
                int i42 = this.growthLimit;
                long[] jArr13 = this.metadata;
                int i43 = iFindFirstAvailableSlot >> 3;
                long j22 = jArr13[i43];
                int i44 = (iFindFirstAvailableSlot & 7) << 3;
                if (((j22 >> i44) & j2) == j3) {
                    i = 1;
                }
                this.growthLimit = i42 - i;
                int i45 = this._capacity;
                long j23 = (j22 & (~(j2 << i44))) | (j << i44);
                jArr13[i43] = j23;
                jArr13[(((iFindFirstAvailableSlot - 7) & i45) + (i45 & 7)) >> 3] = j23;
                return iFindFirstAvailableSlot;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i2 = i12;
        }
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
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.growthLimit = ScatterMapKt.loadedCapacity(getCapacity()) - this._size;
        this.elements = iMax == 0 ? ContainerHelpersKt.EMPTY_OBJECTS : new Object[iMax];
        if (iMax == 0) {
            emptyNodes = SieveCacheKt.getEmptyNodes();
        } else {
            long[] jArr3 = new long[iMax];
            ArraysKt___ArraysJvmKt.fill(jArr3, 4611686018427387903L, 0, iMax);
            emptyNodes = jArr3;
        }
        this.nodes = emptyNodes;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void minusAssign(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13._capacity
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.metadata
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L42:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L61
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.elements
            r11 = r11[r10]
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 == 0) goto L5b
            goto L6b
        L5b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L42
        L61:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L71
            r10 = -1
        L6b:
            if (r10 < 0) goto L70
            r13.removeElementAt(r10)
        L70:
            return
        L71:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableOrderedScatterSet.minusAssign(java.lang.Object):void");
    }

    public final void plusAssign(ScatterSet scatterSet) {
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
                        plusAssign(objArr[(i << 3) + i3]);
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

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean remove(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0._capacity
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.metadata
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L47:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.elements
            r15 = r15[r11]
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r15 == 0) goto L60
            goto L70
        L60:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L47
        L66:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L79
            r11 = -1
        L70:
            if (r11 < 0) goto L73
            r2 = r12
        L73:
            if (r2 == 0) goto L78
            r0.removeElementAt(r11)
        L78:
            return r2
        L79:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableOrderedScatterSet.remove(java.lang.Object):boolean");
    }

    public final boolean removeAll(Object[] objArr) {
        int size = getSize();
        minusAssign(objArr);
        return size != getSize();
    }

    public final void removeElementAt(int i) {
        this._size--;
        long[] jArr = this.metadata;
        int i2 = this._capacity;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.elements[i] = null;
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
        jArr2[i] = 4611686018427387903L;
    }

    public final void removeIf(Function1 function1) {
        Object[] objArr = this.elements;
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
                        if (((Boolean) function1.invoke(objArr[i4])).booleanValue()) {
                            removeElementAt(i4);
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

    public final boolean retainAll(Function1 function1) {
        Object[] objArr = this.elements;
        int size = getSize();
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            if (!((Boolean) function1.invoke(objArr[i4])).booleanValue()) {
                                removeElementAt(i4);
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
        return size != getSize();
    }

    public final boolean addAll(Iterable<Object> iterable) {
        int size = getSize();
        plusAssign(iterable);
        return size != getSize();
    }

    public final boolean removeAll(Sequence sequence) {
        int size = getSize();
        minusAssign(sequence);
        return size != getSize();
    }

    public final boolean addAll(Sequence sequence) {
        int size = getSize();
        plusAssign(sequence);
        return size != getSize();
    }

    public final boolean removeAll(Iterable<Object> iterable) {
        int size = getSize();
        minusAssign(iterable);
        return size != getSize();
    }

    public final boolean addAll(OrderedScatterSet orderedScatterSet) {
        int size = getSize();
        plusAssign(orderedScatterSet);
        return size != getSize();
    }

    public final boolean removeAll(OrderedScatterSet orderedScatterSet) {
        int size = getSize();
        minusAssign(orderedScatterSet);
        return size != getSize();
    }

    public final boolean addAll(ScatterSet scatterSet) {
        int size = getSize();
        plusAssign(scatterSet);
        return size != getSize();
    }

    public final boolean removeAll(ScatterSet scatterSet) {
        int size = getSize();
        minusAssign(scatterSet);
        return size != getSize();
    }

    public final boolean addAll(ObjectList objectList) {
        int size = getSize();
        plusAssign(objectList);
        return size != getSize();
    }

    public final boolean removeAll(ObjectList objectList) {
        int size = getSize();
        minusAssign(objectList);
        return size != getSize();
    }

    public final void plusAssign(Object[] objArr) {
        for (Object obj : objArr) {
            plusAssign(obj);
        }
    }

    public final void plusAssign(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            plusAssign(it.next());
        }
    }

    public final void plusAssign(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            plusAssign(it.next());
        }
    }

    public final void plusAssign(OrderedScatterSet orderedScatterSet) {
        Object[] objArr = orderedScatterSet.elements;
        long[] jArr = orderedScatterSet.nodes;
        int i = orderedScatterSet.tail;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            plusAssign(objArr[i]);
            i = i2;
        }
    }

    public final void plusAssign(Object obj) {
        int iFindAbsoluteInsertIndex = findAbsoluteInsertIndex(obj);
        this.elements[iFindAbsoluteInsertIndex] = obj;
        long[] jArr = this.nodes;
        int i = this.head;
        jArr[iFindAbsoluteInsertIndex] = (i & 2147483647L) | 4611686016279904256L;
        if (i != Integer.MAX_VALUE) {
            jArr[i] = ((iFindAbsoluteInsertIndex & 2147483647L) << 31) | (jArr[i] & (-4611686016279904257L));
        }
        this.head = iFindAbsoluteInsertIndex;
        if (this.tail == Integer.MAX_VALUE) {
            this.tail = iFindAbsoluteInsertIndex;
        }
    }

    public final void plusAssign(ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            plusAssign(objArr[i2]);
        }
    }

    public final boolean retainAll(OrderedScatterSet orderedScatterSet) {
        Object[] objArr = this.elements;
        int i = this._size;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!orderedScatterSet.contains(objArr[i5])) {
                                removeElementAt(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i != this._size;
    }

    public final boolean retainAll(ScatterSet scatterSet) {
        Object[] objArr = this.elements;
        int i = this._size;
        long[] jArr = this.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!scatterSet.contains(objArr[i5])) {
                                removeElementAt(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return i != this._size;
    }

    public final void minusAssign(Object[] objArr) {
        for (Object obj : objArr) {
            minusAssign(obj);
        }
    }

    public final void minusAssign(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            minusAssign(it.next());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(java.util.Collection<java.lang.Object> r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object[] r1 = r0.elements
            int r2 = r0._size
            long[] r3 = r0.metadata
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L51
            r6 = r5
        Lf:
            r7 = r3[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L4c
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r5
        L29:
            if (r11 >= r9) goto L4a
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L46
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r17
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            r14 = r1[r12]
            boolean r13 = kotlin.collections.CollectionsKt___CollectionsKt.contains(r13, r14)
            if (r13 != 0) goto L46
            r0.removeElementAt(r12)
        L46:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L29
        L4a:
            if (r9 != r10) goto L51
        L4c:
            if (r6 == r4) goto L51
            int r6 = r6 + 1
            goto Lf
        L51:
            int r0 = r0._size
            if (r2 == r0) goto L57
            r0 = 1
            return r0
        L57:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableOrderedScatterSet.retainAll(java.util.Collection):boolean");
    }

    public final void minusAssign(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            minusAssign(it.next());
        }
    }

    public final void minusAssign(OrderedScatterSet orderedScatterSet) {
        Object[] objArr = orderedScatterSet.elements;
        long[] jArr = orderedScatterSet.nodes;
        int i = orderedScatterSet.tail;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            minusAssign(objArr[i]);
            i = i2;
        }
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
                        minusAssign(objArr[(i << 3) + i3]);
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

    public final void minusAssign(ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            minusAssign(objArr[i2]);
        }
    }
}
