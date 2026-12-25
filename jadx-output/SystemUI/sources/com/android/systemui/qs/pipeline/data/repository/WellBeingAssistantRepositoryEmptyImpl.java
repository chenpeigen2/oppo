package com.android.systemui.qs.pipeline.data.repository;

import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WellBeingAssistantRepositoryEmptyImpl implements WellBeingAssistantRepository {
    private final StateFlow wellBeingAssistantMode = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    @Override // com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository
    public /* bridge */ /* synthetic */ boolean getInWellBeingAssistantMode() {
        return super.getInWellBeingAssistantMode();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.WellBeingAssistantRepository
    public StateFlow getWellBeingAssistantMode() {
        return this.wellBeingAssistantMode;
    }
}
