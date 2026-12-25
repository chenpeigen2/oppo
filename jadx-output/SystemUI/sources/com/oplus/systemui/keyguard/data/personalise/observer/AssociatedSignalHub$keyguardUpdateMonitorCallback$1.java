package com.oplus.systemui.keyguard.data.personalise.observer;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AssociatedSignalHub$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ AssociatedSignalHub this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStartedGoingToSleep(int i) {
        this.this$0.updateFbeMode("onStartedGoingToSleep why=" + i);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        AssociatedSignalHub associatedSignalHub = this.this$0;
        associatedSignalHub.superPowerSaveEnable = z;
        associatedSignalHub.updateClockViewState();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserPresent() {
        AssociatedSignalHub associatedSignalHub = this.this$0;
        associatedSignalHub.userSwitcherSecure = false;
        associatedSignalHub.updateFbeMode("onUserPresent");
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitchComplete(int i) {
        AssociatedSignalHub.access$clearUserSwitcherSecureIfReady(this.this$0, "onUserSwitchComplete", i);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserSwitching(int i) {
        AssociatedSignalHub associatedSignalHub = this.this$0;
        if (i == 0) {
            associatedSignalHub.userSwitcherSecure = false;
        } else {
            associatedSignalHub.userSwitcherSecure = associatedSignalHub.lockPatternUtils.isSecure(i);
            associatedSignalHub.updateClockViewState();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUserUnlocked() {
        AssociatedSignalHub.access$clearUserSwitcherSecureIfReady(this.this$0, "onUserUnlocked", KeyguardUpdateMonitor.getCurrentUser());
    }
}
