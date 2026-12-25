package kotlin.collections.unsigned;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.UArraySortingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UArraysKt___UArraysKt extends UArraysKt___UArraysJvmKt {
    /* renamed from: contentEquals-FGO6Aew, reason: not valid java name */
    public static boolean m10879contentEqualsFGO6Aew(short[] sArr, short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    /* renamed from: contentEquals-KJPZfPQ, reason: not valid java name */
    public static boolean m10880contentEqualsKJPZfPQ(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    /* renamed from: contentEquals-kV0jMPg, reason: not valid java name */
    public static boolean m10881contentEqualskV0jMPg(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    /* renamed from: contentEquals-lec5QzE, reason: not valid java name */
    public static boolean m10882contentEqualslec5QzE(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    /* renamed from: contentHashCode-2csIQuQ, reason: not valid java name */
    public static final int m10883contentHashCode2csIQuQ(byte[] bArr) {
        if (bArr == null) {
            bArr = null;
        }
        return Arrays.hashCode(bArr);
    }

    /* renamed from: contentHashCode-XUkPCBk, reason: not valid java name */
    public static final int m10884contentHashCodeXUkPCBk(int[] iArr) {
        if (iArr == null) {
            iArr = null;
        }
        return Arrays.hashCode(iArr);
    }

    /* renamed from: contentHashCode-d-6D3K8, reason: not valid java name */
    public static final int m10885contentHashCoded6D3K8(short[] sArr) {
        if (sArr == null) {
            sArr = null;
        }
        return Arrays.hashCode(sArr);
    }

    /* renamed from: contentHashCode-uLth9ew, reason: not valid java name */
    public static final int m10886contentHashCodeuLth9ew(long[] jArr) {
        if (jArr == null) {
            jArr = null;
        }
        return Arrays.hashCode(jArr);
    }

    /* renamed from: contentToString-2csIQuQ, reason: not valid java name */
    public static String m10887contentToString2csIQuQ(byte[] bArr) {
        String strJoinToString$default;
        return (bArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new UByteArray(bArr), ", ", "[", "]", null, 56)) == null) ? "null" : strJoinToString$default;
    }

    /* renamed from: contentToString-XUkPCBk, reason: not valid java name */
    public static String m10888contentToStringXUkPCBk(int[] iArr) {
        String strJoinToString$default;
        return (iArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new UIntArray(iArr), ", ", "[", "]", null, 56)) == null) ? "null" : strJoinToString$default;
    }

    /* renamed from: contentToString-d-6D3K8, reason: not valid java name */
    public static String m10889contentToStringd6D3K8(short[] sArr) {
        String strJoinToString$default;
        return (sArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new UShortArray(sArr), ", ", "[", "]", null, 56)) == null) ? "null" : strJoinToString$default;
    }

    /* renamed from: contentToString-uLth9ew, reason: not valid java name */
    public static String m10890contentToStringuLth9ew(long[] jArr) {
        String strJoinToString$default;
        return (jArr == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(new ULongArray(jArr), ", ", "[", "]", null, 56)) == null) ? "null" : strJoinToString$default;
    }

    /* renamed from: drop-PpDY95g, reason: not valid java name */
    public static final List<UByte> m10891dropPpDY95g(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = bArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11035takeLastPpDY95g(bArr, length);
    }

    /* renamed from: drop-nggk6HY, reason: not valid java name */
    public static final List<UShort> m10892dropnggk6HY(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = sArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11036takeLastnggk6HY(sArr, length);
    }

    /* renamed from: drop-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m10893dropqFRl0hI(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = iArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11037takeLastqFRl0hI(iArr, length);
    }

    /* renamed from: drop-r7IrZao, reason: not valid java name */
    public static final List<ULong> m10894dropr7IrZao(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = jArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11038takeLastr7IrZao(jArr, length);
    }

    /* renamed from: dropLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m10895dropLastPpDY95g(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = bArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11031takePpDY95g(bArr, length);
    }

    /* renamed from: dropLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m10896dropLastnggk6HY(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = sArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11032takenggk6HY(sArr, length);
    }

    /* renamed from: dropLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m10897dropLastqFRl0hI(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = iArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11033takeqFRl0hI(iArr, length);
    }

    /* renamed from: dropLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m10898dropLastr7IrZao(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        int length = jArr.length - i;
        if (length < 0) {
            length = 0;
        }
        return m11034taker7IrZao(jArr, length);
    }

    /* renamed from: fill-2fe2U9s, reason: not valid java name */
    public static final void m10899fill2fe2U9s(int[] iArr, int i, int i2, int i3) {
        ArraysKt___ArraysJvmKt.fill(iArr, i, i2, i3);
    }

    /* renamed from: fill-EtDCXyQ, reason: not valid java name */
    public static final void m10900fillEtDCXyQ(short[] sArr, short s, int i, int i2) {
        ArraysKt___ArraysJvmKt.fill(sArr, s, i, i2);
    }

    /* renamed from: fill-K6DWlUc, reason: not valid java name */
    public static final void m10901fillK6DWlUc(long[] jArr, long j, int i, int i2) {
        ArraysKt___ArraysJvmKt.fill(jArr, j, i, i2);
    }

    /* renamed from: fill-WpHrYlw, reason: not valid java name */
    public static final void m10902fillWpHrYlw(byte[] bArr, byte b, int i, int i2) {
        ArraysKt___ArraysJvmKt.fill(bArr, b, i, i2);
    }

    /* renamed from: firstOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m10903firstOrNullajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        return UInt.m10829boximpl(iArr[0]);
    }

    /* renamed from: firstOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m10904firstOrNullGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        return UByte.m10821boximpl(bArr[0]);
    }

    /* renamed from: firstOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m10905firstOrNullQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        return ULong.m10837boximpl(jArr[0]);
    }

    /* renamed from: firstOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m10906firstOrNullrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        return UShort.m10846boximpl(sArr[0]);
    }

    /* renamed from: getIndices--ajY-9A, reason: not valid java name */
    public static final IntRange m10907getIndicesajY9A(int[] iArr) {
        return ArraysKt___ArraysKt.getIndices(iArr);
    }

    /* renamed from: getIndices-GBYM_sE, reason: not valid java name */
    public static final IntRange m10908getIndicesGBYM_sE(byte[] bArr) {
        return ArraysKt___ArraysKt.getIndices(bArr);
    }

    /* renamed from: getIndices-QwZRm1k, reason: not valid java name */
    public static final IntRange m10909getIndicesQwZRm1k(long[] jArr) {
        return ArraysKt___ArraysKt.getIndices(jArr);
    }

    /* renamed from: getIndices-rL5Bavg, reason: not valid java name */
    public static final IntRange m10910getIndicesrL5Bavg(short[] sArr) {
        return ArraysKt___ArraysKt.getIndices(sArr);
    }

    /* renamed from: getLastIndex--ajY-9A, reason: not valid java name */
    public static final int m10911getLastIndexajY9A(int[] iArr) {
        return ArraysKt___ArraysKt.getLastIndex(iArr);
    }

    /* renamed from: getLastIndex-GBYM_sE, reason: not valid java name */
    public static final int m10912getLastIndexGBYM_sE(byte[] bArr) {
        return ArraysKt___ArraysKt.getLastIndex(bArr);
    }

    /* renamed from: getLastIndex-QwZRm1k, reason: not valid java name */
    public static final int m10913getLastIndexQwZRm1k(long[] jArr) {
        return ArraysKt___ArraysKt.getLastIndex(jArr);
    }

    /* renamed from: getLastIndex-rL5Bavg, reason: not valid java name */
    public static final int m10914getLastIndexrL5Bavg(short[] sArr) {
        return ArraysKt___ArraysKt.getLastIndex(sArr);
    }

    /* renamed from: getOrNull-PpDY95g, reason: not valid java name */
    public static final UByte m10915getOrNullPpDY95g(byte[] bArr, int i) {
        if (i < 0 || i >= bArr.length) {
            return null;
        }
        return UByte.m10821boximpl(bArr[i]);
    }

    /* renamed from: getOrNull-nggk6HY, reason: not valid java name */
    public static final UShort m10916getOrNullnggk6HY(short[] sArr, int i) {
        if (i < 0 || i >= sArr.length) {
            return null;
        }
        return UShort.m10846boximpl(sArr[i]);
    }

    /* renamed from: getOrNull-qFRl0hI, reason: not valid java name */
    public static final UInt m10917getOrNullqFRl0hI(int[] iArr, int i) {
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return UInt.m10829boximpl(iArr[i]);
    }

    /* renamed from: getOrNull-r7IrZao, reason: not valid java name */
    public static final ULong m10918getOrNullr7IrZao(long[] jArr, int i) {
        if (i < 0 || i >= jArr.length) {
            return null;
        }
        return ULong.m10837boximpl(jArr[i]);
    }

    /* renamed from: lastOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m10919lastOrNullajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        return UInt.m10829boximpl(iArr[iArr.length - 1]);
    }

    /* renamed from: lastOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m10920lastOrNullGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        return UByte.m10821boximpl(bArr[bArr.length - 1]);
    }

    /* renamed from: lastOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m10921lastOrNullQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        return ULong.m10837boximpl(jArr[jArr.length - 1]);
    }

    /* renamed from: lastOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m10922lastOrNullrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        return UShort.m10846boximpl(sArr[sArr.length - 1]);
    }

    /* renamed from: maxOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m10923maxOrNullajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (Integer.compareUnsigned(i, i3) < 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return UInt.m10829boximpl(i);
    }

    /* renamed from: maxOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m10924maxOrNullGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (Intrinsics.compare(b & FastPairConstants.GO_INTENT_NOT_SET, b2 & FastPairConstants.GO_INTENT_NOT_SET) < 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m10821boximpl(b);
    }

    /* renamed from: maxOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m10925maxOrNullQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (Long.compareUnsigned(j, j2) < 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m10837boximpl(j);
    }

    /* renamed from: maxOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m10926maxOrNullrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (Intrinsics.compare(s & 65535, 65535 & s2) < 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m10846boximpl(s);
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final short m10930maxOrThrowU(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (short) 0;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (Intrinsics.compare(s & 65535, 65535 & s2) < 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return s;
    }

    /* renamed from: maxWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m10931maxWithOrNullXMRcp5o(byte[] bArr, Comparator<? super UByte> comparator) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (comparator.compare(UByte.m10821boximpl(b), UByte.m10821boximpl(b2)) < 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m10821boximpl(b);
    }

    /* renamed from: maxWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m10932maxWithOrNullYmdZ_VM(int[] iArr, Comparator<? super UInt> comparator) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (comparator.compare(UInt.m10829boximpl(i), UInt.m10829boximpl(i3)) < 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return UInt.m10829boximpl(i);
    }

    /* renamed from: maxWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m10933maxWithOrNulleOHTfZs(short[] sArr, Comparator<? super UShort> comparator) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (comparator.compare(UShort.m10846boximpl(s), UShort.m10846boximpl(s2)) < 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m10846boximpl(s);
    }

    /* renamed from: maxWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m10934maxWithOrNullzrEWJaI(long[] jArr, Comparator<? super ULong> comparator) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(ULong.m10837boximpl(j), ULong.m10837boximpl(j2)) < 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m10837boximpl(j);
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final long m10937maxWithOrThrowU(long[] jArr, Comparator<? super ULong> comparator) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(ULong.m10837boximpl(j), ULong.m10837boximpl(j2)) < 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return j;
    }

    /* renamed from: minOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m10939minOrNullajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (Integer.compareUnsigned(i, i3) > 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return UInt.m10829boximpl(i);
    }

    /* renamed from: minOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m10940minOrNullGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (Intrinsics.compare(b & FastPairConstants.GO_INTENT_NOT_SET, b2 & FastPairConstants.GO_INTENT_NOT_SET) > 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m10821boximpl(b);
    }

    /* renamed from: minOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m10941minOrNullQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (Long.compareUnsigned(j, j2) > 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m10837boximpl(j);
    }

    /* renamed from: minOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m10942minOrNullrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (Intrinsics.compare(s & 65535, 65535 & s2) > 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m10846boximpl(s);
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final short m10946minOrThrowU(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return (short) 0;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (Intrinsics.compare(s & 65535, 65535 & s2) > 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return s;
    }

    /* renamed from: minWithOrNull-XMRcp5o, reason: not valid java name */
    public static final UByte m10947minWithOrNullXMRcp5o(byte[] bArr, Comparator<? super UByte> comparator) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        byte b = bArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                byte b2 = bArr[i];
                if (comparator.compare(UByte.m10821boximpl(b), UByte.m10821boximpl(b2)) > 0) {
                    b = b2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UByte.m10821boximpl(b);
    }

    /* renamed from: minWithOrNull-YmdZ_VM, reason: not valid java name */
    public static final UInt m10948minWithOrNullYmdZ_VM(int[] iArr, Comparator<? super UInt> comparator) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        int i = iArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
        int i2 = 1;
        if (1 <= lastIndex) {
            while (true) {
                int i3 = iArr[i2];
                if (comparator.compare(UInt.m10829boximpl(i), UInt.m10829boximpl(i3)) > 0) {
                    i = i3;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        }
        return UInt.m10829boximpl(i);
    }

    /* renamed from: minWithOrNull-eOHTfZs, reason: not valid java name */
    public static final UShort m10949minWithOrNulleOHTfZs(short[] sArr, Comparator<? super UShort> comparator) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        short s = sArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                short s2 = sArr[i];
                if (comparator.compare(UShort.m10846boximpl(s), UShort.m10846boximpl(s2)) > 0) {
                    s = s2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return UShort.m10846boximpl(s);
    }

    /* renamed from: minWithOrNull-zrEWJaI, reason: not valid java name */
    public static final ULong m10950minWithOrNullzrEWJaI(long[] jArr, Comparator<? super ULong> comparator) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(ULong.m10837boximpl(j), ULong.m10837boximpl(j2)) > 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return ULong.m10837boximpl(j);
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final long m10953minWithOrThrowU(long[] jArr, Comparator<? super ULong> comparator) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0L;
        }
        long j = jArr[0];
        int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                long j2 = jArr[i];
                if (comparator.compare(ULong.m10837boximpl(j), ULong.m10837boximpl(j2)) > 0) {
                    j = j2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return j;
    }

    /* renamed from: plus-CFIt9YE, reason: not valid java name */
    public static final int[] m10955plusCFIt9YE(int[] iArr, Collection<UInt> collection) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, collection.size() + iArr.length);
        Iterator<UInt> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[length] = it.next().data;
            length++;
        }
        return UIntArray.m10832constructorimpl(iArrCopyOf);
    }

    /* renamed from: plus-kzHmqpY, reason: not valid java name */
    public static final long[] m10956pluskzHmqpY(long[] jArr, Collection<ULong> collection) {
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, collection.size() + jArr.length);
        Iterator<ULong> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[length] = it.next().data;
            length++;
        }
        return ULongArray.m10841constructorimpl(jArrCopyOf);
    }

    /* renamed from: plus-ojwP5H8, reason: not valid java name */
    public static final short[] m10957plusojwP5H8(short[] sArr, Collection<UShort> collection) {
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, collection.size() + sArr.length);
        Iterator<UShort> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[length] = it.next().data;
            length++;
        }
        return UShortArray.m10849constructorimpl(sArrCopyOf);
    }

    /* renamed from: plus-xo_DsdI, reason: not valid java name */
    public static final byte[] m10958plusxo_DsdI(byte[] bArr, Collection<UByte> collection) {
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, collection.size() + bArr.length);
        Iterator<UByte> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[length] = it.next().data;
            length++;
        }
        return UByteArray.m10824constructorimpl(bArrCopyOf);
    }

    /* renamed from: random-2D5oskM, reason: not valid java name */
    public static final int m10959random2D5oskM(int[] iArr, Random random) {
        if (!UIntArray.m10834isEmptyimpl(iArr)) {
            return iArr[random.nextInt(iArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0;
    }

    /* renamed from: random-JzugnMA, reason: not valid java name */
    public static final long m10960randomJzugnMA(long[] jArr, Random random) {
        if (!ULongArray.m10843isEmptyimpl(jArr)) {
            return jArr[random.nextInt(jArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return 0L;
    }

    /* renamed from: random-oSF2wD8, reason: not valid java name */
    public static final byte m10961randomoSF2wD8(byte[] bArr, Random random) {
        if (!UByteArray.m10826isEmptyimpl(bArr)) {
            return bArr[random.nextInt(bArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (byte) 0;
    }

    /* renamed from: random-s5X_as8, reason: not valid java name */
    public static final short m10962randoms5X_as8(short[] sArr, Random random) {
        if (!UShortArray.m10851isEmptyimpl(sArr)) {
            return sArr[random.nextInt(sArr.length)];
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Array is empty.");
        return (short) 0;
    }

    /* renamed from: randomOrNull-2D5oskM, reason: not valid java name */
    public static final UInt m10963randomOrNull2D5oskM(int[] iArr, Random random) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return null;
        }
        return UInt.m10829boximpl(iArr[random.nextInt(iArr.length)]);
    }

    /* renamed from: randomOrNull-JzugnMA, reason: not valid java name */
    public static final ULong m10964randomOrNullJzugnMA(long[] jArr, Random random) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return null;
        }
        return ULong.m10837boximpl(jArr[random.nextInt(jArr.length)]);
    }

    /* renamed from: randomOrNull-oSF2wD8, reason: not valid java name */
    public static final UByte m10965randomOrNulloSF2wD8(byte[] bArr, Random random) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return null;
        }
        return UByte.m10821boximpl(bArr[random.nextInt(bArr.length)]);
    }

    /* renamed from: randomOrNull-s5X_as8, reason: not valid java name */
    public static final UShort m10966randomOrNulls5X_as8(short[] sArr, Random random) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return null;
        }
        return UShort.m10846boximpl(sArr[random.nextInt(sArr.length)]);
    }

    /* renamed from: reversed--ajY-9A, reason: not valid java name */
    public static final List<UInt> m10967reversedajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UInt> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) new UIntArray(iArr));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m10968reversedGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UByte> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) new UByteArray(bArr));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m10969reversedQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<ULong> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) new ULongArray(jArr));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: reversed-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m10970reversedrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<UShort> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) new UShortArray(sArr));
        CollectionsKt___CollectionsJvmKt.reverse(mutableList);
        return mutableList;
    }

    /* renamed from: shuffle--ajY-9A, reason: not valid java name */
    public static final void m10971shuffleajY9A(int[] iArr) {
        m10972shuffle2D5oskM(iArr, Random.Default);
    }

    /* renamed from: shuffle-2D5oskM, reason: not valid java name */
    public static final void m10972shuffle2D5oskM(int[] iArr, Random random) {
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            int i = iArr[lastIndex];
            iArr[lastIndex] = iArr[iNextInt];
            iArr[iNextInt] = i;
        }
    }

    /* renamed from: shuffle-GBYM_sE, reason: not valid java name */
    public static final void m10973shuffleGBYM_sE(byte[] bArr) {
        m10976shuffleoSF2wD8(bArr, Random.Default);
    }

    /* renamed from: shuffle-JzugnMA, reason: not valid java name */
    public static final void m10974shuffleJzugnMA(long[] jArr, Random random) {
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            long j = jArr[lastIndex];
            jArr[lastIndex] = jArr[iNextInt];
            jArr[iNextInt] = j;
        }
    }

    /* renamed from: shuffle-QwZRm1k, reason: not valid java name */
    public static final void m10975shuffleQwZRm1k(long[] jArr) {
        m10974shuffleJzugnMA(jArr, Random.Default);
    }

    /* renamed from: shuffle-oSF2wD8, reason: not valid java name */
    public static final void m10976shuffleoSF2wD8(byte[] bArr, Random random) {
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            byte b = bArr[lastIndex];
            bArr[lastIndex] = bArr[iNextInt];
            bArr[iNextInt] = b;
        }
    }

    /* renamed from: shuffle-rL5Bavg, reason: not valid java name */
    public static final void m10977shufflerL5Bavg(short[] sArr) {
        m10978shuffles5X_as8(sArr, Random.Default);
    }

    /* renamed from: shuffle-s5X_as8, reason: not valid java name */
    public static final void m10978shuffles5X_as8(short[] sArr, Random random) {
        for (int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr); lastIndex > 0; lastIndex--) {
            int iNextInt = random.nextInt(lastIndex + 1);
            short s = sArr[lastIndex];
            sArr[lastIndex] = sArr[iNextInt];
            sArr[iNextInt] = s;
        }
    }

    /* renamed from: singleOrNull--ajY-9A, reason: not valid java name */
    public static final UInt m10979singleOrNullajY9A(int[] iArr) {
        if (iArr.length == 1) {
            return UInt.m10829boximpl(iArr[0]);
        }
        return null;
    }

    /* renamed from: singleOrNull-GBYM_sE, reason: not valid java name */
    public static final UByte m10980singleOrNullGBYM_sE(byte[] bArr) {
        if (bArr.length == 1) {
            return UByte.m10821boximpl(bArr[0]);
        }
        return null;
    }

    /* renamed from: singleOrNull-QwZRm1k, reason: not valid java name */
    public static final ULong m10981singleOrNullQwZRm1k(long[] jArr) {
        if (jArr.length == 1) {
            return ULong.m10837boximpl(jArr[0]);
        }
        return null;
    }

    /* renamed from: singleOrNull-rL5Bavg, reason: not valid java name */
    public static final UShort m10982singleOrNullrL5Bavg(short[] sArr) {
        if (sArr.length == 1) {
            return UShort.m10846boximpl(sArr[0]);
        }
        return null;
    }

    /* renamed from: slice-F7u83W8, reason: not valid java name */
    public static final List<ULong> m10983sliceF7u83W8(long[] jArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(ULong.m10837boximpl(jArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* renamed from: slice-HwE9HBo, reason: not valid java name */
    public static final List<UInt> m10984sliceHwE9HBo(int[] iArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(UInt.m10829boximpl(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* renamed from: slice-JGPC0-M, reason: not valid java name */
    public static final List<UShort> m10985sliceJGPC0M(short[] sArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(UShort.m10846boximpl(sArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* renamed from: slice-JQknh5Q, reason: not valid java name */
    public static final List<UByte> m10986sliceJQknh5Q(byte[] bArr, Iterable<Integer> iterable) {
        int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(UByte.m10821boximpl(bArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* renamed from: slice-Q6IL4kU, reason: not valid java name */
    public static final List<UShort> m10987sliceQ6IL4kU(short[] sArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : UArraysKt___UArraysJvmKt.m10874asListrL5Bavg(UShortArray.m10849constructorimpl(ArraysKt___ArraysJvmKt.copyOfRange(sArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1)));
    }

    /* renamed from: slice-ZRhS8yI, reason: not valid java name */
    public static final List<ULong> m10988sliceZRhS8yI(long[] jArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : UArraysKt___UArraysJvmKt.m10873asListQwZRm1k(ULongArray.m10841constructorimpl(ArraysKt___ArraysJvmKt.copyOfRange(jArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1)));
    }

    /* renamed from: slice-c0bezYM, reason: not valid java name */
    public static final List<UByte> m10989slicec0bezYM(byte[] bArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : UArraysKt___UArraysJvmKt.m10872asListGBYM_sE(UByteArray.m10824constructorimpl(ArraysKt___ArraysJvmKt.copyOfRange(bArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1)));
    }

    /* renamed from: slice-tAntMlw, reason: not valid java name */
    public static final List<UInt> m10990slicetAntMlw(int[] iArr, IntRange intRange) {
        return intRange.isEmpty() ? CollectionsKt__CollectionsKt.emptyList() : UArraysKt___UArraysJvmKt.m10871asListajY9A(UIntArray.m10832constructorimpl(ArraysKt___ArraysJvmKt.copyOfRange(iArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1)));
    }

    /* renamed from: sliceArray-CFIt9YE, reason: not valid java name */
    public static final int[] m10991sliceArrayCFIt9YE(int[] iArr, Collection<Integer> collection) {
        return UIntArray.m10832constructorimpl(ArraysKt___ArraysKt.sliceArray(iArr, collection));
    }

    /* renamed from: sliceArray-Q6IL4kU, reason: not valid java name */
    public static final short[] m10992sliceArrayQ6IL4kU(short[] sArr, IntRange intRange) {
        return UShortArray.m10849constructorimpl(ArraysKt___ArraysKt.sliceArray(sArr, intRange));
    }

    /* renamed from: sliceArray-ZRhS8yI, reason: not valid java name */
    public static final long[] m10993sliceArrayZRhS8yI(long[] jArr, IntRange intRange) {
        return ULongArray.m10841constructorimpl(ArraysKt___ArraysKt.sliceArray(jArr, intRange));
    }

    /* renamed from: sliceArray-c0bezYM, reason: not valid java name */
    public static final byte[] m10994sliceArrayc0bezYM(byte[] bArr, IntRange intRange) {
        return UByteArray.m10824constructorimpl(ArraysKt___ArraysKt.sliceArray(bArr, intRange));
    }

    /* renamed from: sliceArray-kzHmqpY, reason: not valid java name */
    public static final long[] m10995sliceArraykzHmqpY(long[] jArr, Collection<Integer> collection) {
        return ULongArray.m10841constructorimpl(ArraysKt___ArraysKt.sliceArray(jArr, collection));
    }

    /* renamed from: sliceArray-ojwP5H8, reason: not valid java name */
    public static final short[] m10996sliceArrayojwP5H8(short[] sArr, Collection<Integer> collection) {
        return UShortArray.m10849constructorimpl(ArraysKt___ArraysKt.sliceArray(sArr, collection));
    }

    /* renamed from: sliceArray-tAntMlw, reason: not valid java name */
    public static final int[] m10997sliceArraytAntMlw(int[] iArr, IntRange intRange) {
        return UIntArray.m10832constructorimpl(ArraysKt___ArraysKt.sliceArray(iArr, intRange));
    }

    /* renamed from: sliceArray-xo_DsdI, reason: not valid java name */
    public static final byte[] m10998sliceArrayxo_DsdI(byte[] bArr, Collection<Integer> collection) {
        return UByteArray.m10824constructorimpl(ArraysKt___ArraysKt.sliceArray(bArr, collection));
    }

    /* renamed from: sort--ajY-9A, reason: not valid java name */
    public static final void m10999sortajY9A(int[] iArr) {
        if (iArr.length > 1) {
            UArraySortingKt.m10869sortArrayoBK06Vg(iArr, 0, iArr.length);
        }
    }

    /* renamed from: sort--nroSd4, reason: not valid java name */
    public static final void m11000sortnroSd4(long[] jArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = jArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        if (i < i2 - 1) {
            UArraySortingKt.m10866sortArraynroSd4(jArr, i, i2);
        }
    }

    /* renamed from: sort-4UcCI2c, reason: not valid java name */
    public static final void m11001sort4UcCI2c(byte[] bArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = bArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        if (i < i2 - 1) {
            UArraySortingKt.m10867sortArray4UcCI2c(bArr, i, i2);
        }
    }

    /* renamed from: sort-Aa5vz7o, reason: not valid java name */
    public static final void m11002sortAa5vz7o(short[] sArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = sArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        if (i < i2 - 1) {
            UArraySortingKt.m10868sortArrayAa5vz7o(sArr, i, i2);
        }
    }

    /* renamed from: sort-GBYM_sE, reason: not valid java name */
    public static final void m11003sortGBYM_sE(byte[] bArr) {
        if (bArr.length > 1) {
            UArraySortingKt.m10867sortArray4UcCI2c(bArr, 0, bArr.length);
        }
    }

    /* renamed from: sort-QwZRm1k, reason: not valid java name */
    public static final void m11004sortQwZRm1k(long[] jArr) {
        if (jArr.length > 1) {
            UArraySortingKt.m10866sortArraynroSd4(jArr, 0, jArr.length);
        }
    }

    /* renamed from: sort-oBK06Vg, reason: not valid java name */
    public static final void m11005sortoBK06Vg(int[] iArr, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = iArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        if (i < i2 - 1) {
            UArraySortingKt.m10869sortArrayoBK06Vg(iArr, i, i2);
        }
    }

    /* renamed from: sort-rL5Bavg, reason: not valid java name */
    public static final void m11006sortrL5Bavg(short[] sArr) {
        if (sArr.length > 1) {
            UArraySortingKt.m10868sortArrayAa5vz7o(sArr, 0, sArr.length);
        }
    }

    /* renamed from: sortDescending--ajY-9A, reason: not valid java name */
    public static final void m11007sortDescendingajY9A(int[] iArr) {
        if (iArr.length > 1) {
            m10999sortajY9A(iArr);
            ArraysKt___ArraysKt.reverse(iArr);
        }
    }

    /* renamed from: sortDescending--nroSd4, reason: not valid java name */
    public static final void m11008sortDescendingnroSd4(long[] jArr, int i, int i2) {
        m11000sortnroSd4(jArr, i, i2);
        ArraysKt___ArraysKt.reverse(jArr, i, i2);
    }

    /* renamed from: sortDescending-4UcCI2c, reason: not valid java name */
    public static final void m11009sortDescending4UcCI2c(byte[] bArr, int i, int i2) {
        m11001sort4UcCI2c(bArr, i, i2);
        ArraysKt___ArraysKt.reverse(bArr, i, i2);
    }

    /* renamed from: sortDescending-Aa5vz7o, reason: not valid java name */
    public static final void m11010sortDescendingAa5vz7o(short[] sArr, int i, int i2) {
        m11002sortAa5vz7o(sArr, i, i2);
        ArraysKt___ArraysKt.reverse(sArr, i, i2);
    }

    /* renamed from: sortDescending-GBYM_sE, reason: not valid java name */
    public static final void m11011sortDescendingGBYM_sE(byte[] bArr) {
        if (bArr.length > 1) {
            m11003sortGBYM_sE(bArr);
            ArraysKt___ArraysKt.reverse(bArr);
        }
    }

    /* renamed from: sortDescending-QwZRm1k, reason: not valid java name */
    public static final void m11012sortDescendingQwZRm1k(long[] jArr) {
        if (jArr.length > 1) {
            m11004sortQwZRm1k(jArr);
            ArraysKt___ArraysKt.reverse(jArr);
        }
    }

    /* renamed from: sortDescending-oBK06Vg, reason: not valid java name */
    public static final void m11013sortDescendingoBK06Vg(int[] iArr, int i, int i2) {
        m11005sortoBK06Vg(iArr, i, i2);
        ArraysKt___ArraysKt.reverse(iArr, i, i2);
    }

    /* renamed from: sortDescending-rL5Bavg, reason: not valid java name */
    public static final void m11014sortDescendingrL5Bavg(short[] sArr) {
        if (sArr.length > 1) {
            m11006sortrL5Bavg(sArr);
            ArraysKt___ArraysKt.reverse(sArr);
        }
    }

    /* renamed from: sorted--ajY-9A, reason: not valid java name */
    public static final List<UInt> m11015sortedajY9A(int[] iArr) {
        int[] iArrM10832constructorimpl = UIntArray.m10832constructorimpl(Arrays.copyOf(iArr, iArr.length));
        m10999sortajY9A(iArrM10832constructorimpl);
        return UArraysKt___UArraysJvmKt.m10871asListajY9A(iArrM10832constructorimpl);
    }

    /* renamed from: sorted-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m11016sortedGBYM_sE(byte[] bArr) {
        byte[] bArrM10824constructorimpl = UByteArray.m10824constructorimpl(Arrays.copyOf(bArr, bArr.length));
        m11003sortGBYM_sE(bArrM10824constructorimpl);
        return UArraysKt___UArraysJvmKt.m10872asListGBYM_sE(bArrM10824constructorimpl);
    }

    /* renamed from: sorted-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m11017sortedQwZRm1k(long[] jArr) {
        long[] jArrM10841constructorimpl = ULongArray.m10841constructorimpl(Arrays.copyOf(jArr, jArr.length));
        m11004sortQwZRm1k(jArrM10841constructorimpl);
        return UArraysKt___UArraysJvmKt.m10873asListQwZRm1k(jArrM10841constructorimpl);
    }

    /* renamed from: sorted-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m11018sortedrL5Bavg(short[] sArr) {
        short[] sArrM10849constructorimpl = UShortArray.m10849constructorimpl(Arrays.copyOf(sArr, sArr.length));
        m11006sortrL5Bavg(sArrM10849constructorimpl);
        return UArraysKt___UArraysJvmKt.m10874asListrL5Bavg(sArrM10849constructorimpl);
    }

    /* renamed from: sortedArray--ajY-9A, reason: not valid java name */
    public static final int[] m11019sortedArrayajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return iArr;
        }
        int[] iArrM10832constructorimpl = UIntArray.m10832constructorimpl(Arrays.copyOf(iArr, iArr.length));
        m10999sortajY9A(iArrM10832constructorimpl);
        return iArrM10832constructorimpl;
    }

    /* renamed from: sortedArray-GBYM_sE, reason: not valid java name */
    public static final byte[] m11020sortedArrayGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return bArr;
        }
        byte[] bArrM10824constructorimpl = UByteArray.m10824constructorimpl(Arrays.copyOf(bArr, bArr.length));
        m11003sortGBYM_sE(bArrM10824constructorimpl);
        return bArrM10824constructorimpl;
    }

    /* renamed from: sortedArray-QwZRm1k, reason: not valid java name */
    public static final long[] m11021sortedArrayQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return jArr;
        }
        long[] jArrM10841constructorimpl = ULongArray.m10841constructorimpl(Arrays.copyOf(jArr, jArr.length));
        m11004sortQwZRm1k(jArrM10841constructorimpl);
        return jArrM10841constructorimpl;
    }

    /* renamed from: sortedArray-rL5Bavg, reason: not valid java name */
    public static final short[] m11022sortedArrayrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return sArr;
        }
        short[] sArrM10849constructorimpl = UShortArray.m10849constructorimpl(Arrays.copyOf(sArr, sArr.length));
        m11006sortrL5Bavg(sArrM10849constructorimpl);
        return sArrM10849constructorimpl;
    }

    /* renamed from: sortedArrayDescending--ajY-9A, reason: not valid java name */
    public static final int[] m11023sortedArrayDescendingajY9A(int[] iArr) {
        if (UIntArray.m10834isEmptyimpl(iArr)) {
            return iArr;
        }
        int[] iArrM10832constructorimpl = UIntArray.m10832constructorimpl(Arrays.copyOf(iArr, iArr.length));
        m11007sortDescendingajY9A(iArrM10832constructorimpl);
        return iArrM10832constructorimpl;
    }

    /* renamed from: sortedArrayDescending-GBYM_sE, reason: not valid java name */
    public static final byte[] m11024sortedArrayDescendingGBYM_sE(byte[] bArr) {
        if (UByteArray.m10826isEmptyimpl(bArr)) {
            return bArr;
        }
        byte[] bArrM10824constructorimpl = UByteArray.m10824constructorimpl(Arrays.copyOf(bArr, bArr.length));
        m11011sortDescendingGBYM_sE(bArrM10824constructorimpl);
        return bArrM10824constructorimpl;
    }

    /* renamed from: sortedArrayDescending-QwZRm1k, reason: not valid java name */
    public static final long[] m11025sortedArrayDescendingQwZRm1k(long[] jArr) {
        if (ULongArray.m10843isEmptyimpl(jArr)) {
            return jArr;
        }
        long[] jArrM10841constructorimpl = ULongArray.m10841constructorimpl(Arrays.copyOf(jArr, jArr.length));
        m11012sortDescendingQwZRm1k(jArrM10841constructorimpl);
        return jArrM10841constructorimpl;
    }

    /* renamed from: sortedArrayDescending-rL5Bavg, reason: not valid java name */
    public static final short[] m11026sortedArrayDescendingrL5Bavg(short[] sArr) {
        if (UShortArray.m10851isEmptyimpl(sArr)) {
            return sArr;
        }
        short[] sArrM10849constructorimpl = UShortArray.m10849constructorimpl(Arrays.copyOf(sArr, sArr.length));
        m11014sortDescendingrL5Bavg(sArrM10849constructorimpl);
        return sArrM10849constructorimpl;
    }

    /* renamed from: sortedDescending--ajY-9A, reason: not valid java name */
    public static final List<UInt> m11027sortedDescendingajY9A(int[] iArr) {
        int[] iArrM10832constructorimpl = UIntArray.m10832constructorimpl(Arrays.copyOf(iArr, iArr.length));
        m10999sortajY9A(iArrM10832constructorimpl);
        return m10967reversedajY9A(iArrM10832constructorimpl);
    }

    /* renamed from: sortedDescending-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m11028sortedDescendingGBYM_sE(byte[] bArr) {
        byte[] bArrM10824constructorimpl = UByteArray.m10824constructorimpl(Arrays.copyOf(bArr, bArr.length));
        m11003sortGBYM_sE(bArrM10824constructorimpl);
        return m10968reversedGBYM_sE(bArrM10824constructorimpl);
    }

    /* renamed from: sortedDescending-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m11029sortedDescendingQwZRm1k(long[] jArr) {
        long[] jArrM10841constructorimpl = ULongArray.m10841constructorimpl(Arrays.copyOf(jArr, jArr.length));
        m11004sortQwZRm1k(jArrM10841constructorimpl);
        return m10969reversedQwZRm1k(jArrM10841constructorimpl);
    }

    /* renamed from: sortedDescending-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m11030sortedDescendingrL5Bavg(short[] sArr) {
        short[] sArrM10849constructorimpl = UShortArray.m10849constructorimpl(Arrays.copyOf(sArr, sArr.length));
        m11006sortrL5Bavg(sArrM10849constructorimpl);
        return m10970reversedrL5Bavg(sArrM10849constructorimpl);
    }

    public static final int sumOfUByte(UByte[] uByteArr) {
        int i = 0;
        for (UByte uByte : uByteArr) {
            i += uByte.data & FastPairConstants.GO_INTENT_NOT_SET;
        }
        return i;
    }

    public static final int sumOfUInt(UInt[] uIntArr) {
        int i = 0;
        for (UInt uInt : uIntArr) {
            i += uInt.data;
        }
        return i;
    }

    public static final long sumOfULong(ULong[] uLongArr) {
        long j = 0;
        for (ULong uLong : uLongArr) {
            j += uLong.data;
        }
        return j;
    }

    public static final int sumOfUShort(UShort[] uShortArr) {
        int i = 0;
        for (UShort uShort : uShortArr) {
            i += uShort.data & 65535;
        }
        return i;
    }

    /* renamed from: take-PpDY95g, reason: not valid java name */
    public static final List<UByte> m11031takePpDY95g(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= bArr.length) {
            return CollectionsKt___CollectionsKt.toList(new UByteArray(bArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UByte.m10821boximpl(bArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (byte b : bArr) {
            arrayList.add(UByte.m10821boximpl(b));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: take-nggk6HY, reason: not valid java name */
    public static final List<UShort> m11032takenggk6HY(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= sArr.length) {
            return CollectionsKt___CollectionsKt.toList(new UShortArray(sArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UShort.m10846boximpl(sArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (short s : sArr) {
            arrayList.add(UShort.m10846boximpl(s));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: take-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m11033takeqFRl0hI(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= iArr.length) {
            return CollectionsKt___CollectionsKt.toList(new UIntArray(iArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UInt.m10829boximpl(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (int i3 : iArr) {
            arrayList.add(UInt.m10829boximpl(i3));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: take-r7IrZao, reason: not valid java name */
    public static final List<ULong> m11034taker7IrZao(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (i >= jArr.length) {
            return CollectionsKt___CollectionsKt.toList(new ULongArray(jArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(ULong.m10837boximpl(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (long j : jArr) {
            arrayList.add(ULong.m10837boximpl(j));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    /* renamed from: takeLast-PpDY95g, reason: not valid java name */
    public static final List<UByte> m11035takeLastPpDY95g(byte[] bArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = bArr.length;
        if (i >= length) {
            return CollectionsKt___CollectionsKt.toList(new UByteArray(bArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UByte.m10821boximpl(bArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(UByte.m10821boximpl(bArr[i2]));
        }
        return arrayList;
    }

    /* renamed from: takeLast-nggk6HY, reason: not valid java name */
    public static final List<UShort> m11036takeLastnggk6HY(short[] sArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = sArr.length;
        if (i >= length) {
            return CollectionsKt___CollectionsKt.toList(new UShortArray(sArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UShort.m10846boximpl(sArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(UShort.m10846boximpl(sArr[i2]));
        }
        return arrayList;
    }

    /* renamed from: takeLast-qFRl0hI, reason: not valid java name */
    public static final List<UInt> m11037takeLastqFRl0hI(int[] iArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = iArr.length;
        if (i >= length) {
            return CollectionsKt___CollectionsKt.toList(new UIntArray(iArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(UInt.m10829boximpl(iArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(UInt.m10829boximpl(iArr[i2]));
        }
        return arrayList;
    }

    /* renamed from: takeLast-r7IrZao, reason: not valid java name */
    public static final List<ULong> m11038takeLastr7IrZao(long[] jArr, int i) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int length = jArr.length;
        if (i >= length) {
            return CollectionsKt___CollectionsKt.toList(new ULongArray(jArr));
        }
        if (i == 1) {
            return CollectionsKt__CollectionsJVMKt.listOf(ULong.m10837boximpl(jArr[length - 1]));
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(ULong.m10837boximpl(jArr[i2]));
        }
        return arrayList;
    }

    /* renamed from: toTypedArray--ajY-9A, reason: not valid java name */
    public static final UInt[] m11039toTypedArrayajY9A(int[] iArr) {
        int length = iArr.length;
        UInt[] uIntArr = new UInt[length];
        for (int i = 0; i < length; i++) {
            uIntArr[i] = UInt.m10829boximpl(iArr[i]);
        }
        return uIntArr;
    }

    /* renamed from: toTypedArray-GBYM_sE, reason: not valid java name */
    public static final UByte[] m11040toTypedArrayGBYM_sE(byte[] bArr) {
        int length = bArr.length;
        UByte[] uByteArr = new UByte[length];
        for (int i = 0; i < length; i++) {
            uByteArr[i] = UByte.m10821boximpl(bArr[i]);
        }
        return uByteArr;
    }

    /* renamed from: toTypedArray-QwZRm1k, reason: not valid java name */
    public static final ULong[] m11041toTypedArrayQwZRm1k(long[] jArr) {
        int length = jArr.length;
        ULong[] uLongArr = new ULong[length];
        for (int i = 0; i < length; i++) {
            uLongArr[i] = ULong.m10837boximpl(jArr[i]);
        }
        return uLongArr;
    }

    /* renamed from: toTypedArray-rL5Bavg, reason: not valid java name */
    public static final UShort[] m11042toTypedArrayrL5Bavg(short[] sArr) {
        int length = sArr.length;
        UShort[] uShortArr = new UShort[length];
        for (int i = 0; i < length; i++) {
            uShortArr[i] = UShort.m10846boximpl(sArr[i]);
        }
        return uShortArr;
    }

    public static final byte[] toUByteArray(UByte[] uByteArr) {
        int length = uByteArr.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = uByteArr[i].data;
        }
        return UByteArray.m10824constructorimpl(bArr);
    }

    public static final int[] toUIntArray(UInt[] uIntArr) {
        int length = uIntArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = uIntArr[i].data;
        }
        return UIntArray.m10832constructorimpl(iArr);
    }

    public static final long[] toULongArray(ULong[] uLongArr) {
        int length = uLongArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = uLongArr[i].data;
        }
        return ULongArray.m10841constructorimpl(jArr);
    }

    public static final short[] toUShortArray(UShort[] uShortArr) {
        int length = uShortArr.length;
        short[] sArr = new short[length];
        for (int i = 0; i < length; i++) {
            sArr[i] = uShortArr[i].data;
        }
        return UShortArray.m10849constructorimpl(sArr);
    }

    /* renamed from: withIndex--ajY-9A, reason: not valid java name */
    public static final Iterable<IndexedValue> m11043withIndexajY9A(int[] iArr) {
        UArraysKt___UArraysKt$$ExternalSyntheticLambda0 uArraysKt___UArraysKt$$ExternalSyntheticLambda0 = new UArraysKt___UArraysKt$$ExternalSyntheticLambda0(0);
        uArraysKt___UArraysKt$$ExternalSyntheticLambda0.f$0 = iArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(uArraysKt___UArraysKt$$ExternalSyntheticLambda0);
    }

    /* renamed from: withIndex-GBYM_sE, reason: not valid java name */
    public static final Iterable<IndexedValue> m11044withIndexGBYM_sE(byte[] bArr) {
        UArraysKt___UArraysKt$$ExternalSyntheticLambda0 uArraysKt___UArraysKt$$ExternalSyntheticLambda0 = new UArraysKt___UArraysKt$$ExternalSyntheticLambda0(2);
        uArraysKt___UArraysKt$$ExternalSyntheticLambda0.f$0 = bArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(uArraysKt___UArraysKt$$ExternalSyntheticLambda0);
    }

    /* renamed from: withIndex-QwZRm1k, reason: not valid java name */
    public static final Iterable<IndexedValue> m11045withIndexQwZRm1k(long[] jArr) {
        UArraysKt___UArraysKt$$ExternalSyntheticLambda0 uArraysKt___UArraysKt$$ExternalSyntheticLambda0 = new UArraysKt___UArraysKt$$ExternalSyntheticLambda0(1);
        uArraysKt___UArraysKt$$ExternalSyntheticLambda0.f$0 = jArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(uArraysKt___UArraysKt$$ExternalSyntheticLambda0);
    }

    /* renamed from: withIndex-rL5Bavg, reason: not valid java name */
    public static final Iterable<IndexedValue> m11046withIndexrL5Bavg(short[] sArr) {
        UArraysKt___UArraysKt$$ExternalSyntheticLambda0 uArraysKt___UArraysKt$$ExternalSyntheticLambda0 = new UArraysKt___UArraysKt$$ExternalSyntheticLambda0(3);
        uArraysKt___UArraysKt$$ExternalSyntheticLambda0.f$0 = sArr;
        VarHandle.storeStoreFence();
        return new IndexingIterable(uArraysKt___UArraysKt$$ExternalSyntheticLambda0);
    }

    /* renamed from: zip-C-E_24M, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m11047zipCE_24M(int[] iArr, R[] rArr) {
        int iMin = Math.min(iArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            int i2 = iArr[i];
            arrayList.add(TuplesKt.to(UInt.m10829boximpl(i2), rArr[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-F7u83W8, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m11048zipF7u83W8(long[] jArr, Iterable<? extends R> iterable) {
        int length = jArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(ULong.m10837boximpl(jArr[i]), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-HwE9HBo, reason: not valid java name */
    public static final <R> List<Pair<UInt, R>> m11049zipHwE9HBo(int[] iArr, Iterable<? extends R> iterable) {
        int length = iArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(UInt.m10829boximpl(iArr[i]), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-JGPC0-M, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m11050zipJGPC0M(short[] sArr, Iterable<? extends R> iterable) {
        int length = sArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(UShort.m10846boximpl(sArr[i]), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-JQknh5Q, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m11051zipJQknh5Q(byte[] bArr, Iterable<? extends R> iterable) {
        int length = bArr.length;
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10), length));
        int i = 0;
        for (R r : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(TuplesKt.to(UByte.m10821boximpl(bArr[i]), r));
            i++;
        }
        return arrayList;
    }

    /* renamed from: zip-ctEhBpI, reason: not valid java name */
    public static final List<Pair<UInt, UInt>> m11052zipctEhBpI(int[] iArr, int[] iArr2) {
        int iMin = Math.min(iArr.length, iArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UInt.m10829boximpl(iArr[i]), UInt.m10829boximpl(iArr2[i])));
        }
        return arrayList;
    }

    /* renamed from: zip-f7H3mmw, reason: not valid java name */
    public static final <R> List<Pair<ULong, R>> m11053zipf7H3mmw(long[] jArr, R[] rArr) {
        int iMin = Math.min(jArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            long j = jArr[i];
            arrayList.add(TuplesKt.to(ULong.m10837boximpl(j), rArr[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-kdPth3s, reason: not valid java name */
    public static final List<Pair<UByte, UByte>> m11054zipkdPth3s(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UByte.m10821boximpl(bArr[i]), UByte.m10821boximpl(bArr2[i])));
        }
        return arrayList;
    }

    /* renamed from: zip-mazbYpA, reason: not valid java name */
    public static final List<Pair<UShort, UShort>> m11055zipmazbYpA(short[] sArr, short[] sArr2) {
        int iMin = Math.min(sArr.length, sArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(UShort.m10846boximpl(sArr[i]), UShort.m10846boximpl(sArr2[i])));
        }
        return arrayList;
    }

    /* renamed from: zip-nl983wc, reason: not valid java name */
    public static final <R> List<Pair<UByte, R>> m11056zipnl983wc(byte[] bArr, R[] rArr) {
        int iMin = Math.min(bArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            byte b = bArr[i];
            arrayList.add(TuplesKt.to(UByte.m10821boximpl(b), rArr[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-uaTIQ5s, reason: not valid java name */
    public static final <R> List<Pair<UShort, R>> m11057zipuaTIQ5s(short[] sArr, R[] rArr) {
        int iMin = Math.min(sArr.length, rArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            short s = sArr[i];
            arrayList.add(TuplesKt.to(UShort.m10846boximpl(s), rArr[i]));
        }
        return arrayList;
    }

    /* renamed from: zip-us8wMrg, reason: not valid java name */
    public static final List<Pair<ULong, ULong>> m11058zipus8wMrg(long[] jArr, long[] jArr2) {
        int iMin = Math.min(jArr.length, jArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(TuplesKt.to(ULong.m10837boximpl(jArr[i]), ULong.m10837boximpl(jArr2[i])));
        }
        return arrayList;
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final long m10929maxOrThrowU(long[] jArr) {
        if (!ULongArray.m10843isEmptyimpl(jArr)) {
            long j = jArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    if (Long.compareUnsigned(j, j2) < 0) {
                        j = j2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return j;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final long m10945minOrThrowU(long[] jArr) {
        if (!ULongArray.m10843isEmptyimpl(jArr)) {
            long j = jArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(jArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    long j2 = jArr[i];
                    if (Long.compareUnsigned(j, j2) > 0) {
                        j = j2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return j;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0L;
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final int m10936maxWithOrThrowU(int[] iArr, Comparator<? super UInt> comparator) {
        if (!UIntArray.m10834isEmptyimpl(iArr)) {
            int i = iArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (comparator.compare(UInt.m10829boximpl(i), UInt.m10829boximpl(i3)) < 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final int m10952minWithOrThrowU(int[] iArr, Comparator<? super UInt> comparator) {
        if (!UIntArray.m10834isEmptyimpl(iArr)) {
            int i = iArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (comparator.compare(UInt.m10829boximpl(i), UInt.m10829boximpl(i3)) > 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final byte m10927maxOrThrowU(byte[] bArr) {
        if (!UByteArray.m10826isEmptyimpl(bArr)) {
            byte b = bArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (Intrinsics.compare(b & FastPairConstants.GO_INTENT_NOT_SET, b2 & FastPairConstants.GO_INTENT_NOT_SET) < 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final byte m10943minOrThrowU(byte[] bArr) {
        if (!UByteArray.m10826isEmptyimpl(bArr)) {
            byte b = bArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (Intrinsics.compare(b & FastPairConstants.GO_INTENT_NOT_SET, b2 & FastPairConstants.GO_INTENT_NOT_SET) > 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final byte m10935maxWithOrThrowU(byte[] bArr, Comparator<? super UByte> comparator) {
        if (!UByteArray.m10826isEmptyimpl(bArr)) {
            byte b = bArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (comparator.compare(UByte.m10821boximpl(b), UByte.m10821boximpl(b2)) < 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final byte m10951minWithOrThrowU(byte[] bArr, Comparator<? super UByte> comparator) {
        if (!UByteArray.m10826isEmptyimpl(bArr)) {
            byte b = bArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(bArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    byte b2 = bArr[i];
                    if (comparator.compare(UByte.m10821boximpl(b), UByte.m10821boximpl(b2)) > 0) {
                        b = b2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return b;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (byte) 0;
    }

    /* renamed from: maxOrThrow-U, reason: not valid java name */
    public static final int m10928maxOrThrowU(int[] iArr) {
        if (!UIntArray.m10834isEmptyimpl(iArr)) {
            int i = iArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (Integer.compareUnsigned(i, i3) < 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    /* renamed from: minOrThrow-U, reason: not valid java name */
    public static final int m10944minOrThrowU(int[] iArr) {
        if (!UIntArray.m10834isEmptyimpl(iArr)) {
            int i = iArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(iArr);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int i3 = iArr[i2];
                    if (Integer.compareUnsigned(i, i3) > 0) {
                        i = i3;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
            return i;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    /* renamed from: maxWithOrThrow-U, reason: not valid java name */
    public static final short m10938maxWithOrThrowU(short[] sArr, Comparator<? super UShort> comparator) {
        if (!UShortArray.m10851isEmptyimpl(sArr)) {
            short s = sArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (comparator.compare(UShort.m10846boximpl(s), UShort.m10846boximpl(s2)) < 0) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }

    /* renamed from: minWithOrThrow-U, reason: not valid java name */
    public static final short m10954minWithOrThrowU(short[] sArr, Comparator<? super UShort> comparator) {
        if (!UShortArray.m10851isEmptyimpl(sArr)) {
            short s = sArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(sArr);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    short s2 = sArr[i];
                    if (comparator.compare(UShort.m10846boximpl(s), UShort.m10846boximpl(s2)) > 0) {
                        s = s2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return s;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return (short) 0;
    }
}
