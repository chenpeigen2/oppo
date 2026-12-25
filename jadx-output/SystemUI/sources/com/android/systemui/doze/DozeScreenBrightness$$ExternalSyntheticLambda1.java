package com.android.systemui.doze;

import android.hardware.SensorEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeScreenBrightness$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ DozeScreenBrightness f$0;
    public /* synthetic */ SensorEvent f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DozeScreenBrightness dozeScreenBrightness = this.f$0;
        SensorEvent sensorEvent = this.f$1;
        if (dozeScreenBrightness.mRegistered) {
            dozeScreenBrightness.mLastSensorValue = (int) sensorEvent.values[0];
            dozeScreenBrightness.updateBrightnessAndReady(false);
        }
        return Unit.INSTANCE;
    }
}
