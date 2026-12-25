package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.State;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PinBouncerKt$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ int f$0;
    public /* synthetic */ State f$1;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r30, java.lang.Object r31, java.lang.Object r32) throws java.lang.Throwable {
        /*
            r29 = this;
            r0 = r29
            int r1 = r0.f$0
            androidx.compose.runtime.State r0 = r0.f$1
            r2 = r30
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r13 = r31
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r3 = r32
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = r3 & 6
            r5 = 4
            if (r4 != 0) goto L25
            boolean r4 = r13.changedInstance(r2)
            if (r4 == 0) goto L23
            r4 = r5
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r4 = r3 & 19
            r6 = 18
            r7 = 0
            r8 = 1
            if (r4 == r6) goto L2f
            r4 = r8
            goto L30
        L2f:
            r4 = r7
        L30:
            r6 = r3 & 1
            boolean r4 = r13.shouldExecute(r4, r6)
            if (r4 == 0) goto Ld5
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L47
            r4 = -1
            java.lang.String r6 = "com.android.systemui.bouncer.ui.composable.DigitButton.<anonymous> (PinBouncer.kt:279)"
            r9 = -751325482(0xffffffffd337aed6, float:-7.889123E11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r3, r4, r6)
        L47:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            androidx.compose.material3.MaterialTheme r4 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.Typography r4 = r4.getTypography(r13, r7)
            androidx.compose.ui.text.TextStyle r14 = r4.getLabelSmallEmphasized()
            r4 = 32
            long r17 = androidx.compose.ui.unit.TextUnitKt.getSp(r4)
            r26 = 0
            r28 = 16777213(0xfffffd, float:2.3509883E-38)
            r15 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            androidx.compose.ui.text.TextStyle r4 = androidx.compose.ui.text.TextStyle.m4230mergedA7vx0o$default(r14, r15, r17, r19, r20, r21, r22, r24, r25, r26, r28)
            r3 = r3 & 14
            if (r3 != r5) goto L77
            r7 = r8
        L77:
            java.lang.Object r3 = r13.rememberedValue()
            if (r7 != 0) goto L85
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r3 != r5) goto L92
        L85:
            com.android.systemui.bouncer.ui.composable.PinBouncerKt$DigitButton$3$1$1 r3 = new com.android.systemui.bouncer.ui.composable.PinBouncerKt$DigitButton$3$1$1
            r3.<init>()
            r3.$contentColor = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r3)
        L92:
            r11 = r3
            androidx.compose.ui.graphics.ColorProducer r11 = (androidx.compose.ui.graphics.ColorProducer) r11
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            boolean r3 = r13.changed(r0)
            java.lang.Object r5 = r13.rememberedValue()
            if (r3 != 0) goto La9
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r5 != r3) goto Lb6
        La9:
            com.android.systemui.bouncer.ui.composable.PinBouncerKt$$ExternalSyntheticLambda0 r5 = new com.android.systemui.bouncer.ui.composable.PinBouncerKt$$ExternalSyntheticLambda0
            r5.<init>(r8)
            r5.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r5)
        Lb6:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r2, r5)
            r14 = 0
            r15 = 760(0x2f8, float:1.065E-42)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r3 = r1
            r5 = r4
            r4 = r0
            androidx.compose.foundation.text.BasicTextKt.m679BasicTextRWo7tUw(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ld8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Ld8
        Ld5:
            r13.skipToGroupEnd()
        Ld8:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinBouncerKt$$ExternalSyntheticLambda9.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
