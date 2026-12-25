package com.android.systemui.scene.data.model;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class SceneStackKt$asIterable$1$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ SceneStack $this_asIterable;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SceneStackKt$asIterable$1$1(SceneStack sceneStack, Continuation continuation) {
        super(2, continuation);
        this.$this_asIterable = sceneStack;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SceneStackKt$asIterable$1$1 sceneStackKt$asIterable$1$1 = new SceneStackKt$asIterable$1$1(this.$this_asIterable, continuation);
        sceneStackKt$asIterable$1$1.L$0 = obj;
        return sceneStackKt$asIterable$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SceneStackKt$asIterable$1$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r0.yieldAll(r6, r5) != r1) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L16
            kotlin.ResultKt.throwOnFailure(r6)
            goto L64
        L16:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
        L1b:
            r5 = 0
            return r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.scene.data.model.SceneStack r6 = r5.$this_asIterable
            com.android.systemui.scene.data.model.EmptyStack r2 = com.android.systemui.scene.data.model.EmptyStack.INSTANCE
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            if (r2 != 0) goto L64
            boolean r6 = r6 instanceof com.android.systemui.scene.data.model.StackedNodes
            if (r6 == 0) goto L60
            com.android.systemui.scene.data.model.SceneStack r6 = r5.$this_asIterable
            com.android.systemui.scene.data.model.StackedNodes r6 = (com.android.systemui.scene.data.model.StackedNodes) r6
            com.android.compose.animation.scene.SceneKey r6 = r6.getHead()
            r5.L$0 = r0
            r5.label = r4
            java.lang.Object r6 = r0.yield(r6, r5)
            if (r6 != r1) goto L45
            goto L5f
        L45:
            com.android.systemui.scene.data.model.SceneStack r6 = r5.$this_asIterable
            com.android.systemui.scene.data.model.StackedNodes r6 = (com.android.systemui.scene.data.model.StackedNodes) r6
            com.android.systemui.scene.data.model.SceneStack r6 = r6.getTail()
            java.lang.Iterable r6 = com.android.systemui.scene.data.model.SceneStackKt.asIterable(r6)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r2
            r5.label = r3
            java.lang.Object r5 = r0.yieldAll(r6, r5)
            if (r5 != r1) goto L64
        L5f:
            return r1
        L60:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            goto L1b
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.scene.data.model.SceneStackKt$asIterable$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
