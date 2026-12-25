package com.android.systemui.kairos.internal;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class Network$runInputScheduler$3$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ EvalScopeImpl $evalScope;
    final /* synthetic */ int $this_logDurationCoroutine;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Network this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Network$runInputScheduler$3$3(Network network, int i, EvalScopeImpl evalScopeImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = network;
        this.$this_logDurationCoroutine = i;
        this.$evalScope = evalScopeImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Network$runInputScheduler$3$3 network$runInputScheduler$3$3 = new Network$runInputScheduler$3$3(this.this$0, this.$this_logDurationCoroutine, this.$evalScope, continuation);
        network$runInputScheduler$3$3.L$0 = obj;
        return network$runInputScheduler$3$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Network$runInputScheduler$3$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        Network.m5830access$doTransaction_9WTOEA(this.this$0, this.$evalScope, coroutineScope);
        return Unit.INSTANCE;
    }
}
