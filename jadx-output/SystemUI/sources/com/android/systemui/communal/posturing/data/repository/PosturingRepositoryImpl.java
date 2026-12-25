package com.android.systemui.communal.posturing.data.repository;

import android.os.Handler;
import com.android.app.tracing.FlowTracing;
import com.android.systemui.communal.posturing.data.model.PositionState;
import com.android.systemui.util.sensors.AsyncSensorManager;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PosturingRepositoryImpl implements PosturingRepository {
    private final PostureDetectionAlgorithm algorithm;
    private final Handler bgHandler;
    private final CoroutineScope bgScope;
    private final Flow positionState;
    private final AsyncSensorManager sensorManager;

    public PosturingRepositoryImpl(AsyncSensorManager asyncSensorManager, PostureDetectionAlgorithm postureDetectionAlgorithm, CoroutineScope coroutineScope, Handler handler) {
        this.sensorManager = asyncSensorManager;
        this.algorithm = postureDetectionAlgorithm;
        this.bgScope = coroutineScope;
        this.bgHandler = handler;
        this.positionState = FlowKt.stateIn(FlowTracing.INSTANCE.tracedConflatedCallbackFlow("positionState", new PosturingRepositoryImpl$positionState$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new PositionState());
    }

    @Override // com.android.systemui.communal.posturing.data.repository.PosturingRepository
    public Flow getPositionState() {
        return this.positionState;
    }
}
