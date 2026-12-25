package com.android.compose.animation.scene;

import androidx.compose.animation.core.Animatable;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OneOffSceneTransition extends TransitionState.Transition.ChangeScene {
    private final SceneKey currentScene;
    public final boolean isInitiatedByUserInput;
    private final TransitionKey key;
    private final OneOffAnimation oneOffAnimation;

    public OneOffSceneTransition(TransitionKey transitionKey, SceneKey sceneKey, SceneKey sceneKey2, SceneKey sceneKey3, boolean z, TransitionState.Transition transition, OneOffAnimation oneOffAnimation) {
        super(sceneKey, sceneKey2, transition);
        this.key = transitionKey;
        this.currentScene = sceneKey3;
        this.isInitiatedByUserInput = z;
        this.oneOffAnimation = oneOffAnimation;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final void freezeAndAnimateToCurrentState() {
        this.oneOffAnimation.getClass();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition.ChangeScene, com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
    public SceneKey getCurrentScene() {
        return this.currentScene;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public TransitionKey getKey() {
        return this.key;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgress() {
        return this.oneOffAnimation.getProgress();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgressVelocity() {
        return this.oneOffAnimation.getProgressVelocity();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isInitiatedByUserInput() {
        return this.isInitiatedByUserInput;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isUserInputOngoing() {
        return false;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final void onTransitionPrepared$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        OneOffAnimation oneOffAnimation = this.oneOffAnimation;
        oneOffAnimation.animatable = (Animatable) oneOffAnimation.getAnimatableFactory().invoke();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public Object run(Continuation continuation) {
        Object objRun = this.oneOffAnimation.run(continuation);
        return objRun == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRun : Unit.INSTANCE;
    }
}
