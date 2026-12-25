package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MutableSceneTransitionLayoutState extends BaseMutableSceneTransitionLayoutState {
    static /* synthetic */ Pair setTargetScene$default(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, SceneKey sceneKey, CoroutineScope coroutineScope, int i) {
        if ((i & 2) != 0) {
            coroutineScope = null;
        }
        return mutableSceneTransitionLayoutState.setTargetScene(sceneKey, coroutineScope, null);
    }

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ Set getCurrentOverlays();

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ SceneKey getCurrentScene();

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* bridge */ /* synthetic */ default TransitionState.Transition getCurrentTransition() {
        return super.getCurrentTransition();
    }

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ List getCurrentTransitions();

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ TransitionState getTransitionState();

    void hideOverlay(OverlayKey overlayKey, CoroutineScope coroutineScope, TransitionKey transitionKey);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isCurrentScene(SceneKey sceneKey);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isIdle(ContentKey contentKey);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isInCurrentOverlays(OverlayKey overlayKey);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState, com.android.compose.animation.scene.SceneTransitionLayoutState
    /* synthetic */ boolean isTransitioningFromOrTo(ContentKey contentKey);

    void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, CoroutineScope coroutineScope, TransitionKey transitionKey);

    Pair<TransitionState.Transition, Job> setTargetScene(SceneKey sceneKey, CoroutineScope coroutineScope, TransitionKey transitionKey);

    void showOverlay(OverlayKey overlayKey, CoroutineScope coroutineScope, TransitionKey transitionKey);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState
    /* synthetic */ void snapTo(SceneKey sceneKey, Set set);

    Object startTransition(TransitionState.Transition transition, boolean z, Continuation continuation);

    Job startTransitionImmediately(TransitionState.Transition transition, boolean z);

    Job startTransitionImmediately(CoroutineScope coroutineScope, TransitionState.Transition transition, boolean z);
}
