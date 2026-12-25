package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface HoistedSceneTransitionLayoutState extends BaseMutableSceneTransitionLayoutState {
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

    MutableSceneTransitionLayoutState getUiBoundState();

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

    MutableSceneTransitionLayoutState rememberUiBoundState(SceneTransitions sceneTransitions, Composer composer, int i);

    @Override // com.android.compose.animation.scene.BaseMutableSceneTransitionLayoutState
    /* synthetic */ void snapTo(SceneKey sceneKey, Set set);
}
