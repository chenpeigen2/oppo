package com.android.compose.animation.scene;

import android.view.ViewRootImpl;
import androidx.compose.material3.MotionScheme;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SceneTransitionLayoutStateKt$MutableSceneTransitionLayoutState$uiDelegate$1 implements MutableSceneTransitionLayoutStateImpl.UiDelegate {
    public MotionScheme motionScheme;
    public SceneTransitions transitions;

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public CoroutineScope getCoroutineScope() {
        throw new IllegalStateException("animationScope must be provided when using the deprecated MutableSceneTransitionLayoutState factory");
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public MotionScheme getMotionScheme() {
        return this.motionScheme;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public SceneTransitions getTransitions() {
        return this.transitions;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public ViewRootImpl getViewRootImpl() {
        return null;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public void setTransitions(SceneTransitions sceneTransitions) {
        this.transitions = sceneTransitions;
    }
}
