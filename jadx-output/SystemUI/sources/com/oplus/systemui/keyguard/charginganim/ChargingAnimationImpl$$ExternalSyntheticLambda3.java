package com.oplus.systemui.keyguard.charginganim;

import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.common.charge.OplusAddBatteryStatus;
import com.oplus.systemui.keyguard.ChargeUtils;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ChargingAnimationImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ChargingAnimationImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ChargingAnimationImpl chargingAnimationImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        OplusAddBatteryStatus oplusAddBatteryStatus = chargingAnimationImpl.mOplusAddBatteryStatus;
        oplusAddBatteryStatus.setLevel(i);
        chargingAnimationImpl.mOplusChargeAnimController.updateLevel(i);
        ChargeUtils.setBatteryIsLow(i);
        chargingAnimationImpl.mLevel = i;
        Pair<String, String> chargeInfo = ChargeUtils.getChargeInfo(chargingAnimationImpl.mContext, chargingAnimationImpl.mIsChargingProtectionState, oplusAddBatteryStatus);
        chargingAnimationImpl.mTipKey = chargeInfo.getFirst();
        chargingAnimationImpl.mTip = chargeInfo.getSecond();
        StringBuilder sb = new StringBuilder("handleIllegalLeve, init initLevel mLastTipKey=");
        sb.append(chargingAnimationImpl.mLastTipKey);
        sb.append(",batteryManagerPairTipKey=");
        sb.append(chargeInfo.getFirst());
        sb.append(",batteryManagerPairTip=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i2, chargeInfo.getSecond(), ",level=", ",batteryManagerLevel=", sb);
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(i, "ChargingAnimationImpl", sb);
    }
}
