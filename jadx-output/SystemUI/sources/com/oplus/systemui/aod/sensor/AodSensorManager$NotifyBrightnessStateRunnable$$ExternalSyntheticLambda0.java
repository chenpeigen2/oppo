package com.oplus.systemui.aod.sensor;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AodSensorManager$NotifyBrightnessStateRunnable$$ExternalSyntheticLambda0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AodSensorManager aodSensorManager = (AodSensorManager) obj;
        AodSensorManager.m10158$$Nest$mnotifyAODClock(aodSensorManager, aodSensorManager.mIsLowBrightness ? 7 : 8);
    }
}
