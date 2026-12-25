package kotlin.collections;

import com.heytap.accessory.constant.FastPairConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class UArraySortingKt {
    /* renamed from: quickSort--nroSd4, reason: not valid java name */
    public static final void m10862quickSortnroSd4(long[] jArr, int i, int i2) {
        long j = jArr[(i + i2) / 2];
        int i3 = i;
        int i4 = i2;
        while (i3 <= i4) {
            while (Long.compareUnsigned(jArr[i3], j) < 0) {
                i3++;
            }
            while (Long.compareUnsigned(jArr[i4], j) > 0) {
                i4--;
            }
            if (i3 <= i4) {
                long j2 = jArr[i3];
                jArr[i3] = jArr[i4];
                jArr[i4] = j2;
                i3++;
                i4--;
            }
        }
        int i5 = i3 - 1;
        if (i < i5) {
            m10862quickSortnroSd4(jArr, i, i5);
        }
        if (i3 < i2) {
            m10862quickSortnroSd4(jArr, i3, i2);
        }
    }

    /* renamed from: quickSort-4UcCI2c, reason: not valid java name */
    public static final void m10863quickSort4UcCI2c(int i, int i2, byte[] bArr) {
        int i3;
        byte b = bArr[(i + i2) / 2];
        int i4 = i;
        int i5 = i2;
        while (i4 <= i5) {
            while (true) {
                int i6 = bArr[i4] & FastPairConstants.GO_INTENT_NOT_SET;
                i3 = b & FastPairConstants.GO_INTENT_NOT_SET;
                if (Intrinsics.compare(i6, i3) >= 0) {
                    break;
                } else {
                    i4++;
                }
            }
            while (Intrinsics.compare(bArr[i5] & FastPairConstants.GO_INTENT_NOT_SET, i3) > 0) {
                i5--;
            }
            if (i4 <= i5) {
                byte b2 = bArr[i4];
                bArr[i4] = bArr[i5];
                bArr[i5] = b2;
                i4++;
                i5--;
            }
        }
        int i7 = i4 - 1;
        if (i < i7) {
            m10863quickSort4UcCI2c(i, i7, bArr);
        }
        if (i4 < i2) {
            m10863quickSort4UcCI2c(i4, i2, bArr);
        }
    }

    /* renamed from: quickSort-Aa5vz7o, reason: not valid java name */
    public static final void m10864quickSortAa5vz7o(short[] sArr, int i, int i2) {
        int i3;
        short s = sArr[(i + i2) / 2];
        int i4 = i;
        int i5 = i2;
        while (i4 <= i5) {
            while (true) {
                i3 = s & 65535;
                if (Intrinsics.compare(sArr[i4] & 65535, i3) >= 0) {
                    break;
                } else {
                    i4++;
                }
            }
            while (Intrinsics.compare(sArr[i5] & 65535, i3) > 0) {
                i5--;
            }
            if (i4 <= i5) {
                short s2 = sArr[i4];
                sArr[i4] = sArr[i5];
                sArr[i5] = s2;
                i4++;
                i5--;
            }
        }
        int i6 = i4 - 1;
        if (i < i6) {
            m10864quickSortAa5vz7o(sArr, i, i6);
        }
        if (i4 < i2) {
            m10864quickSortAa5vz7o(sArr, i4, i2);
        }
    }

    /* renamed from: quickSort-oBK06Vg, reason: not valid java name */
    public static final void m10865quickSortoBK06Vg(int i, int i2, int[] iArr) {
        int i3 = iArr[(i + i2) / 2];
        int i4 = i;
        int i5 = i2;
        while (i4 <= i5) {
            while (Integer.compareUnsigned(iArr[i4], i3) < 0) {
                i4++;
            }
            while (Integer.compareUnsigned(iArr[i5], i3) > 0) {
                i5--;
            }
            if (i4 <= i5) {
                int i6 = iArr[i4];
                iArr[i4] = iArr[i5];
                iArr[i5] = i6;
                i4++;
                i5--;
            }
        }
        int i7 = i4 - 1;
        if (i < i7) {
            m10865quickSortoBK06Vg(i, i7, iArr);
        }
        if (i4 < i2) {
            m10865quickSortoBK06Vg(i4, i2, iArr);
        }
    }

    /* renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m10866sortArraynroSd4(long[] jArr, int i, int i2) {
        m10862quickSortnroSd4(jArr, i, i2 - 1);
    }

    /* renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m10867sortArray4UcCI2c(byte[] bArr, int i, int i2) {
        m10863quickSort4UcCI2c(i, i2 - 1, bArr);
    }

    /* renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m10868sortArrayAa5vz7o(short[] sArr, int i, int i2) {
        m10864quickSortAa5vz7o(sArr, i, i2 - 1);
    }

    /* renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m10869sortArrayoBK06Vg(int[] iArr, int i, int i2) {
        m10865quickSortoBK06Vg(i, i2 - 1, iArr);
    }
}
