package com.android.systemui.communal.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.NoOpSceneDataSource;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.SceneDataSource;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSceneDataSourceDelegator implements SceneDataSource {
    private final StateFlow currentOverlays;
    private final StateFlow currentScene;
    private final MutableStateFlow delegateMutable;
    private final NoOpSceneDataSource noOpDelegate;

    public CommunalSceneDataSourceDelegator(CoroutineScope coroutineScope, SceneContainerConfig sceneContainerConfig) {
        NoOpSceneDataSource noOpSceneDataSource = new NoOpSceneDataSource(sceneContainerConfig.getInitialSceneKey());
        this.noOpDelegate = noOpSceneDataSource;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(noOpSceneDataSource);
        this.delegateMutable = MutableStateFlow;
        Flow flowTransformLatest = FlowKt.transformLatest(MutableStateFlow, new CommunalSceneDataSourceDelegator$special$$inlined$flatMapLatest$1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.currentScene = FlowKt.stateIn(flowTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), sceneContainerConfig.getInitialSceneKey());
        this.currentOverlays = FlowKt.stateIn(FlowKt.transformLatest(MutableStateFlow, new CommunalSceneDataSourceDelegator$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), SetsKt__SetsKt.emptySet());
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        ((SceneDataSource) this.delegateMutable.getValue()).changeScene(sceneKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        ((SceneDataSource) this.delegateMutable.getValue()).freezeAndAnimateToCurrentState();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public StateFlow getCurrentOverlays() {
        return this.currentOverlays;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public StateFlow getCurrentScene() {
        return this.currentScene;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public TransitionState getTransitionState() {
        return ((SceneDataSource) this.delegateMutable.getValue()).getTransitionState();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        ((SceneDataSource) this.delegateMutable.getValue()).hideOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set) {
        ((SceneDataSource) this.delegateMutable.getValue()).instantlyTransitionTo(sceneKey, set);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey) {
        ((SceneDataSource) this.delegateMutable.getValue()).replaceOverlay(overlayKey, overlayKey2, transitionKey);
    }

    public final void setDelegate(SceneDataSource sceneDataSource) {
        MutableStateFlow mutableStateFlow = this.delegateMutable;
        if (sceneDataSource == null) {
            sceneDataSource = this.noOpDelegate;
        }
        mutableStateFlow.setValue(sceneDataSource);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void showOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        ((SceneDataSource) this.delegateMutable.getValue()).showOverlay(overlayKey, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void startTransitionImmediately(TransitionState.Transition transition) {
        ((SceneDataSource) this.delegateMutable.getValue()).startTransitionImmediately(transition);
    }
}
