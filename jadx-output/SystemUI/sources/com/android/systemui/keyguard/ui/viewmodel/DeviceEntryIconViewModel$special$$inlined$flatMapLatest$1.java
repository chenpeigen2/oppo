package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ KeyguardTransitionInteractor $transitionInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1(KeyguardTransitionInteractor keyguardTransitionInteractor, Continuation continuation) {
        super(3, continuation);
        this.$transitionInteractor$inlined = keyguardTransitionInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1 deviceEntryIconViewModel$special$$inlined$flatMapLatest$1 = new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1(this.$transitionInteractor$inlined, (Continuation) obj3);
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowOnStart;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowOnStart = FlowKt.flowOf(Boxing.boxBoolean(true));
            } else {
                KeyguardTransitionInteractor keyguardTransitionInteractor = this.$transitionInteractor$inlined;
                Edge.Companion companion = Edge.Companion;
                KeyguardState keyguardState = KeyguardState.AOD;
                Flow flowTransition = keyguardTransitionInteractor.transition(companion.create((KeyguardState) null, keyguardState));
                KeyguardTransitionInteractor keyguardTransitionInteractor2 = this.$transitionInteractor$inlined;
                KeyguardState keyguardState2 = KeyguardState.DOZING;
                Flow flowMerge = FlowKt.merge(flowTransition, keyguardTransitionInteractor2.transition(companion.create((KeyguardState) null, keyguardState2)), this.$transitionInteractor$inlined.transition(companion.create(keyguardState, (KeyguardState) null)), this.$transitionInteractor$inlined.transition(companion.create(keyguardState2, (KeyguardState) null)));
                DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1 deviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1 = new DeviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1(0);
                deviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = flowMerge;
                VarHandle.storeStoreFence();
                flowOnStart = FlowKt.onStart(deviceEntryIconViewModel$showDeviceEntryIcon$lambda$3$$inlined$map$1, new DeviceEntryIconViewModel$showDeviceEntryIcon$1$2(2, null));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutine_suspended) {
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
