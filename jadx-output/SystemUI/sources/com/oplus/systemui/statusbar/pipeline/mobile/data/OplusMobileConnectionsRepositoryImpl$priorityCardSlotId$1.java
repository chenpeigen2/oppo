package com.oplus.systemui.statusbar.pipeline.mobile.data;

import com.oplus.systemui.statusbar.observer.PriorityGuaranteedCardObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1(OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusMobileConnectionsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1 oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1 = new OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1(this.this$0, continuation);
        oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1.L$0 = obj;
        return oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1 oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1 = new OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1();
            oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            PriorityGuaranteedCardObserver.Companion companion = PriorityGuaranteedCardObserver.Companion;
            PriorityGuaranteedCardObserver companion2 = companion.getInstance();
            companion2.register(this.this$0.context, false);
            companion2.addListener(oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1);
            int prioritySlotId = companion.getInstance().getPrioritySlotId();
            Integer numValueOf = Integer.valueOf(prioritySlotId);
            if (prioritySlotId == -1) {
                numValueOf = null;
            }
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, "OplusMobileConnectionsRepository", "priorityCard slot init: " + numValueOf, null, 8);
            producerScope.mo11133trySendJP2dKIU(numValueOf);
            OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0 oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0 = new OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0(1);
            oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0.f$0 = companion2;
            oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0.f$1 = oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(oplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1$listener$1);
            this.L$2 = SpillingKt.nullOutSpilledVariable(companion2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(numValueOf);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
