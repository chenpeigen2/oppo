package com.oplus.systemui.common;

import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHdrUIController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusHdrUIController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onSuperPowerSaveChanged(boolean z) {
        boolean zIsPowerSavingModeCached = this.this$0.isPowerSavingModeCached();
        this.this$0.isSuperPowerSaveModeCache = z;
        OplusHdrUIController oplusHdrUIController = this.this$0;
        oplusHdrUIController.reapplyWindowByStateChange(zIsPowerSavingModeCached, oplusHdrUIController.isPowerSavingModeCached());
        OplusHdrUIController oplusHdrUIController2 = this.this$0;
        oplusHdrUIController2.notifyHdrEffectChangedCallbacks(oplusHdrUIController2.isHdrEffectEnabled());
    }
}
