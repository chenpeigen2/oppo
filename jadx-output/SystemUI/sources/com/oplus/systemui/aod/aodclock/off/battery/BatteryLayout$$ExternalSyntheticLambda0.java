package com.oplus.systemui.aod.aodclock.off.battery;

import android.content.Context;
import android.content.Intent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.off.AodClockLayout;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BatteryLayout$$ExternalSyntheticLambda0 implements IReceiverListener {
    public /* synthetic */ BatteryLayout f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        BatteryLayout batteryLayout = this.f$0;
        int i = BatteryLayout.$r8$clinit;
        int intExtra = intent.getIntExtra("plugged", 1);
        int intExtra2 = intent.getIntExtra("status", -1);
        int intExtra3 = intent.getIntExtra("level", -1);
        boolean z = intExtra == 4;
        boolean z2 = intent.getIntExtra("wireless_reverse_chg_type", 0) == 1;
        BatteryStatus batteryStatus = new BatteryStatus(batteryLayout.mContext);
        batteryStatus.setIsCharging(intExtra != 0);
        batteryStatus.setIsFull(intExtra2 == 5);
        batteryStatus.setLevel(intExtra3);
        batteryStatus.setPluggedWireless(z);
        batteryStatus.setReverseChargeType(z2);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "BatteryLayout", "updateBatteryStatus: batteryStatus is ".concat(batteryStatus.toString()));
        }
        if (batteryStatus.equals(batteryLayout.mBatteryStatus)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "BatteryLayout", "battery status not change , so return");
            }
        } else {
            if (!AodUtils.isShowAodView() || !batteryStatus.isLowBattery()) {
                if (AodData.getInstance(batteryLayout.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
                    batteryLayout.mBatteryStatus = batteryStatus;
                    batteryLayout.updateBatteryLevel(batteryStatus);
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "BatteryLayout", "updateBatteryStatus: hide clock because battery has no enough power to show.");
            }
            AodClockLayout aodClockLayout = AodClockHelper.getInstance().mAodClockPolicy;
            if (aodClockLayout != null) {
                aodClockLayout.hideClock(10);
            }
        }
    }
}
