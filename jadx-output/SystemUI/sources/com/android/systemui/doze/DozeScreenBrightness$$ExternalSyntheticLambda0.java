package com.android.systemui.doze;

import android.hardware.SensorEvent;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DozeScreenBrightness$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SensorEvent f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SensorEvent sensorEvent = this.f$0;
        int i = DozeScreenBrightness.$r8$clinit;
        return "DozeScreenBrightness.onSensorChanged" + sensorEvent.values[0];
    }
}
