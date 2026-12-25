package androidx.compose.material3;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderKt$slideOnKeyEvents$2 implements Function1 {
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ Function0 $onValueChangeFinishedState;
    public /* synthetic */ Function1 $onValueChangeState;
    public /* synthetic */ boolean $reverseDirection;
    public /* synthetic */ int $steps;
    public /* synthetic */ float $value;
    public /* synthetic */ ClosedFloatingPointRange $valueRange;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        Function0 function0 = this.$onValueChangeFinishedState;
        boolean z = this.$isVertical;
        float f = this.$value;
        Function1 function1 = this.$onValueChangeState;
        ClosedFloatingPointRange closedFloatingPointRange = this.$valueRange;
        if (!this.$enabled) {
            return Boolean.FALSE;
        }
        int iM3710getTypeZmokQxo = KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl);
        KeyEventType.Companion companion = KeyEventType.Companion;
        if (iM3710getTypeZmokQxo != companion.m3706getKeyDownCS__XNY()) {
            if (iM3710getTypeZmokQxo != companion.m3707getKeyUpCS__XNY()) {
                return Boolean.FALSE;
            }
            if (z) {
                long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
                Key.Companion companion2 = Key.Companion;
                if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3479getDirectionUpEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3474getDirectionDownEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3553getMoveHomeEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3552getMoveEndEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3600getPageUpEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3599getPageDownEK5gGoQ())) {
                    return Boolean.FALSE;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                return Boolean.TRUE;
            }
            long jM3709getKeyZmokQxo2 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
            Key.Companion companion3 = Key.Companion;
            if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3478getDirectionRightEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3477getDirectionLeftEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3553getMoveHomeEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3552getMoveEndEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3600getPageUpEK5gGoQ()) && !Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3599getPageDownEK5gGoQ())) {
                return Boolean.FALSE;
            }
            if (function0 != null) {
                function0.invoke();
            }
            return Boolean.TRUE;
        }
        float fAbs = Math.abs(((Number) closedFloatingPointRange.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRange.getStart()).floatValue());
        int i = this.$steps;
        float f2 = fAbs / (i > 0 ? i + 1 : 100);
        int i2 = this.$reverseDirection ? -1 : 1;
        long jM3709getKeyZmokQxo3 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
        Key.Companion companion4 = Key.Companion;
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3553getMoveHomeEK5gGoQ())) {
            function1.invoke(closedFloatingPointRange.getStart());
            return Boolean.TRUE;
        }
        if (Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), companion4.m3552getMoveEndEK5gGoQ())) {
            function1.invoke(closedFloatingPointRange.getEndInclusive());
            return Boolean.TRUE;
        }
        if (z) {
            long jM3709getKeyZmokQxo4 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo4, companion4.m3479getDirectionUpEK5gGoQ())) {
                function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf(f - (i2 * f2)), closedFloatingPointRange));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo4, companion4.m3474getDirectionDownEK5gGoQ())) {
                function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf((i2 * f2) + f), closedFloatingPointRange));
                return Boolean.TRUE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo4, companion4.m3600getPageUpEK5gGoQ())) {
                function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf(f - ((RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * i2) * f2)), closedFloatingPointRange));
                return Boolean.TRUE;
            }
            if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo4, companion4.m3599getPageDownEK5gGoQ())) {
                return Boolean.FALSE;
            }
            function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf((RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * i2 * f2) + f), closedFloatingPointRange));
            return Boolean.TRUE;
        }
        long jM3709getKeyZmokQxo5 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo5, companion4.m3478getDirectionRightEK5gGoQ())) {
            function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf((i2 * f2) + f), closedFloatingPointRange));
            return Boolean.TRUE;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo5, companion4.m3477getDirectionLeftEK5gGoQ())) {
            function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf(f - (i2 * f2)), closedFloatingPointRange));
            return Boolean.TRUE;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo5, companion4.m3600getPageUpEK5gGoQ())) {
            function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf((RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f2) + f), closedFloatingPointRange));
            return Boolean.TRUE;
        }
        if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo5, companion4.m3599getPageDownEK5gGoQ())) {
            return Boolean.FALSE;
        }
        function1.invoke(RangesKt___RangesKt.coerceIn(Float.valueOf(f - (RangesKt___RangesKt.coerceIn(r5 / 10, 1, 10) * f2)), closedFloatingPointRange));
        return Boolean.TRUE;
    }
}
