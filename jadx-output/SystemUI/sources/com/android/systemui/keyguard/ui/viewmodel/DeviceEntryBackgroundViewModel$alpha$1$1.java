package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DeviceEntryBackgroundViewModel$alpha$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ KeyguardTransitionInteractor $keyguardTransitionInteractor;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeviceEntryBackgroundViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryBackgroundViewModel$alpha$1$1(DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel, KeyguardTransitionInteractor keyguardTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceEntryBackgroundViewModel;
        this.$keyguardTransitionInteractor = keyguardTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceEntryBackgroundViewModel$alpha$1$1 deviceEntryBackgroundViewModel$alpha$1$1 = new DeviceEntryBackgroundViewModel$alpha$1$1(this.this$0, this.$keyguardTransitionInteractor, continuation);
        deviceEntryBackgroundViewModel$alpha$1$1.L$0 = obj;
        return deviceEntryBackgroundViewModel$alpha$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceEntryBackgroundViewModel$alpha$1$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel = this.this$0;
            KeyguardState keyguardState = (KeyguardState) CollectionsKt___CollectionsKt.last(this.$keyguardTransitionInteractor.getCurrentKeyguardState().getReplayCache());
            deviceEntryBackgroundViewModel.getClass();
            switch (keyguardState.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                    f = 0.0f;
                    break;
                case 4:
                case 6:
                case 9:
                    f = 1.0f;
                    break;
                default:
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
            }
            Float fBoxFloat = Boxing.boxFloat(f);
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flowCollector.emit(fBoxFloat, this) == coroutine_suspended) {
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
