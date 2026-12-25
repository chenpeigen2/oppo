package com.android.systemui.statusbar.policy.ui.dialog;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ModesDialogDelegate$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            int r0 = r10.$r8$classId
            java.lang.Object r10 = r10.f$0
            switch(r0) {
                case 0: goto L78;
                default: goto L7;
            }
        L7:
            com.android.systemui.statusbar.phone.SystemUIDialog r10 = (com.android.systemui.statusbar.phone.SystemUIDialog) r10
            r7 = r11
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r11 = r12.intValue()
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$Companion r12 = com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.Companion
            r12 = r11 & 3
            r0 = 2
            r1 = 1
            if (r12 == r0) goto L1c
            r12 = r1
            goto L1d
        L1c:
            r12 = 0
        L1d:
            r0 = r11 & 1
            boolean r12 = r7.shouldExecute(r12, r0)
            if (r12 == 0) goto L72
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L34
            r12 = -1
            java.lang.String r0 = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent.<anonymous> (ModesDialogDelegate.kt:132)"
            r2 = -1116358758(0xffffffffbd75b79a, float:-0.05998955)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r12, r0)
        L34:
            boolean r11 = r7.changedInstance(r10)
            java.lang.Object r12 = r7.rememberedValue()
            if (r11 != 0) goto L46
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L53
        L46:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda0 r12 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda0
            r12.<init>(r1)
            r12.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r12)
        L53:
            r0 = r12
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt r10 = com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function3 r6 = r10.m6864xbf4a3d5()
            r8 = 1572864(0x180000, float:2.204052E-39)
            r9 = 62
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L75
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L75
        L72:
            r7.skipToGroupEnd()
        L75:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L78:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate r10 = (com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate) r10
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            kotlin.Unit r10 = com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.m6866$r8$lambda$qeeaDJOdcKl_xUPvyjuxIK71o(r10, r11, r12)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
