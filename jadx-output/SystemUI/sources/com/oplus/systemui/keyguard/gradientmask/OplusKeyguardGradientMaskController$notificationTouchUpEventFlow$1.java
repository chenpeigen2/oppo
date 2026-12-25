package com.oplus.systemui.keyguard.gradientmask;

import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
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
/* loaded from: classes4.dex */
final class OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OplusKeyguardGradientMaskController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1(OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusKeyguardGradientMaskController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1 oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1 = new OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1(this.this$0, continuation);
        oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1.L$0 = obj;
        return oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1 oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1 = new OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1();
            oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((OplusNotificationCapsuleInteractorImpl) this.this$0.notificationCapsuleInteractor.get()).setUpEventListener(oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1);
            OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
            OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$$ExternalSyntheticLambda0 oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$$ExternalSyntheticLambda0 = new OplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$$ExternalSyntheticLambda0();
            oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$$ExternalSyntheticLambda0.f$0 = oplusKeyguardGradientMaskController;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusKeyguardGradientMaskController$notificationTouchUpEventFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
