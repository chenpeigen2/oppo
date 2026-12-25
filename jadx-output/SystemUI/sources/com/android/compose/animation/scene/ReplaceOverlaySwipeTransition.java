package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.mechanics.GestureContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ReplaceOverlaySwipeTransition extends TransitionState.Transition.ReplaceOverlay {
    private final GestureContext gestureContext;
    public final boolean isInitiatedByUserInput;
    private final TransitionKey key;
    private final SwipeAnimation swipeAnimation;

    public ReplaceOverlaySwipeTransition(SwipeAnimation swipeAnimation, TransitionKey transitionKey, ReplaceOverlaySwipeTransition replaceOverlaySwipeTransition) {
        super((OverlayKey) swipeAnimation.getFromContent(), (OverlayKey) swipeAnimation.getToContent(), replaceOverlaySwipeTransition);
        this.swipeAnimation = swipeAnimation;
        this.key = transitionKey;
        swipeAnimation.setContentTransition(this);
        this.isInitiatedByUserInput = true;
        this.gestureContext = swipeAnimation.getGestureContext();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final void freezeAndAnimateToCurrentState() {
        this.swipeAnimation.freezeAndAnimateToCurrentState();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition.ReplaceOverlay
    public OverlayKey getEffectivelyShownOverlay() {
        return (OverlayKey) this.swipeAnimation.getCurrentContent();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public GestureContext getGestureContext() {
        return this.gestureContext;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public TransitionKey getKey() {
        return this.key;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getPreviewProgress() {
        return this.swipeAnimation.getPreviewProgress();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getPreviewProgressVelocity() {
        return this.swipeAnimation.getPreviewProgressVelocity();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgress() {
        return this.swipeAnimation.getProgress();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgressVelocity() {
        return this.swipeAnimation.getProgressVelocity();
    }

    public final SwipeAnimation getSwipeAnimation() {
        return this.swipeAnimation;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isInPreviewStage() {
        return this.swipeAnimation.isInPreviewStage();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isInitiatedByUserInput() {
        return this.isInitiatedByUserInput;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isUserInputOngoing() {
        return this.swipeAnimation.isUserInputOngoing();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public Object run(Continuation continuation) {
        Object objRun = this.swipeAnimation.run(continuation);
        return objRun == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRun : Unit.INSTANCE;
    }
}
