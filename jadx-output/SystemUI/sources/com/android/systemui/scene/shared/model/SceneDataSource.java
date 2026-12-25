package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Set;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SceneDataSource {
    void changeScene(SceneKey sceneKey, TransitionKey transitionKey);

    void freezeAndAnimateToCurrentState();

    StateFlow getCurrentOverlays();

    StateFlow getCurrentScene();

    TransitionState getTransitionState();

    void hideOverlay(OverlayKey overlayKey, TransitionKey transitionKey);

    void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set);

    void replaceOverlay(OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey);

    void showOverlay(OverlayKey overlayKey, TransitionKey transitionKey);

    void startTransitionImmediately(TransitionState.Transition transition);
}
