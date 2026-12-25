package com.android.systemui.screencapture.record.largescreen.ui.compose;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionBoxKt$ResizeHandle$2$1 implements Function1 {
    public /* synthetic */ Function1 $onResize;
    public /* synthetic */ float $stepSizePx;

    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r11) {
        /*
            r10 = this;
            androidx.compose.ui.input.key.KeyEvent r11 = (androidx.compose.ui.input.key.KeyEvent) r11
            android.view.KeyEvent r11 = r11.m3704unboximpl()
            float r0 = r10.$stepSizePx
            int r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3710getTypeZmokQxo(r11)
            androidx.compose.ui.input.key.KeyEventType$Companion r2 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r2 = r2.m3706getKeyDownCS__XNY()
            if (r1 != r2) goto L9b
            long r1 = androidx.compose.ui.input.key.KeyEvent_androidKt.m3709getKeyZmokQxo(r11)
            androidx.compose.ui.input.key.Key$Companion r11 = androidx.compose.ui.input.key.Key.Companion
            long r3 = r11.m3479getDirectionUpEK5gGoQ()
            boolean r3 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r6 = 32
            r7 = 0
            if (r3 == 0) goto L3b
            float r11 = -r0
            int r0 = java.lang.Float.floatToRawIntBits(r7)
            long r0 = (long) r0
            int r11 = java.lang.Float.floatToRawIntBits(r11)
        L36:
            long r2 = (long) r11
            long r0 = r0 << r6
            long r2 = r2 & r4
        L39:
            long r0 = r0 | r2
            goto L83
        L3b:
            long r8 = r11.m3474getDirectionDownEK5gGoQ()
            boolean r3 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r8)
            if (r3 == 0) goto L54
            int r11 = java.lang.Float.floatToRawIntBits(r7)
            long r1 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r0)
            long r7 = (long) r11
            long r0 = r1 << r6
            long r2 = r7 & r4
            goto L39
        L54:
            long r8 = r11.m3477getDirectionLeftEK5gGoQ()
            boolean r3 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r8)
            if (r3 == 0) goto L69
            float r11 = -r0
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r0 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r7)
            goto L36
        L69:
            long r8 = r11.m3478getDirectionRightEK5gGoQ()
            boolean r11 = androidx.compose.ui.input.key.Key.m3402equalsimpl0(r1, r8)
            if (r11 == 0) goto L7d
            int r11 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r11
            int r11 = java.lang.Float.floatToRawIntBits(r7)
            goto L36
        L7d:
            androidx.compose.ui.geometry.Offset$Companion r11 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r11.m2843getZeroF1C5BW0()
        L83:
            androidx.compose.ui.geometry.Offset$Companion r11 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r11.m2843getZeroF1C5BW0()
            boolean r11 = androidx.compose.ui.geometry.Offset.m2831equalsimpl0(r0, r2)
            if (r11 != 0) goto L9b
            kotlin.jvm.functions.Function1 r10 = r10.$onResize
            androidx.compose.ui.geometry.Offset r11 = androidx.compose.ui.geometry.Offset.m2828boximpl(r0)
            r10.invoke(r11)
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L9b:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$ResizeHandle$2$1.invoke(java.lang.Object):java.lang.Object");
    }
}
