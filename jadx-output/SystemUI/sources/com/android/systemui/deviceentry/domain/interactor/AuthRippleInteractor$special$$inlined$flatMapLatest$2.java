package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.PeripheralFpsInteractor;
import com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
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
public final class AuthRippleInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ DeviceEntryUdfpsInteractor $deviceEntryUdfpsInteractor$inlined;
    final /* synthetic */ PeripheralFpsInteractor $peripheralFpsInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AuthRippleInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthRippleInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, PeripheralFpsInteractor peripheralFpsInteractor, AuthRippleInteractor authRippleInteractor) {
        super(3, continuation);
        this.$deviceEntryUdfpsInteractor$inlined = deviceEntryUdfpsInteractor;
        this.$peripheralFpsInteractor$inlined = peripheralFpsInteractor;
        this.this$0 = authRippleInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AuthRippleInteractor$special$$inlined$flatMapLatest$2 authRippleInteractor$special$$inlined$flatMapLatest$2 = new AuthRippleInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.$deviceEntryUdfpsInteractor$inlined, this.$peripheralFpsInteractor$inlined, this.this$0);
        authRippleInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        authRippleInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return authRippleInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowTransformLatest;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            BiometricUnlockSource biometricUnlockSource = (BiometricUnlockSource) obj2;
            int i2 = biometricUnlockSource == null ? -1 : AuthRippleInteractor.WhenMappings.$EnumSwitchMapping$0[biometricUnlockSource.ordinal()];
            if (i2 == -1) {
                flowTransformLatest = this.this$0._adbCommandCustomSensorLocation;
            } else if (i2 == 1) {
                flowTransformLatest = FlowKt.transformLatest(FlowKt.combine(this.$deviceEntryUdfpsInteractor$inlined.isUdfpsSupported(), this.$peripheralFpsInteractor$inlined.isSupported(), AuthRippleInteractor$sensorOrigin$1$3.INSTANCE), new AuthRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1(null, this.this$0, this.$peripheralFpsInteractor$inlined));
            } else {
                if (i2 != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                flowTransformLatest = this.this$0.faceSensorOrigin;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLatest, this) == coroutine_suspended) {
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
