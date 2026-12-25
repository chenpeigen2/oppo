package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.List;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NestedSceneTransitionLayoutState implements SceneTransitionLayoutState {
    private final List<SceneTransitionLayoutState> ancestors;
    private final SceneTransitionLayoutState delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public NestedSceneTransitionLayoutState(List<? extends SceneTransitionLayoutState> list, SceneTransitionLayoutState sceneTransitionLayoutState) {
        this.ancestors = list;
        this.delegate = sceneTransitionLayoutState;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m$1("NestedSceneTransitionLayoutState should not be used for non nested STLs");
            throw null;
        }
    }

    public final List<SceneTransitionLayoutState> getAncestors$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.ancestors;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public Set<OverlayKey> getCurrentOverlays() {
        return this.delegate.getCurrentOverlays();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public SceneKey getCurrentScene() {
        return this.delegate.getCurrentScene();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public TransitionState.Transition getCurrentTransition() {
        return this.delegate.getCurrentTransition();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public List<TransitionState.Transition> getCurrentTransitions() {
        return this.delegate.getCurrentTransitions();
    }

    public final SceneTransitionLayoutState getDelegate$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.delegate;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public TransitionState getTransitionState() {
        return this.delegate.getTransitionState();
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isCurrentScene(SceneKey sceneKey) {
        if (this.delegate.isCurrentScene(sceneKey)) {
            return true;
        }
        List<SceneTransitionLayoutState> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).isCurrentScene(sceneKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isIdle(ContentKey contentKey) {
        boolean z = contentKey == null;
        SceneTransitionLayoutState sceneTransitionLayoutState = this.delegate;
        if (sceneTransitionLayoutState.isIdle(null)) {
            boolean z2 = z || sceneTransitionLayoutState.isIdle(contentKey);
            List<SceneTransitionLayoutState> list = this.ancestors;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SceneTransitionLayoutState sceneTransitionLayoutState2 = list.get(i);
                if (sceneTransitionLayoutState2.isIdle(null)) {
                    z2 = z2 || sceneTransitionLayoutState2.isIdle(contentKey);
                }
            }
            return z2;
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isInCurrentOverlays(OverlayKey overlayKey) {
        if (this.delegate.isInCurrentOverlays(overlayKey)) {
            return true;
        }
        List<SceneTransitionLayoutState> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).isInCurrentOverlays(overlayKey)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioning(ContentKey contentKey, ContentKey contentKey2) {
        if (this.delegate.isTransitioning(contentKey, contentKey2)) {
            return true;
        }
        List<SceneTransitionLayoutState> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).isTransitioning(contentKey, contentKey2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningBetween(ContentKey contentKey, ContentKey contentKey2) {
        if (this.delegate.isTransitioningBetween(contentKey, contentKey2)) {
            return true;
        }
        List<SceneTransitionLayoutState> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).isTransitioningBetween(contentKey, contentKey2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.compose.animation.scene.SceneTransitionLayoutState
    public boolean isTransitioningFromOrTo(ContentKey contentKey) {
        if (this.delegate.isTransitioningFromOrTo(contentKey)) {
            return true;
        }
        List<SceneTransitionLayoutState> list = this.ancestors;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).isTransitioningFromOrTo(contentKey)) {
                return true;
            }
        }
        return false;
    }
}
