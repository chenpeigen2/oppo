package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.android.systemui.common.charge.OplusBatteryStatus;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryRepositoryImpl$batteryLevel$1$listener$1 implements OplusBatteryController.IBatteryStateChanged {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ BatteryRepositoryImpl this$0;

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public /* bridge */ /* synthetic */ void onAdditionalBatteryStateChanged(OplusAddBatteryStatus oplusAddBatteryStatus) {
        super.onAdditionalBatteryStateChanged(oplusAddBatteryStatus);
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onBatteryStateChanged(int i) {
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "BatteryRepository", "level: " + i + " -- isSavingMode: " + this.this$0.isSavingMode().getValue(), null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Integer.valueOf(i));
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public /* bridge */ /* synthetic */ void onBatteryStateChanged(OplusBatteryStatus oplusBatteryStatus) {
        super.onBatteryStateChanged(oplusBatteryStatus);
    }
}
