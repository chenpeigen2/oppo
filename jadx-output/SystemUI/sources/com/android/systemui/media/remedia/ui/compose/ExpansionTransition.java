package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ExpansionTransition extends TransitionState.Transition.ChangeScene {
    private final CompletableDeferred finishCompletable;
    private final SceneKey from;
    private final MutableFloatState progress$delegate;

    public ExpansionTransition(float f, SceneKey sceneKey, SceneKey sceneKey2) {
        super(sceneKey, sceneKey2, null);
        this.from = sceneKey;
        this.progress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
        this.finishCompletable = CompletableDeferredKt.CompletableDeferred((Job) null);
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final void freezeAndAnimateToCurrentState() {
        ((CompletableDeferredImpl) this.finishCompletable).makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition.ChangeScene, com.android.compose.animation.scene.content.state.TransitionState.Transition, com.android.compose.animation.scene.content.state.TransitionState
    public SceneKey getCurrentScene() {
        return this.from;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgress() {
        return this.progress$delegate.getFloatValue();
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public float getProgressVelocity() {
        return 0.0f;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isInitiatedByUserInput() {
        return true;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public final boolean isUserInputOngoing() {
        return true;
    }

    @Override // com.android.compose.animation.scene.content.state.TransitionState.Transition
    public Object run(Continuation continuation) {
        Object objAwait = this.finishCompletable.await(continuation);
        return objAwait == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    public void setProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.progress$delegate).setFloatValue(f);
    }
}
