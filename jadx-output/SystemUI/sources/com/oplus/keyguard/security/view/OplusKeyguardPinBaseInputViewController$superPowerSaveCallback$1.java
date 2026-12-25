package com.oplus.keyguard.security.view;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardPinBaseInputViewController$superPowerSaveCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusKeyguardPinBaseInputViewController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        this.this$0.updatePasswordDialKeyRenderMode(z);
    }
}
