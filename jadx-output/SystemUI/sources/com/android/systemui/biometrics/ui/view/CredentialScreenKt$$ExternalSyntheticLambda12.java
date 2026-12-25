package com.android.systemui.biometrics.ui.view;

import android.view.View;
import androidx.compose.runtime.State;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialScreenKt$$ExternalSyntheticLambda12 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ CredentialViewModel f$2;
    public /* synthetic */ View f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ State f$5;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            kotlin.jvm.functions.Function0 r0 = r9.f$0
            java.lang.String r1 = r9.f$1
            com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel r2 = r9.f$2
            android.view.View r3 = r9.f$3
            androidx.compose.runtime.State r4 = r9.f$4
            androidx.compose.runtime.State r9 = r9.f$5
            r6 = r10
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r11 = r10 & 3
            r5 = 2
            if (r11 == r5) goto L1c
            r11 = 1
            goto L1d
        L1c:
            r11 = 0
        L1d:
            r5 = r10 & 1
            boolean r11 = r6.shouldExecute(r11, r5)
            if (r11 == 0) goto L83
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L34
            r11 = -1
            java.lang.String r5 = "com.android.systemui.biometrics.ui.view.CredentialScreen.<anonymous>.<anonymous>.<anonymous> (CredentialScreen.kt:206)"
            r7 = 1120207761(0x42c50391, float:98.506966)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r10, r11, r5)
        L34:
            java.lang.Object r10 = r4.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            boolean r11 = r6.changedInstance(r2)
            boolean r4 = r6.changedInstance(r3)
            r11 = r11 | r4
            java.lang.Object r4 = r6.rememberedValue()
            if (r11 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r4 != r11) goto L64
        L55:
            com.android.systemui.biometrics.ui.view.CredentialScreenKt$$ExternalSyntheticLambda18 r4 = new com.android.systemui.biometrics.ui.view.CredentialScreenKt$$ExternalSyntheticLambda18
            r4.<init>()
            r4.f$0 = r2
            r4.f$1 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r4)
        L64:
            r3 = r4
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            java.lang.Object r9 = r9.getValue()
            com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel r9 = (com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel) r9
            boolean r4 = r9.getShowEmergencyCallButton()
            r7 = 0
            r8 = 32
            r5 = 0
            r2 = r10
            com.android.systemui.biometrics.ui.view.CredentialFooterKt.CredentialFooter(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L86
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L86
        L83:
            r6.skipToGroupEnd()
        L86:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.CredentialScreenKt$$ExternalSyntheticLambda12.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
