package com.android.systemui.bouncer.ui.composable;

import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BouncerContentKt$FoldAware$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SceneKey $currentSceneKey;
    final /* synthetic */ MutableSceneTransitionLayoutState $state;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerContentKt$FoldAware$1$1(SceneKey sceneKey, MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState, Continuation continuation) {
        super(2, continuation);
        this.$currentSceneKey = sceneKey;
        this.$state = mutableSceneTransitionLayoutState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BouncerContentKt$FoldAware$1$1 bouncerContentKt$FoldAware$1$1 = new BouncerContentKt$FoldAware$1$1(this.$currentSceneKey, this.$state, continuation);
        bouncerContentKt$FoldAware$1$1.L$0 = obj;
        return bouncerContentKt$FoldAware$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BouncerContentKt$FoldAware$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        if (!Intrinsics.areEqual(this.$currentSceneKey, this.$state.getTransitionState().getCurrentScene())) {
            MutableSceneTransitionLayoutState.setTargetScene$default(this.$state, this.$currentSceneKey, coroutineScope, 4);
        }
        return Unit.INSTANCE;
    }
}
