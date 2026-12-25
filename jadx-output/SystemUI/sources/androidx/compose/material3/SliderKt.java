package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.SliderRange;
import androidx.compose.material3.tokens.SliderTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.util.MathHelpersKt;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SliderKt {
    private static final VerticalAlignmentLine CornerSizeAlignmentLine;
    public static final long ThumbSize;
    public static final float ThumbTrackGapSize;
    public static final float ThumbWidth;
    public static final float TrackHeight;
    public static final float TrackInsideCornerSize;
    public static final long VerticalThumbSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.SliderKt$rangeSliderOnKeyEvents$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function1 {
        public /* synthetic */ boolean $enabled;
        public /* synthetic */ boolean $isStartThumb;
        public /* synthetic */ Function0 $onValueChangeFinishedState;
        public /* synthetic */ Function1 $onValueChangeState;
        public /* synthetic */ boolean $reverseDirection;
        public /* synthetic */ int $steps;
        public /* synthetic */ float $valueEnd;
        public /* synthetic */ ClosedFloatingPointRange $valueRange;
        public /* synthetic */ float $valueStart;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
            ClosedFloatingPointRange closedFloatingPointRange = this.$valueRange;
            float f = this.$valueStart;
            float f2 = this.$valueEnd;
            Function1 function1 = this.$onValueChangeState;
            if (!this.$enabled) {
                return Boolean.FALSE;
            }
            int iM3710getTypeZmokQxo = KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl);
            KeyEventType.Companion companion = KeyEventType.Companion;
            if (iM3710getTypeZmokQxo != companion.m3706getKeyDownCS__XNY()) {
                if (iM3710getTypeZmokQxo != companion.m3707getKeyUpCS__XNY()) {
                    return Boolean.FALSE;
                }
                long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
                Key.Companion companion2 = Key.Companion;
                if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3478getDirectionRightEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3477getDirectionLeftEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3553getMoveHomeEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3552getMoveEndEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3600getPageUpEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3599getPageDownEK5gGoQ())) {
                    return Boolean.FALSE;
                }
                Function0 function0 = this.$onValueChangeFinishedState;
                if (function0 != null) {
                    function0.invoke();
                }
                return Boolean.TRUE;
            }
            float fAbs = Math.abs(((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue());
            int i = this.$steps;
            float f3 = fAbs / (i > 0 ? i + 1 : 100);
            int i2 = this.$reverseDirection ? -1 : 1;
            if (this.$isStartThumb) {
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt__RangesKt.rangeTo(((Number) closedFloatingPointRange.getStart()).floatValue(), f2);
                long jM3709getKeyZmokQxo2 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
                Key.Companion companion3 = Key.Companion;
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3478getDirectionRightEK5gGoQ())) {
                    function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(((Number) RangesKt___RangesKt.coerceIn(Float.valueOf((i2 * f3) + f), closedFloatingPointRangeRangeTo)).floatValue(), f2)));
                    return Boolean.TRUE;
                }
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3477getDirectionLeftEK5gGoQ())) {
                    function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(f - (i2 * f3)), closedFloatingPointRangeRangeTo)).floatValue(), f2)));
                    return Boolean.TRUE;
                }
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3600getPageUpEK5gGoQ())) {
                    function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(((Number) RangesKt___RangesKt.coerceIn(Float.valueOf((RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f3) + f), closedFloatingPointRangeRangeTo)).floatValue(), f2)));
                    return Boolean.TRUE;
                }
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3599getPageDownEK5gGoQ())) {
                    function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(f - (RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f3)), closedFloatingPointRangeRangeTo)).floatValue(), f2)));
                    return Boolean.TRUE;
                }
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3553getMoveHomeEK5gGoQ())) {
                    function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(((Number) closedFloatingPointRange.getStart()).floatValue(), f2)));
                    return Boolean.TRUE;
                }
                if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3552getMoveEndEK5gGoQ())) {
                    return Boolean.FALSE;
                }
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f2, f2)));
                return Boolean.TRUE;
            }
            ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt__RangesKt.rangeTo(f, ((Number) closedFloatingPointRange.getEndInclusive()).floatValue());
            long jM3709getKeyZmokQxo3 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
            Key.Companion companion4 = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3478getDirectionRightEK5gGoQ())) {
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf((i2 * f3) + f2), closedFloatingPointRangeRangeTo2)).floatValue())));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3477getDirectionLeftEK5gGoQ())) {
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(f2 - (i2 * f3)), closedFloatingPointRangeRangeTo2)).floatValue())));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3600getPageUpEK5gGoQ())) {
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf((RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f3) + f2), closedFloatingPointRangeRangeTo2)).floatValue())));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3599getPageDownEK5gGoQ())) {
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(f2 - (RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f3)), closedFloatingPointRangeRangeTo2)).floatValue())));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3553getMoveHomeEK5gGoQ())) {
                function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, f)));
                return Boolean.TRUE;
            }
            if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3552getMoveEndEK5gGoQ())) {
                return Boolean.FALSE;
            }
            function1.invoke(SliderRange.m1627boximpl(SliderKt.SliderRange(f, ((Number) closedFloatingPointRange.getEndInclusive()).floatValue())));
            return Boolean.TRUE;
        }
    }

    static {
        SliderTokens sliderTokens = SliderTokens.INSTANCE;
        TrackHeight = sliderTokens.m2437getInactiveTrackHeightD9Ej5fM();
        float fM2435getHandleWidthD9Ej5fM = sliderTokens.m2435getHandleWidthD9Ej5fM();
        ThumbWidth = fM2435getHandleWidthD9Ej5fM;
        float fM2434getHandleHeightD9Ej5fM = sliderTokens.m2434getHandleHeightD9Ej5fM();
        ThumbSize = DpKt.m4523DpSizeYgX7TsA(fM2435getHandleWidthD9Ej5fM, fM2434getHandleHeightD9Ej5fM);
        VerticalThumbSize = DpKt.m4523DpSizeYgX7TsA(fM2434getHandleHeightD9Ej5fM, fM2435getHandleWidthD9Ej5fM);
        ThumbTrackGapSize = sliderTokens.m2427getActiveHandleLeadingSpaceD9Ej5fM();
        TrackInsideCornerSize = Dp.m4514constructorimpl(2.0f);
        CornerSizeAlignmentLine = new VerticalAlignmentLine(SliderKt$CornerSizeAlignmentLine$1.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RangeSlider(kotlin.ranges.ClosedFloatingPointRange r30, kotlin.jvm.functions.Function1 r31, androidx.compose.ui.Modifier r32, boolean r33, kotlin.ranges.ClosedFloatingPointRange r34, kotlin.jvm.functions.Function0 r35, androidx.compose.material3.SliderColors r36, androidx.compose.foundation.interaction.MutableInteractionSource r37, androidx.compose.foundation.interaction.MutableInteractionSource r38, kotlin.jvm.functions.Function3 r39, kotlin.jvm.functions.Function3 r40, kotlin.jvm.functions.Function3 r41, int r42, androidx.compose.runtime.Composer r43, int r44, int r45, int r46) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.RangeSlider(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function0, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, int, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RangeSliderImpl(androidx.compose.ui.Modifier r26, androidx.compose.material3.RangeSliderState r27, boolean r28, androidx.compose.foundation.interaction.MutableInteractionSource r29, androidx.compose.foundation.interaction.MutableInteractionSource r30, kotlin.jvm.functions.Function3 r31, kotlin.jvm.functions.Function3 r32, kotlin.jvm.functions.Function3 r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instructions count: 1203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.RangeSliderImpl(androidx.compose.ui.Modifier, androidx.compose.material3.RangeSliderState, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Slider(float r25, kotlin.jvm.functions.Function1 r26, androidx.compose.ui.Modifier r27, boolean r28, kotlin.jvm.functions.Function0 r29, androidx.compose.material3.SliderColors r30, androidx.compose.foundation.interaction.MutableInteractionSource r31, int r32, kotlin.jvm.functions.Function3 r33, kotlin.jvm.functions.Function3 r34, kotlin.ranges.ClosedFloatingPointRange r35, androidx.compose.runtime.Composer r36, int r37, int r38, int r39) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.Slider(float, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, int, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.ranges.ClosedFloatingPointRange, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SliderImpl(androidx.compose.ui.Modifier r25, androidx.compose.material3.SliderState r26, boolean r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, kotlin.jvm.functions.Function3 r29, kotlin.jvm.functions.Function3 r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instructions count: 923
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.SliderImpl(androidx.compose.ui.Modifier, androidx.compose.material3.SliderState, boolean, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final long SliderRange(ClosedFloatingPointRange closedFloatingPointRange) {
        float fFloatValue = ((Number) closedFloatingPointRange.getStart()).floatValue();
        float fFloatValue2 = ((Number) closedFloatingPointRange.getEndInclusive()).floatValue();
        if ((Float.isNaN(fFloatValue) && Float.isNaN(fFloatValue2)) || fFloatValue <= fFloatValue2) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(fFloatValue) << 32) | (Float.floatToRawIntBits(fFloatValue2) & 4294967295L);
            SliderRange.Companion companion = SliderRange.Companion;
            return jFloatToRawIntBits;
        }
        throw new IllegalArgumentException(("ClosedFloatingPointRange<Float>.start(" + fFloatValue + ") must be <= ClosedFloatingPoint.endInclusive(" + fFloatValue2 + ')').toString());
    }

    /* renamed from: Thumb-9LiSoMs, reason: not valid java name */
    public static final void m1626Thumb9LiSoMs(MutableInteractionSource mutableInteractionSource, Modifier modifier, SliderColors sliderColors, boolean z, long j, boolean z2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2115331054);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(sliderColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2115331054, i2, -1, "androidx.compose.material3.Thumb (Slider.kt:2341)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objRememberedValue;
            int i3 = i2 & 14;
            boolean z3 = i3 == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new SliderKt$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(mutableInteractionSource, (Function2) objRememberedValue2, composerStartRestartGroup, i3);
            SpacerKt.Spacer(BackgroundKt.m138backgroundbw27NRU(PointerIconKt.pointerHoverIcon(HoverableKt.hoverable(SizeKt.m505size6HolHcs(modifier, !snapshotStateList.isEmpty() ? z2 ? DpSize.m4539copyDwJknco$default(1, 0.0f, Dp.m4514constructorimpl(DpSize.m4540getHeightD9Ej5fM(j) / 2.0f), j) : DpSize.m4539copyDwJknco$default(2, Dp.m4514constructorimpl(DpSize.m4542getWidthD9Ej5fM(j) / 2.0f), 0.0f, j) : j), mutableInteractionSource, true), PointerIcon.Companion.getHand(), false), z ? sliderColors.thumbColor : sliderColors.disabledThumbColor, ShapesKt.getValue(SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6)), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SliderKt$$ExternalSyntheticLambda34 sliderKt$$ExternalSyntheticLambda34 = new SliderKt$$ExternalSyntheticLambda34();
            sliderKt$$ExternalSyntheticLambda34.f$0 = mutableInteractionSource;
            sliderKt$$ExternalSyntheticLambda34.f$1 = modifier;
            sliderKt$$ExternalSyntheticLambda34.f$2 = sliderColors;
            sliderKt$$ExternalSyntheticLambda34.f$3 = z;
            sliderKt$$ExternalSyntheticLambda34.f$4 = j;
            sliderKt$$ExternalSyntheticLambda34.f$5 = z2;
            sliderKt$$ExternalSyntheticLambda34.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sliderKt$$ExternalSyntheticLambda34);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VerticalSlider(androidx.compose.material3.SliderState r21, androidx.compose.ui.Modifier r22, boolean r23, boolean r24, androidx.compose.material3.SliderColors r25, androidx.compose.foundation.interaction.MutableInteractionSource r26, kotlin.jvm.functions.Function3 r27, kotlin.jvm.functions.Function3 r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.VerticalSlider(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final float access$snapValueToTick(float[] fArr, float f, float f2, float f3) {
        Float fValueOf;
        if (fArr.length == 0) {
            fValueOf = null;
        } else {
            float f4 = fArr[0];
            int lastIndex = ArraysKt___ArraysKt.getLastIndex(fArr);
            if (lastIndex == 0) {
                fValueOf = Float.valueOf(f4);
            } else {
                float fAbs = Math.abs(MathHelpersKt.lerp(f2, f3, f4) - f);
                int i = 1;
                if (1 <= lastIndex) {
                    while (true) {
                        float f5 = fArr[i];
                        float fAbs2 = Math.abs(MathHelpersKt.lerp(f2, f3, f5) - f);
                        if (Float.compare(fAbs, fAbs2) > 0) {
                            f4 = f5;
                            fAbs = fAbs2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                fValueOf = Float.valueOf(f4);
            }
        }
        return fValueOf != null ? MathHelpersKt.lerp(f2, f3, fValueOf.floatValue()) : f;
    }

    public static final float calcFraction(float f, float f2, float f3) {
        float f4 = f2 - f;
        return RangesKt___RangesKt.coerceIn(f4 == 0.0f ? 0.0f : (f3 - f) / f4, 0.0f, 1.0f);
    }

    public static final VerticalAlignmentLine getCornerSizeAlignmentLine() {
        return CornerSizeAlignmentLine;
    }

    public static final float getThumbWidth() {
        return ThumbWidth;
    }

    public static final float getTrackHeight() {
        return TrackHeight;
    }

    public static final Modifier rangeSliderOnKeyEvents(Modifier modifier, boolean z, int i, ClosedFloatingPointRange closedFloatingPointRange, float f, float f2, boolean z2, boolean z3, Function1 function1, Function0 function0) {
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m("steps should be >= 0");
            return null;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$enabled = z;
        anonymousClass2.$valueRange = closedFloatingPointRange;
        anonymousClass2.$steps = i;
        anonymousClass2.$reverseDirection = z3;
        anonymousClass2.$isStartThumb = z2;
        anonymousClass2.$valueEnd = f2;
        anonymousClass2.$onValueChangeState = function1;
        anonymousClass2.$valueStart = f;
        anonymousClass2.$onValueChangeFinishedState = function0;
        VarHandle.storeStoreFence();
        return KeyInputModifierKt.onKeyEvent(modifier, anonymousClass2);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.RangeSliderState rememberRangeSliderState(float r6, float r7, int r8, kotlin.jvm.functions.Function0 r9, kotlin.ranges.ClosedFloatingPointRange r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.rememberRangeSliderState(float, float, int, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.RangeSliderState");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.material3.SliderState rememberSliderState(float r6, int r7, kotlin.jvm.functions.Function0 r8, kotlin.ranges.ClosedFloatingPointRange r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            r0 = r12 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r6 = r1
        L6:
            r0 = r12 & 2
            r2 = 0
            if (r0 == 0) goto Lc
            r7 = r2
        Lc:
            r0 = r12 & 4
            if (r0 == 0) goto L11
            r8 = 0
        L11:
            r12 = r12 & 8
            if (r12 == 0) goto L1b
            r9 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r9 = kotlin.ranges.RangesKt__RangesKt.rangeTo(r1, r9)
        L1b:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L2a
            r12 = -1
            java.lang.String r0 = "androidx.compose.material3.rememberSliderState (Slider.kt:3199)"
            r1 = 1193499219(0x47235a53, float:41818.324)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L2a:
            java.lang.Object[] r12 = new java.lang.Object[r2]
            androidx.compose.material3.SliderState$Companion r0 = androidx.compose.material3.SliderState.Companion
            androidx.compose.runtime.saveable.Saver r0 = r0.Saver(r8, r9)
            r1 = r11 & 14
            r1 = r1 ^ 6
            r3 = 4
            r4 = 1
            if (r1 <= r3) goto L40
            boolean r1 = r10.changed(r6)
            if (r1 != 0) goto L44
        L40:
            r1 = r11 & 6
            if (r1 != r3) goto L46
        L44:
            r1 = r4
            goto L47
        L46:
            r1 = r2
        L47:
            r3 = r11 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L55
            boolean r3 = r10.changed(r7)
            if (r3 != 0) goto L59
        L55:
            r3 = r11 & 48
            if (r3 != r5) goto L5b
        L59:
            r3 = r4
            goto L5c
        L5b:
            r3 = r2
        L5c:
            r1 = r1 | r3
            r3 = r11 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L6b
            boolean r3 = r10.changed(r8)
            if (r3 != 0) goto L6f
        L6b:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != r5) goto L71
        L6f:
            r3 = r4
            goto L72
        L71:
            r3 = r2
        L72:
            r1 = r1 | r3
            r3 = r11 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 ^ 3072(0xc00, float:4.305E-42)
            r5 = 2048(0x800, float:2.87E-42)
            if (r3 <= r5) goto L81
            boolean r3 = r10.changed(r9)
            if (r3 != 0) goto L87
        L81:
            r11 = r11 & 3072(0xc00, float:4.305E-42)
            if (r11 != r5) goto L86
            goto L87
        L86:
            r4 = r2
        L87:
            r11 = r1 | r4
            java.lang.Object r1 = r10.rememberedValue()
            if (r11 != 0) goto L97
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r1 != r11) goto Laa
        L97:
            androidx.compose.material3.SliderKt$$ExternalSyntheticLambda23 r1 = new androidx.compose.material3.SliderKt$$ExternalSyntheticLambda23
            r1.<init>()
            r1.f$0 = r6
            r1.f$1 = r7
            r1.f$2 = r8
            r1.f$3 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        Laa:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r6 = androidx.compose.runtime.saveable.RememberSaveableKt.m2701rememberSaveable(r12, r0, r1, r10, r2)
            androidx.compose.material3.SliderState r6 = (androidx.compose.material3.SliderState) r6
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lbb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbb:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.rememberSliderState(float, int, kotlin.jvm.functions.Function0, kotlin.ranges.ClosedFloatingPointRange, androidx.compose.runtime.Composer, int, int):androidx.compose.material3.SliderState");
    }

    public static final float scale(float f, float f2, float f3, float f4, float f5) {
        return MathHelpersKt.lerp(f4, f5, calcFraction(f, f2, f3));
    }

    public static final long SliderRange(float f, float f2) {
        if ((Float.isNaN(f) && Float.isNaN(f2)) || f <= f2) {
            long jFloatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
            SliderRange.Companion companion = SliderRange.Companion;
            return jFloatToRawIntBits;
        }
        throw new IllegalArgumentException(("start(" + f + ") must be <= endInclusive(" + f2 + ')').toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Slider(float r20, kotlin.jvm.functions.Function1 r21, androidx.compose.ui.Modifier r22, boolean r23, kotlin.ranges.ClosedFloatingPointRange r24, int r25, kotlin.jvm.functions.Function0 r26, androidx.compose.material3.SliderColors r27, androidx.compose.foundation.interaction.MutableInteractionSource r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.Slider(float, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, int, kotlin.jvm.functions.Function0, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void Slider(androidx.compose.material3.SliderState r19, androidx.compose.ui.Modifier r20, boolean r21, androidx.compose.material3.SliderColors r22, androidx.compose.foundation.interaction.MutableInteractionSource r23, kotlin.jvm.functions.Function3 r24, kotlin.jvm.functions.Function3 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.Slider(androidx.compose.material3.SliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RangeSlider(kotlin.ranges.ClosedFloatingPointRange r19, kotlin.jvm.functions.Function1 r20, androidx.compose.ui.Modifier r21, boolean r22, kotlin.ranges.ClosedFloatingPointRange r23, int r24, kotlin.jvm.functions.Function0 r25, androidx.compose.material3.SliderColors r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.RangeSlider(kotlin.ranges.ClosedFloatingPointRange, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.ranges.ClosedFloatingPointRange, int, kotlin.jvm.functions.Function0, androidx.compose.material3.SliderColors, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RangeSlider(androidx.compose.material3.RangeSliderState r20, androidx.compose.ui.Modifier r21, boolean r22, androidx.compose.material3.SliderColors r23, androidx.compose.foundation.interaction.MutableInteractionSource r24, androidx.compose.foundation.interaction.MutableInteractionSource r25, kotlin.jvm.functions.Function3 r26, kotlin.jvm.functions.Function3 r27, kotlin.jvm.functions.Function3 r28, androidx.compose.runtime.Composer r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderKt.RangeSlider(androidx.compose.material3.RangeSliderState, androidx.compose.ui.Modifier, boolean, androidx.compose.material3.SliderColors, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }
}
