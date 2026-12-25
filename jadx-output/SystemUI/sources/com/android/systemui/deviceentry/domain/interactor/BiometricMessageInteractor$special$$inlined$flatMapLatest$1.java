package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricMessageInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ DeviceEntryFingerprintAuthInteractor $fingerprintAuthInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricMessageInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricMessageInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, BiometricMessageInteractor biometricMessageInteractor) {
        super(3, continuation);
        this.$fingerprintAuthInteractor$inlined = deviceEntryFingerprintAuthInteractor;
        this.this$0 = biometricMessageInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricMessageInteractor$special$$inlined$flatMapLatest$1 biometricMessageInteractor$special$$inlined$flatMapLatest$1 = new BiometricMessageInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$fingerprintAuthInteractor$inlined, this.this$0);
        biometricMessageInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        biometricMessageInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return biometricMessageInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Flow flowSample = FlowKt.sample(this.$fingerprintAuthInteractor$inlined.getFingerprintFailure(), this.this$0.biometricSettingsInteractor.getFingerprintAuthCurrentlyAllowed());
            BiometricMessageInteractor$special$$inlined$filter$1 biometricMessageInteractor$special$$inlined$filter$1 = new BiometricMessageInteractor$special$$inlined$filter$1(2);
            biometricMessageInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = flowSample;
            VarHandle.storeStoreFence();
            BiometricMessageInteractor biometricMessageInteractor = this.this$0;
            BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1 biometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1 = new BiometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1();
            biometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$filter$1;
            biometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1.$isUdfps$inlined = zBooleanValue;
            biometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1.this$0 = biometricMessageInteractor;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (kotlinx.coroutines.flow.FlowKt.emitAll(flowCollector, biometricMessageInteractor$fingerprintFailMessage$lambda$9$$inlined$map$1, this) == coroutine_suspended) {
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
