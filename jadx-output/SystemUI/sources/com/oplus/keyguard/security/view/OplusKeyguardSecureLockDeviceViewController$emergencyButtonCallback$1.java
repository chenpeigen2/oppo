package com.oplus.keyguard.security.view;

import com.android.keyguard.EmergencyButtonController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSecureLockDeviceViewController$emergencyButtonCallback$1 implements EmergencyButtonController.EmergencyButtonCallback {
    public /* synthetic */ OplusKeyguardSecureLockDeviceViewController this$0;

    @Override // com.android.keyguard.EmergencyButtonController.EmergencyButtonCallback
    public final void onEmergencyButtonClickedWhenInCall() {
        this.this$0.getKeyguardSecurityCallback().reset();
    }
}
