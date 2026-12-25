package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimateToSceneKt {
    public static final Pair<TransitionState.Transition.ChangeScene, Job> animateToScene(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SceneKey sceneKey, TransitionKey transitionKey) {
        TransitionState transitionState = mutableSceneTransitionLayoutStateImpl.getTransitionState();
        if (Intrinsics.areEqual(transitionState.getCurrentScene(), sceneKey)) {
            return null;
        }
        if ((transitionState instanceof TransitionState.Idle) || (transitionState instanceof TransitionState.Transition.ShowOrHideOverlay) || (transitionState instanceof TransitionState.Transition.ReplaceOverlay)) {
            return animateToScene$default(coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, transitionKey, false, null, transitionState.getCurrentScene(), false, 160);
        }
        if (!(transitionState instanceof TransitionState.Transition.ChangeScene)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        TransitionState.Transition.ChangeScene changeScene = (TransitionState.Transition.ChangeScene) transitionState;
        boolean zIsInitiatedByUserInput = changeScene.isInitiatedByUserInput();
        if (Intrinsics.areEqual(changeScene.getToScene(), sceneKey)) {
            if (Intrinsics.areEqual(changeScene.getFromScene(), transitionState.getCurrentScene())) {
                return animateToScene$default(coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, transitionKey, zIsInitiatedByUserInput, (TransitionState.Transition) transitionState, null, false, 224);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        if (Intrinsics.areEqual(changeScene.getFromScene(), sceneKey)) {
            if (Intrinsics.areEqual(changeScene.getToScene(), transitionState.getCurrentScene())) {
                return animateToScene$default(coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, transitionKey, zIsInitiatedByUserInput, changeScene, null, false, 192);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        InterruptionResult interruptionResultOnInterruption = ((DefaultInterruptionHandler) mutableSceneTransitionLayoutStateImpl.getTransitions().getInterruptionHandler$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()).onInterruption(changeScene, sceneKey);
        if (interruptionResultOnInterruption == null) {
            interruptionResultOnInterruption = DefaultInterruptionHandler.INSTANCE.onInterruption(changeScene, sceneKey);
        }
        SceneKey animateFrom = interruptionResultOnInterruption.getAnimateFrom();
        if (!Intrinsics.areEqual(animateFrom, changeScene.getToScene()) && !Intrinsics.areEqual(animateFrom, changeScene.getFromScene())) {
            ElementKt$$ExternalSyntheticBUOutline0.m("InterruptionResult.animateFrom must be either the fromScene (", changeScene.getFromScene().getDebugName(), ") or the toScene (", changeScene.getToScene().getDebugName(), ") of the interrupted transition.");
            return null;
        }
        boolean chain = interruptionResultOnInterruption.getChain();
        if (chain && !Intrinsics.areEqual(animateFrom, transitionState.getCurrentScene())) {
            animateToScene(coroutineScope, mutableSceneTransitionLayoutStateImpl, animateFrom, null);
        }
        return animateToScene$default(coroutineScope, mutableSceneTransitionLayoutStateImpl, sceneKey, transitionKey, zIsInitiatedByUserInput, null, animateFrom, chain, 32);
    }

    public static Pair animateToScene$default(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SceneKey sceneKey, TransitionKey transitionKey, boolean z, TransitionState.Transition transition, SceneKey sceneKey2, boolean z2, int i) {
        boolean z3 = (i & 32) == 0;
        SceneKey currentScene = (i & 64) != 0 ? mutableSceneTransitionLayoutStateImpl.getTransitionState().getCurrentScene() : sceneKey2;
        boolean z4 = (i & 128) == 0 ? z2 : true;
        OneOffAnimation oneOffAnimation = new OneOffAnimation();
        float f = z3 ? 0.0f : 1.0f;
        OneOffSceneTransition oneOffSceneTransition = z3 ? new OneOffSceneTransition(transitionKey, sceneKey, currentScene, sceneKey, z, transition, oneOffAnimation) : new OneOffSceneTransition(transitionKey, currentScene, sceneKey, sceneKey, z, transition, oneOffAnimation);
        return TuplesKt.to(oneOffSceneTransition, AnimateContentKt.animateContent(coroutineScope, mutableSceneTransitionLayoutStateImpl, oneOffSceneTransition, oneOffAnimation, f, z4));
    }
}
