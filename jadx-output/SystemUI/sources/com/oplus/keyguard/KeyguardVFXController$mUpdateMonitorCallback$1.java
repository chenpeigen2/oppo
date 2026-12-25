package com.oplus.keyguard;

import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardVFXController$mUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ KeyguardVFXController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
        if (2 == batteryStatus.status) {
            this.this$0.mWakeUpAnimationType = batteryStatus.plugged == 4 ? 16 : 8;
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onUdfpsPointerDownOrUp(boolean z) {
        if (z) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps()) {
                if (this.this$0.isSOAScreenOffAnimRunningOrInterrupted()) {
                    KgdLogUtil.i("KeyguardVFXController", "skip OVAL_FP wake type, SOA still showing/interrupted");
                } else {
                    this.this$0.mWakeUpAnimationType = 4;
                }
            }
        }
    }
}
