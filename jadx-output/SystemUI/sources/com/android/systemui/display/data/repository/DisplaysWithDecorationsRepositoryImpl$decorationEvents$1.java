package com.android.systemui.display.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DisplaysWithDecorationsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = displaysWithDecorationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DisplaysWithDecorationsRepositoryImpl$decorationEvents$1 displaysWithDecorationsRepositoryImpl$decorationEvents$1 = new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(this.this$0, continuation);
        displaysWithDecorationsRepositoryImpl$decorationEvents$1.L$0 = obj;
        return displaysWithDecorationsRepositoryImpl$decorationEvents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DisplaysWithDecorationsRepositoryImpl$decorationEvents$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl = this.this$0;
            DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 = new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1();
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1.$$this$callbackFlow = producerScope;
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1.this$0 = displaysWithDecorationsRepositoryImpl;
            VarHandle.storeStoreFence();
            displaysWithDecorationsRepositoryImpl.commandQueue.addCallback((CommandQueue.Callbacks) displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1);
            DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl2 = this.this$0;
            DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 = new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0();
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0.f$0 = displaysWithDecorationsRepositoryImpl2;
            displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0.f$1 = displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(displaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, displaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
