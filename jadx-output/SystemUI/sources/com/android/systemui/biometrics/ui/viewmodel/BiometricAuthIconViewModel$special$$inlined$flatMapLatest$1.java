package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1 biometricAuthIconViewModel$special$$inlined$flatMapLatest$1 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowSample;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iOrdinal = ((BiometricAuthIconViewModel.BiometricAuthModalities) obj2).ordinal();
            if (iOrdinal == 0) {
                Flow[] flowArr = {this.this$0.displayStateInteractor.getCurrentRotation(), this.this$0.displayStateInteractor.isFolded(), this.this$0.displayStateInteractor.isInRearDisplayMode(), this.this$0.isAuthenticated(), this.this$0.isAuthenticating(), this.this$0.getShowingError()};
                BiometricAuthIconViewModel$special$$inlined$combine$1 biometricAuthIconViewModel$special$$inlined$combine$1 = new BiometricAuthIconViewModel$special$$inlined$combine$1(1);
                biometricAuthIconViewModel$special$$inlined$combine$1.$flows$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowSample = FlowKt.sample(biometricAuthIconViewModel$special$$inlined$combine$1, this.this$0.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), new BiometricAuthIconViewModel$iconAsset$1$4(this.this$0, null));
            } else if (iOrdinal == 1) {
                flowSample = FlowKt.sample(kotlinx.coroutines.flow.FlowKt.combine(this.this$0.isAuthenticated(), this.this$0.isAuthenticating(), this.this$0.getShowingError(), BiometricAuthIconViewModel$iconAsset$1$7.INSTANCE), this.this$0.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), new BiometricAuthIconViewModel$iconAsset$1$8(this.this$0, null));
            } else if (iOrdinal == 2) {
                flowSample = FlowKt.sample(kotlinx.coroutines.flow.FlowKt.combine(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.this$0.isAuthenticated()), kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.this$0.isAuthenticating()), kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.this$0.isPendingConfirmation), kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(this.this$0.getShowingError()), BiometricAuthIconViewModel$iconAsset$1$11.INSTANCE), this.this$0.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), new BiometricAuthIconViewModel$iconAsset$1$12(this.this$0, null));
            } else if (iOrdinal != 3) {
                flowSample = iOrdinal != 4 ? kotlinx.coroutines.flow.FlowKt.flowOf(Boxing.boxInt(-1)) : FlowKt.sample(kotlinx.coroutines.flow.FlowKt.combine(this.this$0.isAuthenticated(), this.this$0.isAuthenticating(), this.this$0.isPendingConfirmation, this.this$0.getShowingError(), BiometricAuthIconViewModel$iconAsset$1$15.INSTANCE), this.this$0.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), new BiometricAuthIconViewModel$iconAsset$1$16(this.this$0, null));
            } else {
                Flow[] flowArr2 = {this.this$0.displayStateInteractor.getCurrentRotation(), this.this$0.displayStateInteractor.isFolded(), this.this$0.displayStateInteractor.isInRearDisplayMode(), this.this$0.isAuthenticated(), this.this$0.isAuthenticating(), this.this$0.isPendingConfirmation, this.this$0.getShowingError()};
                BiometricAuthIconViewModel$special$$inlined$combine$1 biometricAuthIconViewModel$special$$inlined$combine$12 = new BiometricAuthIconViewModel$special$$inlined$combine$1(2);
                biometricAuthIconViewModel$special$$inlined$combine$12.$flows$inlined = flowArr2;
                VarHandle.storeStoreFence();
                flowSample = FlowKt.sample(biometricAuthIconViewModel$special$$inlined$combine$12, this.this$0.getPreviousIconWasError$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), new BiometricAuthIconViewModel$iconAsset$1$20(this.this$0, null));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (kotlinx.coroutines.flow.FlowKt.emitAll(flowCollector, flowSample, this) == coroutine_suspended) {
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
