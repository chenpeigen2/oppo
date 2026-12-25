package com.oplus.keyguard.security.verify;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardVerifyManagerExImpl$mUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardVerifyManagerExImpl this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onDeviceProvisioned() {
        OplusKeyguardVerifyManagerExImpl.access$setSystemRebootWhenSetupWizardFinish(this.this$0);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedGoingToSleep(int i) {
        KeyguardPasswordUtils.clearPwdLengthCache(KeyguardUpdateMonitor.getCurrentUser(), "onStartedGoingToSleep:" + i);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        OplusKeyguardVerifyManagerExImpl.access$onStrongAuthStateChanged(this.this$0, i);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        KeyguardPasswordUtils.clearPwdLengthCache("onUserSwitchComplete:" + i);
    }
}
