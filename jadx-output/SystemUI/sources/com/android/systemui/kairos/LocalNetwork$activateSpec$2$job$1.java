package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class LocalNetwork$activateSpec$2$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CoroutineScope $$this$coroutineScope;
    final /* synthetic */ CoalescingMutableEvents $childEndSignal;
    final /* synthetic */ Ref$ObjectRef<DisposableHandle> $completionHandle;
    final /* synthetic */ NameData $nameData;
    final /* synthetic */ Function1 $spec;
    Object L$0;
    int label;
    final /* synthetic */ LocalNetwork this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalNetwork$activateSpec$2$job$1(LocalNetwork localNetwork, Ref$ObjectRef ref$ObjectRef, CoroutineScope coroutineScope, CoalescingMutableEvents coalescingMutableEvents, NameData nameData, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.this$0 = localNetwork;
        this.$completionHandle = ref$ObjectRef;
        this.$$this$coroutineScope = coroutineScope;
        this.$childEndSignal = coalescingMutableEvents;
        this.$nameData = nameData;
        this.$spec = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LocalNetwork$activateSpec$2$job$1(this.this$0, this.$completionHandle, this.$$this$coroutineScope, this.$childEndSignal, this.$nameData, this.$spec, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalNetwork$activateSpec$2$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(r1, (kotlinx.coroutines.Job) r12, r11) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            goto L64
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r2
        L19:
            java.lang.Object r1 = r11.L$0
            com.android.systemui.kairos.LocalNetwork r1 = (com.android.systemui.kairos.LocalNetwork) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L57
        L21:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.kairos.LocalNetwork r1 = r11.this$0
            com.android.systemui.kairos.internal.Network r12 = com.android.systemui.kairos.LocalNetwork.access$getNetwork$p(r1)
            com.android.systemui.kairos.LocalNetwork r5 = r11.this$0
            kotlinx.coroutines.CoroutineScope r6 = r11.$$this$coroutineScope
            com.android.systemui.kairos.CoalescingMutableEvents r7 = r11.$childEndSignal
            com.android.systemui.kairos.util.NameData r8 = r11.$nameData
            kotlin.jvm.functions.Function1 r9 = r11.$spec
            com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0 r10 = new com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1$$ExternalSyntheticLambda0
            r10.<init>()
            r10.f$0 = r5
            r10.f$1 = r6
            r10.f$2 = r7
            r10.f$3 = r8
            r10.f$4 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.String r5 = "KairosNetwork.activateSpec"
            kotlinx.coroutines.Deferred r12 = r12.transaction(r5, r10)
            r11.L$0 = r1
            r11.label = r4
            java.lang.Object r12 = r1.awaitOrCancel(r12, r11)
            if (r12 != r0) goto L57
            goto L63
        L57:
            kotlinx.coroutines.Job r12 = (kotlinx.coroutines.Job) r12
            r11.L$0 = r2
            r11.label = r3
            java.lang.Object r12 = com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(r1, r12, r11)
            if (r12 != r0) goto L64
        L63:
            return r0
        L64:
            kotlin.jvm.internal.Ref$ObjectRef<kotlinx.coroutines.DisposableHandle> r11 = r11.$completionHandle
            T r11 = r11.element
            if (r11 != 0) goto L6b
            goto L6e
        L6b:
            r2 = r11
            kotlinx.coroutines.DisposableHandle r2 = (kotlinx.coroutines.DisposableHandle) r2
        L6e:
            r2.dispose()
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork$activateSpec$2$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
