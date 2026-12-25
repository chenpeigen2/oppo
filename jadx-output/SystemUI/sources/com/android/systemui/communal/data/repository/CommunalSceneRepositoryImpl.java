package com.android.systemui.communal.data.repository;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.scene.shared.model.NoOpSceneDataSource;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSceneRepositoryImpl implements CommunalSceneRepository {
    private final MutableStateFlow _communalContainerOrientation;
    private final MutableStateFlow _transitionState;
    private final StateFlow communalContainerOrientation;
    private final StateFlow currentScene;
    private final ObservableTransitionState.Idle defaultTransitionState;
    private final CommunalSceneDataSourceDelegator delegator;
    private final StateFlow transitionStateFlow;

    public CommunalSceneRepositoryImpl(CoroutineScope coroutineScope, CommunalSceneDataSourceDelegator communalSceneDataSourceDelegator) {
        this.delegator = communalSceneDataSourceDelegator;
        ObservableTransitionState.Idle idle = new ObservableTransitionState.Idle(CommunalScenes.Default, 0);
        this.defaultTransitionState = idle;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._transitionState = MutableStateFlow;
        Flow flowTransformLatest = FlowKt.transformLatest(MutableStateFlow, new CommunalSceneRepositoryImpl$special$$inlined$flatMapLatest$1(null, this));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.transitionStateFlow = FlowKt.stateIn(flowTransformLatest, coroutineScope, companion.getLazily(), idle);
        this.currentScene = FlowKt.stateIn(LatestConflatedKt.flatMapLatestConflated(getTransitionStateFlow(), new CommunalSceneRepositoryImpl$currentScene$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), idle.getCurrentScene());
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(0);
        this._communalContainerOrientation = MutableStateFlow2;
        this.communalContainerOrientation = FlowKt.asStateFlow(MutableStateFlow2);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        this.delegator.changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public StateFlow getCommunalContainerOrientation() {
        return this.communalContainerOrientation;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public StateFlow getCurrentScene() {
        return this.currentScene;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public StateFlow getTransitionStateFlow() {
        return this.transitionStateFlow;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set) {
        this.delegator.instantlyTransitionTo(sceneKey, set);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public void setCommunalContainerOrientation(int i) {
        this._communalContainerOrientation.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.communal.data.repository.CommunalSceneRepository
    public void setTransitionState(Flow flow) {
        this._transitionState.setValue(flow);
    }

    public final void showHubFromPowerButton() {
        this.delegator.setDelegate(new NoOpSceneDataSource(CommunalScenes.Communal));
    }
}
