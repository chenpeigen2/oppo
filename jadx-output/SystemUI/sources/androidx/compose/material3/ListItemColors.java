package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Color;
import kotlin.Deprecated;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListItemColors {
    public final long containerColor;
    public final long contentColor;
    public final long disabledContainerColor;
    public final long disabledContentColor;
    public final long disabledLeadingContentColor;
    public final long disabledOverlineContentColor;
    public final long disabledSupportingContentColor;
    public final long disabledTrailingContentColor;
    public final long draggedContainerColor;
    public final long draggedContentColor;
    public final long draggedLeadingContentColor;
    public final long draggedOverlineContentColor;
    public final long draggedSupportingContentColor;
    public final long draggedTrailingContentColor;
    public final long leadingContentColor;
    public final long overlineContentColor;
    public final long selectedContainerColor;
    public final long selectedContentColor;
    public final long selectedLeadingContentColor;
    public final long selectedOverlineContentColor;
    public final long selectedSupportingContentColor;
    public final long selectedTrailingContentColor;
    public final long supportingContentColor;
    public final long trailingContentColor;

    public ListItemColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24) {
        this.containerColor = j;
        this.contentColor = j2;
        this.leadingContentColor = j3;
        this.trailingContentColor = j4;
        this.overlineContentColor = j5;
        this.supportingContentColor = j6;
        this.disabledContainerColor = j7;
        this.disabledContentColor = j8;
        this.disabledLeadingContentColor = j9;
        this.disabledTrailingContentColor = j10;
        this.disabledOverlineContentColor = j11;
        this.disabledSupportingContentColor = j12;
        this.selectedContainerColor = j13;
        this.selectedContentColor = j14;
        this.selectedLeadingContentColor = j15;
        this.selectedTrailingContentColor = j16;
        this.selectedOverlineContentColor = j17;
        this.selectedSupportingContentColor = j18;
        this.draggedContainerColor = j19;
        this.draggedContentColor = j20;
        this.draggedLeadingContentColor = j21;
        this.draggedTrailingContentColor = j22;
        this.draggedOverlineContentColor = j23;
        this.draggedSupportingContentColor = j24;
    }

    @Deprecated
    /* renamed from: getDisabledHeadlineColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1389getDisabledHeadlineColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getDisabledLeadingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1390getDisabledLeadingIconColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getDisabledTrailingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1391getDisabledTrailingIconColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getHeadlineColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1392getHeadlineColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getLeadingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1393getLeadingIconColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getOverlineColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1394getOverlineColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getSupportingTextColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1395getSupportingTextColor0d7_KjU$annotations() {
    }

    @Deprecated
    /* renamed from: getTrailingIconColor-0d7_KjU$annotations, reason: not valid java name */
    public static /* synthetic */ void m1396getTrailingIconColor0d7_KjU$annotations() {
    }

    /* renamed from: containerColor-XeAY9LY, reason: not valid java name */
    public final long m1397containerColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledContainerColor : z3 ? this.draggedContainerColor : z2 ? this.selectedContainerColor : this.containerColor;
    }

    /* renamed from: contentColor-XeAY9LY, reason: not valid java name */
    public final long m1398contentColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledContentColor : z3 ? this.draggedContentColor : z2 ? this.selectedContentColor : this.contentColor;
    }

    @Deprecated
    /* renamed from: copy-5r9EGqc, reason: not valid java name */
    public final ListItemColors m1399copy5r9EGqc(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9) {
        ListItemColors listItemColors;
        long j10;
        if (j != 16) {
            listItemColors = this;
            j10 = j;
        } else {
            listItemColors = this;
            j10 = listItemColors.containerColor;
        }
        long jM1418getHeadlineColor0d7_KjU = j2 != 16 ? j2 : listItemColors.m1418getHeadlineColor0d7_KjU();
        long jM1420getLeadingIconColor0d7_KjU = j3 != 16 ? j3 : listItemColors.m1420getLeadingIconColor0d7_KjU();
        long jM1421getOverlineColor0d7_KjU = j4 != 16 ? j4 : listItemColors.m1421getOverlineColor0d7_KjU();
        long jM1430getSupportingTextColor0d7_KjU = j5 != 16 ? j5 : listItemColors.m1430getSupportingTextColor0d7_KjU();
        long jM1432getTrailingIconColor0d7_KjU = j6 != 16 ? j6 : listItemColors.m1432getTrailingIconColor0d7_KjU();
        long jM1405getDisabledHeadlineColor0d7_KjU = j7 != 16 ? j7 : listItemColors.m1405getDisabledHeadlineColor0d7_KjU();
        long jM1407getDisabledLeadingIconColor0d7_KjU = j8 != 16 ? j8 : listItemColors.m1407getDisabledLeadingIconColor0d7_KjU();
        long jM1411getDisabledTrailingIconColor0d7_KjU = j9 != 16 ? j9 : listItemColors.m1411getDisabledTrailingIconColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        return new ListItemColors(j10, jM1418getHeadlineColor0d7_KjU, jM1420getLeadingIconColor0d7_KjU, jM1432getTrailingIconColor0d7_KjU, jM1421getOverlineColor0d7_KjU, jM1430getSupportingTextColor0d7_KjU, companion.m3028getUnspecified0d7_KjU(), jM1405getDisabledHeadlineColor0d7_KjU, jM1407getDisabledLeadingIconColor0d7_KjU, jM1411getDisabledTrailingIconColor0d7_KjU, companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU(), companion.m3028getUnspecified0d7_KjU());
    }

    /* renamed from: copy-KKJ9vVU, reason: not valid java name */
    public final ListItemColors m1400copyKKJ9vVU(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24) {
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
        long j37;
        long j38;
        long j39;
        long j40;
        long j41;
        long j42;
        long j43;
        long j44;
        long j45;
        long j46;
        long j47;
        long j48;
        long j49;
        long j50;
        long j51;
        long j52;
        long j53;
        long j54;
        long j55;
        long j56;
        long j57;
        long j58;
        long j59;
        long j60;
        long j61 = j != 16 ? j : this.containerColor;
        long j62 = j2 != 16 ? j2 : this.contentColor;
        long j63 = j3 != 16 ? j3 : this.leadingContentColor;
        long j64 = j4 != 16 ? j4 : this.trailingContentColor;
        long j65 = j5 != 16 ? j5 : this.overlineContentColor;
        long j66 = j6 != 16 ? j6 : this.supportingContentColor;
        if (j7 != 16) {
            j25 = 16;
            j26 = j7;
        } else {
            j25 = 16;
            j26 = this.disabledContainerColor;
        }
        if (j8 != j25) {
            j27 = j26;
            j28 = j8;
        } else {
            j27 = j26;
            j28 = this.disabledContentColor;
        }
        if (j9 != j25) {
            j29 = j28;
            j30 = j9;
        } else {
            j29 = j28;
            j30 = this.disabledLeadingContentColor;
        }
        if (j10 != j25) {
            j31 = j30;
            j32 = j10;
        } else {
            j31 = j30;
            j32 = this.disabledTrailingContentColor;
        }
        if (j11 != j25) {
            j33 = j32;
            j34 = j11;
        } else {
            j33 = j32;
            j34 = this.disabledOverlineContentColor;
        }
        if (j12 != j25) {
            j35 = j34;
            j36 = j12;
        } else {
            j35 = j34;
            j36 = this.disabledSupportingContentColor;
        }
        if (j13 != j25) {
            j37 = j36;
            j38 = j13;
        } else {
            j37 = j36;
            j38 = this.selectedContainerColor;
        }
        if (j14 != j25) {
            j39 = j38;
            j40 = j14;
        } else {
            j39 = j38;
            j40 = this.selectedContentColor;
        }
        if (j15 != j25) {
            j41 = j40;
            j42 = j15;
        } else {
            j41 = j40;
            j42 = this.selectedLeadingContentColor;
        }
        if (j16 != j25) {
            j43 = j42;
            j44 = j16;
        } else {
            j43 = j42;
            j44 = this.selectedTrailingContentColor;
        }
        if (j17 != j25) {
            j45 = j44;
            j46 = j17;
        } else {
            j45 = j44;
            j46 = this.selectedOverlineContentColor;
        }
        if (j18 != j25) {
            j47 = j46;
            j48 = j18;
        } else {
            j47 = j46;
            j48 = this.selectedSupportingContentColor;
        }
        if (j19 != j25) {
            j49 = j48;
            j50 = j19;
        } else {
            j49 = j48;
            j50 = this.draggedContainerColor;
        }
        if (j20 != j25) {
            j51 = j50;
            j52 = j20;
        } else {
            j51 = j50;
            j52 = this.draggedContentColor;
        }
        if (j21 != j25) {
            j53 = j52;
            j54 = j21;
        } else {
            j53 = j52;
            j54 = this.draggedLeadingContentColor;
        }
        if (j22 != j25) {
            j55 = j54;
            j56 = j22;
        } else {
            j55 = j54;
            j56 = this.draggedTrailingContentColor;
        }
        if (j23 != j25) {
            j57 = j56;
            j58 = j23;
        } else {
            j57 = j56;
            j58 = this.draggedOverlineContentColor;
        }
        if (j24 != j25) {
            j59 = j58;
            j60 = j24;
        } else {
            j59 = j58;
            j60 = this.draggedSupportingContentColor;
        }
        return new ListItemColors(j61, j62, j63, j64, j65, j66, j27, j29, j31, j33, j35, j37, j39, j41, j43, j45, j47, j49, j51, j53, j55, j57, j59, j60);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListItemColors)) {
            return false;
        }
        ListItemColors listItemColors = (ListItemColors) obj;
        long j = listItemColors.containerColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.containerColor, j) && ULong.m10838equalsimpl0(this.contentColor, listItemColors.contentColor) && ULong.m10838equalsimpl0(this.leadingContentColor, listItemColors.leadingContentColor) && ULong.m10838equalsimpl0(this.trailingContentColor, listItemColors.trailingContentColor) && ULong.m10838equalsimpl0(this.overlineContentColor, listItemColors.overlineContentColor) && ULong.m10838equalsimpl0(this.supportingContentColor, listItemColors.supportingContentColor) && ULong.m10838equalsimpl0(this.disabledContainerColor, listItemColors.disabledContainerColor) && ULong.m10838equalsimpl0(this.disabledContentColor, listItemColors.disabledContentColor) && ULong.m10838equalsimpl0(this.disabledLeadingContentColor, listItemColors.disabledLeadingContentColor) && ULong.m10838equalsimpl0(this.disabledTrailingContentColor, listItemColors.disabledTrailingContentColor) && ULong.m10838equalsimpl0(this.disabledOverlineContentColor, listItemColors.disabledOverlineContentColor) && ULong.m10838equalsimpl0(this.disabledSupportingContentColor, listItemColors.disabledSupportingContentColor) && ULong.m10838equalsimpl0(this.selectedContainerColor, listItemColors.selectedContainerColor) && ULong.m10838equalsimpl0(this.selectedContentColor, listItemColors.selectedContentColor) && ULong.m10838equalsimpl0(this.selectedLeadingContentColor, listItemColors.selectedLeadingContentColor) && ULong.m10838equalsimpl0(this.selectedTrailingContentColor, listItemColors.selectedTrailingContentColor) && ULong.m10838equalsimpl0(this.selectedOverlineContentColor, listItemColors.selectedOverlineContentColor) && ULong.m10838equalsimpl0(this.selectedSupportingContentColor, listItemColors.selectedSupportingContentColor) && ULong.m10838equalsimpl0(this.draggedContainerColor, listItemColors.draggedContainerColor) && ULong.m10838equalsimpl0(this.draggedContentColor, listItemColors.draggedContentColor) && ULong.m10838equalsimpl0(this.draggedLeadingContentColor, listItemColors.draggedLeadingContentColor) && ULong.m10838equalsimpl0(this.draggedTrailingContentColor, listItemColors.draggedTrailingContentColor) && ULong.m10838equalsimpl0(this.draggedOverlineContentColor, listItemColors.draggedOverlineContentColor) && ULong.m10838equalsimpl0(this.draggedSupportingContentColor, listItemColors.draggedSupportingContentColor);
    }

    /* renamed from: getContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1401getContainerColor0d7_KjU() {
        return this.containerColor;
    }

    /* renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    public final long m1402getContentColor0d7_KjU() {
        return this.contentColor;
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1403getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* renamed from: getDisabledContentColor-0d7_KjU, reason: not valid java name */
    public final long m1404getDisabledContentColor0d7_KjU() {
        return this.disabledContentColor;
    }

    /* renamed from: getDisabledHeadlineColor-0d7_KjU, reason: not valid java name */
    public final long m1405getDisabledHeadlineColor0d7_KjU() {
        return this.disabledContentColor;
    }

    /* renamed from: getDisabledLeadingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1406getDisabledLeadingContentColor0d7_KjU() {
        return this.disabledLeadingContentColor;
    }

    /* renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1407getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingContentColor;
    }

    /* renamed from: getDisabledOverlineContentColor-0d7_KjU, reason: not valid java name */
    public final long m1408getDisabledOverlineContentColor0d7_KjU() {
        return this.disabledOverlineContentColor;
    }

    /* renamed from: getDisabledSupportingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1409getDisabledSupportingContentColor0d7_KjU() {
        return this.disabledSupportingContentColor;
    }

    /* renamed from: getDisabledTrailingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1410getDisabledTrailingContentColor0d7_KjU() {
        return this.disabledTrailingContentColor;
    }

    /* renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1411getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingContentColor;
    }

    /* renamed from: getDraggedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1412getDraggedContainerColor0d7_KjU() {
        return this.draggedContainerColor;
    }

    /* renamed from: getDraggedContentColor-0d7_KjU, reason: not valid java name */
    public final long m1413getDraggedContentColor0d7_KjU() {
        return this.draggedContentColor;
    }

    /* renamed from: getDraggedLeadingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1414getDraggedLeadingContentColor0d7_KjU() {
        return this.draggedLeadingContentColor;
    }

    /* renamed from: getDraggedOverlineContentColor-0d7_KjU, reason: not valid java name */
    public final long m1415getDraggedOverlineContentColor0d7_KjU() {
        return this.draggedOverlineContentColor;
    }

    /* renamed from: getDraggedSupportingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1416getDraggedSupportingContentColor0d7_KjU() {
        return this.draggedSupportingContentColor;
    }

    /* renamed from: getDraggedTrailingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1417getDraggedTrailingContentColor0d7_KjU() {
        return this.draggedTrailingContentColor;
    }

    /* renamed from: getHeadlineColor-0d7_KjU, reason: not valid java name */
    public final long m1418getHeadlineColor0d7_KjU() {
        return this.contentColor;
    }

    /* renamed from: getLeadingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1419getLeadingContentColor0d7_KjU() {
        return this.leadingContentColor;
    }

    /* renamed from: getLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1420getLeadingIconColor0d7_KjU() {
        return this.leadingContentColor;
    }

    /* renamed from: getOverlineColor-0d7_KjU, reason: not valid java name */
    public final long m1421getOverlineColor0d7_KjU() {
        return this.overlineContentColor;
    }

    /* renamed from: getOverlineContentColor-0d7_KjU, reason: not valid java name */
    public final long m1422getOverlineContentColor0d7_KjU() {
        return this.overlineContentColor;
    }

    /* renamed from: getSelectedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1423getSelectedContainerColor0d7_KjU() {
        return this.selectedContainerColor;
    }

    /* renamed from: getSelectedContentColor-0d7_KjU, reason: not valid java name */
    public final long m1424getSelectedContentColor0d7_KjU() {
        return this.selectedContentColor;
    }

    /* renamed from: getSelectedLeadingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1425getSelectedLeadingContentColor0d7_KjU() {
        return this.selectedLeadingContentColor;
    }

    /* renamed from: getSelectedOverlineContentColor-0d7_KjU, reason: not valid java name */
    public final long m1426getSelectedOverlineContentColor0d7_KjU() {
        return this.selectedOverlineContentColor;
    }

    /* renamed from: getSelectedSupportingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1427getSelectedSupportingContentColor0d7_KjU() {
        return this.selectedSupportingContentColor;
    }

    /* renamed from: getSelectedTrailingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1428getSelectedTrailingContentColor0d7_KjU() {
        return this.selectedTrailingContentColor;
    }

    /* renamed from: getSupportingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1429getSupportingContentColor0d7_KjU() {
        return this.supportingContentColor;
    }

    /* renamed from: getSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1430getSupportingTextColor0d7_KjU() {
        return this.supportingContentColor;
    }

    /* renamed from: getTrailingContentColor-0d7_KjU, reason: not valid java name */
    public final long m1431getTrailingContentColor0d7_KjU() {
        return this.trailingContentColor;
    }

    /* renamed from: getTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1432getTrailingIconColor0d7_KjU() {
        return this.trailingContentColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.draggedSupportingContentColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.containerColor) * 31, 31, this.contentColor), 31, this.leadingContentColor), 31, this.trailingContentColor), 31, this.overlineContentColor), 31, this.supportingContentColor), 31, this.disabledContainerColor), 31, this.disabledContentColor), 31, this.disabledLeadingContentColor), 31, this.disabledTrailingContentColor), 31, this.disabledOverlineContentColor), 31, this.disabledSupportingContentColor), 31, this.selectedContainerColor), 31, this.selectedContentColor), 31, this.selectedLeadingContentColor), 31, this.selectedTrailingContentColor), 31, this.selectedOverlineContentColor), 31, this.selectedSupportingContentColor), 31, this.draggedContainerColor), 31, this.draggedContentColor), 31, this.draggedLeadingContentColor), 31, this.draggedTrailingContentColor), 31, this.draggedOverlineContentColor);
    }

    /* renamed from: leadingContentColor-XeAY9LY, reason: not valid java name */
    public final long m1433leadingContentColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledLeadingContentColor : z3 ? this.draggedLeadingContentColor : z2 ? this.selectedLeadingContentColor : this.leadingContentColor;
    }

    /* renamed from: overlineContentColor-XeAY9LY, reason: not valid java name */
    public final long m1434overlineContentColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledOverlineContentColor : z3 ? this.draggedOverlineContentColor : z2 ? this.selectedOverlineContentColor : this.overlineContentColor;
    }

    /* renamed from: supportingContentColor-XeAY9LY, reason: not valid java name */
    public final long m1435supportingContentColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledSupportingContentColor : z3 ? this.draggedSupportingContentColor : z2 ? this.selectedSupportingContentColor : this.supportingContentColor;
    }

    /* renamed from: trailingContentColor-XeAY9LY, reason: not valid java name */
    public final long m1436trailingContentColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledTrailingContentColor : z3 ? this.draggedTrailingContentColor : z2 ? this.selectedTrailingContentColor : this.trailingContentColor;
    }
}
