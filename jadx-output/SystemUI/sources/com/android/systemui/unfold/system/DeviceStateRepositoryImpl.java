package com.android.systemui.unfold.system;

import com.android.systemui.unfold.updates.FoldProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceStateRepositoryImpl implements DeviceStateRepository {
    private final Executor executor;
    private final FoldProvider foldProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.system.DeviceStateRepositoryImpl$isFolded$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = DeviceStateRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceStateRepositoryImpl$isFolded$1$callback$1 deviceStateRepositoryImpl$isFolded$1$callback$1 = new DeviceStateRepositoryImpl$isFolded$1$callback$1();
                deviceStateRepositoryImpl$isFolded$1$callback$1.$$this$callbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DeviceStateRepositoryImpl.this.foldProvider.registerCallback(deviceStateRepositoryImpl$isFolded$1$callback$1, DeviceStateRepositoryImpl.this.executor);
                DeviceStateRepositoryImpl deviceStateRepositoryImpl = DeviceStateRepositoryImpl.this;
                DeviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0 deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0 = new DeviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0();
                deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0.f$0 = deviceStateRepositoryImpl;
                deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0.f$1 = deviceStateRepositoryImpl$isFolded$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deviceStateRepositoryImpl$isFolded$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, deviceStateRepositoryImpl$isFolded$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public DeviceStateRepositoryImpl(FoldProvider foldProvider, Executor executor) {
        this.foldProvider = foldProvider;
        this.executor = executor;
    }

    @Override // com.android.systemui.unfold.system.DeviceStateRepository
    public Flow isFolded() {
        return FlowKt.buffer$default(-1, 2, FlowKt.callbackFlow(new AnonymousClass1(null)));
    }
}
