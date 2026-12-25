package com.android.systemui.lowlightclock;

import android.content.Context;
import android.widget.TextView;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.lowlightclock.LowLightClockDreamServiceImpl;
import com.android.systemui.statusbar.KeyguardIndicationController;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ChargingStatusProvider {
    public final BatteryState mBatteryState = new BatteryState();
    public LowLightClockDreamServiceImpl.AnonymousClass1 mCallback;
    public ChargingStatusCallback mChargingStatusCallback;
    public final Lazy mKeyguardIndicationController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BatteryState {
        public BatteryStatus mBatteryStatus;

        public void setBatteryStatus(BatteryStatus batteryStatus) {
            this.mBatteryStatus = batteryStatus;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChargingStatusCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ ChargingStatusProvider this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
            ChargingStatusProvider chargingStatusProvider = this.this$0;
            chargingStatusProvider.mBatteryState.setBatteryStatus(batteryStatus);
            chargingStatusProvider.reportStatusToCallback();
        }
    }

    public ChargingStatusProvider(Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, Lazy lazy) {
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardIndicationController = lazy;
    }

    private String getChargingString() {
        return ((KeyguardIndicationController) this.mKeyguardIndicationController.get()).getPowerChargingString();
    }

    public final void reportStatusToCallback() {
        BatteryStatus batteryStatus;
        BatteryStatus batteryStatus2;
        BatteryStatus batteryStatus3;
        if (this.mCallback != null) {
            BatteryState batteryState = this.mBatteryState;
            BatteryStatus batteryStatus4 = batteryState.mBatteryStatus;
            boolean z = (batteryStatus4 != null && batteryStatus4.isPluggedIn() && (batteryStatus3 = batteryState.mBatteryStatus) != null && (batteryStatus3.status == 2 || batteryStatus3.isCharged())) || ((batteryStatus = batteryState.mBatteryStatus) != null && batteryStatus.isPluggedIn() && (batteryStatus2 = batteryState.mBatteryStatus) != null && batteryStatus2.chargingStatus == 4);
            LowLightClockDreamServiceImpl.AnonymousClass1 anonymousClass1 = this.mCallback;
            String chargingString = getChargingString();
            LowLightClockDreamServiceImpl lowLightClockDreamServiceImpl = anonymousClass1.$tmp0;
            TextView textView = lowLightClockDreamServiceImpl.chargingStatusTextView;
            if (textView == null) {
                textView = null;
            }
            textView.setText(chargingString);
            TextView textView2 = lowLightClockDreamServiceImpl.chargingStatusTextView;
            (textView2 != null ? textView2 : null).setVisibility(z ? 0 : 4);
        }
    }
}
