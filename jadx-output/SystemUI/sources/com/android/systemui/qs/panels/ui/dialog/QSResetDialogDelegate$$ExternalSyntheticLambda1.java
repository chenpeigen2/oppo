package com.android.systemui.qs.panels.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ QSResetDialogDelegate f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
        /*
            r11 = this;
            com.android.systemui.statusbar.phone.SystemUIDialog r0 = r11.f$0
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate r11 = r11.f$1
            r8 = r12
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r13 = r12 & 3
            r1 = 2
            if (r13 == r1) goto L14
            r13 = 1
            goto L15
        L14:
            r13 = 0
        L15:
            r1 = r12 & 1
            boolean r13 = r8.shouldExecute(r13, r1)
            if (r13 == 0) goto L71
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L2c
            r13 = -1
            java.lang.String r1 = "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog.<anonymous> (QSResetDialogDelegate.kt:82)"
            r2 = -1065843285(0xffffffffc07885ab, float:-3.8831584)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r12, r13, r1)
        L2c:
            boolean r12 = r8.changedInstance(r0)
            boolean r13 = r8.changedInstance(r11)
            r12 = r12 | r13
            java.lang.Object r13 = r8.rememberedValue()
            if (r12 != 0) goto L43
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L52
        L43:
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda4 r13 = new com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda4
            r13.<init>()
            r13.f$0 = r0
            r13.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r13)
        L52:
            r1 = r13
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt r11 = com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function3 r7 = r11.m6503x3bc25385()
            r9 = 1572864(0x180000, float:2.204052E-39)
            r10 = 62
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L74
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L74
        L71:
            r8.skipToGroupEnd()
        L74:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
