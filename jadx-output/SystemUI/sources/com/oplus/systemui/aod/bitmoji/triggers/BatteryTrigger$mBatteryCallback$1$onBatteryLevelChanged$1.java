package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.BatteryTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryTrigger$mBatteryCallback$1$onBatteryLevelChanged$1 implements Runnable {
    public /* synthetic */ int $level;
    public /* synthetic */ BatteryTrigger this$0;

    @Override // java.lang.Runnable
    public final void run() {
        BatteryTrigger batteryTrigger = this.this$0;
        BatteryTrigger.Companion companion = BatteryTrigger.Companion;
        batteryTrigger.mBitmojiManager.onTriggerChanged("battery", false);
        if (this.this$0.mCharging || BatteryTrigger.batteryLevelInRange(this.$level)) {
            this.this$0.mBitmojiManager.onTriggerChanged("battery", true);
        }
    }
}
