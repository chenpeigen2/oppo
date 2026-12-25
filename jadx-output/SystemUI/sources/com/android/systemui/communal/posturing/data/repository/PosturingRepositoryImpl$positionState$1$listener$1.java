package com.android.systemui.communal.posturing.data.repository;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.android.systemui.communal.posturing.data.model.PositionState;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PosturingRepositoryImpl$positionState$1$listener$1 implements SensorEventListener {
    public /* synthetic */ ProducerScope $$this$tracedConflatedCallbackFlow;
    public /* synthetic */ PosturingRepositoryImpl this$0;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        PositionState positionStateOnSensorChanged = this.this$0.algorithm.onSensorChanged(sensorEvent);
        if (positionStateOnSensorChanged != null) {
            this.$$this$tracedConflatedCallbackFlow.mo11133trySendJP2dKIU(positionStateOnSensorChanged);
        }
    }
}
