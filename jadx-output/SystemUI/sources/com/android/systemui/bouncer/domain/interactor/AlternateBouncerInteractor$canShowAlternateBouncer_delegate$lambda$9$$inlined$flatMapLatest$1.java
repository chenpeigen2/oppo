package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Lazy $keyguardTransitionInteractor$inlined;
    final /* synthetic */ Lazy $sceneInteractor$inlined;
    final /* synthetic */ Lazy $secureLockDeviceInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AlternateBouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1(Continuation continuation, Lazy lazy, Lazy lazy2, Lazy lazy3, AlternateBouncerInteractor alternateBouncerInteractor) {
        super(3, continuation);
        this.$keyguardTransitionInteractor$inlined = lazy;
        this.$sceneInteractor$inlined = lazy2;
        this.$secureLockDeviceInteractor$inlined = lazy3;
        this.this$0 = alternateBouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1 alternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1 = new AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1((Continuation) obj3, this.$keyguardTransitionInteractor$inlined, this.$sceneInteractor$inlined, this.$secureLockDeviceInteractor$inlined, this.this$0);
        alternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        alternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1.L$1 = obj2;
        return alternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowTransformLatest = ((Boolean) obj2).booleanValue() ? FlowKt.transformLatest(FlowKt.combine(((KeyguardTransitionInteractor) this.$keyguardTransitionInteractor$inlined.get()).getCurrentKeyguardState(), ((SceneInteractor) this.$sceneInteractor$inlined.get()).getCurrentScene(), ((SecureLockDeviceInteractor) this.$secureLockDeviceInteractor$inlined.get()).isSecureLockDeviceEnabled(), AlternateBouncerInteractor$canShowAlternateBouncer$2$1$3.INSTANCE), new AlternateBouncerInteractor$canShowAlternateBouncer_delegate$lambda$9$lambda$8$$inlined$flatMapLatest$1(null, this.this$0)) : FlowKt.flowOf(Boxing.boxBoolean(false));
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
