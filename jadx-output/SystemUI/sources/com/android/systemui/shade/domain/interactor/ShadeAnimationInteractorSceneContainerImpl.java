package com.android.systemui.shade.domain.interactor;

import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.ShadeWindowLogger;
import com.android.systemui.shade.data.repository.ShadeAnimationRepository;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeAnimationInteractorSceneContainerImpl extends ShadeAnimationInteractor {
    private final StateFlow isAnyCloseAnimationRunning;
    private final StateFlow isAnyFlingAnimationRunning;

    public ShadeAnimationInteractorSceneContainerImpl(CoroutineScope coroutineScope, ShadeAnimationRepository shadeAnimationRepository, SceneInteractor sceneInteractor, ShadeWindowLogger shadeWindowLogger) {
        super(shadeAnimationRepository, shadeWindowLogger);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(sceneInteractor.getTransitionStateFlow(), new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$1(3, null)));
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isAnyCloseAnimationRunning = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, eagerly, bool);
        this.isAnyFlingAnimationRunning = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(sceneInteractor.getTransitionStateFlow(), new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2(3, null))), coroutineScope, companion.getEagerly(), bool);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor
    public StateFlow isAnyCloseAnimationRunning() {
        return this.isAnyCloseAnimationRunning;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor
    public StateFlow isAnyFlingAnimationRunning() {
        return this.isAnyFlingAnimationRunning;
    }
}
