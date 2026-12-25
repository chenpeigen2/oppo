package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderColors {
    public final long activeTickColor;
    public final long activeTrackColor;
    public final long disabledActiveTickColor;
    public final long disabledActiveTrackColor;
    public final long disabledInactiveTickColor;
    public final long disabledInactiveTrackColor;
    public final long disabledThumbColor;
    public final long inactiveTickColor;
    public final long inactiveTrackColor;
    public final long thumbColor;

    public SliderColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        this.thumbColor = j;
        this.activeTrackColor = j2;
        this.activeTickColor = j3;
        this.inactiveTrackColor = j4;
        this.inactiveTickColor = j5;
        this.disabledThumbColor = j6;
        this.disabledActiveTrackColor = j7;
        this.disabledActiveTickColor = j8;
        this.disabledInactiveTrackColor = j9;
        this.disabledInactiveTickColor = j10;
    }

    /* renamed from: copy--K518z4, reason: not valid java name */
    public final SliderColors m1598copyK518z4(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19 = j != 16 ? j : this.thumbColor;
        long j20 = j2 != 16 ? j2 : this.activeTrackColor;
        long j21 = j3 != 16 ? j3 : this.activeTickColor;
        long j22 = j4 != 16 ? j4 : this.inactiveTrackColor;
        long j23 = j5 != 16 ? j5 : this.inactiveTickColor;
        long j24 = j6 != 16 ? j6 : this.disabledThumbColor;
        if (j7 != 16) {
            j11 = 16;
            j12 = j7;
        } else {
            j11 = 16;
            j12 = this.disabledActiveTrackColor;
        }
        if (j8 != j11) {
            j13 = j12;
            j14 = j8;
        } else {
            j13 = j12;
            j14 = this.disabledActiveTickColor;
        }
        if (j9 != j11) {
            j15 = j14;
            j16 = j9;
        } else {
            j15 = j14;
            j16 = this.disabledInactiveTrackColor;
        }
        if (j10 != j11) {
            j17 = j16;
            j18 = j10;
        } else {
            j17 = j16;
            j18 = this.disabledInactiveTickColor;
        }
        return new SliderColors(j19, j20, j21, j22, j23, j24, j13, j15, j17, j18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SliderColors)) {
            return false;
        }
        SliderColors sliderColors = (SliderColors) obj;
        long j = sliderColors.thumbColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.thumbColor, j) && ULong.m10838equalsimpl0(this.activeTrackColor, sliderColors.activeTrackColor) && ULong.m10838equalsimpl0(this.activeTickColor, sliderColors.activeTickColor) && ULong.m10838equalsimpl0(this.inactiveTrackColor, sliderColors.inactiveTrackColor) && ULong.m10838equalsimpl0(this.inactiveTickColor, sliderColors.inactiveTickColor) && ULong.m10838equalsimpl0(this.disabledThumbColor, sliderColors.disabledThumbColor) && ULong.m10838equalsimpl0(this.disabledActiveTrackColor, sliderColors.disabledActiveTrackColor) && ULong.m10838equalsimpl0(this.disabledActiveTickColor, sliderColors.disabledActiveTickColor) && ULong.m10838equalsimpl0(this.disabledInactiveTrackColor, sliderColors.disabledInactiveTrackColor) && ULong.m10838equalsimpl0(this.disabledInactiveTickColor, sliderColors.disabledInactiveTickColor);
    }

    /* renamed from: getActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1599getActiveTickColor0d7_KjU() {
        return this.activeTickColor;
    }

    /* renamed from: getActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1600getActiveTrackColor0d7_KjU() {
        return this.activeTrackColor;
    }

    /* renamed from: getDisabledActiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1601getDisabledActiveTickColor0d7_KjU() {
        return this.disabledActiveTickColor;
    }

    /* renamed from: getDisabledActiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1602getDisabledActiveTrackColor0d7_KjU() {
        return this.disabledActiveTrackColor;
    }

    /* renamed from: getDisabledInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1603getDisabledInactiveTickColor0d7_KjU() {
        return this.disabledInactiveTickColor;
    }

    /* renamed from: getDisabledInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1604getDisabledInactiveTrackColor0d7_KjU() {
        return this.disabledInactiveTrackColor;
    }

    /* renamed from: getDisabledThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1605getDisabledThumbColor0d7_KjU() {
        return this.disabledThumbColor;
    }

    /* renamed from: getInactiveTickColor-0d7_KjU, reason: not valid java name */
    public final long m1606getInactiveTickColor0d7_KjU() {
        return this.inactiveTickColor;
    }

    /* renamed from: getInactiveTrackColor-0d7_KjU, reason: not valid java name */
    public final long m1607getInactiveTrackColor0d7_KjU() {
        return this.inactiveTrackColor;
    }

    /* renamed from: getThumbColor-0d7_KjU, reason: not valid java name */
    public final long m1608getThumbColor0d7_KjU() {
        return this.thumbColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.disabledInactiveTickColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.thumbColor) * 31, 31, this.activeTrackColor), 31, this.activeTickColor), 31, this.inactiveTrackColor), 31, this.inactiveTickColor), 31, this.disabledThumbColor), 31, this.disabledActiveTrackColor), 31, this.disabledActiveTickColor), 31, this.disabledInactiveTrackColor);
    }

    /* renamed from: tickColor-WaAFU9c$material3, reason: not valid java name */
    public final long m1609tickColorWaAFU9c$material3(boolean z, boolean z2) {
        return z ? z2 ? this.activeTickColor : this.inactiveTickColor : z2 ? this.disabledActiveTickColor : this.disabledInactiveTickColor;
    }

    /* renamed from: trackColor-WaAFU9c$material3, reason: not valid java name */
    public final long m1610trackColorWaAFU9c$material3(boolean z, boolean z2) {
        return z ? z2 ? this.activeTrackColor : this.inactiveTrackColor : z2 ? this.disabledActiveTrackColor : this.disabledInactiveTrackColor;
    }
}
