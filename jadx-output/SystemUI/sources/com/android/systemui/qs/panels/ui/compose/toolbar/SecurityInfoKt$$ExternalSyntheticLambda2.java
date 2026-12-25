package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.ui.Modifier;
import com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecurityInfoKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ FooterActionsSecurityButtonViewModel f$2;
    public /* synthetic */ boolean f$3;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r21, java.lang.Object r22) {
        /*
            r20 = this;
            r0 = r20
            androidx.compose.ui.Modifier r1 = r0.f$0
            kotlin.jvm.functions.Function1 r7 = r0.f$1
            com.android.systemui.qs.footer.ui.viewmodel.FooterActionsSecurityButtonViewModel r8 = r0.f$2
            boolean r9 = r0.f$3
            r11 = r21
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r0 = r22
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2 = r0 & 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == r3) goto L1f
            r2 = r5
            goto L20
        L1f:
            r2 = r4
        L20:
            r3 = r0 & 1
            boolean r2 = r11.shouldExecute(r2, r3)
            if (r2 == 0) goto Lc1
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L37
            r2 = -1
            java.lang.String r3 = "com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfo.<anonymous> (SecurityInfo.kt:62)"
            r6 = -1819213122(0xffffffff939102be, float:-3.660585E-27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r0, r2, r3)
        L37:
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r0.m3027getTransparent0d7_KjU()
            androidx.compose.foundation.shape.RoundedCornerShape r12 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            r18 = 6
            r19 = 28
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = r11
            r10 = r2
            com.android.compose.animation.ExpandableController r10 = com.android.compose.animation.ExpandableControllerKt.m4848rememberExpandableControllerARWlkTg(r10, r12, r13, r15, r16, r17, r18, r19)
            r11 = r17
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r0 = r0.getColorScheme(r11, r4)
            long r2 = r0.m1185getSecondary0d7_KjU()
            r0 = r1
            r1 = r2
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.CornerSize(r4)
            r6 = r5
            r5 = 0
            r12 = r6
            r6 = 28
            r13 = r4
            r4 = 0
            androidx.compose.ui.Modifier r0 = com.android.systemui.qs.ui.compose.BorderOnFocusKt.m6558borderOnFocusTIErZ5U$default(r0, r1, r3, r4, r5, r6)
            boolean r1 = r11.changed(r7)
            java.lang.Object r2 = r11.rememberedValue()
            if (r1 != 0) goto L80
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L8d
        L80:
            com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfoKt$$ExternalSyntheticLambda4 r2 = new com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfoKt$$ExternalSyntheticLambda4
            r2.<init>()
            r2.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r2)
        L8d:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r13, r2)
            com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfoKt$$ExternalSyntheticLambda5 r0 = new com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfoKt$$ExternalSyntheticLambda5
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r1 = 54
            r2 = 1198674345(0x477251a9, float:62033.66)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r12, r0, r11, r1)
            r12 = 102236160(0x6180000, float:2.8588023E-35)
            r13 = 177(0xb1, float:2.48E-43)
            r2 = 0
            r6 = 0
            r5 = r7
            r7 = 0
            r8 = 1
            r9 = 0
            r3 = r10
            r10 = r0
            com.android.compose.animation.ExpandableKt.Expandable(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc4
        Lc1:
            r11.skipToGroupEnd()
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.toolbar.SecurityInfoKt$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
