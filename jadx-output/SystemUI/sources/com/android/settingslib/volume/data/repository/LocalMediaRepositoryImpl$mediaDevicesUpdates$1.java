package com.android.settingslib.volume.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LocalMediaRepositoryImpl$mediaDevicesUpdates$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocalMediaRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMediaRepositoryImpl$mediaDevicesUpdates$1(LocalMediaRepositoryImpl localMediaRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = localMediaRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocalMediaRepositoryImpl$mediaDevicesUpdates$1 localMediaRepositoryImpl$mediaDevicesUpdates$1 = new LocalMediaRepositoryImpl$mediaDevicesUpdates$1(this.this$0, continuation);
        localMediaRepositoryImpl$mediaDevicesUpdates$1.L$0 = obj;
        return localMediaRepositoryImpl$mediaDevicesUpdates$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalMediaRepositoryImpl$mediaDevicesUpdates$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = (ProducerScope) this.L$0;
            LocalMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1 localMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1 = new LocalMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1();
            localMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.localMediaManager.registerCallback(localMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1);
            LocalMediaRepositoryImpl localMediaRepositoryImpl = this.this$0;
            LocalMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0 localMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0 = new LocalMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0();
            localMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0.f$0 = localMediaRepositoryImpl;
            localMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0.f$1 = localMediaRepositoryImpl$mediaDevicesUpdates$1$callback$1;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, localMediaRepositoryImpl$mediaDevicesUpdates$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
