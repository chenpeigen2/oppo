package com.android.systemui.keyguard.data.repository;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1(DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryFingerprintAuthRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1 deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1 = new DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1(this.this$0, continuation);
        deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1.L$0 = obj;
        return deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0();
            deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1 deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1 = new DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1();
            deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1.$sendShouldUpdateIndicatorVisibility = deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0.invoke(Boxing.boxBoolean(false));
            this.this$0.getKeyguardUpdateMonitor().registerCallback(deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1);
            DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = this.this$0;
            DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0(6);
            deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$1 = deviceEntryFingerprintAuthRepositoryImpl;
            deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0.f$0 = deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceEntryFingerprintAuthRepositoryImpl$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
