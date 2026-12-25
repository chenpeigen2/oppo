package com.android.systemui.keyguard.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.doze.DozeTransitionCallback;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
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
final class KeyguardRepositoryImpl$dozeTransitionModel$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRepositoryImpl$dozeTransitionModel$1(KeyguardRepositoryImpl keyguardRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardRepositoryImpl$dozeTransitionModel$1 keyguardRepositoryImpl$dozeTransitionModel$1 = new KeyguardRepositoryImpl$dozeTransitionModel$1(this.this$0, continuation);
        keyguardRepositoryImpl$dozeTransitionModel$1.L$0 = obj;
        return keyguardRepositoryImpl$dozeTransitionModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardRepositoryImpl$dozeTransitionModel$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
            KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1 keyguardRepositoryImpl$dozeTransitionModel$1$callback$1 = new KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1();
            keyguardRepositoryImpl$dozeTransitionModel$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            keyguardRepositoryImpl$dozeTransitionModel$1$callback$1.this$0 = keyguardRepositoryImpl;
            VarHandle.storeStoreFence();
            keyguardRepositoryImpl.dozeTransitionListener.addCallback((DozeTransitionCallback) keyguardRepositoryImpl$dozeTransitionModel$1$callback$1);
            ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, new DozeTransitionModel(KeyguardRepositoryImpl.dozeMachineStateToModel(this.this$0.dozeTransitionListener.getOldState()), KeyguardRepositoryImpl.dozeMachineStateToModel(this.this$0.dozeTransitionListener.getNewState())), "KeyguardRepositoryImpl", "initial doze transition model");
            KeyguardRepositoryImpl keyguardRepositoryImpl2 = this.this$0;
            KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 = new KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(1);
            keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$0 = keyguardRepositoryImpl2;
            keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0.f$1 = keyguardRepositoryImpl$dozeTransitionModel$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(keyguardRepositoryImpl$dozeTransitionModel$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
