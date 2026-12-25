package com.oplus.systemui.aod.bitmoji.triggers;

import android.os.Handler;
import com.android.systemui.statusbar.policy.BatteryController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryTrigger$mBatteryCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ BatteryTrigger this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        boolean z3;
        BatteryTrigger batteryTrigger = this.this$0;
        int i2 = batteryTrigger.mBatteryLevel;
        batteryTrigger.mBatteryLevel = i;
        boolean z4 = batteryTrigger.mCharging;
        if (z4 && z) {
            return;
        }
        boolean z5 = false;
        if (z4 != z) {
            batteryTrigger.mCharging = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && i2 != i) {
            z5 = BatteryTrigger.batteryLevelInRange(i2) != BatteryTrigger.batteryLevelInRange(i);
        }
        if (z3 || z5) {
            Handler handler = batteryTrigger.getHandler();
            BatteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1 batteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1 = new BatteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1();
            batteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1.this$0 = batteryTrigger;
            batteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1.$level = i;
            VarHandle.storeStoreFence();
            handler.post(batteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1);
        }
    }
}
