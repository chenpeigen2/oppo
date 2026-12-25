package com.android.systemui.volume.ui.compose.slider;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SliderKt$Slider$keyboardModifier$1$1 implements Function1 {
    public /* synthetic */ boolean $isEnabled;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ Function1 $onValueChangeFinished;
    public /* synthetic */ float $stepDistance;
    public /* synthetic */ float $value;
    public /* synthetic */ Function1 $valueChange;
    public /* synthetic */ ClosedFloatingPointRange $valueRange;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10) {
        /*
            r9 = this;
            androidx.compose.ui.input.key.KeyEvent r10 = (androidx.compose.ui.input.key.KeyEvent) r10
            android.view.KeyEvent r10 = r10.m3704unboximpl()
            kotlin.ranges.ClosedFloatingPointRange r0 = r9.$valueRange
            boolean r1 = r9.$isVertical
            float r2 = r9.$stepDistance
            boolean r3 = r9.$isEnabled
            if (r3 == 0) goto L9e
            int r3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r10)
            androidx.compose.ui.input.key.KeyEventType$Companion r4 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r4 = r4.m3706getKeyDownCS__XNY()
            if (r3 != r4) goto L9e
            long r3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r10)
            androidx.compose.ui.input.key.Key$Companion r10 = androidx.compose.ui.input.key.Key.Companion
            long r5 = r10.m3478getDirectionRightEK5gGoQ()
            boolean r5 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r3, r5)
            if (r5 == 0) goto L31
            java.lang.Float r10 = java.lang.Float.valueOf(r2)
            goto L66
        L31:
            long r5 = r10.m3477getDirectionLeftEK5gGoQ()
            boolean r5 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r3, r5)
            if (r5 == 0) goto L41
            float r10 = -r2
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            goto L66
        L41:
            long r5 = r10.m3479getDirectionUpEK5gGoQ()
            boolean r5 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r3, r5)
            r6 = 0
            if (r5 == 0) goto L55
            if (r1 == 0) goto L53
            java.lang.Float r10 = java.lang.Float.valueOf(r2)
            goto L66
        L53:
            r10 = r6
            goto L66
        L55:
            long r7 = r10.m3474getDirectionDownEK5gGoQ()
            boolean r10 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r3, r7)
            if (r10 == 0) goto L53
            if (r1 == 0) goto L53
            float r10 = -r2
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
        L66:
            if (r10 == 0) goto L9e
            float r1 = r9.$value
            float r10 = r10.floatValue()
            float r10 = r10 + r1
            java.lang.Comparable r1 = r0.getStart()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Comparable r0 = r0.getEndInclusive()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r10 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r10, r1, r0)
            kotlin.jvm.functions.Function1 r0 = r9.$valueChange
            java.lang.Float r1 = java.lang.Float.valueOf(r10)
            r0.invoke(r1)
            kotlin.jvm.functions.Function1 r9 = r9.$onValueChangeFinished
            if (r9 == 0) goto L9b
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r9.invoke(r10)
        L9b:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L9e:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.ui.compose.slider.SliderKt$Slider$keyboardModifier$1$1.invoke(java.lang.Object):java.lang.Object");
    }
}
