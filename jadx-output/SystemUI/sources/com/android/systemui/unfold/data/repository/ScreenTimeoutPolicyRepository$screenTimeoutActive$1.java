package com.android.systemui.unfold.data.repository;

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
final class ScreenTimeoutPolicyRepository$screenTimeoutActive$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ScreenTimeoutPolicyRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenTimeoutPolicyRepository$screenTimeoutActive$1(ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenTimeoutPolicyRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenTimeoutPolicyRepository$screenTimeoutActive$1 screenTimeoutPolicyRepository$screenTimeoutActive$1 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1(this.this$0, continuation);
        screenTimeoutPolicyRepository$screenTimeoutActive$1.L$0 = obj;
        return screenTimeoutPolicyRepository$screenTimeoutActive$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenTimeoutPolicyRepository$screenTimeoutActive$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1();
            screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.powerManager.addScreenTimeoutPolicyListener(0, this.this$0.executor, screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1);
            ScreenTimeoutPolicyRepository screenTimeoutPolicyRepository = this.this$0;
            ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0 = new ScreenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0();
            screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0.f$0 = screenTimeoutPolicyRepository;
            screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0.f$1 = screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(screenTimeoutPolicyRepository$screenTimeoutActive$1$listener$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, screenTimeoutPolicyRepository$screenTimeoutActive$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
