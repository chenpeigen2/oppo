package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.util.NameData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BuildScopeImpl$buildEvents$inputNode$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $builder;
    final /* synthetic */ CoroutineScope $childScope;
    final /* synthetic */ Ref$ObjectRef<Pair<Events, Object>> $emitterAndScope;
    final /* synthetic */ NameData $nameData;
    final /* synthetic */ CoalescingMutableEvents $stopEmitter;
    final /* synthetic */ EvalScope $this_InputNode;
    int label;
    final /* synthetic */ BuildScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildScopeImpl$buildEvents$inputNode$1$2(EvalScope evalScope, BuildScopeImpl buildScopeImpl, CoroutineScope coroutineScope, NameData nameData, Function2 function2, Ref$ObjectRef ref$ObjectRef, CoalescingMutableEvents coalescingMutableEvents, Continuation continuation) {
        super(2, continuation);
        this.$this_InputNode = evalScope;
        this.this$0 = buildScopeImpl;
        this.$childScope = coroutineScope;
        this.$nameData = nameData;
        this.$builder = function2;
        this.$emitterAndScope = ref$ObjectRef;
        this.$stopEmitter = coalescingMutableEvents;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildScopeImpl$buildEvents$inputNode$1$2(this.$this_InputNode, this.this$0, this.$childScope, this.$nameData, this.$builder, this.$emitterAndScope, this.$stopEmitter, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BuildScopeImpl$buildEvents$inputNode$1$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        if (((kotlinx.coroutines.Job) r11).join(r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r11)
            goto L60
        L12:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L19:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L55
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.kairos.internal.EvalScope r11 = r10.$this_InputNode
            com.android.systemui.kairos.internal.Network r11 = r11.getNetwork()
            com.android.systemui.kairos.internal.BuildScopeImpl r1 = r10.this$0
            kotlinx.coroutines.CoroutineScope r4 = r10.$childScope
            com.android.systemui.kairos.util.NameData r5 = r10.$nameData
            kotlin.jvm.functions.Function2 r6 = r10.$builder
            kotlin.jvm.internal.Ref$ObjectRef<kotlin.Pair<com.android.systemui.kairos.Events, java.lang.Object>> r7 = r10.$emitterAndScope
            com.android.systemui.kairos.CoalescingMutableEvents r8 = r10.$stopEmitter
            com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2$$ExternalSyntheticLambda0 r9 = new com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r1
            r9.f$1 = r4
            r9.f$2 = r5
            r9.f$3 = r6
            r9.f$4 = r7
            r9.f$5 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.String r1 = "buildEvents"
            kotlinx.coroutines.Deferred r11 = r11.transaction(r1, r9)
            r10.label = r3
            java.lang.Object r11 = r11.await(r10)
            if (r11 != r0) goto L55
            goto L5f
        L55:
            kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
            r10.label = r2
            java.lang.Object r10 = r11.join(r10)
            if (r10 != r0) goto L60
        L5f:
            return r0
        L60:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.BuildScopeImpl$buildEvents$inputNode$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
