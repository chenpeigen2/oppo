package com.oplus.systemui.keyguard.presentation.controller;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PresentationInputViewController$monitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ PresentationInputViewController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "onStrongAuthStateChanged: userId=", PresentationInputViewController.TAG);
        this.this$0.displayDefaultSecurityMessage(false);
    }
}
