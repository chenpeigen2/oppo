package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.biometrics.domain.interactor.PeripheralFpsInteractor;
import kotlin.Pair;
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
/* loaded from: classes6.dex */
public final class AuthRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ PeripheralFpsInteractor $peripheralFpsInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AuthRippleInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1(Continuation continuation, AuthRippleInteractor authRippleInteractor, PeripheralFpsInteractor peripheralFpsInteractor) {
        super(3, continuation);
        this.this$0 = authRippleInteractor;
        this.$peripheralFpsInteractor$inlined = peripheralFpsInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AuthRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1 authRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1 = new AuthRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$peripheralFpsInteractor$inlined);
        authRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        authRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1.L$1 = obj2;
        return authRippleInteractor$sensorOrigin$lambda$15$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) obj2;
            Flow udfpsLocation = ((Boolean) pair.component1()).booleanValue() ? this.this$0.getUdfpsLocation() : ((Boolean) pair.component2()).booleanValue() ? this.$peripheralFpsInteractor$inlined.getLocationForRippleEffect() : this.this$0.sfpsSensorLocation;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, udfpsLocation, this) == coroutine_suspended) {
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
