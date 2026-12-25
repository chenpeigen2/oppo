package com.oplus.systemui.aod.sensor;

import android.content.Context;
import android.content.Intent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodSensorManager$$ExternalSyntheticLambda0 implements IReceiverListener {
    public /* synthetic */ AodSensorManager f$0;

    @Override // com.oplusos.systemui.common.receiver.IReceiverListener
    public final void onReceive(Context context, Intent intent) {
        AodSensorManager aodSensorManager = this.f$0;
        if (!aodSensorManager.mIsLastUpsideDown) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "mHideAodReceiver is not upside down");
            return;
        }
        LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "mHideAodReceiver is upside down success");
        AodData aodData = AodData.getInstance(aodSensorManager.mContext);
        aodData.getClass();
        HashMap map = new HashMap();
        map.put("aod_upside_down_screen_off_result", String.valueOf(0));
        KeyguardStatistic.sendEventData(aodData.mContext, "aod_upside_down_screen_off", map);
        aodSensorManager.mUpsideDownTimeOutState = 2;
        AodManager.getInstance(aodSensorManager.mContext).setOrientationUpsideDown(true);
        OplusOSAodManager.IAodDisplayStateChange iAodDisplayStateChange = OplusOSAodManager.getInstance().mAodDisplayStateChange;
        if (iAodDisplayStateChange != null) {
            iAodDisplayStateChange.onOrientationUpsideDown(13);
        }
    }
}
