package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimateOverlayKt {
    public static final TransitionState.Transition.ReplaceOverlay replaceOverlay(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, OverlayKey overlayKey, OverlayKey overlayKey2, TransitionKey transitionKey, TransitionState.Transition.ReplaceOverlay replaceOverlay, boolean z) {
        float f = z ? 0.0f : 1.0f;
        OverlayKey overlayKey3 = z ? overlayKey : overlayKey2;
        OneOffAnimation oneOffAnimation = new OneOffAnimation();
        OneOffOverlayReplacingTransition oneOffOverlayReplacingTransition = new OneOffOverlayReplacingTransition(overlayKey, overlayKey2, overlayKey3, transitionKey, replaceOverlay, oneOffAnimation);
        AnimateContentKt.animateContent(coroutineScope, mutableSceneTransitionLayoutStateImpl, oneOffOverlayReplacingTransition, oneOffAnimation, f, true);
        return oneOffOverlayReplacingTransition;
    }

    public static final TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, OverlayKey overlayKey, SceneKey sceneKey, boolean z, TransitionKey transitionKey, TransitionState.Transition.ShowOrHideOverlay showOrHideOverlay, boolean z2) {
        float f = z2 ? 0.0f : 1.0f;
        Pair pair = z ^ z2 ? TuplesKt.to(sceneKey, overlayKey) : TuplesKt.to(overlayKey, sceneKey);
        ContentKey contentKey = (ContentKey) pair.component1();
        ContentKey contentKey2 = (ContentKey) pair.component2();
        OneOffAnimation oneOffAnimation = new OneOffAnimation();
        OneOffShowOrHideOverlayTransition oneOffShowOrHideOverlayTransition = new OneOffShowOrHideOverlayTransition(overlayKey, sceneKey, contentKey, contentKey2, z, transitionKey, showOrHideOverlay, oneOffAnimation);
        AnimateContentKt.animateContent(coroutineScope, mutableSceneTransitionLayoutStateImpl, oneOffShowOrHideOverlayTransition, oneOffAnimation, f, true);
        return oneOffShowOrHideOverlayTransition;
    }
}
