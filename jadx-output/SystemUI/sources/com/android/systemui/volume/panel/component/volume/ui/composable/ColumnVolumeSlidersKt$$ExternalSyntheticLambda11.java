package com.android.systemui.volume.panel.component.volume.ui.composable;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda11 implements Function3 {
    public /* synthetic */ String f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18, java.lang.Object r19) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = r0.f$0
            boolean r2 = r0.f$1
            kotlin.jvm.functions.Function1 r0 = r0.f$2
            r3 = r17
            androidx.compose.animation.AnimatedVisibilityScope r3 = (androidx.compose.animation.AnimatedVisibilityScope) r3
            r13 = r18
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r3 = r19
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L27
            r4 = -1
            java.lang.String r5 = "com.android.systemui.volume.panel.component.volume.ui.composable.ExpandButton.<anonymous> (ColumnVolumeSliders.kt:247)"
            r6 = 493464397(0x1d69ab4d, float:3.0925854E-21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r3, r4, r5)
        L27:
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            r4 = 1109393408(0x42200000, float:40.0)
            float r4 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r4)
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m504size3ABfNKs(r3, r4)
            boolean r4 = r13.changed(r1)
            java.lang.Object r5 = r13.rememberedValue()
            if (r4 != 0) goto L45
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L53
        L45:
            com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt$$ExternalSyntheticLambda7 r5 = new com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt$$ExternalSyntheticLambda7
            r4 = 1
            r5.<init>(r4)
            r5.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r5)
        L53:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r1 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r3, r1, r5)
            androidx.compose.material3.IconButtonDefaults r4 = androidx.compose.material3.IconButtonDefaults.INSTANCE
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r6 = r5.getColorScheme(r13, r1)
            long r6 = r6.m1193getSurfaceContainerHighest0d7_KjU()
            androidx.compose.material3.ColorScheme r1 = r5.getColorScheme(r13, r1)
            long r8 = r1.m1172getOnSurface0d7_KjU()
            r14 = 0
            r15 = 12
            r5 = r6
            r7 = r8
            r9 = 0
            r11 = 0
            androidx.compose.material3.IconButtonColors r7 = r4.m1358iconButtonColorsro_MJ88(r5, r7, r9, r11, r13, r14, r15)
            r1 = 1094713344(0x41400000, float:12.0)
            float r1 = androidx.compose.ui.unit.Dp.m4514constructorimpl(r1)
            androidx.compose.foundation.shape.RoundedCornerShape r8 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(r1)
            if (r2 == 0) goto L8c
            r1 = 2131233734(0x7f080bc6, float:1.8083614E38)
        L8a:
            r9 = r1
            goto L90
        L8c:
            r1 = 2131233740(0x7f080bcc, float:1.8083626E38)
            goto L8a
        L90:
            boolean r1 = r13.changed(r0)
            boolean r4 = r13.changed(r2)
            r1 = r1 | r4
            java.lang.Object r4 = r13.rememberedValue()
            if (r1 != 0) goto La7
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto Lb6
        La7:
            com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt$$ExternalSyntheticLambda16 r4 = new com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt$$ExternalSyntheticLambda16
            r4.<init>()
            r4.f$0 = r0
            r4.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r4)
        Lb6:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r12 = 1572864(0x180000, float:2.204052E-39)
            r11 = r13
            r13 = 4
            r6 = 0
            r10 = 0
            r5 = r3
            com.android.compose.PlatformButtonsKt.PlatformIconButton(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lcb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.volume.ui.composable.ColumnVolumeSlidersKt$$ExternalSyntheticLambda11.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
