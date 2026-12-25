package com.android.systemui.scene.ui.composable;

import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.ObservableTransitionStateKt;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.shared.model.SceneDataSource;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SceneTransitionLayoutDataSource implements SceneDataSource {
    private final CoroutineScope coroutineScope;
    private final StateFlow currentOverlays;
    private final StateFlow currentScene;
    private final MutableSceneTransitionLayoutState state;

    public SceneTransitionLayoutDataSource(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, CoroutineScope coroutineScope) {
        this.state = mutableSceneTransitionLayoutState;
        this.coroutineScope = coroutineScope;
        Flow flowTransformLatest = FlowKt.transformLatest(ObservableTransitionStateKt.observableTransitionState(mutableSceneTransitionLayoutState), new SceneTransitionLayoutDataSource$special$$inlined$flatMapLatest$1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.currentScene = FlowKt.stateIn(flowTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mutableSceneTransitionLayoutState.getTransitionState().getCurrentScene());
        SceneTransitionLayoutDataSource$$ExternalSyntheticLambda0 sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0 = new SceneTransitionLayoutDataSource$$ExternalSyntheticLambda0();
        sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.currentOverlays = FlowKt.stateIn(SnapshotStateKt.snapshotFlow(sceneTransitionLayoutDataSource$$ExternalSyntheticLambda0), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), SetsKt__SetsKt.emptySet());
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void changeScene(SceneKey sceneKey, TransitionKey transitionKey) {
        this.state.setTargetScene(sceneKey, this.coroutineScope, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public final void freezeAndAnimateToCurrentState() {
        TransitionState.Transition currentTransition = this.state.getCurrentTransition();
        if (currentTransition != null) {
            currentTransition.freezeAndAnimateToCurrentState();
        }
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
        return this.state.getTransitionState();
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.state.hideOverlay(overlayKey, this.coroutineScope, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set) {
        MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = this.state;
        if (sceneKey == null) {
            sceneKey = mutableSceneTransitionLayoutState.getTransitionState().getCurrentScene();
        }
        if (set == null) {
            set = this.state.getTransitionState().getCurrentOverlays();
        }
        mutableSceneTransitionLayoutState.snapTo(sceneKey, set);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey) {
        this.state.replaceOverlay(overlayKey, overlayKey2, this.coroutineScope, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void showOverlay(OverlayKey overlayKey, TransitionKey transitionKey) {
        this.state.showOverlay(overlayKey, this.coroutineScope, transitionKey);
    }

    @Override // com.android.systemui.scene.shared.model.SceneDataSource
    public void startTransitionImmediately(TransitionState.Transition transition) {
        this.state.startTransitionImmediately(this.coroutineScope, transition, true);
    }
}
