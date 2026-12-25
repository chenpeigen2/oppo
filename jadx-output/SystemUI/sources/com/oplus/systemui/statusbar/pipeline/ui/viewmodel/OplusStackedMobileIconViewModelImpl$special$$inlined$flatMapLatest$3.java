package com.oplus.systemui.statusbar.pipeline.ui.viewmodel;

import com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel.OplusMobileIconViewModelCommon;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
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
/* loaded from: classes4.dex */
public final class OplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        OplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3 oplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3 = new OplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3(3, (Continuation) obj3);
        oplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        oplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return oplusStackedMobileIconViewModelImpl$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list = (List) obj2;
            if (list.isEmpty()) {
                flowFlowOf = FlowKt.flowOf((Object) null);
            } else {
                List list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((OplusMobileIconViewModelCommon) it.next()).getNetworkTypeText());
                }
                Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
                OplusStackedMobileIconViewModelImpl$_isIconVisible$lambda$3$$inlined$combine$1 oplusStackedMobileIconViewModelImpl$_isIconVisible$lambda$3$$inlined$combine$1 = new OplusStackedMobileIconViewModelImpl$_isIconVisible$lambda$3$$inlined$combine$1(i2);
                oplusStackedMobileIconViewModelImpl$_isIconVisible$lambda$3$$inlined$combine$1.$flowArray$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowFlowOf = oplusStackedMobileIconViewModelImpl$_isIconVisible$lambda$3$$inlined$combine$1;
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
