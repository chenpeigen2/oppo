package com.oplus.systemui.keyguard.oneshot;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotAnimController$updateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OneShotAnimController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardOccludeChange(boolean z, boolean z2) {
        OneShotAnimController oneShotAnimController = this.this$0;
        oneShotAnimController.handleSleepOrOccluded("onKeyguardOccludeChange");
        if (oneShotAnimController.currentOccluded != z && !z) {
            ((KeyguardStyleClockControllerImpl) oneShotAnimController.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(11);
        }
        oneShotAnimController.currentOccluded = z;
    }
}
