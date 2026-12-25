package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.ui.graphics.Color;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldColors {
    public final long cursorColor;
    public final long disabledContainerColor;
    public final long disabledIndicatorColor;
    public final long disabledLabelColor;
    public final long disabledLeadingIconColor;
    public final long disabledPlaceholderColor;
    public final long disabledPrefixColor;
    public final long disabledSuffixColor;
    public final long disabledSupportingTextColor;
    public final long disabledTextColor;
    public final long disabledTrailingIconColor;
    public final long errorContainerColor;
    public final long errorCursorColor;
    public final long errorIndicatorColor;
    public final long errorLabelColor;
    public final long errorLeadingIconColor;
    public final long errorPlaceholderColor;
    public final long errorPrefixColor;
    public final long errorSuffixColor;
    public final long errorSupportingTextColor;
    public final long errorTextColor;
    public final long errorTrailingIconColor;
    public final long focusedContainerColor;
    public final long focusedIndicatorColor;
    public final long focusedLabelColor;
    public final long focusedLeadingIconColor;
    public final long focusedPlaceholderColor;
    public final long focusedPrefixColor;
    public final long focusedSuffixColor;
    public final long focusedSupportingTextColor;
    public final long focusedTextColor;
    public final long focusedTrailingIconColor;
    private final TextSelectionColors textSelectionColors;
    public final long unfocusedContainerColor;
    public final long unfocusedIndicatorColor;
    public final long unfocusedLabelColor;
    public final long unfocusedLeadingIconColor;
    public final long unfocusedPlaceholderColor;
    public final long unfocusedPrefixColor;
    public final long unfocusedSuffixColor;
    public final long unfocusedSupportingTextColor;
    public final long unfocusedTextColor;
    public final long unfocusedTrailingIconColor;

    public TextFieldColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42) {
        this.focusedTextColor = j;
        this.unfocusedTextColor = j2;
        this.disabledTextColor = j3;
        this.errorTextColor = j4;
        this.focusedContainerColor = j5;
        this.unfocusedContainerColor = j6;
        this.disabledContainerColor = j7;
        this.errorContainerColor = j8;
        this.cursorColor = j9;
        this.errorCursorColor = j10;
        this.textSelectionColors = textSelectionColors;
        this.focusedIndicatorColor = j11;
        this.unfocusedIndicatorColor = j12;
        this.disabledIndicatorColor = j13;
        this.errorIndicatorColor = j14;
        this.focusedLeadingIconColor = j15;
        this.unfocusedLeadingIconColor = j16;
        this.disabledLeadingIconColor = j17;
        this.errorLeadingIconColor = j18;
        this.focusedTrailingIconColor = j19;
        this.unfocusedTrailingIconColor = j20;
        this.disabledTrailingIconColor = j21;
        this.errorTrailingIconColor = j22;
        this.focusedLabelColor = j23;
        this.unfocusedLabelColor = j24;
        this.disabledLabelColor = j25;
        this.errorLabelColor = j26;
        this.focusedPlaceholderColor = j27;
        this.unfocusedPlaceholderColor = j28;
        this.disabledPlaceholderColor = j29;
        this.errorPlaceholderColor = j30;
        this.focusedSupportingTextColor = j31;
        this.unfocusedSupportingTextColor = j32;
        this.disabledSupportingTextColor = j33;
        this.errorSupportingTextColor = j34;
        this.focusedPrefixColor = j35;
        this.unfocusedPrefixColor = j36;
        this.disabledPrefixColor = j37;
        this.errorPrefixColor = j38;
        this.focusedSuffixColor = j39;
        this.unfocusedSuffixColor = j40;
        this.disabledSuffixColor = j41;
        this.errorSuffixColor = j42;
    }

    /* renamed from: containerColor-XeAY9LY, reason: not valid java name */
    public final long m1665containerColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledContainerColor : z2 ? this.errorContainerColor : z3 ? this.focusedContainerColor : this.unfocusedContainerColor;
    }

    /* renamed from: copy-ejIjP34, reason: not valid java name */
    public final TextFieldColors m1666copyejIjP34(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42) {
        long j43;
        long j44;
        long j45;
        long j46;
        long j47;
        long j48;
        long j49;
        long j50;
        TextSelectionColors textSelectionColors2;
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
        long j61;
        long j62;
        long j63;
        long j64;
        long j65;
        long j66;
        long j67;
        long j68;
        long j69;
        long j70;
        long j71;
        long j72;
        long j73;
        long j74;
        long j75;
        long j76;
        long j77;
        long j78;
        long j79;
        long j80;
        long j81;
        long j82;
        long j83;
        long j84;
        long j85;
        long j86;
        long j87;
        long j88;
        long j89;
        long j90;
        long j91;
        long j92;
        long j93;
        long j94;
        long j95;
        long j96;
        long j97;
        long j98;
        long j99;
        long j100;
        long j101;
        long j102;
        long j103;
        long j104;
        long j105;
        long j106;
        long j107;
        long j108;
        long j109;
        long j110;
        long j111;
        long j112;
        long j113;
        long j114 = j != 16 ? j : this.focusedTextColor;
        long j115 = j2 != 16 ? j2 : this.unfocusedTextColor;
        long j116 = j3 != 16 ? j3 : this.disabledTextColor;
        long j117 = j4 != 16 ? j4 : this.errorTextColor;
        long j118 = j5 != 16 ? j5 : this.focusedContainerColor;
        long j119 = j6 != 16 ? j6 : this.unfocusedContainerColor;
        if (j7 != 16) {
            j43 = 16;
            j44 = j7;
        } else {
            j43 = 16;
            j44 = this.disabledContainerColor;
        }
        if (j8 != j43) {
            j45 = j44;
            j46 = j8;
        } else {
            j45 = j44;
            j46 = this.errorContainerColor;
        }
        if (j9 != j43) {
            j47 = j46;
            j48 = j9;
        } else {
            j47 = j46;
            j48 = this.cursorColor;
        }
        if (j10 != j43) {
            j49 = j48;
            j50 = j10;
        } else {
            j49 = j48;
            j50 = this.errorCursorColor;
        }
        long j120 = j43;
        TextFieldColors$$ExternalSyntheticLambda0 textFieldColors$$ExternalSyntheticLambda0 = new TextFieldColors$$ExternalSyntheticLambda0();
        textFieldColors$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        long j121 = j50;
        TextSelectionColors textSelectionColorsTakeOrElse$material3 = takeOrElse$material3(textSelectionColors, textFieldColors$$ExternalSyntheticLambda0);
        if (j11 != j120) {
            textSelectionColors2 = textSelectionColorsTakeOrElse$material3;
            j51 = j11;
        } else {
            textSelectionColors2 = textSelectionColorsTakeOrElse$material3;
            j51 = this.focusedIndicatorColor;
        }
        if (j12 != j120) {
            j52 = j51;
            j53 = j12;
        } else {
            j52 = j51;
            j53 = this.unfocusedIndicatorColor;
        }
        if (j13 != j120) {
            j54 = j53;
            j55 = j13;
        } else {
            j54 = j53;
            j55 = this.disabledIndicatorColor;
        }
        if (j14 != j120) {
            j56 = j55;
            j57 = j14;
        } else {
            j56 = j55;
            j57 = this.errorIndicatorColor;
        }
        if (j15 != j120) {
            j58 = j57;
            j59 = j15;
        } else {
            j58 = j57;
            j59 = this.focusedLeadingIconColor;
        }
        if (j16 != j120) {
            j60 = j59;
            j61 = j16;
        } else {
            j60 = j59;
            j61 = this.unfocusedLeadingIconColor;
        }
        if (j17 != j120) {
            j62 = j61;
            j63 = j17;
        } else {
            j62 = j61;
            j63 = this.disabledLeadingIconColor;
        }
        if (j18 != j120) {
            j64 = j63;
            j65 = j18;
        } else {
            j64 = j63;
            j65 = this.errorLeadingIconColor;
        }
        if (j19 != j120) {
            j66 = j65;
            j67 = j19;
        } else {
            j66 = j65;
            j67 = this.focusedTrailingIconColor;
        }
        if (j20 != j120) {
            j68 = j67;
            j69 = j20;
        } else {
            j68 = j67;
            j69 = this.unfocusedTrailingIconColor;
        }
        if (j21 != j120) {
            j70 = j69;
            j71 = j21;
        } else {
            j70 = j69;
            j71 = this.disabledTrailingIconColor;
        }
        if (j22 != j120) {
            j72 = j71;
            j73 = j22;
        } else {
            j72 = j71;
            j73 = this.errorTrailingIconColor;
        }
        if (j23 != j120) {
            j74 = j73;
            j75 = j23;
        } else {
            j74 = j73;
            j75 = this.focusedLabelColor;
        }
        if (j24 != j120) {
            j76 = j75;
            j77 = j24;
        } else {
            j76 = j75;
            j77 = this.unfocusedLabelColor;
        }
        if (j25 != j120) {
            j78 = j77;
            j79 = j25;
        } else {
            j78 = j77;
            j79 = this.disabledLabelColor;
        }
        if (j26 != j120) {
            j80 = j79;
            j81 = j26;
        } else {
            j80 = j79;
            j81 = this.errorLabelColor;
        }
        if (j27 != j120) {
            j82 = j81;
            j83 = j27;
        } else {
            j82 = j81;
            j83 = this.focusedPlaceholderColor;
        }
        if (j28 != j120) {
            j84 = j83;
            j85 = j28;
        } else {
            j84 = j83;
            j85 = this.unfocusedPlaceholderColor;
        }
        if (j29 != j120) {
            j86 = j85;
            j87 = j29;
        } else {
            j86 = j85;
            j87 = this.disabledPlaceholderColor;
        }
        if (j30 != j120) {
            j88 = j87;
            j89 = j30;
        } else {
            j88 = j87;
            j89 = this.errorPlaceholderColor;
        }
        if (j31 != j120) {
            j90 = j89;
            j91 = j31;
        } else {
            j90 = j89;
            j91 = this.focusedSupportingTextColor;
        }
        if (j32 != j120) {
            j92 = j91;
            j93 = j32;
        } else {
            j92 = j91;
            j93 = this.unfocusedSupportingTextColor;
        }
        if (j33 != j120) {
            j94 = j93;
            j95 = j33;
        } else {
            j94 = j93;
            j95 = this.disabledSupportingTextColor;
        }
        if (j34 != j120) {
            j96 = j95;
            j97 = j34;
        } else {
            j96 = j95;
            j97 = this.errorSupportingTextColor;
        }
        if (j35 != j120) {
            j98 = j97;
            j99 = j35;
        } else {
            j98 = j97;
            j99 = this.focusedPrefixColor;
        }
        if (j36 != j120) {
            j100 = j99;
            j101 = j36;
        } else {
            j100 = j99;
            j101 = this.unfocusedPrefixColor;
        }
        if (j37 != j120) {
            j102 = j101;
            j103 = j37;
        } else {
            j102 = j101;
            j103 = this.disabledPrefixColor;
        }
        if (j38 != j120) {
            j104 = j103;
            j105 = j38;
        } else {
            j104 = j103;
            j105 = this.errorPrefixColor;
        }
        if (j39 != j120) {
            j106 = j105;
            j107 = j39;
        } else {
            j106 = j105;
            j107 = this.focusedSuffixColor;
        }
        if (j40 != j120) {
            j108 = j107;
            j109 = j40;
        } else {
            j108 = j107;
            j109 = this.unfocusedSuffixColor;
        }
        if (j41 != j120) {
            j110 = j109;
            j111 = j41;
        } else {
            j110 = j109;
            j111 = this.disabledSuffixColor;
        }
        if (j42 != j120) {
            j112 = j111;
            j113 = j42;
        } else {
            j112 = j111;
            j113 = this.errorSuffixColor;
        }
        return new TextFieldColors(j114, j115, j116, j117, j118, j119, j45, j47, j49, j121, textSelectionColors2, j52, j54, j56, j58, j60, j62, j64, j66, j68, j70, j72, j74, j76, j78, j80, j82, j84, j86, j88, j90, j92, j94, j96, j98, j100, j102, j104, j106, j108, j110, j112, j113);
    }

    /* renamed from: cursorColor-vNxB06k, reason: not valid java name */
    public final long m1667cursorColorvNxB06k(boolean z) {
        return z ? this.errorCursorColor : this.cursorColor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TextFieldColors)) {
            return false;
        }
        TextFieldColors textFieldColors = (TextFieldColors) obj;
        long j = textFieldColors.focusedTextColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.focusedTextColor, j) && ULong.m10838equalsimpl0(this.unfocusedTextColor, textFieldColors.unfocusedTextColor) && ULong.m10838equalsimpl0(this.disabledTextColor, textFieldColors.disabledTextColor) && ULong.m10838equalsimpl0(this.errorTextColor, textFieldColors.errorTextColor) && ULong.m10838equalsimpl0(this.focusedContainerColor, textFieldColors.focusedContainerColor) && ULong.m10838equalsimpl0(this.unfocusedContainerColor, textFieldColors.unfocusedContainerColor) && ULong.m10838equalsimpl0(this.disabledContainerColor, textFieldColors.disabledContainerColor) && ULong.m10838equalsimpl0(this.errorContainerColor, textFieldColors.errorContainerColor) && ULong.m10838equalsimpl0(this.cursorColor, textFieldColors.cursorColor) && ULong.m10838equalsimpl0(this.errorCursorColor, textFieldColors.errorCursorColor) && Intrinsics.areEqual(this.textSelectionColors, textFieldColors.textSelectionColors) && ULong.m10838equalsimpl0(this.focusedIndicatorColor, textFieldColors.focusedIndicatorColor) && ULong.m10838equalsimpl0(this.unfocusedIndicatorColor, textFieldColors.unfocusedIndicatorColor) && ULong.m10838equalsimpl0(this.disabledIndicatorColor, textFieldColors.disabledIndicatorColor) && ULong.m10838equalsimpl0(this.errorIndicatorColor, textFieldColors.errorIndicatorColor) && ULong.m10838equalsimpl0(this.focusedLeadingIconColor, textFieldColors.focusedLeadingIconColor) && ULong.m10838equalsimpl0(this.unfocusedLeadingIconColor, textFieldColors.unfocusedLeadingIconColor) && ULong.m10838equalsimpl0(this.disabledLeadingIconColor, textFieldColors.disabledLeadingIconColor) && ULong.m10838equalsimpl0(this.errorLeadingIconColor, textFieldColors.errorLeadingIconColor) && ULong.m10838equalsimpl0(this.focusedTrailingIconColor, textFieldColors.focusedTrailingIconColor) && ULong.m10838equalsimpl0(this.unfocusedTrailingIconColor, textFieldColors.unfocusedTrailingIconColor) && ULong.m10838equalsimpl0(this.disabledTrailingIconColor, textFieldColors.disabledTrailingIconColor) && ULong.m10838equalsimpl0(this.errorTrailingIconColor, textFieldColors.errorTrailingIconColor) && ULong.m10838equalsimpl0(this.focusedLabelColor, textFieldColors.focusedLabelColor) && ULong.m10838equalsimpl0(this.unfocusedLabelColor, textFieldColors.unfocusedLabelColor) && ULong.m10838equalsimpl0(this.disabledLabelColor, textFieldColors.disabledLabelColor) && ULong.m10838equalsimpl0(this.errorLabelColor, textFieldColors.errorLabelColor) && ULong.m10838equalsimpl0(this.focusedPlaceholderColor, textFieldColors.focusedPlaceholderColor) && ULong.m10838equalsimpl0(this.unfocusedPlaceholderColor, textFieldColors.unfocusedPlaceholderColor) && ULong.m10838equalsimpl0(this.disabledPlaceholderColor, textFieldColors.disabledPlaceholderColor) && ULong.m10838equalsimpl0(this.errorPlaceholderColor, textFieldColors.errorPlaceholderColor) && ULong.m10838equalsimpl0(this.focusedSupportingTextColor, textFieldColors.focusedSupportingTextColor) && ULong.m10838equalsimpl0(this.unfocusedSupportingTextColor, textFieldColors.unfocusedSupportingTextColor) && ULong.m10838equalsimpl0(this.disabledSupportingTextColor, textFieldColors.disabledSupportingTextColor) && ULong.m10838equalsimpl0(this.errorSupportingTextColor, textFieldColors.errorSupportingTextColor) && ULong.m10838equalsimpl0(this.focusedPrefixColor, textFieldColors.focusedPrefixColor) && ULong.m10838equalsimpl0(this.unfocusedPrefixColor, textFieldColors.unfocusedPrefixColor) && ULong.m10838equalsimpl0(this.disabledPrefixColor, textFieldColors.disabledPrefixColor) && ULong.m10838equalsimpl0(this.errorPrefixColor, textFieldColors.errorPrefixColor) && ULong.m10838equalsimpl0(this.focusedSuffixColor, textFieldColors.focusedSuffixColor) && ULong.m10838equalsimpl0(this.unfocusedSuffixColor, textFieldColors.unfocusedSuffixColor) && ULong.m10838equalsimpl0(this.disabledSuffixColor, textFieldColors.disabledSuffixColor) && ULong.m10838equalsimpl0(this.errorSuffixColor, textFieldColors.errorSuffixColor);
    }

    /* renamed from: getCursorColor-0d7_KjU, reason: not valid java name */
    public final long m1668getCursorColor0d7_KjU() {
        return this.cursorColor;
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1669getDisabledContainerColor0d7_KjU() {
        return this.disabledContainerColor;
    }

    /* renamed from: getDisabledIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1670getDisabledIndicatorColor0d7_KjU() {
        return this.disabledIndicatorColor;
    }

    /* renamed from: getDisabledLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1671getDisabledLabelColor0d7_KjU() {
        return this.disabledLabelColor;
    }

    /* renamed from: getDisabledLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1672getDisabledLeadingIconColor0d7_KjU() {
        return this.disabledLeadingIconColor;
    }

    /* renamed from: getDisabledPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1673getDisabledPlaceholderColor0d7_KjU() {
        return this.disabledPlaceholderColor;
    }

    /* renamed from: getDisabledPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1674getDisabledPrefixColor0d7_KjU() {
        return this.disabledPrefixColor;
    }

    /* renamed from: getDisabledSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1675getDisabledSuffixColor0d7_KjU() {
        return this.disabledSuffixColor;
    }

    /* renamed from: getDisabledSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1676getDisabledSupportingTextColor0d7_KjU() {
        return this.disabledSupportingTextColor;
    }

    /* renamed from: getDisabledTextColor-0d7_KjU, reason: not valid java name */
    public final long m1677getDisabledTextColor0d7_KjU() {
        return this.disabledTextColor;
    }

    /* renamed from: getDisabledTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1678getDisabledTrailingIconColor0d7_KjU() {
        return this.disabledTrailingIconColor;
    }

    /* renamed from: getErrorContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1679getErrorContainerColor0d7_KjU() {
        return this.errorContainerColor;
    }

    /* renamed from: getErrorCursorColor-0d7_KjU, reason: not valid java name */
    public final long m1680getErrorCursorColor0d7_KjU() {
        return this.errorCursorColor;
    }

    /* renamed from: getErrorIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1681getErrorIndicatorColor0d7_KjU() {
        return this.errorIndicatorColor;
    }

    /* renamed from: getErrorLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1682getErrorLabelColor0d7_KjU() {
        return this.errorLabelColor;
    }

    /* renamed from: getErrorLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1683getErrorLeadingIconColor0d7_KjU() {
        return this.errorLeadingIconColor;
    }

    /* renamed from: getErrorPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1684getErrorPlaceholderColor0d7_KjU() {
        return this.errorPlaceholderColor;
    }

    /* renamed from: getErrorPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1685getErrorPrefixColor0d7_KjU() {
        return this.errorPrefixColor;
    }

    /* renamed from: getErrorSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1686getErrorSuffixColor0d7_KjU() {
        return this.errorSuffixColor;
    }

    /* renamed from: getErrorSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1687getErrorSupportingTextColor0d7_KjU() {
        return this.errorSupportingTextColor;
    }

    /* renamed from: getErrorTextColor-0d7_KjU, reason: not valid java name */
    public final long m1688getErrorTextColor0d7_KjU() {
        return this.errorTextColor;
    }

    /* renamed from: getErrorTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1689getErrorTrailingIconColor0d7_KjU() {
        return this.errorTrailingIconColor;
    }

    /* renamed from: getFocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1690getFocusedContainerColor0d7_KjU() {
        return this.focusedContainerColor;
    }

    /* renamed from: getFocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1691getFocusedIndicatorColor0d7_KjU() {
        return this.focusedIndicatorColor;
    }

    /* renamed from: getFocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1692getFocusedLabelColor0d7_KjU() {
        return this.focusedLabelColor;
    }

    /* renamed from: getFocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1693getFocusedLeadingIconColor0d7_KjU() {
        return this.focusedLeadingIconColor;
    }

    /* renamed from: getFocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1694getFocusedPlaceholderColor0d7_KjU() {
        return this.focusedPlaceholderColor;
    }

    /* renamed from: getFocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1695getFocusedPrefixColor0d7_KjU() {
        return this.focusedPrefixColor;
    }

    /* renamed from: getFocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1696getFocusedSuffixColor0d7_KjU() {
        return this.focusedSuffixColor;
    }

    /* renamed from: getFocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1697getFocusedSupportingTextColor0d7_KjU() {
        return this.focusedSupportingTextColor;
    }

    /* renamed from: getFocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m1698getFocusedTextColor0d7_KjU() {
        return this.focusedTextColor;
    }

    /* renamed from: getFocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1699getFocusedTrailingIconColor0d7_KjU() {
        return this.focusedTrailingIconColor;
    }

    public final TextSelectionColors getTextSelectionColors() {
        return this.textSelectionColors;
    }

    /* renamed from: getUnfocusedContainerColor-0d7_KjU, reason: not valid java name */
    public final long m1700getUnfocusedContainerColor0d7_KjU() {
        return this.unfocusedContainerColor;
    }

    /* renamed from: getUnfocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m1701getUnfocusedIndicatorColor0d7_KjU() {
        return this.unfocusedIndicatorColor;
    }

    /* renamed from: getUnfocusedLabelColor-0d7_KjU, reason: not valid java name */
    public final long m1702getUnfocusedLabelColor0d7_KjU() {
        return this.unfocusedLabelColor;
    }

    /* renamed from: getUnfocusedLeadingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1703getUnfocusedLeadingIconColor0d7_KjU() {
        return this.unfocusedLeadingIconColor;
    }

    /* renamed from: getUnfocusedPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m1704getUnfocusedPlaceholderColor0d7_KjU() {
        return this.unfocusedPlaceholderColor;
    }

    /* renamed from: getUnfocusedPrefixColor-0d7_KjU, reason: not valid java name */
    public final long m1705getUnfocusedPrefixColor0d7_KjU() {
        return this.unfocusedPrefixColor;
    }

    /* renamed from: getUnfocusedSuffixColor-0d7_KjU, reason: not valid java name */
    public final long m1706getUnfocusedSuffixColor0d7_KjU() {
        return this.unfocusedSuffixColor;
    }

    /* renamed from: getUnfocusedSupportingTextColor-0d7_KjU, reason: not valid java name */
    public final long m1707getUnfocusedSupportingTextColor0d7_KjU() {
        return this.unfocusedSupportingTextColor;
    }

    /* renamed from: getUnfocusedTextColor-0d7_KjU, reason: not valid java name */
    public final long m1708getUnfocusedTextColor0d7_KjU() {
        return this.unfocusedTextColor;
    }

    /* renamed from: getUnfocusedTrailingIconColor-0d7_KjU, reason: not valid java name */
    public final long m1709getUnfocusedTrailingIconColor0d7_KjU() {
        return this.unfocusedTrailingIconColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.errorSuffixColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((this.textSelectionColors.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.focusedTextColor) * 31, 31, this.unfocusedTextColor), 31, this.disabledTextColor), 31, this.errorTextColor), 31, this.focusedContainerColor), 31, this.unfocusedContainerColor), 31, this.disabledContainerColor), 31, this.errorContainerColor), 31, this.cursorColor), 31, this.errorCursorColor)) * 31, 31, this.focusedIndicatorColor), 31, this.unfocusedIndicatorColor), 31, this.disabledIndicatorColor), 31, this.errorIndicatorColor), 31, this.focusedLeadingIconColor), 31, this.unfocusedLeadingIconColor), 31, this.disabledLeadingIconColor), 31, this.errorLeadingIconColor), 31, this.focusedTrailingIconColor), 31, this.unfocusedTrailingIconColor), 31, this.disabledTrailingIconColor), 31, this.errorTrailingIconColor), 31, this.focusedLabelColor), 31, this.unfocusedLabelColor), 31, this.disabledLabelColor), 31, this.errorLabelColor), 31, this.focusedPlaceholderColor), 31, this.unfocusedPlaceholderColor), 31, this.disabledPlaceholderColor), 31, this.errorPlaceholderColor), 31, this.focusedSupportingTextColor), 31, this.unfocusedSupportingTextColor), 31, this.disabledSupportingTextColor), 31, this.errorSupportingTextColor), 31, this.focusedPrefixColor), 31, this.unfocusedPrefixColor), 31, this.disabledPrefixColor), 31, this.errorPrefixColor), 31, this.focusedSuffixColor), 31, this.unfocusedSuffixColor), 31, this.disabledSuffixColor);
    }

    /* renamed from: indicatorColor-XeAY9LY, reason: not valid java name */
    public final long m1710indicatorColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledIndicatorColor : z2 ? this.errorIndicatorColor : z3 ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
    }

    public final TextSelectionColors takeOrElse$material3(TextSelectionColors textSelectionColors, Function0 function0) {
        return textSelectionColors == null ? (TextSelectionColors) function0.invoke() : textSelectionColors;
    }

    /* renamed from: textColor-XeAY9LY, reason: not valid java name */
    public final long m1711textColorXeAY9LY(boolean z, boolean z2, boolean z3) {
        return !z ? this.disabledTextColor : z2 ? this.errorTextColor : z3 ? this.focusedTextColor : this.unfocusedTextColor;
    }
}
