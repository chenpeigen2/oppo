package kotlin.collections.unsigned;

import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UArraysKt___UArraysJvmKt {
    /* renamed from: asList--ajY-9A, reason: not valid java name */
    public static final List<UInt> m10871asListajY9A(int[] iArr) {
        UArraysKt___UArraysJvmKt$asList$1 uArraysKt___UArraysJvmKt$asList$1 = new UArraysKt___UArraysJvmKt$asList$1();
        uArraysKt___UArraysJvmKt$asList$1.$this_asList = iArr;
        VarHandle.storeStoreFence();
        return uArraysKt___UArraysJvmKt$asList$1;
    }

    /* renamed from: asList-GBYM_sE, reason: not valid java name */
    public static final List<UByte> m10872asListGBYM_sE(byte[] bArr) {
        UArraysKt___UArraysJvmKt$asList$3 uArraysKt___UArraysJvmKt$asList$3 = new UArraysKt___UArraysJvmKt$asList$3();
        uArraysKt___UArraysJvmKt$asList$3.$this_asList = bArr;
        VarHandle.storeStoreFence();
        return uArraysKt___UArraysJvmKt$asList$3;
    }

    /* renamed from: asList-QwZRm1k, reason: not valid java name */
    public static final List<ULong> m10873asListQwZRm1k(long[] jArr) {
        UArraysKt___UArraysJvmKt$asList$2 uArraysKt___UArraysJvmKt$asList$2 = new UArraysKt___UArraysJvmKt$asList$2();
        uArraysKt___UArraysJvmKt$asList$2.$this_asList = jArr;
        VarHandle.storeStoreFence();
        return uArraysKt___UArraysJvmKt$asList$2;
    }

    /* renamed from: asList-rL5Bavg, reason: not valid java name */
    public static final List<UShort> m10874asListrL5Bavg(short[] sArr) {
        UArraysKt___UArraysJvmKt$asList$4 uArraysKt___UArraysJvmKt$asList$4 = new UArraysKt___UArraysJvmKt$asList$4();
        uArraysKt___UArraysJvmKt$asList$4.$this_asList = sArr;
        VarHandle.storeStoreFence();
        return uArraysKt___UArraysJvmKt$asList$4;
    }

    /* renamed from: binarySearch-2fe2U9s, reason: not valid java name */
    public static final int m10875binarySearch2fe2U9s(int[] iArr, int i, int i2, int i3) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = iArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i2, i3, length);
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int iCompare = Intrinsics.compare(iArr[i5] ^ Integer.MIN_VALUE, Integer.MIN_VALUE ^ i);
            if (iCompare < 0) {
                i2 = i5 + 1;
            } else {
                if (iCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* renamed from: binarySearch-EtDCXyQ, reason: not valid java name */
    public static final int m10876binarySearchEtDCXyQ(short[] sArr, short s, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = sArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = s & 65535;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int iCompare = Intrinsics.compare(sArr[i5] ^ (-2147483648), Integer.MIN_VALUE ^ i3);
            if (iCompare < 0) {
                i = i5 + 1;
            } else {
                if (iCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: binarySearch-K6DWlUc, reason: not valid java name */
    public static final int m10877binarySearchK6DWlUc(long[] jArr, long j, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = jArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iCompare = Intrinsics.compare(jArr[i4] ^ Long.MIN_VALUE, Long.MIN_VALUE ^ j);
            if (iCompare < 0) {
                i = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: binarySearch-WpHrYlw, reason: not valid java name */
    public static final int m10878binarySearchWpHrYlw(byte[] bArr, byte b, int i, int i2) {
        AbstractList.Companion companion = AbstractList.Companion;
        int length = bArr.length;
        companion.getClass();
        AbstractList.Companion.checkRangeIndexes$kotlin_stdlib(i, i2, length);
        int i3 = b & FastPairConstants.GO_INTENT_NOT_SET;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int iCompare = Intrinsics.compare(bArr[i5] ^ FastPairConstants.GO_INTENT_MIN, Integer.MIN_VALUE ^ i3);
            if (iCompare < 0) {
                i = i5 + 1;
            } else {
                if (iCompare <= 0) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }
}
