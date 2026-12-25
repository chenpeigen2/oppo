package com.android.compose.animation.scene.content.state;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TransitionState$Transition$runInternal$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $onTransitionReady;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TransitionState.Transition this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransitionState$Transition$runInternal$3(TransitionState.Transition transition, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.this$0 = transition;
        this.$onTransitionReady = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TransitionState$Transition$runInternal$3 transitionState$Transition$runInternal$3 = new TransitionState$Transition$runInternal$3(this.this$0, this.$onTransitionReady, continuation);
        transitionState$Transition$runInternal$3.L$0 = obj;
        return transitionState$Transition$runInternal$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TransitionState$Transition$runInternal$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0._coroutineScope = coroutineScope;
                this.$onTransitionReady.invoke();
                TransitionState.Transition transition = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.label = 1;
                if (transition.run(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.setProgressStable(true);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.this$0.setProgressStable(true);
            throw th;
        }
    }
}
