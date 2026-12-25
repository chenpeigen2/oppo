package com.oplus.systemui.aod.zenmode;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.receiver.IReceiverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BatteryLayout$mBatteryChangedReceiver$1 implements IReceiverListener {
    public /* synthetic */ BatteryLayout this$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("plugged", 1);
        BatteryLayout.access$updateBatteryStatus(this.this$0, intExtra, intent.getIntExtra("status", -1), intent.getIntExtra("level", -1), intExtra == 4, intent.getIntExtra("wireless_reverse_chg_type", 0) == 1);
    }
}
