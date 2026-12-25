package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LockscreenScope$Companion$NestedScenes$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ SceneKey $sceneKey;
    final /* synthetic */ MutableSceneTransitionLayoutState $sceneState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenScope$Companion$NestedScenes$1$1(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, SceneKey sceneKey, CoroutineScope coroutineScope, Continuation continuation) {
        super(2, continuation);
        this.$sceneState = mutableSceneTransitionLayoutState;
        this.$sceneKey = sceneKey;
        this.$coroutineScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenScope$Companion$NestedScenes$1$1(this.$sceneState, this.$sceneKey, this.$coroutineScope, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((LockscreenScope$Companion$NestedScenes$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        MutableSceneTransitionLayoutState.setTargetScene$default(this.$sceneState, this.$sceneKey, this.$coroutineScope, 4);
        return Unit.INSTANCE;
    }
}
