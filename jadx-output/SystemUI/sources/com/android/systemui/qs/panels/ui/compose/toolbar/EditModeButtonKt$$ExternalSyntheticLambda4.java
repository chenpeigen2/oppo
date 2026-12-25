package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditModeButtonKt$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ Density f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;

    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0072  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22, java.lang.Object r23) {
        /*
            r20 = this;
            r0 = r20
            androidx.compose.runtime.MutableState r1 = r0.f$0
            androidx.compose.ui.unit.Density r2 = r0.f$1
            long r3 = r0.f$2
            long r12 = r0.f$3
            r5 = r21
            androidx.compose.material3.TooltipScope r5 = (androidx.compose.material3.TooltipScope) r5
            r0 = r22
            androidx.compose.runtime.Composer r0 = (androidx.compose.runtime.Composer) r0
            r6 = r23
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L29
            r7 = -1
            java.lang.String r8 = "com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButton.<anonymous>.<anonymous> (EditModeButton.kt:118)"
            r9 = 58663852(0x37f23ac, float:7.4978714E-37)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r6, r7, r8)
        L29:
            r7 = 1098907648(0x41800000, float:16.0)
            float r7 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r7)
            androidx.compose.foundation.shape.RoundedCornerShape r9 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r7)
            androidx.compose.material3.MaterialTheme r7 = androidx.compose.material3.MaterialTheme.INSTANCE
            r8 = 0
            androidx.compose.material3.ColorScheme r7 = r7.getColorScheme(r0, r8)
            long r10 = r7.m1174getOnTertiary0d7_KjU()
            com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonDefaults r7 = com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonDefaults.INSTANCE
            float r15 = r7.m6486getTooltipShadowElevationD9Ej5fM()
            float r8 = r7.m6485getTooltipMaxWidthD9Ej5fM()
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            r14 = 1094713344(0x41400000, float:12.0)
            float r14 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r14)
            r16 = 1090519040(0x41000000, float:8.0)
            r20 = r6
            float r6 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r16)
            r22 = r8
            r21 = r9
            long r8 = androidx.compose.ui.unit.DpKt.m4523DpSizeYgX7TsA(r14, r6)
            boolean r6 = r0.changedInstance(r5)
            java.lang.Object r14 = r0.rememberedValue()
            if (r6 != 0) goto L72
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r14 != r6) goto L80
        L72:
            com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda3 r14 = new com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda3
            r6 = 2
            r14.<init>(r6)
            r14.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.updateRememberedValue(r14)
        L80:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda9 r6 = new com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda9
            r6.<init>()
            r6.f$0 = r14
            r6.f$1 = r2
            r6.f$2 = r3
            r6.f$3 = r1
            r6.f$4 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.layout.LayoutModifierKt.layout(r7, r6)
            boolean r3 = r0.changed(r12)
            java.lang.Object r4 = r0.rememberedValue()
            if (r3 != 0) goto Laa
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto Lb9
        Laa:
            com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda8 r4 = new com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda8
            r4.<init>()
            r4.f$0 = r1
            r4.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.updateRememberedValue(r4)
        Lb9:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.draw.DrawModifierKt.drawWithContent(r2, r4)
            com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt r1 = com.android.systemui.qs.panels.ui.compose.toolbar.ComposableSingletons$EditModeButtonKt.INSTANCE
            kotlin.jvm.functions.Function2 r16 = r1.m6483xd77f8b01()
            r1 = r20 & 14
            r2 = 905972736(0x36000c00, float:1.9080471E-6)
            r18 = r1 | r2
            r19 = 66
            r7 = 0
            r14 = 0
            r9 = r21
            r8 = r22
            r17 = r0
            androidx.compose.material3.TooltipKt.m1856PlainTooltipgv3ox5I(r5, r6, r7, r8, r9, r10, r12, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Le2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.toolbar.EditModeButtonKt$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
