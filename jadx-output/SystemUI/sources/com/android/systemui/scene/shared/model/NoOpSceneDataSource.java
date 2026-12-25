package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoOpSceneDataSource implements SceneDataSource {
    private final StateFlow currentOverlays = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet()));
    private final StateFlow currentScene;
    private final TransitionState transitionState;

    public NoOpSceneDataSource(SceneKey sceneKey) {
        this.currentScene = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(sceneKey));
        this.transitionState = new TransitionState.Idle(sceneKey, SetsKt__SetsKt.emptySet());
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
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
        return this.transitionState;
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set) {
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey) {
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void showOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void startTransitionImmediately(TransitionState.Transition transition) {
    }
}
