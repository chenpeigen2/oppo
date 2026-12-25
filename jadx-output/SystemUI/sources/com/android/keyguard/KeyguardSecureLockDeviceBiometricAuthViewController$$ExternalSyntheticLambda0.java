package com.android.keyguard;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ KeyguardSecureLockDeviceBiometricAuthViewController f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController r9 = r9.f$0
            r4 = r10
            androidx.compose.runtime.Composer r4 = (androidx.compose.runtime.Composer) r4
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r11 = r10 & 3
            r0 = 2
            r7 = 0
            r8 = 1
            if (r11 == r0) goto L14
            r11 = r8
            goto L15
        L14:
            r11 = r7
        L15:
            r0 = r10 & 1
            boolean r11 = r4.shouldExecute(r11, r0)
            if (r11 == 0) goto L71
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L2c
            r11 = -1
            java.lang.String r0 = "com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController.onInit.<anonymous>.<anonymous> (KeyguardSecureLockDeviceBiometricAuthViewController.kt:73)"
            r1 = 1013548265(0x3c6984e9, float:0.01425288)
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r11, r0)
        L2c:
            boolean r10 = r4.changedInstance(r9)
            java.lang.Object r11 = r4.rememberedValue()
            if (r10 != 0) goto L3e
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L4b
        L3e:
            com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda1 r11 = new com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r11)
        L4b:
            r3 = r11
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 6
            r6 = 6
            java.lang.String r0 = "SecureLockDeviceBiometricAuthContentViewModel"
            r1 = 0
            r2 = 0
            java.lang.Object r9 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r0, r1, r2, r3, r4, r5, r6)
            com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r9 = (com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel) r9
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            r11 = 0
            r0 = 0
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r10, r11, r8, r0)
            r11 = 48
            com.android.systemui.securelockdevice.ui.composable.SecureLockDeviceBiometricAuthContentKt.SecureLockDeviceContent(r9, r10, r4, r11, r7)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L74
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L74
        L71:
            r4.skipToGroupEnd()
        L74:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecureLockDeviceBiometricAuthViewController$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
