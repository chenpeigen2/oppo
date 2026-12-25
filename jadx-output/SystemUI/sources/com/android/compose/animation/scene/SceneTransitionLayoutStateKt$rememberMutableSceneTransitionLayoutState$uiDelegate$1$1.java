package com.android.compose.animation.scene;

import android.view.View;
import android.view.ViewRootImpl;
import androidx.compose.material3.MotionScheme;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SceneTransitionLayoutStateKt$rememberMutableSceneTransitionLayoutState$uiDelegate$1$1 implements MutableSceneTransitionLayoutStateImpl.UiDelegate {
    public CoroutineScope coroutineScope;
    public View localView;
    public MotionScheme motionScheme;
    public SceneTransitions transitions;
    public ViewRootImpl viewRootImpl;

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public CoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    public final View getLocalView() {
        return this.localView;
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
        return this.viewRootImpl;
    }

    public void setMotionScheme(MotionScheme motionScheme) {
        this.motionScheme = motionScheme;
    }

    @Override // com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl.UiDelegate
    public void setTransitions(SceneTransitions sceneTransitions) {
        this.transitions = sceneTransitions;
    }
}
