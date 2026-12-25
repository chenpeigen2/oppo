package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.state.ToggleableState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ULong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CheckboxColors {
    public final long checkedBorderColor;
    public final long checkedBoxColor;
    public final long checkedCheckmarkColor;
    public final long disabledBorderColor;
    public final long disabledCheckedBoxColor;
    public final long disabledCheckmarkColor;
    public final long disabledIndeterminateBorderColor;
    public final long disabledIndeterminateBoxColor;
    public final long disabledUncheckedBorderColor;
    public final long disabledUncheckedBoxColor;
    public final long uncheckedBorderColor;
    public final long uncheckedBoxColor;
    public final long uncheckedCheckmarkColor;

    public CheckboxColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.checkedCheckmarkColor = j;
        this.uncheckedCheckmarkColor = j2;
        this.checkedBoxColor = j3;
        this.uncheckedBoxColor = j4;
        this.disabledCheckedBoxColor = j5;
        this.disabledUncheckedBoxColor = j6;
        this.disabledIndeterminateBoxColor = j7;
        this.checkedBorderColor = j8;
        this.uncheckedBorderColor = j9;
        this.disabledBorderColor = j10;
        this.disabledUncheckedBorderColor = j11;
        this.disabledIndeterminateBorderColor = j12;
        this.disabledCheckmarkColor = j13;
    }

    public static FiniteAnimationSpec colorAnimationSpecForState(ToggleableState toggleableState, Composer composer, int i) {
        FiniteAnimationSpec finiteAnimationSpecValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1075456245, i, -1, "androidx.compose.material3.CheckboxColors.colorAnimationSpecForState (Checkbox.kt:904)");
        }
        if (toggleableState == ToggleableState.Off) {
            composer.startReplaceGroup(1539238463);
            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composer, 6);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1539331773);
            finiteAnimationSpecValue = MotionSchemeKt.value(MotionSchemeKeyTokens.DefaultEffects, composer, 6);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return finiteAnimationSpecValue;
    }

    public final State borderColor$material3(boolean z, ToggleableState toggleableState, Composer composer, int i) {
        long j;
        State stateRememberUpdatedState;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1009643462, i, -1, "androidx.compose.material3.CheckboxColors.borderColor (Checkbox.kt:877)");
        }
        if (z) {
            int iOrdinal = toggleableState.ordinal();
            if (iOrdinal == 0) {
                j = this.checkedBorderColor;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                j = this.checkedBorderColor;
            } else {
                j = this.uncheckedBorderColor;
            }
        } else {
            int iOrdinal2 = toggleableState.ordinal();
            if (iOrdinal2 == 0) {
                j = this.disabledBorderColor;
            } else if (iOrdinal2 == 1) {
                j = this.disabledUncheckedBorderColor;
            } else {
                if (iOrdinal2 != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                j = this.disabledIndeterminateBorderColor;
            }
        }
        long j2 = j;
        if (z) {
            composer.startReplaceGroup(633206758);
            stateRememberUpdatedState = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(j2, colorAnimationSpecForState(toggleableState, composer, (i >> 3) & 126), null, null, composer, 0, 12);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(633296968);
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m2994boximpl(j2), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateRememberUpdatedState;
    }

    public final State boxColor$material3(boolean z, ToggleableState toggleableState, Composer composer, int i) {
        long j;
        State stateRememberUpdatedState;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(360729865, i, -1, "androidx.compose.material3.CheckboxColors.boxColor (Checkbox.kt:845)");
        }
        if (z) {
            int iOrdinal = toggleableState.ordinal();
            if (iOrdinal == 0) {
                j = this.checkedBoxColor;
            } else if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                j = this.checkedBoxColor;
            } else {
                j = this.uncheckedBoxColor;
            }
        } else {
            int iOrdinal2 = toggleableState.ordinal();
            if (iOrdinal2 == 0) {
                j = this.disabledCheckedBoxColor;
            } else if (iOrdinal2 == 1) {
                j = this.disabledUncheckedBoxColor;
            } else {
                if (iOrdinal2 != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                j = this.disabledIndeterminateBoxColor;
            }
        }
        long j2 = j;
        if (z) {
            composer.startReplaceGroup(496026915);
            stateRememberUpdatedState = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(j2, colorAnimationSpecForState(toggleableState, composer, (i >> 3) & 126), null, null, composer, 0, 12);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(496117125);
            stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m2994boximpl(j2), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateRememberUpdatedState;
    }

    public final State checkmarkColor$material3(boolean z, ToggleableState toggleableState, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1811183725, i, -1, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:806)");
        }
        State stateM74animateColorAsStateeuL9pac = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(z ? toggleableState == ToggleableState.Off ? this.uncheckedCheckmarkColor : this.checkedCheckmarkColor : this.disabledCheckmarkColor, colorAnimationSpecForState(toggleableState, composer, (i >> 3) & 126), null, null, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM74animateColorAsStateeuL9pac;
    }

    /* renamed from: copy-daRQuJA, reason: not valid java name */
    public final CheckboxColors m1134copydaRQuJA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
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
        long j25;
        long j26;
        long j27;
        long j28 = j != 16 ? j : this.checkedCheckmarkColor;
        long j29 = j2 != 16 ? j2 : this.uncheckedCheckmarkColor;
        long j30 = j3 != 16 ? j3 : this.checkedBoxColor;
        long j31 = j4 != 16 ? j4 : this.uncheckedBoxColor;
        long j32 = j5 != 16 ? j5 : this.disabledCheckedBoxColor;
        long j33 = j6 != 16 ? j6 : this.disabledUncheckedBoxColor;
        if (j7 != 16) {
            j14 = 16;
            j15 = j7;
        } else {
            j14 = 16;
            j15 = this.disabledIndeterminateBoxColor;
        }
        if (j8 != j14) {
            j16 = j15;
            j17 = j8;
        } else {
            j16 = j15;
            j17 = this.checkedBorderColor;
        }
        if (j9 != j14) {
            j18 = j17;
            j19 = j9;
        } else {
            j18 = j17;
            j19 = this.uncheckedBorderColor;
        }
        if (j10 != j14) {
            j20 = j19;
            j21 = j10;
        } else {
            j20 = j19;
            j21 = this.disabledBorderColor;
        }
        if (j11 != j14) {
            j22 = j21;
            j23 = j11;
        } else {
            j22 = j21;
            j23 = this.disabledUncheckedBorderColor;
        }
        if (j12 != j14) {
            j24 = j23;
            j25 = j12;
        } else {
            j24 = j23;
            j25 = this.disabledIndeterminateBorderColor;
        }
        if (j13 != j14) {
            j26 = j25;
            j27 = j13;
        } else {
            j26 = j25;
            j27 = this.disabledCheckmarkColor;
        }
        return new CheckboxColors(j28, j29, j30, j31, j32, j33, j16, j18, j20, j22, j24, j26, j27);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CheckboxColors)) {
            return false;
        }
        CheckboxColors checkboxColors = (CheckboxColors) obj;
        long j = checkboxColors.checkedCheckmarkColor;
        Color.Companion companion = Color.Companion;
        return ULong.m10838equalsimpl0(this.checkedCheckmarkColor, j) && ULong.m10838equalsimpl0(this.uncheckedCheckmarkColor, checkboxColors.uncheckedCheckmarkColor) && ULong.m10838equalsimpl0(this.disabledCheckmarkColor, checkboxColors.disabledCheckmarkColor) && ULong.m10838equalsimpl0(this.checkedBoxColor, checkboxColors.checkedBoxColor) && ULong.m10838equalsimpl0(this.uncheckedBoxColor, checkboxColors.uncheckedBoxColor) && ULong.m10838equalsimpl0(this.disabledCheckedBoxColor, checkboxColors.disabledCheckedBoxColor) && ULong.m10838equalsimpl0(this.disabledUncheckedBoxColor, checkboxColors.disabledUncheckedBoxColor) && ULong.m10838equalsimpl0(this.disabledIndeterminateBoxColor, checkboxColors.disabledIndeterminateBoxColor) && ULong.m10838equalsimpl0(this.checkedBorderColor, checkboxColors.checkedBorderColor) && ULong.m10838equalsimpl0(this.uncheckedBorderColor, checkboxColors.uncheckedBorderColor) && ULong.m10838equalsimpl0(this.disabledBorderColor, checkboxColors.disabledBorderColor) && ULong.m10838equalsimpl0(this.disabledUncheckedBorderColor, checkboxColors.disabledUncheckedBorderColor) && ULong.m10838equalsimpl0(this.disabledIndeterminateBorderColor, checkboxColors.disabledIndeterminateBorderColor);
    }

    /* renamed from: getCheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1135getCheckedBorderColor0d7_KjU() {
        return this.checkedBorderColor;
    }

    /* renamed from: getCheckedBoxColor-0d7_KjU, reason: not valid java name */
    public final long m1136getCheckedBoxColor0d7_KjU() {
        return this.checkedBoxColor;
    }

    /* renamed from: getCheckedCheckmarkColor-0d7_KjU, reason: not valid java name */
    public final long m1137getCheckedCheckmarkColor0d7_KjU() {
        return this.checkedCheckmarkColor;
    }

    /* renamed from: getDisabledBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1138getDisabledBorderColor0d7_KjU() {
        return this.disabledBorderColor;
    }

    /* renamed from: getDisabledCheckedBoxColor-0d7_KjU, reason: not valid java name */
    public final long m1139getDisabledCheckedBoxColor0d7_KjU() {
        return this.disabledCheckedBoxColor;
    }

    /* renamed from: getDisabledCheckmarkColor-0d7_KjU, reason: not valid java name */
    public final long m1140getDisabledCheckmarkColor0d7_KjU() {
        return this.disabledCheckmarkColor;
    }

    /* renamed from: getDisabledIndeterminateBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1141getDisabledIndeterminateBorderColor0d7_KjU() {
        return this.disabledIndeterminateBorderColor;
    }

    /* renamed from: getDisabledIndeterminateBoxColor-0d7_KjU, reason: not valid java name */
    public final long m1142getDisabledIndeterminateBoxColor0d7_KjU() {
        return this.disabledIndeterminateBoxColor;
    }

    /* renamed from: getDisabledUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1143getDisabledUncheckedBorderColor0d7_KjU() {
        return this.disabledUncheckedBorderColor;
    }

    /* renamed from: getDisabledUncheckedBoxColor-0d7_KjU, reason: not valid java name */
    public final long m1144getDisabledUncheckedBoxColor0d7_KjU() {
        return this.disabledUncheckedBoxColor;
    }

    /* renamed from: getUncheckedBorderColor-0d7_KjU, reason: not valid java name */
    public final long m1145getUncheckedBorderColor0d7_KjU() {
        return this.uncheckedBorderColor;
    }

    /* renamed from: getUncheckedBoxColor-0d7_KjU, reason: not valid java name */
    public final long m1146getUncheckedBoxColor0d7_KjU() {
        return this.uncheckedBoxColor;
    }

    /* renamed from: getUncheckedCheckmarkColor-0d7_KjU, reason: not valid java name */
    public final long m1147getUncheckedCheckmarkColor0d7_KjU() {
        return this.uncheckedCheckmarkColor;
    }

    public final int hashCode() {
        Color.Companion companion = Color.Companion;
        return Long.hashCode(this.disabledIndeterminateBorderColor) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.checkedCheckmarkColor) * 31, 31, this.uncheckedCheckmarkColor), 31, this.disabledCheckmarkColor), 31, this.checkedBoxColor), 31, this.uncheckedBoxColor), 31, this.disabledCheckedBoxColor), 31, this.disabledUncheckedBoxColor), 31, this.disabledIndeterminateBoxColor), 31, this.checkedBorderColor), 31, this.uncheckedBorderColor), 31, this.disabledBorderColor), 31, this.disabledUncheckedBorderColor);
    }

    /* renamed from: indicatorColor-vNxB06k$material3, reason: not valid java name */
    public final long m1148indicatorColorvNxB06k$material3(ToggleableState toggleableState) {
        return toggleableState == ToggleableState.Off ? this.uncheckedBoxColor : this.checkedBoxColor;
    }

    public final State checkmarkColor$material3(ToggleableState toggleableState, Composer composer, int i) {
        long j;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-507585681, i, -1, "androidx.compose.material3.CheckboxColors.checkmarkColor (Checkbox.kt:826)");
        }
        if (toggleableState == ToggleableState.Off) {
            j = this.uncheckedCheckmarkColor;
        } else {
            j = this.checkedCheckmarkColor;
        }
        State stateM74animateColorAsStateeuL9pac = SingleValueAnimationKt.m74animateColorAsStateeuL9pac(j, colorAnimationSpecForState(toggleableState, composer, i & 126), null, null, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return stateM74animateColorAsStateeuL9pac;
    }
}
