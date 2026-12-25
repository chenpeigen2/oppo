package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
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
public final class DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ConfigurationInteractor $configurationInteractor$inlined;
    final /* synthetic */ WindowRootViewBlurInteractor $windowRootViewBlurInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryBackgroundViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, ConfigurationInteractor configurationInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel) {
        super(3, continuation);
        this.$configurationInteractor$inlined = configurationInteractor;
        this.$windowRootViewBlurInteractor$inlined = windowRootViewBlurInteractor;
        this.this$0 = deviceEntryBackgroundViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1 deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1 = new DeviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$configurationInteractor$inlined, this.$windowRootViewBlurInteractor$inlined, this.this$0);
        deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceEntryBackgroundViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                Flow onAnyConfigurationChange = this.$configurationInteractor$inlined.getOnAnyConfigurationChange();
                DeviceEntryBackgroundViewModel deviceEntryBackgroundViewModel = this.this$0;
                DeviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1 deviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1 = new DeviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1();
                deviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
                deviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1.this$0 = deviceEntryBackgroundViewModel;
                VarHandle.storeStoreFence();
                flowFlowOf = FlowKt.onStart(deviceEntryBackgroundViewModel$color$lambda$1$$inlined$map$1, new DeviceEntryBackgroundViewModel$color$1$2(deviceEntryBackgroundViewModel, null));
            } else {
                flowFlowOf = FlowKt.flowOf(Boxing.boxInt(0));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
