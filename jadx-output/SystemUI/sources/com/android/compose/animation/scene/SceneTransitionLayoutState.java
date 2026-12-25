package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SceneTransitionLayoutState {
    static /* synthetic */ boolean isTransitioning$default(SceneTransitionLayoutState sceneTransitionLayoutState, SceneKey sceneKey, int i) {
        if ((i & 1) != 0) {
            sceneKey = null;
        }
        return sceneTransitionLayoutState.isTransitioning(sceneKey, null);
    }

    Set<OverlayKey> getCurrentOverlays();

    SceneKey getCurrentScene();

    default TransitionState.Transition getCurrentTransition() {
        TransitionState transitionState = getTransitionState();
        if (transitionState instanceof TransitionState.Transition) {
            return (TransitionState.Transition) transitionState;
        }
        return null;
    }

    List<TransitionState.Transition> getCurrentTransitions();

    TransitionState getTransitionState();

    boolean isCurrentScene(SceneKey sceneKey);

    boolean isIdle(ContentKey contentKey);

    boolean isInCurrentOverlays(OverlayKey overlayKey);

    boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2);

    boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2);

    boolean isTransitioningFromOrTo(ContentKey contentKey);
}
