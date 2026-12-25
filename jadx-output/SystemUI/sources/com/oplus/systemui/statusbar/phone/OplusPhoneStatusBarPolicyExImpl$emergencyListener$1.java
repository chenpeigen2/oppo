package com.oplus.systemui.statusbar.phone;

import com.android.systemui.statusbar.connectivity.NetworkController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPhoneStatusBarPolicyExImpl$emergencyListener$1 implements NetworkController.EmergencyListener {
    public /* synthetic */ OplusPhoneStatusBarPolicyExImpl this$0;

    @Override // com.android.systemui.statusbar.connectivity.NetworkController.EmergencyListener
    public final void setEmergencyCallsOnly(boolean z) {
        OplusPhoneStatusBarPolicyExImpl oplusPhoneStatusBarPolicyExImpl = this.this$0;
        oplusPhoneStatusBarPolicyExImpl.emergencyOnly = z;
        oplusPhoneStatusBarPolicyExImpl.updateSOS(z);
    }
}
