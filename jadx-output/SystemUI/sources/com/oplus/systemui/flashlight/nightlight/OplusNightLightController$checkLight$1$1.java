package com.oplus.systemui.flashlight.nightlight;

import android.hardware.SensorManager;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.flashlight.nightlight.OplusNightLightController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNightLightController$checkLight$1$1 implements Runnable {
    public /* synthetic */ OplusNightLightController.OplusNightLightSensorListener $it;
    public /* synthetic */ SensorManager $sensorManager;
    public /* synthetic */ OplusNightLightController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusNightLightController.OplusNightLightSensorListener oplusNightLightSensorListener = this.$it;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("unregisterListener light sensor, reported:", "OplusNightLightController-->", "SystemUi--QuickSettings", oplusNightLightSensorListener.getReported());
        }
        if (!this.$it.getReported()) {
            this.this$0.notifyNightLightStateChanged(false);
        }
        this.$sensorManager.unregisterListener(this.this$0.sensorListener);
        this.this$0.isNightLightChecking = false;
    }
}
