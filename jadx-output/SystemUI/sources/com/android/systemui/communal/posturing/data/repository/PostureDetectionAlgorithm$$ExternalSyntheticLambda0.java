package com.android.systemui.communal.posturing.data.repository;

import android.hardware.SensorEvent;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.communal.posturing.data.repository.PostureDetectionAlgorithm;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostureDetectionAlgorithm$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                SensorEvent sensorEvent = (SensorEvent) obj;
                PostureDetectionAlgorithm.Companion companion = PostureDetectionAlgorithm.Companion;
                return "onSensorChanged event=(" + (sensorEvent != null ? Float.valueOf(sensorEvent.values[0]) : null) + ", " + (sensorEvent != null ? Float.valueOf(sensorEvent.values[1]) : null) + ", " + (sensorEvent != null ? Float.valueOf(sensorEvent.values[2]) : null) + ")";
            default:
                PostureDetectionAlgorithm.Companion companion2 = PostureDetectionAlgorithm.Companion;
                return ActionsConstraints$$ExternalSyntheticOutline0.m(((AccelSampleBuffer) obj).getSize(), "computeStationaryConfidence with ", " samples");
        }
    }
}
