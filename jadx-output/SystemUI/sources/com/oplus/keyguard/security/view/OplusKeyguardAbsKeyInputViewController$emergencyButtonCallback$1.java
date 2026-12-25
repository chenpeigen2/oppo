package com.oplus.keyguard.security.view;

import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardSecurityCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardAbsKeyInputViewController$emergencyButtonCallback$1 implements EmergencyButtonController.EmergencyButtonCallback {
    public /* synthetic */ KeyguardSecurityCallback $keyguardSecurityCallback;

    @Override // com.android.keyguard.EmergencyButtonController.EmergencyButtonCallback
    public final void onEmergencyButtonClickedWhenInCall() {
        this.$keyguardSecurityCallback.reset();
    }
}
