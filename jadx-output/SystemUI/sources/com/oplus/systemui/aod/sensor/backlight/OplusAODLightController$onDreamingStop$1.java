package com.oplus.systemui.aod.sensor.backlight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusAODLightController$onDreamingStop$1 implements Runnable {
    public /* synthetic */ OplusAODLightController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.unRegisterLuxAodSensorImpl("onDreamingStop");
        this.this$0.unregisterLightSensor("onDreamingStop");
        this.this$0.cancelDelayRegisTask();
        this.this$0.setSensorManager(null);
        OplusAODLightController.Companion.setLightSensorUpdated(false);
    }
}
