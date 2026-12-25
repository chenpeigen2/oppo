package com.android.systemui.keyguard.data.repository;

import android.app.admin.DevicePolicyManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7 extends SuspendLambda implements Function3 {
    final /* synthetic */ CoroutineDispatcher $backgroundDispatcher$inlined;
    final /* synthetic */ DevicePolicyManager $devicePolicyManager$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricSettingsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7(Continuation continuation, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, CoroutineDispatcher coroutineDispatcher, DevicePolicyManager devicePolicyManager) {
        super(3, continuation);
        this.this$0 = biometricSettingsRepositoryImpl;
        this.$backgroundDispatcher$inlined = coroutineDispatcher;
        this.$devicePolicyManager$inlined = devicePolicyManager;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7 biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7 = new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7((Continuation) obj3, this.this$0, this.$backgroundDispatcher$inlined, this.$devicePolicyManager$inlined);
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7.L$0 = (FlowCollector) obj;
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7.L$1 = obj2;
        return biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$7.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.onStart(FlowKt.transformLatest(this.this$0.devicePolicyChangedForAllUsers, new BiometricSettingsRepositoryImpl$isFingerprintEnabledByDevicePolicy$1$1(this.$devicePolicyManager$inlined, iIntValue, null)), new BiometricSettingsRepositoryImpl$isFingerprintEnabledByDevicePolicy$1$2(this.$devicePolicyManager$inlined, iIntValue, null)), this.$backgroundDispatcher$inlined));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowDistinctUntilChanged, this) == coroutine_suspended) {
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
