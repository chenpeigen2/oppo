package androidx.compose.ui.unit;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ConstraintsKt {
    public static final long Constraints(int i, int i2, int i3, int i4) {
        if (!((i3 >= 0) & (i2 >= i) & (i4 >= i3) & (i >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return createConstraints(i, i2, i3, i4);
    }

    public static /* synthetic */ long Constraints$default(int i, int i2, int i3, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        return Constraints(i, i2, i3, i4);
    }

    public static final int bitsNeedForSizeUnchecked(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        return i < 262143 ? 18 : 255;
    }

    /* renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m4506constrain4WqzIAM(long j, long j2) {
        int i = (int) (j2 >> 32);
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        if (i < iM4500getMinWidthimpl) {
            i = iM4500getMinWidthimpl;
        }
        if (i <= iM4498getMaxWidthimpl) {
            iM4498getMaxWidthimpl = i;
        }
        int i2 = (int) (j2 & 4294967295L);
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        if (i2 < iM4499getMinHeightimpl) {
            i2 = iM4499getMinHeightimpl;
        }
        if (i2 <= iM4497getMaxHeightimpl) {
            iM4497getMaxHeightimpl = i2;
        }
        return (iM4498getMaxWidthimpl << 32) | (iM4497getMaxHeightimpl & 4294967295L);
    }

    /* renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m4507constrainN9IONVI(long j, long j2) {
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        int iM4500getMinWidthimpl2 = Constraints.m4500getMinWidthimpl(j2);
        if (iM4500getMinWidthimpl2 < iM4500getMinWidthimpl) {
            iM4500getMinWidthimpl2 = iM4500getMinWidthimpl;
        }
        if (iM4500getMinWidthimpl2 > iM4498getMaxWidthimpl) {
            iM4500getMinWidthimpl2 = iM4498getMaxWidthimpl;
        }
        int iM4498getMaxWidthimpl2 = Constraints.m4498getMaxWidthimpl(j2);
        if (iM4498getMaxWidthimpl2 >= iM4500getMinWidthimpl) {
            iM4500getMinWidthimpl = iM4498getMaxWidthimpl2;
        }
        if (iM4500getMinWidthimpl <= iM4498getMaxWidthimpl) {
            iM4498getMaxWidthimpl = iM4500getMinWidthimpl;
        }
        int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(j2);
        if (iM4499getMinHeightimpl2 < iM4499getMinHeightimpl) {
            iM4499getMinHeightimpl2 = iM4499getMinHeightimpl;
        }
        if (iM4499getMinHeightimpl2 > iM4497getMaxHeightimpl) {
            iM4499getMinHeightimpl2 = iM4497getMaxHeightimpl;
        }
        int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j2);
        if (iM4497getMaxHeightimpl2 >= iM4499getMinHeightimpl) {
            iM4499getMinHeightimpl = iM4497getMaxHeightimpl2;
        }
        if (iM4499getMinHeightimpl <= iM4497getMaxHeightimpl) {
            iM4497getMaxHeightimpl = iM4499getMinHeightimpl;
        }
        return Constraints(iM4500getMinWidthimpl2, iM4498getMaxWidthimpl, iM4499getMinHeightimpl2, iM4497getMaxHeightimpl);
    }

    /* renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m4508constrainHeightK40F9xA(int i, long j) {
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        if (i < iM4499getMinHeightimpl) {
            i = iM4499getMinHeightimpl;
        }
        return i > iM4497getMaxHeightimpl ? iM4497getMaxHeightimpl : i;
    }

    /* renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m4509constrainWidthK40F9xA(int i, long j) {
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        if (i < iM4500getMinWidthimpl) {
            i = iM4500getMinWidthimpl;
        }
        return i > iM4498getMaxWidthimpl ? iM4498getMaxWidthimpl : i;
    }

    public static final long createConstraints(int i, int i2, int i3, int i4) {
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iBitsNeedForSizeUnchecked = bitsNeedForSizeUnchecked(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int iBitsNeedForSizeUnchecked2 = bitsNeedForSizeUnchecked(i6);
        if (iBitsNeedForSizeUnchecked + iBitsNeedForSizeUnchecked2 > 31) {
            throwInvalidConstraintException(i6, i5);
        }
        int i7 = i2 + 1;
        int i8 = i4 + 1;
        int i9 = iBitsNeedForSizeUnchecked2 - 13;
        return ((i7 & (~(i7 >> 31))) << 33) | ((i9 >> 1) + (i9 & 1)) | (i << 2) | (i3 << (iBitsNeedForSizeUnchecked2 + 2)) | ((i8 & (~(i8 >> 31))) << (iBitsNeedForSizeUnchecked2 + 33));
    }

    public static /* synthetic */ void getMaxDimensionsAndFocusMask$annotations() {
    }

    /* renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m4510offsetNN6EwU(int i, int i2, long j) {
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j) + i;
        if (iM4500getMinWidthimpl < 0) {
            iM4500getMinWidthimpl = 0;
        }
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        if (iM4498getMaxWidthimpl != Integer.MAX_VALUE && (iM4498getMaxWidthimpl = iM4498getMaxWidthimpl + i) < 0) {
            iM4498getMaxWidthimpl = 0;
        }
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j) + i2;
        if (iM4499getMinHeightimpl < 0) {
            iM4499getMinHeightimpl = 0;
        }
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        return Constraints(iM4500getMinWidthimpl, iM4498getMaxWidthimpl, iM4499getMinHeightimpl, (iM4497getMaxHeightimpl == Integer.MAX_VALUE || (iM4497getMaxHeightimpl = iM4497getMaxHeightimpl + i2) >= 0) ? iM4497getMaxHeightimpl : 0);
    }

    /* renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m4511offsetNN6EwU$default(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return m4510offsetNN6EwU(i, i2, j);
    }

    public static final void throwInvalidConstraintException(int i, int i2) {
        throw new IllegalArgumentException(MutableVectorKt$$ExternalSyntheticOutline0.m("Can't represent a width of ", i, i2, " and height of ", " in Constraints"));
    }

    public static final Void throwInvalidConstraintsSizeException(int i) {
        throw new IllegalArgumentException(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Can't represent a size of ", " in Constraints"));
    }
}
