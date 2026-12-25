package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SwitchColors {
    public final long checkedBorderColor;
    public final long checkedIconColor;
    public final long checkedThumbColor;
    public final long checkedTrackColor;
    public final long disabledCheckedBorderColor;
    public final long disabledCheckedIconColor;
    public final long disabledCheckedThumbColor;
    public final long disabledCheckedTrackColor;
    public final long disabledUncheckedBorderColor;
    public final long disabledUncheckedIconColor;
    public final long disabledUncheckedThumbColor;
    public final long disabledUncheckedTrackColor;
    public final long uncheckedBorderColor;
    public final long uncheckedIconColor;
    public final long uncheckedThumbColor;
    public final long uncheckedTrackColor;

    public SwitchColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.checkedThumbColor = j;
        this.checkedTrackColor = j2;
        this.checkedBorderColor = j3;
        this.checkedIconColor = j4;
        this.uncheckedThumbColor = j5;
        this.uncheckedTrackColor = j6;
        this.uncheckedBorderColor = j7;
        this.uncheckedIconColor = j8;
        this.disabledCheckedThumbColor = j9;
        this.disabledCheckedTrackColor = j10;
        this.disabledCheckedBorderColor = j11;
        this.disabledCheckedIconColor = j12;
        this.disabledUncheckedThumbColor = j13;
        this.disabledUncheckedTrackColor = j14;
        this.disabledUncheckedBorderColor = j15;
        this.disabledUncheckedIconColor = j16;
    }

    /* renamed from: copy-Q_H9qLU, reason: not valid java name */
    public final SwitchColors m1645copyQ_H9qLU(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25;
        long j26;
        long j27;
        long j28;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        long j34;
        long j35;
        long j36;
        long j37 = j != 16 ? j : this.checkedThumbColor;
        long j38 = j2 != 16 ? j2 : this.checkedTrackColor;
        long j39 = j3 != 16 ? j3 : this.checkedBorderColor;
        long j40 = j4 != 16 ? j4 : this.checkedIconColor;
        long j41 = j5 != 16 ? j5 : this.uncheckedThumbColor;
        long j42 = j6 != 16 ? j6 : this.uncheckedTrackColor;
        if (j7 != 16) {
            j17 = 16;
            j18 = j7;
        } else {
            j17 = 16;
            j18 = this.uncheckedBorderColor;
        }
        if (j8 != j17) {
            j19 = j18;
            j20 = j8;
        } else {
            j19 = j18;
            j20 = this.uncheckedIconColor;
        }
        if (j9 != j17) {
            j21 = j20;
            j22 = j9;
        } else {
            j21 = j20;
            j22 = this.disabledCheckedThumbColor;
        }
        if (j10 != j17) {
            j23 = j22;
            j24 = j10;
        } else {
            j23 = j22;
            j24 = this.disabledCheckedTrackColor;
        }
        if (j11 != j17) {
            j25 = j24;
            j26 = j11;
        } else {
            j25 = j24;
            j26 = this.disabledCheckedBorderColor;
        }
        if (j12 != j17) {
            j27 = j26;
            j28 = j12;
        } else {
            j27 = j26;
            j28 = this.disabledCheckedIconColor;
        }
        if (j13 != j17) {
            j29 = j28;
            j30 = j13;
        } else {
            j29 = j28;
            j30 = this.disabledUncheckedThumbColor;
        }
        if (j14 != j17) {
            j31 = j30;
            j32 = j14;
        } else {
            j31 = j30;
            j32 = this.disabledUncheckedTrackColor;
        }
        if (j15 != j17) {
            j33 = j32;
            j34 = j15;
        } else {
            j33 = j32;
            j34 = this.disabledUncheckedBorderColor;
        }
        if (j16 != j17) {
            j35 = j34;
            j36 = j16;
        } else {
            j35 = j34;
            j36 = this.disabledUncheckedIconColor;
        }
        return new SwitchColors(j37, j38, j39, j40, j41, j42, j19, j21, j23, j25, j27, j29, j31, j33, j35, j36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SwitchColors)) {
            return false;
        }
        SwitchColors switchColors = (SwitchColors) obj;
        long j = switchColors.checkedThumbColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.checkedThumbColor, j) && ULong.m10838equalsimpl0(this.checkedTrackColor, switchColors.checkedTrackColor) && ULong.m10838equalsimpl0(this.checkedBorderColor, switchColors.checkedBorderColor) && ULong.m10838equalsimpl0(this.checkedIconColor, switchColors.checkedIconColor) && ULong.m10838equalsimpl0(this.uncheckedThumbColor, switchColors.uncheckedThumbColor) && ULong.m10838equalsimpl0(this.uncheckedTrackColor, switchColors.uncheckedTrackColor) && ULong.m10838equalsimpl0(this.uncheckedBorderColor, switchColors.uncheckedBorderColor) && ULong.m10838equalsimpl0(this.uncheckedIconColor, switchColors.uncheckedIconColor) && ULong.m10838equalsimpl0(this.disabledCheckedThumbColor, switchColors.disabledCheckedThumbColor) && ULong.m10838equalsimpl0(this.disabledCheckedTrackColor, switchColors.disabledCheckedTrackColor) && ULong.m10838equalsimpl0(this.disabledCheckedBorderColor, switchColors.disabledCheckedBorderColor) && ULong.m10838equalsimpl0(this.disabledCheckedIconColor, switchColors.disabledCheckedIconColor) && ULong.m10838equalsimpl0(this.disabledUncheckedThumbColor, switchColors.disabledUncheckedThumbColor) && ULong.m10838equalsimpl0(this.disabledUncheckedTrackColor, switchColors.disabledUncheckedTrackColor) && ULong.m10838equalsimpl0(this.disabledUncheckedBorderColor, switchColors.disabledUncheckedBorderColor) && ULong.m10838equalsimpl0(this.disabledUncheckedIconColor, switchColors.disabledUncheckedIconColor);
    }

    /* renamed from: getCheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1646getCheckedBorderColor0d7_KjU() {
        return this.checkedBorderColor;
    }

    /* renamed from: getCheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1647getCheckedIconColor0d7_KjU() {
        return this.checkedIconColor;
    }

    /* renamed from: getCheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1648getCheckedThumbColor0d7_KjU() {
        return this.checkedThumbColor;
    }

    /* renamed from: getCheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1649getCheckedTrackColor0d7_KjU() {
        return this.checkedTrackColor;
    }

    /* renamed from: getDisabledCheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1650getDisabledCheckedBorderColor0d7_KjU() {
        return this.disabledCheckedBorderColor;
    }

    /* renamed from: getDisabledCheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1651getDisabledCheckedIconColor0d7_KjU() {
        return this.disabledCheckedIconColor;
    }

    /* renamed from: getDisabledCheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1652getDisabledCheckedThumbColor0d7_KjU() {
        return this.disabledCheckedThumbColor;
    }

    /* renamed from: getDisabledCheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1653getDisabledCheckedTrackColor0d7_KjU() {
        return this.disabledCheckedTrackColor;
    }

    /* renamed from: getDisabledUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1654getDisabledUncheckedBorderColor0d7_KjU() {
        return this.disabledUncheckedBorderColor;
    }

    /* renamed from: getDisabledUncheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1655getDisabledUncheckedIconColor0d7_KjU() {
        return this.disabledUncheckedIconColor;
    }

    /* renamed from: getDisabledUncheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1656getDisabledUncheckedThumbColor0d7_KjU() {
        return this.disabledUncheckedThumbColor;
    }

    /* renamed from: getDisabledUncheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1657getDisabledUncheckedTrackColor0d7_KjU() {
        return this.disabledUncheckedTrackColor;
    }

    /* renamed from: getUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1658getUncheckedBorderColor0d7_KjU() {
        return this.uncheckedBorderColor;
    }

    /* renamed from: getUncheckedIconColor-0d7_KjU, reason: not valid java name */
    public final long m1659getUncheckedIconColor0d7_KjU() {
        return this.uncheckedIconColor;
    }

    /* renamed from: getUncheckedThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1660getUncheckedThumbColor0d7_KjU() {
        return this.uncheckedThumbColor;
    }

    /* renamed from: getUncheckedTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1661getUncheckedTrackColor0d7_KjU() {
        return this.uncheckedTrackColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.disabledUncheckedIconColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.checkedThumbColor) * 31, 31, this.checkedTrackColor), 31, this.checkedBorderColor), 31, this.checkedIconColor), 31, this.uncheckedThumbColor), 31, this.uncheckedTrackColor), 31, this.uncheckedBorderColor), 31, this.uncheckedIconColor), 31, this.disabledCheckedThumbColor), 31, this.disabledCheckedTrackColor), 31, this.disabledCheckedBorderColor), 31, this.disabledCheckedIconColor), 31, this.disabledUncheckedThumbColor), 31, this.disabledUncheckedTrackColor), 31, this.disabledUncheckedBorderColor);
    }
}
