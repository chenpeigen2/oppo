package com.android.systemui.communal.data.repository;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.TransitionKey;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalSceneRepository {
    void changeScene(SceneKey sceneKey, TransitionKey transitionKey);

    StateFlow getCommunalContainerOrientation();

    StateFlow getCurrentScene();

    StateFlow getTransitionStateFlow();

    void instantlyTransitionTo(SceneKey sceneKey, Set<OverlayKey> set);

    void setCommunalContainerOrientation(int i);

    void setTransitionState(Flow flow);
}
