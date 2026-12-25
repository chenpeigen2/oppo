package com.android.systemui.shade.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2 = new ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2(3, (Continuation) obj3);
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return shadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r7.L$1
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r7.label
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L1d
            if (r3 != r5) goto L17
            kotlin.ResultKt.throwOnFailure(r8)
            goto L94
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r4
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r1
            com.android.compose.animation.scene.ObservableTransitionState r8 = (com.android.compose.animation.scene.ObservableTransitionState) r8
            boolean r3 = r8 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
            r6 = 0
            if (r3 == 0) goto L31
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.flowOf(r8)
            goto L7f
        L31:
            boolean r3 = r8 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
            if (r3 == 0) goto L97
            com.android.compose.animation.scene.ObservableTransitionState$Transition r8 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r8
            boolean r3 = r8.isInitiatedByUserInput
            if (r3 == 0) goto L77
            com.android.compose.animation.scene.ContentKey r3 = r8.getFromContent()
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.Shade
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L67
            com.android.compose.animation.scene.ContentKey r3 = r8.getToContent()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L67
            com.android.compose.animation.scene.ContentKey r3 = r8.getFromContent()
            com.android.compose.animation.scene.SceneKey r4 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L67
            com.android.compose.animation.scene.ContentKey r3 = r8.getToContent()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 == 0) goto L77
        L67:
            kotlinx.coroutines.flow.Flow r8 = r8.isUserInputOngoing()
            com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1 r3 = new com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$isAnyCloseAnimationRunning$lambda$1$$inlined$map$1
            r3.<init>(r5)
            r3.$this_unsafeTransform$inlined = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r8 = r3
            goto L7f
        L77:
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.flowOf(r8)
        L7f:
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r3
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r1
            r7.label = r5
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r8, r7)
            if (r7 != r2) goto L94
            return r2
        L94:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L97:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.domain.interactor.ShadeAnimationInteractorSceneContainerImpl$special$$inlined$flatMapLatest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
