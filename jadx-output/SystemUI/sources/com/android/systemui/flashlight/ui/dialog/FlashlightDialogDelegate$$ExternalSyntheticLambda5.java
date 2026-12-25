package com.android.systemui.flashlight.ui.dialog;

import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ FlashlightSliderViewModel f$0;
    public /* synthetic */ SystemUIDialog f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
        /*
            r10 = this;
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel r0 = r10.f$0
            com.android.systemui.statusbar.phone.SystemUIDialog r10 = r10.f$1
            r7 = r11
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r11 = r12.intValue()
            r12 = r11 & 3
            r1 = 2
            if (r12 == r1) goto L14
            r12 = 1
            goto L15
        L14:
            r12 = 0
        L15:
            r1 = r11 & 1
            boolean r12 = r7.shouldExecute(r12, r1)
            if (r12 == 0) goto L78
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L2c
            r12 = -1
            java.lang.String r1 = "com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent.<anonymous> (FlashlightDialogDelegate.kt:124)"
            r2 = 1052277921(0x3eb87ca1, float:0.36032584)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r11, r12, r1)
        L2c:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            java.lang.String r12 = "flashlight_off"
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.platform.TestTagKt.testTag(r11, r12)
            boolean r11 = r7.changedInstance(r0)
            boolean r12 = r7.changedInstance(r10)
            r11 = r11 | r12
            java.lang.Object r12 = r7.rememberedValue()
            if (r11 != 0) goto L4b
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L5a
        L4b:
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda8 r12 = new com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda8
            r12.<init>()
            r12.f$0 = r0
            r12.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r12)
        L5a:
            r1 = r12
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.flashlight.ui.dialog.ComposableSingletons$FlashlightDialogDelegateKt r10 = com.android.systemui.flashlight.ui.dialog.ComposableSingletons$FlashlightDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function3 r6 = r10.m5776x34c1ec9f()
            r8 = 196656(0x30030, float:2.75574E-40)
            r9 = 28
            r3 = 0
            r4 = 0
            r5 = 0
            com.android.compose.PlatformButtonsKt.PlatformOutlinedButton(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L7b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L7b
        L78:
            r7.skipToGroupEnd()
        L7b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
