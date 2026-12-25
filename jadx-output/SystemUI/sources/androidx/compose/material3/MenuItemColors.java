package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuItemColors {
    public final long containerColor;
    public final long disabledContainerColor;
    public final long disabledLeadingIconColor;
    public final long disabledTextColor;
    public final long disabledTrailingIconColor;
    public final long leadingIconColor;
    public final long selectedContainerColor;
    public final long selectedLeadingIconColor;
    public final long selectedTextColor;
    public final long selectedTrailingIconColor;
    public final long textColor;
    public final long trailingIconColor;

    /* JADX WARN: Illegal instructions before constructor call */
    public MenuItemColors(long j, long j2, long j3, long j4, long j5, long j6) {
        Color.Companion companion = Color.Companion;
        this(j, j2, j3, j4, j5, j6, companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU());
    }

    /* renamed from: getContainerColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1484getContainerColor0d7_KjU$annotations() {
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1485getDisabledContainerColor0d7_KjU$annotations() {
    }

    /* renamed from: getSelectedContainerColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1486getSelectedContainerColor0d7_KjU$annotations() {
    }

    /* renamed from: getSelectedLeadingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1487getSelectedLeadingIconColor0d7_KjU$annotations() {
    }

    /* renamed from: getSelectedTextColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1488getSelectedTextColor0d7_KjU$annotations() {
    }

    /* renamed from: getSelectedTrailingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1489getSelectedTrailingIconColor0d7_KjU$annotations() {
    }

    /* renamed from: copy-2qZNXz8, reason: not valid java name */
    public final MenuItemColors m1490copy2qZNXz8(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        long j22;
        long j23;
        long j24;
        long j25 = j != 16 ? j : this.textColor;
        long j26 = j3 != 16 ? j3 : this.leadingIconColor;
        long j27 = j4 != 16 ? j4 : this.trailingIconColor;
        long j28 = j5 != 16 ? j5 : this.disabledTextColor;
        long j29 = j7 != 16 ? j7 : this.disabledLeadingIconColor;
        long j30 = j8 != 16 ? j8 : this.disabledTrailingIconColor;
        if (j2 != 16) {
            j13 = 16;
            j14 = j2;
        } else {
            j13 = 16;
            j14 = this.containerColor;
        }
        if (j6 != j13) {
            j15 = j14;
            j16 = j6;
        } else {
            j15 = j14;
            j16 = this.disabledContainerColor;
        }
        if (j9 != j13) {
            j17 = j16;
            j18 = j9;
        } else {
            j17 = j16;
            j18 = this.selectedTextColor;
        }
        if (j11 != j13) {
            j19 = j18;
            j20 = j11;
        } else {
            j19 = j18;
            j20 = this.selectedLeadingIconColor;
        }
        if (j12 != j13) {
            j21 = j20;
            j22 = j12;
        } else {
            j21 = j20;
            j22 = this.selectedTrailingIconColor;
        }
        if (j10 != j13) {
            j23 = j22;
            j24 = j10;
        } else {
            j23 = j22;
            j24 = this.selectedContainerColor;
        }
        return new MenuItemColors(j25, j26, j27, j28, j29, j30, j15, j17, j19, j21, j23, j24);
    }

    /* renamed from: copy-tNS2XkQ, reason: not valid java name */
    public final MenuItemColors m1491copytNS2XkQ(long j, long j2, long j3, long j4, long j5, long j6) {
        return new MenuItemColors(j != 16 ? j : this.textColor, j2 != 16 ? j2 : this.leadingIconColor, j3 != 16 ? j3 : this.trailingIconColor, j4 != 16 ? j4 : this.disabledTextColor, j5 != 16 ? j5 : this.disabledLeadingIconColor, j6 != 16 ? j6 : this.disabledTrailingIconColor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof MenuItemColors)) {
            return false;
        }
        MenuItemColors menuItemColors = (MenuItemColors) obj;
        long j = menuItemColors.textColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.textColor, j) && ULong.m10838equalsimpl0(this.containerColor, menuItemColors.containerColor) && ULong.m10838equalsimpl0(this.leadingIconColor, menuItemColors.leadingIconColor) && ULong.m10838equalsimpl0(this.trailingIconColor, menuItemColors.trailingIconColor) && ULong.m10838equalsimpl0(this.disabledTextColor, menuItemColors.disabledTextColor) && ULong.m10838equalsimpl0(this.disabledLeadingIconColor, menuItemColors.disabledLeadingIconColor) && ULong.m10838equalsimpl0(this.disabledTrailingIconColor, menuItemColors.disabledTrailingIconColor) && ULong.m10838equalsimpl0(this.disabledContainerColor, menuItemColors.disabledContainerColor) && ULong.m10838equalsimpl0(this.selectedContainerColor, menuItemColors.selectedContainerColor) && ULong.m10838equalsimpl0(this.selectedTextColor, menuItemColors.selectedTextColor) && ULong.m10838equalsimpl0(this.selectedLeadingIconColor, menuItemColors.selectedLeadingIconColor) && ULong.m10838equalsimpl0(this.selectedTrailingIconColor, menuItemColors.selectedTrailingIconColor);
    }

    /* renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1492getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1493getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1494getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingIconColor;
    }

    /* renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m1495getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1496getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingIconColor;
    }

    /* renamed from: getLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1497getLeadingIconColor0d7_KjU() {
        return this.leadingIconColor;
    }

    /* renamed from: getSelectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1498getSelectedContainerColor0d7_KjU() {
        return this.selectedContainerColor;
    }

    /* renamed from: getSelectedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1499getSelectedLeadingIconColor0d7_KjU() {
        return this.selectedLeadingIconColor;
    }

    /* renamed from: getSelectedTextColor-0d7_KjU, reason: not valid java name */
    public final long m1500getSelectedTextColor0d7_KjU() {
        return this.selectedTextColor;
    }

    /* renamed from: getSelectedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1501getSelectedTrailingIconColor0d7_KjU() {
        return this.selectedTrailingIconColor;
    }

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m1502getTextColor0d7_KjU() {
        return this.textColor;
    }

    /* renamed from: getTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1503getTrailingIconColor0d7_KjU() {
        return this.trailingIconColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.selectedTrailingIconColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.textColor) * 31, 31, this.containerColor), 31, this.leadingIconColor), 31, this.trailingIconColor), 31, this.disabledTextColor), 31, this.disabledLeadingIconColor), 31, this.disabledTrailingIconColor), 31, this.disabledContainerColor), 31, this.selectedContainerColor), 31, this.selectedTextColor), 31, this.selectedLeadingIconColor);
    }

    public MenuItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        this.textColor = j;
        this.leadingIconColor = j2;
        this.trailingIconColor = j3;
        this.disabledTextColor = j4;
        this.disabledLeadingIconColor = j5;
        this.disabledTrailingIconColor = j6;
        this.containerColor = j7;
        this.disabledContainerColor = j8;
        this.selectedContainerColor = j12;
        this.selectedTextColor = j9;
        this.selectedLeadingIconColor = j10;
        this.selectedTrailingIconColor = j11;
    }
}
