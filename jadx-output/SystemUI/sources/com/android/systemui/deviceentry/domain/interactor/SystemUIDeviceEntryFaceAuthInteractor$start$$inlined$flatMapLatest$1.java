package com.android.systemui.deviceentry.domain.interactor;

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
/* loaded from: classes3.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1(SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = systemUIDeviceEntryFaceAuthInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1.L$1 = obj2;
        return systemUIDeviceEntryFaceAuthInteractor$start$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowEmptyFlow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                flowEmptyFlow = FlowKt.emptyFlow();
            } else {
                Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(SystemUIDeviceEntryFaceAuthInteractor.access$isBouncerShowingSoon(this.this$0));
                SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(0);
                systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1.$this_unsafeTransform$inlined = flowPairwise;
                VarHandle.storeStoreFence();
                SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(0);
                systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1;
                VarHandle.storeStoreFence();
                flowEmptyFlow = FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1, new SystemUIDeviceEntryFaceAuthInteractor$start$2$1(this.this$0, null));
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowEmptyFlow, this) == coroutine_suspended) {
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
