package com.android.systemui.communal.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalTutorialDisabledRepositoryImpl implements CommunalTutorialRepository {
    private final CoroutineScope applicationScope;
    private final StateFlow tutorialSettingState;

    public CommunalTutorialDisabledRepositoryImpl(CoroutineScope coroutineScope) {
        this.applicationScope = coroutineScope;
        this.tutorialSettingState = FlowKt.stateIn(FlowKt.emptyFlow(), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 10);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalTutorialRepository
    public StateFlow getTutorialSettingState() {
        return this.tutorialSettingState;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalTutorialRepository
    public Object setTutorialState(int i, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
