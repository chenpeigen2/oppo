package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultInterruptionHandler implements InterruptionHandler {
    public static final DefaultInterruptionHandler INSTANCE = new DefaultInterruptionHandler();

    @Override // com.android.compose.animation.scene.InterruptionHandler
    public InterruptionResult onInterruption(TransitionState.Transition.ChangeScene changeScene, SceneKey sceneKey) {
        return new InterruptionResult(changeScene.getCurrentScene(), true);
    }
}
