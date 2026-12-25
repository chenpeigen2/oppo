package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusBarSignalPolicy$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusBarSignalPolicy f$0;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarSignalPolicy statusBarSignalPolicy = this.f$0;
        boolean zIsVpnEnabled = ((SecurityControllerImpl) statusBarSignalPolicy.mSecurityController).isVpnEnabled();
        ((StatusBarIconControllerImpl) statusBarSignalPolicy.mIconController).setIconVisibility(statusBarSignalPolicy.mSlotVpn, zIsVpnEnabled);
    }
}
