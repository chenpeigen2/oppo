package com.oplus.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.util.settings.SettingsProxyExt;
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
/* loaded from: classes8.dex */
public final class OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OplusHomeStatusBarViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1(OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = oplusHomeStatusBarViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1 oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1 = new OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1.L$1 = obj2;
        return oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(this.this$0.secureSettings, iIntValue, "carrier_info_settings_show"), new OplusHomeStatusBarViewModelImpl$displaySlotSettings$1$1$1(2, null));
            OplusHomeStatusBarViewModelImpl oplusHomeStatusBarViewModelImpl = this.this$0;
            OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1 oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1 = new OplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1(0);
            oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
            oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.this$0 = oplusHomeStatusBarViewModelImpl;
            oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1.$user$inlined = iIntValue;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, oplusHomeStatusBarViewModelImpl$displaySlotSettings$lambda$2$lambda$1$$inlined$map$1, this) == coroutine_suspended) {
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
