package com.oplus.systemui.keyguard.domain.interactor;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.policy.ConfigurationController;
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
/* loaded from: classes.dex */
final class OplusKeyguardQuickAffordanceInteractor$language$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusKeyguardQuickAffordanceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardQuickAffordanceInteractor$language$1(OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardQuickAffordanceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKeyguardQuickAffordanceInteractor$language$1 oplusKeyguardQuickAffordanceInteractor$language$1 = new OplusKeyguardQuickAffordanceInteractor$language$1(this.this$0, continuation);
        oplusKeyguardQuickAffordanceInteractor$language$1.L$0 = obj;
        return oplusKeyguardQuickAffordanceInteractor$language$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardQuickAffordanceInteractor$language$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor = this.this$0;
            OplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1 oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1 = new OplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1();
            oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1.$$this$conflatedCallbackFlow = producerScope;
            oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1.this$0 = oplusKeyguardQuickAffordanceInteractor;
            VarHandle.storeStoreFence();
            ((ConfigurationController) oplusKeyguardQuickAffordanceInteractor.configurationController.get()).addCallback(oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, this.this$0.appContext.getResources().getConfiguration().getLocales(), "OplusKeyguardQuickAffordanceInteractor", "updated state");
            OplusKeyguardQuickAffordanceInteractor oplusKeyguardQuickAffordanceInteractor2 = this.this$0;
            OplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0 oplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0 = new OplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0();
            oplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0.f$0 = oplusKeyguardQuickAffordanceInteractor2;
            oplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0.f$1 = oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusKeyguardQuickAffordanceInteractor$language$1$configurationListener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusKeyguardQuickAffordanceInteractor$language$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
