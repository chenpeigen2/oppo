package com.android.systemui.dreams.suppression.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NoOpActivityRecognitionRepository implements ActivityRecognitionRepository {
    private final Flow inVehicle = FlowKt.emptyFlow();

    @Override // com.android.systemui.dreams.suppression.data.repository.ActivityRecognitionRepository
    public Flow getInVehicle() {
        return this.inVehicle;
    }
}
