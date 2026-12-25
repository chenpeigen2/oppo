package com.oplus.systemui.aod.sensor;

import android.hardware.SensorEvent;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodSensorManager$LightSensorListener$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ SensorEvent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AodSensorManager aodSensorManager = (AodSensorManager) obj;
        aodSensorManager.mIsLowBrightness = this.f$0.values[0] <= 20.0f;
        AodThreadUtil.removeCallbacksInWorkThread(aodSensorManager.mNotifyBrightnessRunnable);
        AodThreadUtil.runOnWorkThread(aodSensorManager.mNotifyBrightnessRunnable);
        if (aodSensorManager.mLightSensorRegistered) {
            LogUtil.i(LogUtil.TAG_AOD, "AodSensorManager", "unregisterLightSensor");
            aodSensorManager.mLightSensorRegistered = false;
            aodSensorManager.mSensorManager.unregisterListener(aodSensorManager.mLightSensorListener);
        }
    }
}
