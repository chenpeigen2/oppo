package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OffsetMappingCalculator {
    private int[] ops = OpArray.m849constructorimpl(10);
    public int opsSize;

    /* renamed from: mapStep-C6u-MEY, reason: not valid java name */
    public static long m847mapStepC6uMEY(int i, int i2, int i3, int i4, boolean z) {
        int i5 = z ? i3 : i4;
        if (z) {
            i3 = i4;
        }
        if (i < i2) {
            return TextRangeKt.TextRange(i, i);
        }
        if (i == i2) {
            return i5 == 0 ? TextRangeKt.TextRange(i2, i3 + i2) : TextRangeKt.TextRange(i2, i2);
        }
        if (i < i2 + i5) {
            return i3 == 0 ? TextRangeKt.TextRange(i2, i2) : TextRangeKt.TextRange(i2, i3 + i2);
        }
        int i6 = (i - i5) + i3;
        return TextRangeKt.TextRange(i6, i6);
    }

    /* renamed from: map-fzxv0v0, reason: not valid java name */
    public final long m848mapfzxv0v0(int i, boolean z) {
        int iMax;
        int[] iArr = this.ops;
        int i2 = this.opsSize;
        if (i2 < 0) {
            iMax = i;
        } else if (z) {
            iMax = i;
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                int i6 = iArr[i4 + 1];
                int i7 = iArr[i4 + 2];
                long jM847mapStepC6uMEY = m847mapStepC6uMEY(i, i5, i6, i7, z);
                long jM847mapStepC6uMEY2 = m847mapStepC6uMEY(iMax, i5, i6, i7, z);
                TextRange.Companion companion = TextRange.Companion;
                i = Math.min((int) (jM847mapStepC6uMEY >> 32), (int) (jM847mapStepC6uMEY2 >> 32));
                iMax = Math.max((int) (jM847mapStepC6uMEY & 4294967295L), (int) (jM847mapStepC6uMEY2 & 4294967295L));
            }
        } else {
            iMax = i;
            for (int i8 = i2 - 1; -1 < i8; i8--) {
                int i9 = i8 * 3;
                int i10 = iArr[i9];
                int i11 = iArr[i9 + 1];
                int i12 = iArr[i9 + 2];
                long jM847mapStepC6uMEY3 = m847mapStepC6uMEY(i, i10, i11, i12, z);
                long jM847mapStepC6uMEY4 = m847mapStepC6uMEY(iMax, i10, i11, i12, z);
                TextRange.Companion companion2 = TextRange.Companion;
                i = Math.min((int) (jM847mapStepC6uMEY3 >> 32), (int) (jM847mapStepC6uMEY4 >> 32));
                iMax = Math.max((int) (jM847mapStepC6uMEY3 & 4294967295L), (int) (jM847mapStepC6uMEY4 & 4294967295L));
            }
        }
        return TextRangeKt.TextRange(i, iMax);
    }

    public final void recordEditOperation(int i, int i2, int i3) {
        if (!(i3 >= 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("Expected newLen to be ≥ 0, was " + i3);
        }
        int iMin = Math.min(i, i2);
        int iMax = Math.max(iMin, i2) - iMin;
        if (iMax >= 2 || iMax != i3) {
            int i4 = this.opsSize + 1;
            int[] iArr = this.ops;
            if (i4 > iArr.length / 3) {
                this.ops = OpArray.m850copyOfpSmdads(this.ops, Math.max(i4 * 2, (iArr.length / 3) * 2));
            }
            int[] iArr2 = this.ops;
            int i5 = this.opsSize * 3;
            iArr2[i5] = iMin;
            iArr2[i5 + 1] = iMax;
            iArr2[i5 + 2] = i3;
            this.opsSize = i4;
        }
    }
}
