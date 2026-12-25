package com.android.systemui.keyguard.data.repository;

import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceSelectionManager;
import java.lang.invoke.VarHandle;
import java.util.Set;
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
public final class KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Set $configs$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(Set set, Continuation continuation) {
        super(3, continuation);
        this.$configs$inlined = set;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1 = new KeyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1(this.$configs$inlined, (Continuation) obj3);
        keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyguardQuickAffordanceRepository$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowMo5956getSelections = ((KeyguardQuickAffordanceSelectionManager) obj2).mo5956getSelections();
            Set set = this.$configs$inlined;
            KeyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1 keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1 = new KeyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1();
            keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1.$this_unsafeTransform$inlined = flowMo5956getSelections;
            keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1.$configs$inlined = set;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, keyguardQuickAffordanceRepository$selections$lambda$5$$inlined$map$1, this) == coroutine_suspended) {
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
