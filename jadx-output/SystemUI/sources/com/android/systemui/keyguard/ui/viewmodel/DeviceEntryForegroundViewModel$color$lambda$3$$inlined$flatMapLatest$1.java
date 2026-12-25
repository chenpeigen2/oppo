package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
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
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ConfigurationInteractor $configurationInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryForegroundViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1(Continuation continuation, ConfigurationInteractor configurationInteractor, DeviceEntryForegroundViewModel deviceEntryForegroundViewModel) {
        super(3, continuation);
        this.$configurationInteractor$inlined = configurationInteractor;
        this.this$0 = deviceEntryForegroundViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1 deviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1 = new DeviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1((Continuation) obj3, this.$configurationInteractor$inlined, this.this$0);
        deviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceEntryForegroundViewModel$color$lambda$3$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            Flow onAnyConfigurationChange = this.$configurationInteractor$inlined.getOnAnyConfigurationChange();
            DeviceEntryForegroundViewModel deviceEntryForegroundViewModel = this.this$0;
            DeviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1 deviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1 = new DeviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1();
            deviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = onAnyConfigurationChange;
            deviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1.this$0 = deviceEntryForegroundViewModel;
            deviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1.$useBgProtection$inlined = zBooleanValue;
            VarHandle.storeStoreFence();
            Flow flowOnStart = FlowKt.onStart(deviceEntryForegroundViewModel$color$lambda$3$lambda$2$$inlined$map$1, new DeviceEntryForegroundViewModel$color$1$1$2(deviceEntryForegroundViewModel, zBooleanValue, null));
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
