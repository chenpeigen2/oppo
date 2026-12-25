package com.android.systemui.flashlight.ui.dialog;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlashlightDialogDelegate$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18) {
        /*
            r16 = this;
            r0 = r16
            int r1 = r0.$r8$classId
            r2 = -1
            r3 = 0
            r4 = 2
            r5 = 1
            java.lang.Object r0 = r0.f$0
            switch(r1) {
                case 0: goto L82;
                default: goto Ld;
            }
        Ld:
            com.android.systemui.statusbar.phone.SystemUIDialog r0 = (com.android.systemui.statusbar.phone.SystemUIDialog) r0
            r13 = r17
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r1 = r18
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r6 = r1 & 3
            if (r6 == r4) goto L20
            r3 = r5
        L20:
            r4 = r1 & 1
            boolean r3 = r13.shouldExecute(r3, r4)
            if (r3 == 0) goto L7c
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L36
            r3 = -105254369(0xfffffffff9b9f21f, float:-1.2068571E35)
            java.lang.String r4 = "com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent.<anonymous> (FlashlightDialogDelegate.kt:116)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r4)
        L36:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            java.lang.String r2 = "flashlight_done"
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.platform.TestTagKt.testTag(r1, r2)
            boolean r1 = r13.changedInstance(r0)
            java.lang.Object r2 = r13.rememberedValue()
            if (r1 != 0) goto L50
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L5d
        L50:
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda1 r2 = new com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda1
            r2.<init>(r5)
            r2.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r2)
        L5d:
            r6 = r2
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            com.android.systemui.flashlight.ui.dialog.ComposableSingletons$FlashlightDialogDelegateKt r0 = com.android.systemui.flashlight.ui.dialog.ComposableSingletons$FlashlightDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function3 r12 = r0.m5777x97c920e5()
            r14 = 1572912(0x180030, float:2.204119E-39)
            r15 = 60
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7f
        L7c:
            r13.skipToGroupEnd()
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel r0 = (com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel) r0
            r1 = r17
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            r6 = r18
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r7 = r6 & 3
            if (r7 == r4) goto L95
            goto L96
        L95:
            r5 = r3
        L96:
            r7 = r6 & 1
            boolean r5 = r1.shouldExecute(r5, r7)
            if (r5 == 0) goto Lba
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lac
            r5 = -1841552804(0xffffffff923c225c, float:-5.936469E-28)
            java.lang.String r7 = "com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent.<anonymous> (FlashlightDialogDelegate.kt:114)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r6, r2, r7)
        Lac:
            r2 = 0
            com.android.systemui.flashlight.ui.composable.FlashlightSliderKt.FlashlightSliderContainer(r0, r2, r1, r3, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lbd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lbd
        Lba:
            r1.skipToGroupEnd()
        Lbd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
