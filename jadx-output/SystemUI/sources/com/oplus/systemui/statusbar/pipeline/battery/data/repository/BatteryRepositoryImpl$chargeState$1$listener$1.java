package com.oplus.systemui.statusbar.pipeline.battery.data.repository;

import android.util.Log;
import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.android.systemui.common.charge.OplusBatteryStatus;
import com.oplus.systemui.statusbar.pipeline.battery.data.model.ChargeStateModel;
import com.oplusos.systemui.common.battery.OplusBatteryController;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BatteryRepositoryImpl$chargeState$1$listener$1 implements OplusBatteryController.IBatteryStateChanged {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $model;
    public /* synthetic */ BatteryRepositoryImpl this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, com.oplus.systemui.statusbar.pipeline.battery.data.model.ChargeStateModel] */
    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public final void onAdditionalBatteryStateChanged(OplusAddBatteryStatus oplusAddBatteryStatus) {
        boolean z;
        boolean z2;
        Ref$ObjectRef ref$ObjectRef = this.$model;
        ChargeStateModel chargeStateModel = (ChargeStateModel) ref$ObjectRef.element;
        boolean batteryCharging = oplusAddBatteryStatus.getBatteryCharging();
        boolean z3 = oplusAddBatteryStatus.isWirelessCharging;
        boolean z4 = false;
        if (oplusAddBatteryStatus.getBatteryCharging() && oplusAddBatteryStatus.isSuperVoocCharge()) {
            z = false;
            z4 = true;
            z2 = true;
        } else {
            z = false;
            z2 = true;
        }
        boolean zIsWirelessVoocCharge = oplusAddBatteryStatus.isWirelessVoocCharge();
        if (!oplusAddBatteryStatus.getBatteryCharging() || !oplusAddBatteryStatus.isHeatStateActive) {
            z2 = z;
        }
        boolean z5 = oplusAddBatteryStatus.isWirelessChargingReverse;
        int chargerWattageOrigin = oplusAddBatteryStatus.getChargerWattageOrigin();
        StatusBarFeatureOption.INSTANCE.getClass();
        ref$ObjectRef.element = chargeStateModel.copy(batteryCharging, z3, z4, zIsWirelessVoocCharge, z2, z5, chargerWattageOrigin, StatusBarFeatureOption.isChargeVoocSpecialColorShow());
        BatteryRepositoryImpl batteryRepositoryImpl = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "BatteryRepository-->".concat("model: " + ref$ObjectRef.element + " -- isSavingMode:" + batteryRepositoryImpl.isSavingMode().getValue()));
        }
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
    }

    @Override // com.oplusos.systemui.common.battery.OplusBatteryController.IBatteryStateChanged
    public /* bridge */ /* synthetic */ void onBatteryStateChanged(OplusBatteryStatus oplusBatteryStatus) {
        super.onBatteryStateChanged(oplusBatteryStatus);
    }
}
