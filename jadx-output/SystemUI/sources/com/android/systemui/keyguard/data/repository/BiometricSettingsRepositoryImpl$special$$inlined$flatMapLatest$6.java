package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricSettingsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6(BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricSettingsRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6 biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6 = new BiometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6(this.this$0, (Continuation) obj3);
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6.L$0 = (FlowCollector) obj;
        biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6.L$1 = obj2;
        return biometricSettingsRepositoryImpl$special$$inlined$flatMapLatest$6.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FaceSensorInfo faceSensorInfo = (FaceSensorInfo) obj2;
            SensorStrength strength = faceSensorInfo != null ? faceSensorInfo.getStrength() : null;
            SensorStrength sensorStrength = SensorStrength.STRONG;
            BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl = this.this$0;
            Flow flowCombine = strength == sensorStrength ? biometricSettingsRepositoryImpl.isStrongBiometricAllowed : FlowKt.combine(biometricSettingsRepositoryImpl.isStrongBiometricAllowed, this.this$0.getRequiresStrongBiometricAuthForSecureLockDevice(), new BiometricSettingsRepositoryImpl$isFaceBiometricsAllowed$1$1(3, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, this) == coroutine_suspended) {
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
