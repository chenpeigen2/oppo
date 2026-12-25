package com.oplus.systemui.palmunlock.data;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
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
/* loaded from: classes8.dex */
final class PalmRepositoryImpl$palmAcquireStateModel$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PalmRepositoryImpl$palmAcquireStateModel$1 palmRepositoryImpl$palmAcquireStateModel$1 = new PalmRepositoryImpl$palmAcquireStateModel$1(2, continuation);
        palmRepositoryImpl$palmAcquireStateModel$1.L$0 = obj;
        return palmRepositoryImpl$palmAcquireStateModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PalmRepositoryImpl$palmAcquireStateModel$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PalmRepositoryImpl$palmAcquireStateModel$1$callback$1 palmRepositoryImpl$palmAcquireStateModel$1$callback$1 = new PalmRepositoryImpl$palmAcquireStateModel$1$callback$1();
            palmRepositoryImpl$palmAcquireStateModel$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(palmRepositoryImpl$palmAcquireStateModel$1$callback$1);
            PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0 palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0 = new PalmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0(2);
            palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0.f$0 = palmRepositoryImpl$palmAcquireStateModel$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(palmRepositoryImpl$palmAcquireStateModel$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, palmRepositoryImpl$faceErrorStateModel$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
