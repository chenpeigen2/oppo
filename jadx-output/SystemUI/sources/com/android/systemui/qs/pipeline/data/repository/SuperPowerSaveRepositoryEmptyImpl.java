package com.android.systemui.qs.pipeline.data.repository;

import kotlin.Deprecated;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SuperPowerSaveRepositoryEmptyImpl implements SuperPowerSaveRepository {
    private final StateFlow isRelatedTileAvailable;
    private final StateFlow superPowerSaveMode;
    private final Flow superPowerSaveModeDeprecated;

    public SuperPowerSaveRepositoryEmptyImpl() {
        Boolean bool = Boolean.FALSE;
        this.superPowerSaveModeDeprecated = FlowKt.flowOf(bool);
        this.superPowerSaveMode = StateFlowKt.MutableStateFlow(bool);
        this.isRelatedTileAvailable = StateFlowKt.MutableStateFlow(bool);
    }

    @Deprecated
    public static /* synthetic */ void getSuperPowerSaveModeDeprecated$annotations() {
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository
    public /* bridge */ /* synthetic */ boolean getInSuperPowerSaveMode() {
        return super.getInSuperPowerSaveMode();
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository
    public StateFlow getSuperPowerSaveMode() {
        return this.superPowerSaveMode;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository
    public Flow getSuperPowerSaveModeDeprecated() {
        return this.superPowerSaveModeDeprecated;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.SuperPowerSaveRepository
    public StateFlow isRelatedTileAvailable() {
        return this.isRelatedTileAvailable;
    }
}
