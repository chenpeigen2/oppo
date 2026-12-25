package com.android.systemui.qs.panels.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SystemUIDialog f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
        /*
            r8 = this;
            com.android.systemui.statusbar.phone.SystemUIDialog r8 = r8.f$0
            r5 = r9
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r10 = r9 & 3
            r0 = 2
            if (r10 == r0) goto L12
            r10 = 1
            goto L13
        L12:
            r10 = 0
        L13:
            r0 = r9 & 1
            boolean r10 = r5.shouldExecute(r10, r0)
            if (r10 == 0) goto L66
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2a
            r10 = -1
            java.lang.String r0 = "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog.<anonymous> (QSResetDialogDelegate.kt:93)"
            r1 = -762955894(0xffffffffd286378a, float:-2.882287E11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r10, r0)
        L2a:
            boolean r9 = r5.changedInstance(r8)
            java.lang.Object r10 = r5.rememberedValue()
            if (r9 != 0) goto L3c
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L49
        L3c:
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda5 r10 = new com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda5
            r10.<init>()
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r10)
        L49:
            r0 = r10
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt r8 = com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r8.m6501x3378332f()
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 14
            r1 = 0
            r2 = 0
            r3 = 0
            com.android.compose.PlatformButtonsKt.PlatformTextButton(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L69
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L69
        L66:
            r5.skipToGroupEnd()
        L69:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
